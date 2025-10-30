package org.citysimulator;

import jadex.base.Starter;

/**
 * Minimal Jadex test to check if the platform can start at all
 */
public class MinimalMain {
    public static void main(String[] args) {
        try {
            System.out.println("=== Minimal Jadex Platform Test ===");
            
            // Try with absolutely minimal arguments
            System.out.println("Starting Jadex platform...");
            
            // Use Jadex main directly
            Starter.main(new String[]{"jadex.base.Boot"});
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}