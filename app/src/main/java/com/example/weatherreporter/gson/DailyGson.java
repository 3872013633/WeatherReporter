package com.example.weatherreporter.gson;

import com.google.gson.annotations.SerializedName;

public class DailyGson {
    @SerializedName("Date")
    private String date;

    @SerializedName("EpochDate")
    private String epochDate;

    @SerializedName("Temperature")
    private Temperature temperature;

    @SerializedName("Day")
    private Day day;

    public static class Temperature {
        @SerializedName("Minimum")
        public Minimum minimum;

        @SerializedName("Maximum")
        public Maximum maximum;
    }

    public static class Day {
        @SerializedName("Icon")
        public int icon; // 天气id
    }

    public static class Minimum {
        @SerializedName("Value")
        public float value;
    }

    public static class Maximum {
        @SerializedName("Value")
        public float value;
    }

    public String getDate() {
        return date;
    }

    public String getEpochDate() {
        return epochDate;
    }

    public Temperature getTemperature() {
        return temperature;
    }

    public Day getDay() {
        return day;
    }
}
