package com.example.weatherreporter.model;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Hourly implements Serializable {

    private final int temperature;
    private final WeatherIcon weatherIcon;
    private final String time;

    public Hourly(int temperature, WeatherIcon weatherIcon, ZonedDateTime time) {
        this.temperature = temperature;
        this.weatherIcon = weatherIcon;
        this.time = initTime(time);
    }

    public String getTemperature() {
        return temperature + "℃";
    }

    public WeatherIcon getWeatherIcon() {
        return weatherIcon;
    }

    public String initTime(ZonedDateTime time) {
        String hm = time.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        if(hm.equals("00:00")) hm = time.toLocalDate().format(DateTimeFormatter.ofPattern("MM/dd"));
        return hm;
    }

    public String getTime() {
        return time;
    }

    public int getHour() {
        return Integer.parseInt(time.substring(0, 2));
    }

}
