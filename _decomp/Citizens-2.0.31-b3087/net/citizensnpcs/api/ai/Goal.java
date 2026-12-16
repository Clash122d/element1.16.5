// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

public interface Goal
{
    void reset();
    
    void run(final GoalSelector p0);
    
    boolean shouldExecute(final GoalSelector p0);
}
