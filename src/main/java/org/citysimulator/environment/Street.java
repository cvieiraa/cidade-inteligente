package org.citysimulator.environment;

/**
 * Represents a street in the city.
 */
public class Street {
    private String streetName;
    private int startX, startY;
    private int endX, endY;
    private Orientation orientation;
    private int lanes;
    private double speedLimit; // km/h
    
    public enum Orientation {
        HORIZONTAL, VERTICAL
    }
    
    public Street(String streetName, int startX, int startY, int endX, int endY, Orientation orientation) {
        this.streetName = streetName;
        this.startX = startX;
        this.startY = startY;
        this.endX = endX;
        this.endY = endY;
        this.orientation = orientation;
        this.lanes = 2; // Default
        this.speedLimit = 50; // Default 50 km/h
    }
    
    public String getStreetName() {
        return streetName;
    }
    
    public int getStartX() {
        return startX;
    }
    
    public int getStartY() {
        return startY;
    }
    
    public int getEndX() {
        return endX;
    }
    
    public int getEndY() {
        return endY;
    }
    
    public Orientation getOrientation() {
        return orientation;
    }
    
    public int getLanes() {
        return lanes;
    }
    
    public void setLanes(int lanes) {
        this.lanes = lanes;
    }
    
    public double getSpeedLimit() {
        return speedLimit;
    }
    
    public void setSpeedLimit(double speedLimit) {
        this.speedLimit = speedLimit;
    }
    
    @Override
    public String toString() {
        return streetName + " (" + startX + "," + startY + ") to (" + endX + "," + endY + ")";
    }
}
