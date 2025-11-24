package com.example.weatherreporter.viewmodel;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.weatherreporter.api.WeatherDataProvider;
import com.example.weatherreporter.gson.AirQualityGson;
import com.example.weatherreporter.gson.DailyGson;
import com.example.weatherreporter.gson.DetailsGson;
import com.example.weatherreporter.gson.HourlyGson;
import com.example.weatherreporter.gson.UrbanGson;
import com.example.weatherreporter.model.Urban;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class UrbanViewModel extends ViewModel { // 用于保存用户添加的每个城市的实例

    private final MutableLiveData<List<Urban>> _urban = new MutableLiveData<>(new ArrayList<>());
    public LiveData<List<Urban>> urban = _urban;

    public void addUrban(List<Urban> add_urban_list) {
        List<Urban> list = urban.getValue();
        if(add_urban_list == null) add_urban_list = new ArrayList<>();
        Set<Urban> add_urban_set = new HashSet<>(add_urban_list);
        for(Urban add_urban : add_urban_set) {
            list.add(add_urban);
        }
        push(list);
    }

    public void addUrban(Urban add_urban) {
        List<Urban> list = urban.getValue();
        for(int i = 0; i < list.size(); ++i) {
            if(list.get(i).getId() == add_urban.getId()) {
                list.set(i, add_urban);
                push(list);
                return;
            }
        }
        list.add(add_urban);
        push(list);
    }

    public void push(List<Urban> list) {
        _urban.setValue(list);
    }

    public void getUrban(UrbanGson urban) {
        String key = urban.getKey();

        List<HourlyGson> hourlyGsonList = new ArrayList<>();
        List<DailyGson> dailyGsonList = new ArrayList<>();
        final DetailsGson[] detailsGson = new DetailsGson[1];
        final AirQualityGson[] airQualityGson = new AirQualityGson[1];

        final int totalTasks = 4;
        final AtomicInteger finishedTasks = new AtomicInteger(0);

        Runnable tryFinish = () -> {
            if (finishedTasks.incrementAndGet() == totalTasks) {
                if (hourlyGsonList.isEmpty()
                        || dailyGsonList.isEmpty()
                        || detailsGson[0] == null
                        || airQualityGson[0] == null) {
                    Log.d("debug_log", "UrbanViewModel.getUrban():\nsome of data is empty...");
                    return;
                }

                addUrban(WeatherDataProvider.getUrban(
                        urban,
                        hourlyGsonList,
                        dailyGsonList,
                        detailsGson[0],
                        airQualityGson[0]));
            }
        };

        WeatherDataProvider.getHourlyAPI(key, new WeatherDataProvider.ResultCallBack<List<HourlyGson>>() {
            @Override
            public void onResult(List<HourlyGson> data) {
                hourlyGsonList.addAll(data);
                tryFinish.run();
            }
        });


        WeatherDataProvider.getDailyAPI(key, new WeatherDataProvider.ResultCallBack<List<DailyGson>>() {
            @Override
            public void onResult(List<DailyGson> data) {
                dailyGsonList.addAll(data);
                tryFinish.run();
            }
        });


        WeatherDataProvider.getDetailsAPI(key, new WeatherDataProvider.ResultCallBack<DetailsGson>() {
            @Override
            public void onResult(DetailsGson data) {
                detailsGson[0] = data;
                tryFinish.run();
            }
        });


        WeatherDataProvider.getAirQualityAPI(key, new WeatherDataProvider.ResultCallBack<AirQualityGson>() {
            @Override
            public void onResult(AirQualityGson data) {
                airQualityGson[0] = data;
                tryFinish.run();
            }
        });
    }

    public void updateUrban(List<Urban> urbanList) {
        Handler handler = new Handler(Looper.getMainLooper());

        if(urbanList == null) urbanList = new ArrayList<>();
        for (int i = 0; i < urbanList.size(); i++) {
            Urban urban = urbanList.get(i);
            int delay = i * 1000;

            handler.postDelayed(() -> {
                fetchUrbanData(urban);
            }, delay);
        }
    }

    private void fetchUrbanData(Urban urban) {
        String key = Integer.toString(urban.getId());

        List<HourlyGson> hourlyGsonList = new ArrayList<>();
        List<DailyGson> dailyGsonList = new ArrayList<>();
        final DetailsGson[] detailsGson = new DetailsGson[1];
        final AirQualityGson[] airQualityGson = new AirQualityGson[1];

        final int totalTasks = 4;
        final AtomicInteger finishedTasks = new AtomicInteger(0);

        Runnable tryFinish = () -> {
            if (finishedTasks.incrementAndGet() == totalTasks) {
                if (hourlyGsonList.isEmpty()
                        || dailyGsonList.isEmpty()
                        || detailsGson[0] == null
                        || airQualityGson[0] == null) {
                    Log.d("debug_log", "UrbanViewModel.getUrban(): some of data is empty...");
                    return;
                }

                addUrban(WeatherDataProvider.getUrban(
                        urban,
                        hourlyGsonList,
                        dailyGsonList,
                        detailsGson[0],
                        airQualityGson[0]));
            }
        };

        WeatherDataProvider.getHourlyAPI(key, data -> {
            hourlyGsonList.addAll(data);
            tryFinish.run();
        });

        WeatherDataProvider.getDailyAPI(key, data -> {
            if (data != null && !data.isEmpty()) {
                dailyGsonList.addAll(data);
            }
            tryFinish.run();
        });

        WeatherDataProvider.getDetailsAPI(key, data -> {
            detailsGson[0] = data;
            tryFinish.run();
        });

        WeatherDataProvider.getAirQualityAPI(key, data -> {
            airQualityGson[0] = data;
            tryFinish.run();
        });
    }

    public void deleteCheckedUrban() {
        List<Urban> list = urban.getValue();
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i).isChecked()) {
                list.remove(i);
            }
        }
        push(list);
    }
}
