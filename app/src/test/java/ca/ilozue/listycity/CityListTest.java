package ca.ilozue.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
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
        City dup = new City("Edmonton", "Alberta");
        assertThrows(IllegalArgumentException.class, () -> cityList.add(dup));
    }

    @Test
    void testHasCity() {
        CityList list = mockCityList();
        assertTrue(list.hasCity(new City("Edmonton", "Alberta")));
        assertFalse(list.hasCity(new City("Calgary", "Alberta")));
    }

    @Test
    void testDelete() {
        CityList list = mockCityList();
        City calgary = new City("Calgary", "Alberta");
        list.add(calgary);
        list.delete(calgary);
        assertFalse(list.hasCity(calgary));
        assertEquals(1, list.countCities());
    }

    @Test
    void testDeleteException() {
        CityList list = mockCityList();
        City missing = new City("Regina", "Saskatchewan");
        assertThrows(IllegalArgumentException.class, () -> list.delete(missing));
    }

    @Test
    void testCountCities() {
        CityList list = new CityList();
        assertEquals(0, list.countCities());
        list.add(new City("A", "AA"));
        list.add(new City("B", "BB"));
        assertEquals(2, list.countCities());
    }

    @Test
    void testGetCitiesSorted() {
        CityList list = new CityList();
        City b = new City("Btown", "X");
        City a = new City("Atown", "Y");
        list.add(b);
        list.add(a);
        assertEquals("Atown", list.getCities().get(0).getCityName());
    }
}
