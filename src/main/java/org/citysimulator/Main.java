package org.citysimulator;

import org.citysimulator.environment.City;

import jadex.base.Starter;
import jadex.bridge.IExternalAccess;
import jadex.bridge.service.types.cms.CreationInfo;

/**
 * Main class for the City Simulator application.
 * Launches the Jadex platform with the city simulation.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== CITY SIMULATOR: Multi-Agent Traffic Simulation ===\n");
        
        // Initialize the city environment
        City city = new City("Metro City", 100, 100);
        System.out.println("✓ City initialized: " + city.getCityName() + 
                         " (" + city.getWidth() + "x" + city.getHeight() + ")");
        System.out.println("✓ Streets: " + city.getStreets().size());
        
        try {
            // Start the Jadex platform with minimal settings
            System.out.println("\n⚙️  Starting Jadex platform...");
            
            // Diagnostic info
            System.out.println("Java version: " + System.getProperty("java.version"));

            // Start platform with minimal configuration - just empty string array
            System.out.println("Starting platform...");
            IExternalAccess platform = Starter.createPlatform(new String[0]).get();
            
            if (platform != null) {
                System.out.println("✓ Platform started");
                System.out.println("Platform ID: " + platform.getId());
                
                // Create and start the CitySimulator application using XML
                System.out.println("Creating CitySimulator application...");
                CreationInfo ci = new CreationInfo().setFilename("org/citysimulator/CitySimulator.application.xml");
                IExternalAccess app = platform.createComponent(ci).get();
                
                System.out.println("✅ City Simulator application started successfully!");
                System.out.println("Application ID: " + app.getId());
                System.out.println("\n⏳ Simulation is running...");
                System.out.println("👀 Watch the console for agent activity!");
                
                // Keep alive for a limited time to see what happens
                Thread.sleep(10000);
                System.out.println("\n🏁 Simulation completed");
            } else {
                throw new RuntimeException("Failed to start platform");
            }
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}