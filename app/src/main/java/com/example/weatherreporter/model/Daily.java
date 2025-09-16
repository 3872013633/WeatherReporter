package com.example.weatherreporter.model;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Daily implements Serializable {
    private final String date; // 日期
    private final String day; // 今天昨天明天，周一周二周三
    private final WeatherIcon weatherIcon;
    private final int minTemperature;
    private final int maxTemperature;

    public Daily(ZonedDateTime date, WeatherIcon weatherIcon, int minTemperature, int maxTemperature) {
        this.date = initDate(date);
        this.day = initDay(date);
        this.weatherIcon = weatherIcon;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
    }

    public String initDate(ZonedDateTime date) {
        return date.toLocalDate().format(DateTimeFormatter.ofPattern("MM/dd"));
    }

    public String initDay(ZonedDateTime date) {
        LocalDate localDate = date.withZoneSameInstant(ZoneId.systemDefault()).toLocalDate();
        LocalDate today = LocalDate.now();

        if (localDate.equals(today)) {
            return "今天";
        } else if (localDate.equals(today.minusDays(1))) {
            return "昨天";
        } else if (localDate.equals(today.plusDays(1))) {
            return "明天";
        } else {
            DayOfWeek dayOfWeek = localDate.getDayOfWeek();
            switch (dayOfWeek) {
                case MONDAY: return "周一";
                case TUESDAY: return "周二";
                case WEDNESDAY: return "周三";
                case THURSDAY: return "周四";
                case FRIDAY: return "周五";
                case SATURDAY: return "周六";
                case SUNDAY: return "周日";
            }
        }
        return "错误";
    }

    public String getDate() {
        return date;
    }

    public String getDay() {
        return day;
    }

    public WeatherIcon getWeatherIcon() {
        return weatherIcon;
    }

    public int getMinTemperature() {
        return minTemperature;
    }

    public int getMaxTemperature() {
        return maxTemperature;
    }
}
