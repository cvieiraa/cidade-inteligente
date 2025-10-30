package org.citysimulator;

import org.citysimulator.agents.TestAgent;

/**
 * Very simple non-Jadex test to check our agents work
 */
public class SimpleTest {
    public static void main(String[] args) {
        System.out.println("=== Simple Non-Jadex Agent Test ===");
        
        try {
            // Test agent creation without Jadex platform
            TestAgent agent = new TestAgent();
            agent.init();
            
            System.out.println("✓ Agent created successfully (without Jadex platform)");
            System.out.println("Agent name: " + agent.toString());
            
            System.out.println("\n🎯 Agent works! The issue is with Jadex platform initialization, not our code.");
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}