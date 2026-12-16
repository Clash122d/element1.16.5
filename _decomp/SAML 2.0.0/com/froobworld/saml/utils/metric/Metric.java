// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils.metric;

import org.bukkit.Location;

public interface Metric
{
    double distance(final Location p0, final Location p1);
    
    double distanceSquared(final Location p0, final Location p1);
    
    void weight(final double p0, final double p1, final double p2);
}
