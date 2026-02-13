package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }
    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        assertTrue(cityList.hasCity(mockCity()));
        assertFalse(cityList.hasCity(new City("Montreal", "Quebec")));
        assertFalse(cityList.hasCity(null));
    }
    @Test
    void testCount() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        assertEquals(1, cityList.countCities());
        cityList.add(new City("Montreal", "Quebec"));
        assertEquals(2, cityList.getCities().size());
        assertEquals(2, cityList.countCities());
    }
    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        // Ensure has mock city initially
        City mock = mockCity();
        assertTrue(cityList.hasCity(mock));
        // Ensure deletion of mock city is successful
        try { assertTrue(cityList.delete(mock)); }
        catch (Exception e) { fail("CityListTest#testDelete: Failed to delete mock city."); }
        assertEquals(0, cityList.getCities().size());
        assertFalse(cityList.hasCity(mock));
        // Ensure deletion of mock city throws exception when empty
        assertThrows(NoSuchElementException.class, () -> { cityList.delete(mock); });

        // Add test city
        City testCity = new City("Montreal", "Quebec");
        cityList.add(testCity);
        assertEquals(1, cityList.getCities().size());
        assertTrue(cityList.hasCity(testCity));

        // Ensure deletion of mock city throws exception when not in list or for null
        assertThrows(NoSuchElementException.class, () -> { cityList.delete(mock); });
        assertThrows(NoSuchElementException.class, () -> { cityList.delete(null); });
    }
}