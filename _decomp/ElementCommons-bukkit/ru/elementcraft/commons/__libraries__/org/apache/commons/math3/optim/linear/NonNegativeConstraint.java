// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.linear;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

public class NonNegativeConstraint implements OptimizationData
{
    private final boolean isRestricted;
    
    public NonNegativeConstraint(final boolean restricted) {
        this.isRestricted = restricted;
    }
    
    public boolean isRestrictedToNonNegative() {
        return this.isRestricted;
    }
}
