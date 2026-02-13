package com.example.listycity;

/**
 * Represents a city entry consisting of a city name and a province name.
 * Instances of this class are natively or explicitly comparable lexicographically by city name via
 * {@link City#compareTo(City)} and checked for city and province name equality via {@link City#equals(Object)}.
 * @author Ethan Hoffman (github: freezerton)
 * @see CityList
 */
public class City implements Comparable<City> {
    /**
     * The name of the city (e.g. "Edmonton").
     */
    private String city;
    /**
     * The name of the province the city belongs to (e.g. "Alberta").
     */
    private String province;
    /**
     * Constructs a {@code City} with the provided city name and province name.
     * @param city      The city name to store.
     * @param province  The province name to store.
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /**
     * Returns the city name stored for this {@code City} object.
     * @return  The city name.
     */
    String getCityName(){
        return this.city;
    }
    /**
     * Returns the province name stored for this {@code City} object.
     * @return  The province name.
     */
    String getProvinceName(){
        return this.province;
    }
    /**
     * Compares this {@code City} with another City for ordering.
     * This comparison only uses the city name, and compares the names lexicographically.
     * @param city The City to compare against.
     * @return  An integer that describes if this city's name is less than, equal to, or greater than
     *          the other city's name.
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
    /**
     * Compares this {@code City} with another City for equality.
     * This comparison returns true only if {@code o} is a non-null instance of {@code City} and
     * contains an identical city and province name to this {@code City}, meaning the strings contain the same
     * sequence of characters as denoted by {@link String#equals(Object)}.
     * @param o The Object to compare against.
     * @return  A boolean representing whether the two objects are equal.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        City otherCity = (City) o;
        return this.city.equals(otherCity.city) &&
                this.province.equals(otherCity.province);
    }
}