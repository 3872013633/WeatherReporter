package com.example.weatherreporter.gson;

import com.google.gson.annotations.SerializedName;

public class HourlyGson {

    @SerializedName("DateTime")
    private String dateTime;

    @SerializedName("EpochDateTime")
    private String epochDateTime; // 毫秒数

    @SerializedName("WeatherIcon")
    private int weatherIcon; // 天气id

    @SerializedName("Temperature")
    private Temperature temperature;

    public static class Temperature {
        @SerializedName("Value")
        public float value;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getEpochDateTime() {
        return epochDateTime;
    }

    public int getWeatherIcon() {
        return weatherIcon;
    }

    public Temperature getTemperature() {
        return temperature;
    }
}
