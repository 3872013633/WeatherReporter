package com.example.weatherreporter.model;

import java.io.Serializable;
import java.time.LocalTime;

public class Details implements Serializable {

    private final String weatherText;
    private final int apparentTemperature;
    private final String apparentComment;

    private final int windLevel;
    private final int windAngle;

    private final int humidity;
    private final String humidityComment;

    private final int uv;
    private final String uvComment;

    private final float visibility;
    private final String visibilityComment;
    private final int airPressure;

    private final int airQuality;
    private final String airQualityComment;
    private final int pm2_5;
    private final int pm10;

    private final LocalTime sunrise;
    private final LocalTime sunset;

    public Details(String weatherText, int apparentTemperature, float windSpeed, int windAngle, int humidity, int uv, String uvComment, float visibility, int airPressure, int airQuality, int pm2_5, int pm10) {
        this.weatherText = weatherText;
        this.apparentTemperature = apparentTemperature;
        this.apparentComment = initApparentComment(apparentTemperature);
        this.windLevel = initWindLevel(windSpeed);
        this.windAngle = windAngle;
        this.humidity = humidity;
        this.humidityComment = initHumidityComment(humidity);
        this.uv = initUV(uv);
        this.uvComment = uvComment;
        this.visibility = Math.round(visibility * 10) / 10f;
        this.visibilityComment = initVisibilityComment(visibility);
        this.airPressure = airPressure;
        this.airQuality = airQuality;
        this.airQualityComment = initAirQualityComment(airQuality);
        this.pm2_5 = pm2_5;
        this.pm10 = pm10;
        this.sunrise = LocalTime.of(6, 18);
        this.sunset = LocalTime.of(19, 10);
    }

    private int initWindLevel(float windSpeed) {
        if(windSpeed <= 1) return 0;
        else if(windSpeed > 1 && windSpeed <= 5) return 1;
        else if(windSpeed > 5 && windSpeed <= 11) return 2;
        else if(windSpeed > 11 && windSpeed <= 19) return 3;
        else if(windSpeed > 19 && windSpeed <= 28) return 4;
        else if(windSpeed > 28 && windSpeed <= 38) return 5;
        else if(windSpeed > 38 && windSpeed <= 49) return 6;
        else if(windSpeed > 49 && windSpeed <= 61) return 7;
        else if(windSpeed > 61 && windSpeed <= 74) return 8;
        else if(windSpeed > 74 && windSpeed <= 88) return 9;
        else if(windSpeed > 88 && windSpeed <= 102) return 10;
        else if(windSpeed > 102 && windSpeed <= 117) return 11;
        else if(windSpeed > 117 && windSpeed <= 133) return 12;
        else if(windSpeed > 133 && windSpeed <= 149) return 13;
        else return 14;
    }

    private int initUV(int uv) {
        if(uv <= 2) return 1;
        else if(uv <= 4) return 2;
        else if(uv <= 6) return 3;
        else if(uv <= 9) return 4;
        else return 5;
    }

    private String initApparentComment(int apparentTemperature) {
        if(apparentTemperature < -25) return "寒冷";
        else if(apparentTemperature < 5) return "冷";
        else if(apparentTemperature < 15) return "稍凉";
        else if(apparentTemperature < 25) return "舒适";
        else return "炎热";
    }

    private String initHumidityComment(int humidity) {
        if(humidity < 30) return "干燥";
        else if(humidity < 60) return "适中";
        else return "潮湿";
    }

    private String initVisibilityComment(float visibility) {
        if(visibility > 10) return "好";
        else if(visibility <= 10 && visibility > 5) return "良";
        else if(visibility <= 5 && visibility > 1) return "中等";
        else return "差";
    }

    private String initAirQualityComment(int airQuality) {
        if(airQuality <= 50) return "优";
        else if(airQuality > 51 && airQuality <= 100) return "良";
        else if(airQuality > 100 && airQuality <= 150) return "轻度污染";
        else if(airQuality > 150 && airQuality <= 200) return "中度污染";
        else if(airQuality > 200 && airQuality <= 300) return "重度污染";
        else return "严重污染";
    }

    public String getWeatherText() {
        return weatherText;
    }

    public int getApparentTemperature() {
        return apparentTemperature;
    }

    public String getApparentComment() {
        return apparentComment;
    }

    public int getWindLevel() {
        return windLevel;
    }

    public int getWindAngle() {
        return windAngle;
    }

    public int getHumidity() {
        return humidity;
    }

    public String getHumidityComment() {
        return humidityComment;
    }

    public int getUv() {
        return uv;
    }

    public String getUvComment() {
        return uvComment;
    }

    public float getVisibility() {
        return visibility;
    }

    public String getVisibilityComment() {
        return visibilityComment;
    }

    public int getAirPressure() {
        return airPressure;
    }

    public int getAirQuality() {
        return airQuality;
    }

    public String getAirQualityComment() {
        return airQualityComment;
    }

    public int getPm2_5() {
        return pm2_5;
    }

    public int getPm10() {
        return pm10;
    }

    public LocalTime getSunrise() {
        return sunrise;
    }

    public LocalTime getSunset() {
        return sunset;
    }
}
