package org.citysimulator.environment;

import java.util.*;

/**
 * Represents the city environment with streets, intersections, and agents.
 */
public class City {
    private String cityName;
    private List<Street> streets;
    private List<Intersection> intersections;
    private int width;
    private int height;
    
    public City(String cityName, int width, int height) {
        this.cityName = cityName;
        this.width = width;
        this.height = height;
        this.streets = new ArrayList<>();
        this.intersections = new ArrayList<>();
        initializeCity();
    }
    
    /**
     * Initialize the city with streets and intersections
     */
    private void initializeCity() {
        // Create a simple grid of streets
        for (int i = 0; i < width; i += 20) {
            streets.add(new Street("Street-V-" + i, i, 0, i, height, Street.Orientation.VERTICAL));
        }
        
        for (int j = 0; j < height; j += 20) {
            streets.add(new Street("Street-H-" + j, 0, j, width, j, Street.Orientation.HORIZONTAL));
        }
        
        System.out.println("City " + cityName + " initialized with " + streets.size() + " streets");
    }
    
    /**
     * Add an intersection to the city
     */
    public void addIntersection(Intersection intersection) {
        intersections.add(intersection);
    }
    
    /**
     * Get all streets in the city
     */
    public List<Street> getStreets() {
        return streets;
    }
    
    /**
     * Get all intersections in the city
     */
    public List<Intersection> getIntersections() {
        return intersections;
    }
    
    public String getCityName() {
        return cityName;
    }
    
    public int getWidth() {
        return width;
    }
    
    public int getHeight() {
        return height;
    }
}
