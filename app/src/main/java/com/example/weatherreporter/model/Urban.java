package com.example.weatherreporter.model;

import java.io.Serializable;
import java.util.List;

public class Urban implements Serializable {

    private final int id;
    private final String name;
    private final int temperature;
    private Background background = Background.CLEAR;
    private final List<Hourly> hourlyList;
    private final List<Daily> dailyList;
    private final Details details;
    private boolean isChecked; // 是否被勾选
    private boolean isEdited; // 是否处于编辑状态

    public Urban(int id, String name, int temperature, List<Hourly> hourlyList, List<Daily> dailyList, Details details) {
        this.id = id;
        this.name = name;
        this.temperature = temperature;
        if(dailyList != null && !dailyList.isEmpty() && hourlyList != null && !hourlyList.isEmpty()) {
            this.background = initBackground(
                    hourlyList.get(0).getWeatherIcon(),
                    hourlyList.get(0).getHour());
        }
        this.hourlyList = hourlyList;
        this.dailyList = dailyList;
        this.details = details;
    }

    private Background initBackground(WeatherIcon icon, int hour) {
        if (icon == WeatherIcon.SNOW) {
            return Background.SNOWY;
        } else if (icon == WeatherIcon.LIGHT_RAINY || icon == WeatherIcon.SNOW_RAIN_MIX || icon == WeatherIcon.THUNDERSTORM_RAIN_MIX){
            return Background.RAINY;
        } else if (!(hour > 6 && hour < 20)) {
            return Background.NIGHT;
        } else if(icon == WeatherIcon.SUNNY) {
            return Background.CLEAR;
        } else if (icon == WeatherIcon.OVERCAST || icon == WeatherIcon.CLOUDY || icon == WeatherIcon.FOG) {
            return Background.CLOUDY;
        }
        return Background.CLEAR;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTemperature() {
        return Integer.toString(temperature);
    }

    public Background getBackground() {
        return background;
    }

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public boolean isEdited() {
        return isEdited;
    }

    public void setEdited(boolean edited) {
        isEdited = edited;
    }

    public List<Hourly> getHourlyList() {
        return hourlyList;
    }

    public List<Daily> getDailyList() {
        return dailyList;
    }

    public Details getDetails() {
        return details;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Urban urban = (Urban) o;
        return id == urban.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
