// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils.metric;

import org.bukkit.Location;

public class SupremumMetric implements Metric
{
    private double weightX;
    private double weightY;
    private double weightZ;
    
    public SupremumMetric(final double weightX, final double weightY, final double weightZ) {
        this.weightX = weightX;
        this.weightY = weightY;
        this.weightZ = weightZ;
    }
    
    public SupremumMetric() {
        this(1.0, 1.0, 1.0);
    }
    
    @Override
    public double distance(final Location location1, final Location location2) {
        return Math.sqrt(this.distanceSquared(location1, location2));
    }
    
    @Override
    public double distanceSquared(final Location location1, final Location location2) {
        return Math.max(Math.pow(this.weightX * (location1.getX() - location2.getX()), 2.0), Math.max(Math.pow(this.weightY * (location1.getY() - location2.getY()), 2.0), Math.pow(this.weightZ * (location1.getZ() - location2.getZ()), 2.0)));
    }
    
    @Override
    public void weight(final double weightX, final double weightY, final double weightZ) {
        this.weightX = weightX;
        this.weightY = weightY;
        this.weightZ = weightZ;
    }
}
