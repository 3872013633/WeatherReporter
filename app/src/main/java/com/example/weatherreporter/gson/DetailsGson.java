package com.example.weatherreporter.gson;

import com.google.gson.annotations.SerializedName;

public class DetailsGson {

    @SerializedName("WeatherText")
    private String weatherText;

    @SerializedName("Temperature")
    private UnitValue temperature;

    @SerializedName("RealFeelTemperature")
    private UnitValue realFeelTemperature;

    @SerializedName("Wind")
    private Wind wind;

    @SerializedName("RelativeHumidity")
    private int relativeHumidity;

    @SerializedName("UVIndex")
    private int uvIndex;

    @SerializedName("UVIndexText")
    private String uvIndexText;

    @SerializedName("Visibility")
    private UnitValue visibility;

    @SerializedName("Pressure")
    private UnitValue pressure;

    public static class UnitValue {
        @SerializedName("Metric")
        public Metric metric;

        public static class Metric {
            @SerializedName("Value")
            float value;

            @SerializedName("Unit")
            String unit;

            public float getValue() {
                return value;
            }

            public String getUnit() {
                return unit;
            }
        }
    }

    public static class Wind {
        @SerializedName("Speed")
        public Speed speed;

        @SerializedName("Direction")
        public Direction direction;

        public static class Speed {
            @SerializedName("Metric")
            public UnitValue.Metric metric;
        }

        public static class Direction {
            @SerializedName("Degrees")
            public int degrees;
        }
    }

    public String getWeatherText() {
        return weatherText;
    }

    public UnitValue getTemperature() {
        return temperature;
    }

    public UnitValue getRealFeelTemperature() {
        return realFeelTemperature;
    }

    public Wind getWind() {
        return wind;
    }

    public int getRelativeHumidity() {
        return relativeHumidity;
    }

    public int getUvIndex() {
        return uvIndex;
    }

    public String getUvIndexText() {
        return uvIndexText;
    }

    public UnitValue getVisibility() {
        return visibility;
    }

    public UnitValue getPressure() {
        return pressure;
    }
}
