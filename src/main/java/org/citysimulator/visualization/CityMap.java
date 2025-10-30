package org.citysimulator.visualization;

import java.util.*;

/**
 * ASCII map visualizer for the city simulator.
 * Uses emojis to represent agents and city features.
 */
public class CityMap {
    private int width;
    private int height;
    private Map<String, AgentPosition> agents;
    
    public CityMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.agents = new HashMap<>();
    }
    
    public static class AgentPosition {
        public int x;
        public int y;
        public String type; // "car", "pedestrian", "trafficlight"
        
        public AgentPosition(int x, int y, String type) {
            this.x = x;
            this.y = y;
            this.type = type;
        }
    }
    
    /**
     * Update agent position
     */
    public void updateAgent(String agentId, int x, int y, String type) {
        agents.put(agentId, new AgentPosition(x, y, type));
    }
    
    /**
     * Remove agent from map
     */
    public void removeAgent(String agentId) {
        agents.remove(agentId);
    }
    
    /**
     * Display the map with all agents
     */
    public String render(int viewWidth, int viewHeight) {
        StringBuilder map = new StringBuilder();
        
        // Scale down the coordinates to fit in view
        int scaleX = Math.max(1, width / viewWidth);
        int scaleY = Math.max(1, height / viewHeight);
        
        map.append("\n╔════════════════════════════════════════════════════════════════════╗\n");
        map.append("║                    🏙️  CITY SIMULATOR MAP                          ║\n");
        map.append("╠════════════════════════════════════════════════════════════════════╣\n");
        
        // Create the grid
        char[][] grid = new char[viewHeight][viewWidth];
        for (int y = 0; y < viewHeight; y++) {
            for (int x = 0; x < viewWidth; x++) {
                // Streets pattern - vertical and horizontal
                if (x % 5 == 0 || y % 5 == 0) {
                    grid[y][x] = '░'; // Street
                } else {
                    grid[y][x] = ' '; // Empty space
                }
            }
        }
        
        // Count agents by type at each position
        Map<String, String> positionMarkers = new HashMap<>();
        
        for (Map.Entry<String, AgentPosition> entry : agents.entrySet()) {
            AgentPosition pos = entry.getValue();
            int scaledX = pos.x / scaleX;
            int scaledY = pos.y / scaleY;
            
            if (scaledX >= 0 && scaledX < viewWidth && scaledY >= 0 && scaledY < viewHeight) {
                String key = scaledY + "," + scaledX;
                String marker = positionMarkers.get(key);
                
                if (marker == null) {
                    // First agent at this position
                    if (pos.type.equals("car")) {
                        positionMarkers.put(key, "🚗");
                    } else if (pos.type.equals("pedestrian")) {
                        positionMarkers.put(key, "🚶");
                    } else if (pos.type.equals("trafficlight")) {
                        positionMarkers.put(key, "🚦");
                    }
                } else {
                    // Multiple agents - show as cluster
                    positionMarkers.put(key, "⭐");
                }
            }
        }
        
        // Render the grid
        for (int y = 0; y < viewHeight; y++) {
            map.append("║ ");
            for (int x = 0; x < viewWidth; x++) {
                String key = y + "," + x;
                if (positionMarkers.containsKey(key)) {
                    map.append(positionMarkers.get(key));
                } else if (grid[y][x] == '░') {
                    // Street
                    if (x % 5 == 0) {
                        map.append("│"); // Vertical street
                    } else {
                        map.append("─"); // Horizontal street
                    }
                } else {
                    map.append("·"); // Building/empty space
                }
            }
            map.append(" ║\n");
        }
        
        map.append("╠════════════════════════════════════════════════════════════════════╣\n");
        map.append("║ Legend: 🚗 Car  🚶 Pedestrian  🚦 Traffic Light  ⭐ Multiple    ║\n");
        map.append("║         │ Vertical Street  ─ Horizontal Street  · Buildings      ║\n");
        map.append("╚════════════════════════════════════════════════════════════════════╝\n");
        
        return map.toString();
    }
    
    /**
     * Get statistics about agents
     */
    public String getStats() {
        int cars = 0;
        int pedestrians = 0;
        int trafficLights = 0;
        
        for (AgentPosition pos : agents.values()) {
            if (pos.type.equals("car")) cars++;
            else if (pos.type.equals("pedestrian")) pedestrians++;
            else if (pos.type.equals("trafficlight")) trafficLights++;
        }
        
        return String.format("🚗 Cars: %d  |  🚶 Pedestrians: %d  |  🚦 Traffic Lights: %d", 
                           cars, pedestrians, trafficLights);
    }
}
