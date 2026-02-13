package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Stores a {@link java.util.List} of {@link City} objects that allows for adding new cities and retrieving them
 * in a sorted order, lexicographically, by their city names.
 * This list is intended to contain unique entries (no duplicates).
 * Attempts to add an existing city will result in an exception.
 * @author Ethan Hoffman (github: freezerton)
 * @see City
 */
public class CityList {
    /**
     * The internal {@link java.util.List} that stores all cities in this {@code CityList}.
     */
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     * @param city The {@link City} to add.
     * @throws IllegalArgumentException If the city already exists in the list.
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Checks if a given city exists within this {@code CityList}.
     * @param city The {@link City} to check for. This does not have to be the same instance
     *             as the one in the list, but must have the same city name and province name as it.
     * @return  true if a matching {@code city} exists in this {@code CityList}.
     * @see City#equals(Object)
     */
    public boolean hasCity(City city) {
        return city != null && cities.contains(city);
    }

    /**
     * Removes a {@link City} from this {@code CityList} if it exists, or otherwise throws an exception.
     * @param city The {@link City} to remove. This does not have to be the same instance
     *             as the one in the list, but must have the same city name and province name as it.
     * @return  true if the matching {@code city} was removed from this {@code CityList}.
     * @throws NoSuchElementException If the city does not exist in the list.
     * @see CityList#hasCity(City)
     */
    public boolean delete(City city) {
        if (hasCity(city)) {
            cities.remove(city);
            return true;
        }
        throw new NoSuchElementException();
    }

    /**
     * Returns the {@link java.util.List} of cities sorted in this {@code CityList}, sorted
     * lexicographically by city name.
     * Sorting is done via {@link java.util.Collections#sort(List)}, which
     * relies on {@link City#compareTo(City)} to specify the ordering of each {@link City}.
     * @return  The sorted list.
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Returns the number of cities stored in this {@code CityList}.
     * Implicitly returns {@link List#size()} for the internal {@code cities} field list.
     * @return  An integer representing the number of cities.
     */
    public int countCities() {
        return cities.size();
    }
}

