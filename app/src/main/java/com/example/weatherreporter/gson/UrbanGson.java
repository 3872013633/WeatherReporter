package com.example.weatherreporter.gson;

import com.google.gson.annotations.SerializedName;

public class UrbanGson {

    @SerializedName("Key")
    private String key;

    @SerializedName("LocalizedName")
    private String localizedName;

    @SerializedName("Country")
    private Country country;

    @SerializedName("AdministrativeArea")
    private AdministrativeArea administrativeArea;

    @SerializedName("ParentCity")
    private ParentCity parentCity;

    public static class Country {
        @SerializedName("LocalizedName")
        public String localizedName;
    }

    public static class AdministrativeArea {
        @SerializedName("LocalizedName")
        public String localizedName;
    }

    public static class ParentCity {
        @SerializedName("LocalizedName")
        public String localizedName;
    }

    public String getKey() {
        return key;
    }

    public String getLocalizedName() {
        return localizedName;
    }

    public Country getCountry() {
        return country;
    }

    public AdministrativeArea getAdministrativeArea() {
        return administrativeArea;
    }

    public ParentCity getParentCity() {
        return parentCity;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(localizedName);
        if (parentCity != null) {
            sb.append("-").append(parentCity.localizedName);
        }
        if (administrativeArea != null) {
            sb.append("-").append(administrativeArea.localizedName);
        }
        if (country != null) {
            sb.append("-").append(country.localizedName);
        }
        return sb.toString();
    }
}
