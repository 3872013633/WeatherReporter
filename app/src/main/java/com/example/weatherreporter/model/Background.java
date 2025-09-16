package com.example.weatherreporter.model;

import com.example.weatherreporter.R;

import java.io.Serializable;

public enum Background implements Serializable {
    CLEAR(R.drawable.weather_clear, R.drawable.weather_details_clear, R.color.day_tab),
    CLOUDY(R.drawable.weather_cloudy, R.drawable.weather_details_cloudy, R.color.night_tab),
    NIGHT(R.drawable.weather_night, R.drawable.weather_details_night, R.color.night_tab),
    RAINY(R.drawable.weather_rainy, R.drawable.weather_details_rainy, R.color.night_tab),
    SNOWY(R.drawable.weather_snowy, R.drawable.weather_details_snowy, R.color.day_tab);

    private final int tab;
    private final int background;
    private final int cardColor;

    Background(int tab, int background, int cardColor) {
        this.tab = tab;
        this.background = background;
        this.cardColor = cardColor;
    }

    public int getTab() {
        return tab;
    }

    public int getBackground() {
        return background;
    }

    public int getCardColor() {
        return cardColor;
    }
}
