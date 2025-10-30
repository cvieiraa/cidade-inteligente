package org.citysimulator.agents.trafficlight;

import jadex.bdiv3.BDIAgentFactory;
import jadex.bdiv3.annotation.*;
import jadex.bdiv3.features.IBDIAgentFeature;
import jadex.bridge.IInternalAccess;
import jadex.bridge.service.annotation.OnStart;
import jadex.micro.annotation.Agent;

/**
 * Simplified Traffic Light agent for city simulation.
 * Cycles through RED -> GREEN -> YELLOW states.
 */
@Agent(type=BDIAgentFactory.TYPE)
public class SimpleTrafficLightAgent {
    
    @Agent
    protected IInternalAccess agent;
    
    @Belief
    protected String currentState = "RED";
    
    @Belief
    protected String lightId;
    
    @Belief
    protected boolean active = true;
    
    @Goal(excludemode=ExcludeMode.Never, recur=true)
    public class CycleGoal {
        @GoalTargetCondition(beliefs={"active"})
        public boolean checkTarget() {
            // Never achieved - always cycle
            return !active;
        }
    }
    
    @Plan(trigger=@Trigger(goals=CycleGoal.class))
    public void cyclePlan() {
        try {
            // RED state
            currentState = "RED";
            Thread.sleep(5000);
            
            // GREEN state
            currentState = "GREEN";
            Thread.sleep(5000);
            
            // YELLOW state
            currentState = "YELLOW";
            Thread.sleep(2000);
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @OnStart
    public void init() {
        lightId = "TrafficLight-" + agent.getId().getLocalName();
        
        // Random position for traffic light
        int posX = (int)(Math.random() * 100);
        int posY = (int)(Math.random() * 100);
        
        System.out.println("🚦 " + lightId + " initialized at (" + posX + "," + posY + ")");
        
        // Report position to map (traffic lights don't move)
        org.citysimulator.visualization.CityMapManager.getInstance()
            .updateAgent(agent.getId().getName(), posX, posY, "trafficlight");
        
        // Start cycling
        agent.getFeature(IBDIAgentFeature.class).dispatchTopLevelGoal(new CycleGoal());
    }
}
