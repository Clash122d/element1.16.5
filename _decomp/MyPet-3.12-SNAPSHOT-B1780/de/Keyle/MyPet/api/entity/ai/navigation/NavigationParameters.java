// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.ai.navigation;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public class NavigationParameters
{
    private boolean avoidWater;
    private double speed;
    private Map<String, Double> speedModifier;
    
    public NavigationParameters(final double baseSpeed) {
        this.avoidWater = false;
        this.speedModifier = new HashMap<String, Double>();
        this.speed = baseSpeed;
    }
    
    public void avoidWater(final boolean avoidWater) {
        this.avoidWater = avoidWater;
    }
    
    public boolean avoidWater() {
        return this.avoidWater;
    }
    
    public void speed(final double speed) {
        this.speed = speed;
    }
    
    public double speed() {
        return this.speed;
    }
    
    public void addSpeedModifier(final String id, final double speedModifier) {
        this.speedModifier.put(id, speedModifier);
    }
    
    public void removeSpeedModifier(final String id) {
        this.speedModifier.remove(id);
    }
    
    public double speedModifier() {
        double speedModifier = 0.0;
        for (final Double sm : this.speedModifier.values()) {
            speedModifier += sm;
        }
        return speedModifier;
    }
}
