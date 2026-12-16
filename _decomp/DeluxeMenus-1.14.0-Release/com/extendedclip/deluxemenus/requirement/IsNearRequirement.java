// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import com.extendedclip.deluxemenus.menu.MenuHolder;
import org.bukkit.Location;

public class IsNearRequirement extends Requirement
{
    private final Location location;
    private final int distance;
    private final boolean invert;
    
    public IsNearRequirement(final Location location, final int distance, final boolean invert) {
        this.location = location;
        this.distance = distance;
        this.invert = invert;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        if (holder.getViewer() == null) {
            return false;
        }
        boolean withinRange = false;
        if (holder.getViewer().getWorld().getName().equals(this.location.getWorld().getName())) {
            withinRange = (holder.getViewer().getLocation().distance(this.location) < this.distance);
        }
        return this.invert ? (!withinRange) : withinRange;
    }
}
