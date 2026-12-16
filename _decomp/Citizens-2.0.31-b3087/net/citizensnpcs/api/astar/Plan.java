// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar;

public interface Plan
{
    boolean isComplete();
    
    void update(final Agent p0);
}
