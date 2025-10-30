package org.citysimulator.agents.car;

import jadex.bdiv3.BDIAgentFactory;
import jadex.bdiv3.annotation.*;
import jadex.bdiv3.features.IBDIAgentFeature;
import jadex.bridge.IInternalAccess;
import jadex.bridge.service.annotation.OnStart;
import jadex.micro.annotation.Agent;

/**
 * Simplified Car agent for city simulation.
 * Cars drive around the city following basic traffic rules.
 */
@Agent(type=BDIAgentFactory.TYPE)
public class SimpleCarAgent {
    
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
    protected String carId;
    
    @Goal(excludemode=ExcludeMode.Never, recur=true)
    public class DriveGoal {
        @GoalTargetCondition(beliefs={"posX", "posY", "destX", "destY"})
        public boolean checkTarget() {
            // Goal achieved when at destination
            boolean atDestination = (Math.abs(posX - destX) < 2 && Math.abs(posY - destY) < 2);
            return atDestination;
        }
    }
    
    @Plan(trigger=@Trigger(goals=DriveGoal.class))
    public void drivePlan() {
        // Simple movement towards destination
        if (posX < destX) posX++;
        else if (posX > destX) posX--;
        
        if (posY < destY) posY++;
        else if (posY > destY) posY--;
        
        // Report position to map
        org.citysimulator.visualization.CityMapManager.getInstance()
            .updateAgent(agent.getId().getName(), posX, posY, "car");
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @OnStart
    public void init() {
        carId = "Car-" + agent.getId().getLocalName();
        
        // Random starting position
        posX = (int)(Math.random() * 20);
        posY = (int)(Math.random() * 20);
        
        // Random destination
        destX = (int)(Math.random() * 100);
        destY = (int)(Math.random() * 100);
        
        System.out.println("🚗 " + carId + " initialized at (" + posX + "," + posY + "), heading to (" + destX + "," + destY + ")");
        
        // Report initial position to map
        org.citysimulator.visualization.CityMapManager.getInstance()
            .updateAgent(agent.getId().getName(), posX, posY, "car");
        
        // Start driving goal
        agent.getFeature(IBDIAgentFeature.class).dispatchTopLevelGoal(new DriveGoal());
    }
}
