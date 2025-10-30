package org.citysimulator.environment;

import java.util.*;

/**
 * Represents an intersection where streets meet.
 */
public class Intersection {
    private String intersectionId;
    private int x, y;
    private List<Street> connectedStreets;
    private boolean hasTrafficLight;
    private boolean hasCrosswalk;
    
    public Intersection(String intersectionId, int x, int y) {
        this.intersectionId = intersectionId;
        this.x = x;
        this.y = y;
        this.connectedStreets = new ArrayList<>();
        this.hasTrafficLight = true; // Default
        this.hasCrosswalk = true; // Default
    }
    
    /**
     * Add a street to this intersection
     */
    public void addStreet(Street street) {
        connectedStreets.add(street);
    }
    
    public String getIntersectionId() {
        return intersectionId;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public List<Street> getConnectedStreets() {
        return connectedStreets;
    }
    
    public boolean hasTrafficLight() {
        return hasTrafficLight;
    }
    
    public void setHasTrafficLight(boolean hasTrafficLight) {
        this.hasTrafficLight = hasTrafficLight;
    }
    
    public boolean hasCrosswalk() {
        return hasCrosswalk;
    }
    
    public void setHasCrosswalk(boolean hasCrosswalk) {
        this.hasCrosswalk = hasCrosswalk;
    }
    
    @Override
    public String toString() {
        return intersectionId + " at (" + x + "," + y + ") with " + connectedStreets.size() + " streets";
    }
}
