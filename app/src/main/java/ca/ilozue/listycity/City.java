package ca.ilozue.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    /** City name, e.g., "Edmonton". */
    private String city;
    /** Province or territory, e.g., "Alberta". */
    private String province;

    /**
     * Creates a new City.
     * @param city the city name
     * @param province the province/territory name
     */
    public City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /** @return the city name */
    public String getCityName(){
        return this.city;
    }

    /** @return the province/territory name */
    public String getProvinceName(){
        return this.province;
    }

    /** Sort cities lexicographically by city name. */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /** Compare City objects by BOTH city and province. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City city1 = (City) o;
        return Objects.equals(city, city1.city) &&
                Objects.equals(province, city1.province);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}