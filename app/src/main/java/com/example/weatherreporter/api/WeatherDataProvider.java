package com.example.weatherreporter.api;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.annotation.NonNull;

import com.example.weatherreporter.gson.AirQualityGson;
import com.example.weatherreporter.gson.DailyGson;
import com.example.weatherreporter.gson.DailyGsonResponse;
import com.example.weatherreporter.gson.DetailsGson;
import com.example.weatherreporter.gson.HourlyGson;
import com.example.weatherreporter.gson.UrbanGson;
import com.example.weatherreporter.model.Daily;
import com.example.weatherreporter.model.Details;
import com.example.weatherreporter.model.Hourly;
import com.example.weatherreporter.model.Urban;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class WeatherDataProvider {

    public interface ResultCallBack<T> {
        void onResult(T data);
    }

    public static void getUrbanAPI(String urban, ResultCallBack<List<UrbanGson>> callBack) {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(Tool.locations[0] + urban + Tool.locations[1])
                .get()
                .build();
        Gson gson = new Gson();
        final List<UrbanGson> urbanList = new ArrayList<>();
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("debug_log", "请求失败：" + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String body = Objects.requireNonNull(response.body()).string();
                JsonParser parser = new JsonParser();
                JsonElement element = parser.parse(body);
                if (!element.isJsonArray()) {
                    Log.e("debug_log", "服务器返回错误：" + body);
                    return;
                }

                Type listType = new TypeToken<List<UrbanGson>>(){}.getType();
                urbanList.addAll(gson.fromJson(body, listType));
                new Handler(Looper.getMainLooper()).post(() -> callBack.onResult(urbanList));
            }
        });
    }

    public static void getHourlyAPI(String id, ResultCallBack<List<HourlyGson>> callBack) {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(Tool.hourlyForecasts[0] + id + Tool.hourlyForecasts[1])
                .get()
                .build();
        Gson gson = new Gson();
        final List<HourlyGson> hourlyList = new ArrayList<>();
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("debug_log", "请求失败：" + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String body = Objects.requireNonNull(response.body()).string();
                JsonParser parser = new JsonParser();
                JsonElement element = parser.parse(body);
                if (!element.isJsonArray()) {
                    Log.e("debug_log", "服务器返回错误：" + body);
                    return;
                }

                Type listType = new TypeToken<List<HourlyGson>>(){}.getType();
                hourlyList.addAll(gson.fromJson(body, listType));
                new Handler(Looper.getMainLooper()).post(() -> callBack.onResult(hourlyList));
            }
        });
    }

    public static void getDailyAPI(String id, ResultCallBack<List<DailyGson>> callBack) {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(Tool.dailyForecasts[0] + id + Tool.dailyForecasts[1])
                .get()
                .build();
        Gson gson = new Gson();
        final DailyGsonResponse[] dailyGsonResponse = new DailyGsonResponse[1];
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("debug_log", "失败：" + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String body = Objects.requireNonNull(response.body()).string();
                dailyGsonResponse[0] = gson.fromJson(body, DailyGsonResponse.class);
                new Handler(Looper.getMainLooper()).post(() -> callBack.onResult(dailyGsonResponse[0].getDailyForecasts()));
            }
        });
    }

    public static void getDetailsAPI(String id, ResultCallBack<DetailsGson> callBack) {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(Tool.currentConditions[0] + id + Tool.currentConditions[1])
                .get()
                .build();
        Gson gson = new Gson();
        final List<DetailsGson> detailsList = new ArrayList<>();
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("debug_log", "请求失败：" + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String body = Objects.requireNonNull(response.body()).string();
                JsonParser parser = new JsonParser();
                JsonElement element = parser.parse(body);
                if (!element.isJsonArray()) {
                    Log.e("debug_log", "服务器返回错误：" + body);
                    return;
                }

                Type listType = new TypeToken<List<DetailsGson>>(){}.getType();
                detailsList.addAll(gson.fromJson(body, listType));
                new Handler(Looper.getMainLooper()).post(() -> callBack.onResult(detailsList.get(0)));
            }
        });
    }

    public static void getAirQualityAPI(String id, ResultCallBack<AirQualityGson> callBack) {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(Tool.airQuality[0] + id + Tool.airQuality[1])
                .get()
                .build();
        Gson gson = new Gson();
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("debug_log", "请求失败：" + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String body = Objects.requireNonNull(response.body()).string();
                AirQualityGson airQualityGson = gson.fromJson(body, AirQualityGson.class);
                new Handler(Looper.getMainLooper()).post(() -> callBack.onResult(airQualityGson));
            }
        });
    }

    public static Urban getUrban(UrbanGson urbanGson
            , List<HourlyGson> hourlyGsonList
            , List<DailyGson> dailyGsonList
            , DetailsGson detailsGson
            , AirQualityGson airQualityGson) {

        int id = Integer.parseInt(urbanGson.getKey());
        String name = urbanGson.getLocalizedName();
        int temperature = (int)detailsGson.getTemperature().metric.getValue();

        List<Hourly> hourlyList = new ArrayList<>();
        for (HourlyGson item : hourlyGsonList) {
            hourlyList.add(new Hourly((int)(item.getTemperature().value)
                    , Tool.iconTable.get(item.getWeatherIcon())
                    , ZonedDateTime.parse(item.getDateTime())));
        }

        List<Daily> dailyList = new ArrayList<>();
        for (DailyGson item : dailyGsonList) {
            dailyList.add(new Daily(ZonedDateTime.parse(item.getDate())
                    , Tool.iconTable.get(item.getDay().icon)
                    , (int)(item.getTemperature().minimum.value)
                    , (int)(item.getTemperature().maximum.value)));
        }
        Details details = getDetails(detailsGson, airQualityGson);

        return new Urban(id
                , name
                , temperature
                , hourlyList
                , dailyList
                , details);
    }

    @NonNull
    private static Details getDetails(DetailsGson detailsGson, AirQualityGson airQualityGson) {
        String weatherText = detailsGson.getWeatherText();
        int apparentTemperature = (int) detailsGson.getRealFeelTemperature().metric.getValue();
        int windLevel = (int) detailsGson.getWind().speed.metric.getValue();
        int windAngle = detailsGson.getWind().direction.degrees + 90;
        int humidity = detailsGson.getRelativeHumidity();
        int uv = detailsGson.getUvIndex();
        String uvComment = detailsGson.getUvIndexText();
        float visibility = detailsGson.getVisibility().metric.getValue();
        int airPressure = (int) detailsGson.getPressure().metric.getValue();
        int airQuality = airQualityGson.getIndex();
        int pm2_5 = (int) airQualityGson.getParticulateMatter2_5();
        int pm10 = (int) airQualityGson.getParticulateMatter10();
        return new Details(weatherText
                , apparentTemperature
                , windLevel
                , windAngle
                , humidity
                , uv
                , uvComment
                , visibility
                , airPressure
                , airQuality
                , pm2_5
                , pm10);
    }

    public static Urban getUrban(Urban urban
            , List<HourlyGson> hourlyGsonList
            , List<DailyGson> dailyGsonList
            , DetailsGson detailsGson
            , AirQualityGson airQualityGson) {

        int id = urban.getId();
        String name = urban.getName();
        int temperature = (int)detailsGson.getTemperature().metric.getValue();

        List<Hourly> hourlyList = new ArrayList<>();
        for (HourlyGson item : hourlyGsonList) {
            hourlyList.add(new Hourly((int)(item.getTemperature().value)
                    , Tool.iconTable.get(item.getWeatherIcon())
                    , ZonedDateTime.parse(item.getDateTime())));
        }

        List<Daily> dailyList = new ArrayList<>();
        for (DailyGson item : dailyGsonList) {
            dailyList.add(new Daily(ZonedDateTime.parse(item.getDate())
                    , Tool.iconTable.get(item.getDay().icon)
                    , (int)(item.getTemperature().minimum.value)
                    , (int)(item.getTemperature().maximum.value)));
        }

        String weatherText = detailsGson.getWeatherText();
        int apparentTemperature = (int)detailsGson.getRealFeelTemperature().metric.getValue();
        float windSpeed = detailsGson.getWind().speed.metric.getValue();
        int windAngle = detailsGson.getWind().direction.degrees + 90;
        int humidity = detailsGson.getRelativeHumidity();
        int uv = detailsGson.getUvIndex();
        String uvComment = detailsGson.getUvIndexText();
        float visibility = detailsGson.getVisibility().metric.getValue();
        int airPressure = (int)detailsGson.getPressure().metric.getValue();
        int airQuality = airQualityGson.getIndex();
        int pm2_5 = (int)airQualityGson.getParticulateMatter2_5();
        int pm10 = (int)airQualityGson.getParticulateMatter10();
        Details details = new Details(weatherText
                , apparentTemperature
                , windSpeed
                , windAngle
                , humidity
                , uv
                , uvComment
                , visibility
                , airPressure
                , airQuality
                , pm2_5
                , pm10);

        return new Urban(id
                , name
                , temperature
                , hourlyList
                , dailyList
                , details);
    }
}
