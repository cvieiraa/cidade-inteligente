package org.citysimulator.agents;

import jadex.bridge.IInternalAccess;
import jadex.micro.annotation.Agent;
import jadex.micro.annotation.Description;
import jadex.micro.annotation.ProvidedService;
import jadex.micro.annotation.ProvidedServices;
import jadex.bridge.service.annotation.OnStart;
import org.citysimulator.environment.City;

@Agent
@Description("A simple test agent for the city simulator")
@ProvidedServices(@ProvidedService(type = TestAgent.class))
public class TestAgent {
    
    @Agent
    protected IInternalAccess agent;
    
    protected String name;
    protected City city;

    public TestAgent() {
        // Constructor vazio necessário para Jadex
    }

    public void init() {
        this.name = "TestAgent";
        this.city = null;
    }

    @OnStart
    public void onStart() {
        try {
            System.out.println("[" + name + "] Starting agent in " + city.getCityName());
            doInitialWork();
            System.out.println("[" + name + "] Agent initialized successfully");
        } catch (Exception e) {
            System.err.println("[" + name + "] Error during agent initialization: " + e.getMessage());
            agent.killComponent();
        }
    }

    private void doInitialWork() {
        System.out.println("[" + name + "] Performing initial setup...");
        try {
            // Get platform services
            // Try to get services
            System.out.println("[" + name + "] Agent ID: " + agent.getId());
            
            // Simulate work
            Thread.sleep(1000);
            
            System.out.println("[" + name + "] Initial setup completed");
        } catch (Exception e) {
            System.err.println("[" + name + "] Error during setup: " + e.getMessage());
        }
    }
}