package org.citysimulator.agents.pedestrian;

import jadex.bdiv3.BDIAgentFactory;
import jadex.bdiv3.annotation.*;
import jadex.bdiv3.features.IBDIAgentFeature;
import jadex.bridge.IInternalAccess;
import jadex.bridge.service.annotation.OnStart;
import jadex.micro.annotation.Agent;

/**
 * Simplified Pedestrian agent for city simulation.
 * Walks through the city to reach destinations.
 */
@Agent(type=BDIAgentFactory.TYPE)
public class SimplePedestrianAgent {
    
    @Agent
    protected IInternalAccess agent;
    
    @Belief
    protected int posX = 0;
    
    @Belief
    protected int posY = 0;
    
    @Belief
    protected int destX = 50;
    
    @Belief
    protected int destY = 50;
    
    @Belief
    protected String pedestrianId;
    
    @Goal(excludemode=ExcludeMode.Never, recur=true)
    public class WalkGoal {
        @GoalTargetCondition(beliefs={"posX", "posY", "destX", "destY"})
        public boolean checkTarget() {
            // Goal achieved when at destination
            boolean atDestination = (Math.abs(posX - destX) < 2 && Math.abs(posY - destY) < 2);
            return atDestination;
        }
    }
    
    @Plan(trigger=@Trigger(goals=WalkGoal.class))
    public void walkPlan() {
        // Simple movement towards destination (slower than cars)
        if (posX < destX) posX++;
        else if (posX > destX) posX--;
        
        if (posY < destY) posY++;
        else if (posY > destY) posY--;
        
        // Report position to map
        org.citysimulator.visualization.CityMapManager.getInstance()
            .updateAgent(agent.getId().getName(), posX, posY, "pedestrian");
        
        try {
            Thread.sleep(1500); // Slower than cars
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @OnStart
    public void init() {
        pedestrianId = "Pedestrian-" + agent.getId().getLocalName();
        
        // Random starting position
        posX = (int)(Math.random() * 20);
        posY = (int)(Math.random() * 20);
        
        // Random destination
        destX = (int)(Math.random() * 100);
        destY = (int)(Math.random() * 100);
        
        System.out.println("🚶 " + pedestrianId + " initialized at (" + posX + "," + posY + "), walking to (" + destX + "," + destY + ")");
        
        // Report initial position to map
        org.citysimulator.visualization.CityMapManager.getInstance()
            .updateAgent(agent.getId().getName(), posX, posY, "pedestrian");
        
        // Start walking goal
        agent.getFeature(IBDIAgentFeature.class).dispatchTopLevelGoal(new WalkGoal());
    }
}
