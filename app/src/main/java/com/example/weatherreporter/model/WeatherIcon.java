package com.example.weatherreporter.model;

import com.example.weatherreporter.R;

import java.io.Serializable;

public enum WeatherIcon implements Serializable {
    SUNNY(R.drawable.urban_weather_details_clear),
    LIGHT_RAINY(R.drawable.urban_weather_details_light_rain_padding),
    OVERCAST(R.drawable.urban_weather_details_overcast),
    SNOW(R.drawable.urban_weather_details_snow),
    SNOW_RAIN_MIX(R.drawable.urban_weather_details_snow_rain_mix),
    CLOUDY(R.drawable.urban_weather_details_cloudy),
    FOG(R.drawable.urban_weather_details_fog_icon),
    THUNDERSTORM_RAIN_MIX(R.drawable.urban_weather_details_thunderstorm_rain_mix);

    private final int description;

    WeatherIcon(int description) {
        this.description = description;
    }

    public int getDescription() {
        return description;
    }
}
