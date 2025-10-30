package org.citysimulator.visualization;

/**
 * Singleton manager for the city map visualization.
 * Agents report their positions here.
 */
public class CityMapManager {
    private static CityMapManager instance;
    private CityMap map;
    private long lastUpdate = 0;
    private static final long UPDATE_INTERVAL = 3000; // Update every 3 seconds
    
    private CityMapManager() {
        map = new CityMap(100, 100);
    }
    
    public static CityMapManager getInstance() {
        if (instance == null) {
            instance = new CityMapManager();
        }
        return instance;
    }
    
    /**
     * Agent reports its position
     */
    public synchronized void updateAgent(String agentId, int x, int y, String type) {
        map.updateAgent(agentId, x, y, type);
        
        // Display map periodically
        long now = System.currentTimeMillis();
        if (now - lastUpdate > UPDATE_INTERVAL) {
            displayMap();
            lastUpdate = now;
        }
    }
    
    /**
     * Remove agent from map
     */
    public synchronized void removeAgent(String agentId) {
        map.removeAgent(agentId);
    }
    
    /**
     * Display the current map
     */
    public synchronized void displayMap() {
        System.out.println("\n" + map.getStats());
        System.out.println(map.render(60, 20));
    }
    
    /**
     * Force display the map immediately
     */
    public synchronized void forceDisplay() {
        displayMap();
        lastUpdate = System.currentTimeMillis();
    }
}
