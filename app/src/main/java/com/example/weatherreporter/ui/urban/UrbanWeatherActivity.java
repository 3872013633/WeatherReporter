package com.example.weatherreporter.ui.urban;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weatherreporter.R;
import com.example.weatherreporter.databinding.ActivityUrbanWeatherBinding;
import com.example.weatherreporter.databinding.WeatherEverydayBinding;
import com.example.weatherreporter.model.Daily;
import com.example.weatherreporter.model.Hourly;
import com.example.weatherreporter.model.Urban;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class UrbanWeatherActivity extends AppCompatActivity {

    private ActivityUrbanWeatherBinding binding;
    private Urban data;

    private final View.OnTouchListener materialCardViewTouchListener = (v, event) -> {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                v.animate()
                        .scaleX(0.96f)
                        .scaleY(0.96f)
                        .setDuration(100)
                        .start();
                return true;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                v.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(100)
                        .start();
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    float x = event.getX();
                    float y = event.getY();
                    if (x >= 0 && x <= v.getWidth() && y >= 0 && y <= v.getHeight()) {
                        v.performClick();
                    }
                }
                return true;
        }
        return false;
    };

    @SuppressLint("ClickableViewAccessibility")
    private final View.OnTouchListener dailyWeatherTouchListener = (v, event) -> {
        MaterialTextView date = v.findViewById(R.id.date);
        MaterialTextView day = v.findViewById(R.id.day);
        ImageView weather = v.findViewById(R.id.weather);
        MaterialTextView minTemperature = v.findViewById(R.id.min_temperature);
        MaterialTextView maxTemperature = v.findViewById(R.id.max_temperature);

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:

                ValueAnimator dateAnimator = ValueAnimator.ofObject(new ArgbEvaluator(), date.getCurrentTextColor(), Color.parseColor("#4B5974"));
                dateAnimator.setDuration(150);
                dateAnimator.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    date.setTextColor(color);
                });
                dateAnimator.start();

                ValueAnimator dayAnimator = ValueAnimator.ofObject(new ArgbEvaluator(), day.getCurrentTextColor(), Color.parseColor("#4B5974"));
                dayAnimator.setDuration(150);
                dayAnimator.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    day.setTextColor(color);
                });
                dayAnimator.start();

                weather.animate()
                        .alpha(0.3f)
                        .setDuration(150);

                ValueAnimator minTemperatureAnimator = ValueAnimator.ofObject(new ArgbEvaluator(), minTemperature.getCurrentTextColor(), Color.parseColor("#4B5974"));
                minTemperatureAnimator.setDuration(150);
                minTemperatureAnimator.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    minTemperature.setTextColor(color);
                });
                minTemperatureAnimator.start();

                ValueAnimator maxTemperatureAnimator = ValueAnimator.ofObject(new ArgbEvaluator(), maxTemperature.getCurrentTextColor(), Color.parseColor("#4B5974"));
                maxTemperatureAnimator.setDuration(150);
                maxTemperatureAnimator.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    maxTemperature.setTextColor(color);
                });
                maxTemperatureAnimator.start();

                return true;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:

                ValueAnimator dateAnimatorBack = ValueAnimator.ofObject(new ArgbEvaluator(), date.getCurrentTextColor(), Color.parseColor("#FEFEFE"));
                dateAnimatorBack.setDuration(150);
                dateAnimatorBack.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    date.setTextColor(color);
                });
                dateAnimatorBack.start();

                ValueAnimator dayAnimatorBack = ValueAnimator.ofObject(new ArgbEvaluator(), day.getCurrentTextColor(), Color.parseColor("#FEFEFE"));
                dayAnimatorBack.setDuration(150);
                dayAnimatorBack.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    day.setTextColor(color);
                });
                dayAnimatorBack.start();

                weather.animate()
                        .alpha(1f)
                        .setDuration(150);

                ValueAnimator minTemperatureAnimatorBack = ValueAnimator.ofObject(new ArgbEvaluator(), minTemperature.getCurrentTextColor(), Color.parseColor("#FEFEFE"));
                minTemperatureAnimatorBack.setDuration(150);
                minTemperatureAnimatorBack.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    minTemperature.setTextColor(color);
                });
                minTemperatureAnimatorBack.start();

                ValueAnimator maxTemperatureAnimatorBack = ValueAnimator.ofObject(new ArgbEvaluator(), maxTemperature.getCurrentTextColor(), Color.parseColor("#FEFEFE"));
                maxTemperatureAnimatorBack.setDuration(150);
                maxTemperatureAnimatorBack.addUpdateListener(animation -> {
                    int color = (int) animation.getAnimatedValue();
                    maxTemperature.setTextColor(color);
                });
                maxTemperatureAnimatorBack.start();

                return true;
        }
        return false;
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityUrbanWeatherBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.title);

        data = (Urban)getIntent().getSerializableExtra("urban");

        Log.d("debug_log", "Urban name: " + data.getName());
        setTitle(data.getName()); // 标题城市名

        binding.title.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(this, UrbanManagerActivity.class);
            startActivity(intent);
        });

        Drawable moreIcon = ContextCompat.getDrawable(binding.title.getContext(), R.drawable.urban_weather_more);
        Objects.requireNonNull(moreIcon).setColorFilter(ContextCompat.getColor(binding.title.getContext(), R.color.toolbar_button), PorterDuff.Mode.SRC_ATOP);
        binding.title.setOverflowIcon(moreIcon); // 修改Toolbar菜单折叠栏图标

        binding.pm.setText(Integer.toString(data.getDetails().getAirQuality()));
        binding.uvIcon.setText(data.getDetails().getUvComment());

        binding.weatherCondition.setText(data.getDetails().getWeatherText() +
                "  " +
                data.getDailyList().get(0).getMinTemperature() +
                "~" +
                data.getDailyList().get(0).getMaxTemperature() +
                "℃");
        binding.temperature.setText(data.getTemperature());
        binding.apparentTemperatureVal.setText(data.getDetails().getApparentTemperature() + "℃");

        binding.hourlyTemperature.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        binding.hourlyTemperature.setAdapter(new UrbanWeatherActivity.WeatherHourlyAdapter(this, data.getHourlyList()));
        binding.hourlyTemperature.addItemDecoration(new WeatherHourlyItemDecoration(this, 16));

        binding.scanMoreWeather.setOnTouchListener((v, event) -> {

            MaterialButton view = (MaterialButton) v;

            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:

                    ValueAnimator dateAnimator = ValueAnimator.ofObject(new ArgbEvaluator(), view.getCurrentTextColor(), Color.parseColor("#4B5974"));
                    dateAnimator.setDuration(150);
                    dateAnimator.addUpdateListener(animation -> {
                        int color = (int) animation.getAnimatedValue();
                        view.setTextColor(color);
                    });
                    dateAnimator.start();

                    return true;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:

                    ValueAnimator maxTemperatureAnimatorBack = ValueAnimator.ofObject(new ArgbEvaluator(), view.getCurrentTextColor(), Color.parseColor("#98A8B8"));
                    maxTemperatureAnimatorBack.setDuration(150);
                    maxTemperatureAnimatorBack.addUpdateListener(animation -> {
                        int color = (int) animation.getAnimatedValue();
                        view.setTextColor(color);
                    });
                    maxTemperatureAnimatorBack.start();

                    if (event.getAction() == MotionEvent.ACTION_UP) {
                        float x = event.getX();
                        float y = event.getY();
                        if (x >= 0 && x <= v.getWidth() && y >= 0 && y <= v.getHeight()) {
                            v.performClick();
                        }
                    }
                    // setOnTouchListener和setOnClickListener在事件分发上有冲突，所以在这里模拟：
                    // 如果用户接触候选区域并抬起手指，则模拟点击一次，调用setOnClickListener事件
                    // 回调方面，首先是onTouch再是onClick，在onTouch如果返回true则不再执行onClick

                    return true;
            }
            return false;
        });

        binding.scanMoreWeather.setOnClickListener(v -> {
            String url = "https://weather.cctv.com/";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });

        binding.weatherReporter.setOnClickListener(v -> {
            String url = "https://weather.cctv.com/";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });

        initBackground();
        initMaterialCardViewAnime();
        initCardViewContent();
        initDailyWeather();
        initDailyWeatherAnime();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.urban_weather_toolbar, menu);
        return true;
    }

    private void initBackground() { // 伴随着点击效果也要定制颜色

        List<MaterialCardView> cardViews = Arrays.asList(
                binding.apparentTemperatureComplete,
                binding.windDirection,
                binding.humidity,
                binding.uv,
                binding.visibility,
                binding.airPressure,
                binding.airQuality,
                binding.sunriseAndSunset,
                binding.weatherReporter
        );

        binding.main.setBackgroundResource(data.getBackground().getBackground());
        binding.pm.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, data.getBackground().getCardColor())));
        binding.uvIcon.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, data.getBackground().getCardColor())));
        binding.dailyTemperature.setCardBackgroundColor(data.getBackground().getCardColor());
        for (MaterialCardView card : cardViews) {
            card.setCardBackgroundColor(data.getBackground().getCardColor());
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private void initMaterialCardViewAnime() {

        List<MaterialCardView> cardViews = Arrays.asList(
                binding.apparentTemperatureComplete,
                binding.windDirection,
                binding.humidity,
                binding.uv,
                binding.visibility,
                binding.airPressure,
                binding.airQuality,
                binding.sunriseAndSunset,
                binding.weatherReporter
        );

        for (MaterialCardView card : cardViews) {
            card.setOnTouchListener(materialCardViewTouchListener);
        }
    }

    private void initCardViewContent() {
        binding.apparentTemperatureCompleteLayout.type.setText("体感");
        binding.apparentTemperatureCompleteLayout.icon.setImageResource(R.drawable.urban_weather_details_thermometer);
        binding.apparentTemperatureCompleteLayout.unit.setText("℃");

        binding.apparentTemperatureCompleteLayout.val.setText(Integer.toString(data.getDetails().getApparentTemperature()));
        binding.apparentTemperatureCompleteLayout.comment.setText(data.getDetails().getApparentComment());
        binding.apparentTemperatureLine.setDataPoints(new float[]{(data.getDetails().getApparentTemperature() + 50) / 100f});

        binding.windDirectionLayout.type.setText("风向");
        binding.windDirectionLayout.icon.setImageResource(R.drawable.urban_weather_details_wind);
        binding.windDirectionLayout.unit.setText("级");
        binding.windDirectionLayout.comment.setVisibility(View.GONE);

        binding.windDirectionLayout.val.setText(Integer.toString(data.getDetails().getWindLevel()));
        binding.windArrow.setAngle(data.getDetails().getWindAngle());

        binding.humidityLayout.type.setText("湿度");
        binding.humidityLayout.icon.setImageResource(R.drawable.urban_weather_details_humidity);
        binding.humidityLayout.unit.setText("%");

        binding.humidityLayout.val.setText(Integer.toString(data.getDetails().getHumidity()));
        binding.humidityLayout.comment.setText(data.getDetails().getHumidityComment());

        binding.uvLayout.type.setText("紫外线");
        binding.uvLayout.icon.setImageResource(R.drawable.urban_weather_details_uv);
        binding.uvLayout.unit.setText("级");

        binding.uvLayout.val.setText(Integer.toString(data.getDetails().getUv()));
        binding.uvLayout.comment.setText(data.getDetails().getUvComment());
        binding.uvLine.setDataPoints(new float[]{data.getDetails().getUv() / 5f});

        binding.visibilityLayout.type.setText("能见度");
        binding.visibilityLayout.icon.setImageResource(R.drawable.urban_weather_details_visibility);
        binding.visibilityLayout.unit.setText("Km");

        binding.visibilityLayout.val.setText(String.format("%.1f", data.getDetails().getVisibility()));
        binding.visibilityLayout.comment.setText(data.getDetails().getVisibilityComment());

        binding.airPressureLayout.type.setText("气压");
        binding.airPressureLayout.icon.setImageResource(R.drawable.urban_weather_details_air_pressure);
        binding.airPressureLayout.unit.setText("hPa");
        binding.airPressureLayout.comment.setVisibility(View.GONE);

        binding.airPressureLayout.val.setText(Integer.toString(data.getDetails().getAirPressure()));

        binding.airQualityType.setText("空气质量");

        binding.airQualityVal.setText(Integer.toString(data.getDetails().getAirQuality()));
        binding.airQualityDegree.setDataPoints(new float[]{data.getDetails().getAirQuality() / 300f});
        binding.airQualityComment.setText(data.getDetails().getAirQualityComment());
        binding.pm25Val.setText(Integer.toString(data.getDetails().getPm2_5()));
        binding.pm10Val.setText(Integer.toString(data.getDetails().getPm10()));

        binding.sunriseTime.setText(data.getDetails().getSunrise().format(DateTimeFormatter.ofPattern("HH:mm")));
        binding.sunsetTime.setText(data.getDetails().getSunset().format(DateTimeFormatter.ofPattern("HH:mm")));
    }

    private void initDailyWeather(){

        List<WeatherEverydayBinding> list = Arrays.asList(
                binding.dayed,
                binding.day1,
                binding.day2,
                binding.day3,
                binding.day4,
                binding.day5,
                binding.day6,
                binding.day7
        );

        boolean haveYesterday = false;
        binding.dayed.getRoot().setVisibility(View.GONE);
        for(Daily daily : data.getDailyList()) {
            if(daily.getDay().equals("昨天")) {
                binding.dayed.getRoot().setVisibility(View.VISIBLE);
                binding.dayed.date.setTextColor(Color.parseColor("#4B5974"));
                binding.dayed.day.setTextColor(Color.parseColor("#4B5974"));
                binding.dayed.weather.setAlpha(0.3f);
                binding.dayed.minTemperature.setTextColor(Color.parseColor("#4B5974"));
                binding.dayed.maxTemperature.setTextColor(Color.parseColor("#4B5974"));
                haveYesterday = true;
            }
        }
        int count = 0;
        for(int i = haveYesterday ? 0 : 1; i < Math.min(data.getDailyList().size(), 8); ++i) {
            list.get(i).date.setText(data.getDailyList().get(count).getDate());
            list.get(i).day.setText(data.getDailyList().get(count).getDay());
            list.get(i).weather.setImageResource(data.getDailyList().get(count).getWeatherIcon().getDescription());
            list.get(i).maxTemperature.setText(Integer.toString(data.getDailyList().get(count).getMaxTemperature()));
            list.get(i).minTemperature.setText(Integer.toString(data.getDailyList().get(count).getMinTemperature()));
            count++;
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private void initDailyWeatherAnime(){
        List<WeatherEverydayBinding> list = Arrays.asList(
                binding.day1,
                binding.day2,
                binding.day3,
                binding.day4,
                binding.day5,
                binding.day6,
                binding.day7
        );
        for (WeatherEverydayBinding view : list) {
            view.getRoot().setOnTouchListener(dailyWeatherTouchListener);
        }
    }

    private class WeatherHourlyAdapter extends RecyclerView.Adapter<WeatherHourlyAdapter.Holder> {

        Context context;
        List<Hourly> itemList;

        public WeatherHourlyAdapter(Context context, List<Hourly> itemList){
            this.itemList = itemList;
            this.context = context;
        }

        @NonNull
        @Override
        public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.weather_hourly_item, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull Holder holder, int position) {
            Hourly hourlyWeather = itemList.get(position);
            holder.temperature.setText(hourlyWeather.getTemperature());
            holder.icon.setImageResource(hourlyWeather.getWeatherIcon().getDescription());
            holder.time.setText(hourlyWeather.getTime());
        }

        @Override
        public int getItemCount() {
            return itemList.size();
        }

        private class Holder extends RecyclerView.ViewHolder {

            MaterialTextView temperature;
            ImageView icon;
            MaterialTextView time;

            public Holder(@NonNull View itemView) {
                super(itemView);
                temperature = itemView.findViewById(R.id.hourly_temperature);
                icon = itemView.findViewById(R.id.hourly_icon);
                time = itemView.findViewById(R.id.hourly_time);
            }

        }
    }

    private class WeatherHourlyItemDecoration extends RecyclerView.ItemDecoration {

        private final int space;

        public WeatherHourlyItemDecoration(Context context, int space) {
            this.space = (int) TypedValue.applyDimension(
                    TypedValue.COMPLEX_UNIT_DIP,
                    space,
                    context.getResources().getDisplayMetrics()
            );
        }

        @Override
        public void getItemOffsets(Rect outRect, @NonNull View view, RecyclerView parent, @NonNull RecyclerView.State state) {
            outRect.right = space;
            if (parent.getChildAdapterPosition(view) == 0) {
                outRect.left = space;
            }
        }
    }
}