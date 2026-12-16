// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import net.citizensnpcs.api.ai.tree.Behavior;

public interface GoalController extends Runnable, Iterable<GoalEntry>
{
    void addBehavior(final Behavior p0, final int p1);
    
    void addGoal(final Goal p0, final int p1);
    
    void addPrioritisableGoal(final PrioritisableGoal p0);
    
    void cancelCurrentExecution();
    
    void clear();
    
    boolean isExecutingGoal();
    
    boolean isPaused();
    
    void removeBehavior(final Behavior p0);
    
    void removeGoal(final Goal p0);
    
    void setPaused(final boolean p0);
    
    public interface GoalEntry extends Comparable<GoalEntry>
    {
        Behavior getBehavior();
        
        Goal getGoal();
        
        int getPriority();
    }
}
