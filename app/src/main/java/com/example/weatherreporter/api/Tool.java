package com.example.weatherreporter.api;

import com.example.weatherreporter.model.WeatherIcon;

import java.util.HashMap;
import java.util.Map;

public class Tool {

    public static final String apikey = "m3hnwvCORoQkLMLKajoCShtRxFOrp76r";

    public static final String[] locations = new String[]{
            "https://openapi.weathercn.com//locations/v1/cities/translate?q=",
            "&language=zh-cn&details=false&apikey=" + apikey};

    public static final String[] hourlyForecasts = new String[]{
            "https://openapi.weathercn.com/forecasts/v1/hourly/12hour/",
            "?language=zh-cn&details=false&metric=true&apikey=" + apikey};

    public static final String[] dailyForecasts = new String[]{
            "https://openapi.weathercn.com/forecasts/v1/daily/10day/",
            "?language=zh-cn&details=false&metric=true&apikey=" + apikey};

    public static final String[] currentConditions = new String[]{
            "https://openapi.weathercn.com/currentconditions/v1/",
            "?apikey=" + apikey + "&language=zh-cn&details=true"};

    public static final String[] airQuality = new String[]{
            "https://openapi.weathercn.com/airquality/v1/global/observations/",
            "?language=zh-cn&apikey=" + apikey};

    // 2333224 呼伦贝尔
    public static Map<Integer, WeatherIcon> iconTable = new HashMap<>();
    static {
        iconTable.put(1, WeatherIcon.SUNNY);
        iconTable.put(2, WeatherIcon.SUNNY);
        iconTable.put(3, WeatherIcon.SUNNY);
        iconTable.put(4, WeatherIcon.CLOUDY);
        iconTable.put(5, WeatherIcon.SUNNY);
        iconTable.put(6, WeatherIcon.CLOUDY);
        iconTable.put(7, WeatherIcon.CLOUDY);
        iconTable.put(8, WeatherIcon.OVERCAST);
        iconTable.put(11, WeatherIcon.FOG);
        iconTable.put(12, WeatherIcon.LIGHT_RAINY);
        iconTable.put(13, WeatherIcon.LIGHT_RAINY);
        iconTable.put(14, WeatherIcon.LIGHT_RAINY);
        iconTable.put(15, WeatherIcon.THUNDERSTORM_RAIN_MIX);
        iconTable.put(16, WeatherIcon.THUNDERSTORM_RAIN_MIX);
        iconTable.put(17, WeatherIcon.THUNDERSTORM_RAIN_MIX);
        iconTable.put(18, WeatherIcon.LIGHT_RAINY);
        iconTable.put(19, WeatherIcon.SNOW);
        iconTable.put(20, WeatherIcon.SNOW);
        iconTable.put(21, WeatherIcon.SNOW);
        iconTable.put(22, WeatherIcon.SNOW);
        iconTable.put(23, WeatherIcon.SNOW);
        iconTable.put(24, WeatherIcon.SNOW);
        iconTable.put(25, WeatherIcon.SNOW);
        iconTable.put(26, WeatherIcon.LIGHT_RAINY);
        iconTable.put(29, WeatherIcon.SNOW_RAIN_MIX);
        iconTable.put(30, WeatherIcon.SUNNY);
        iconTable.put(31, WeatherIcon.SUNNY);
        iconTable.put(32, WeatherIcon.SUNNY);
        iconTable.put(33, WeatherIcon.SUNNY);
        iconTable.put(34, WeatherIcon.SUNNY);
        iconTable.put(35, WeatherIcon.CLOUDY);
        iconTable.put(36, WeatherIcon.CLOUDY);
        iconTable.put(37, WeatherIcon.SUNNY);
        iconTable.put(38, WeatherIcon.CLOUDY);
        iconTable.put(39, WeatherIcon.CLOUDY);
        iconTable.put(40, WeatherIcon.CLOUDY);
        iconTable.put(41, WeatherIcon.CLOUDY);
        iconTable.put(42, WeatherIcon.CLOUDY);
        iconTable.put(43, WeatherIcon.CLOUDY);
        iconTable.put(44, WeatherIcon.CLOUDY);
    }
}
