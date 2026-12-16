// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import net.citizensnpcs.api.ai.tree.ForwardingBehaviorGoalAdapter;
import net.citizensnpcs.api.ai.tree.Behavior;

public class SimpleGoalEntry implements GoalController.GoalEntry
{
    final Goal goal;
    final int priority;
    
    public SimpleGoalEntry(final Goal goal, final int priority) {
        this.goal = goal;
        this.priority = priority;
    }
    
    @Override
    public int compareTo(final GoalController.GoalEntry o) {
        return (o.getPriority() > this.priority) ? 1 : ((o.getPriority() < this.priority) ? -1 : 0);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final SimpleGoalEntry other = (SimpleGoalEntry)obj;
        if (this.goal == null) {
            if (other.goal != null) {
                return false;
            }
        }
        else if (!this.goal.equals(other.goal)) {
            return false;
        }
        return this.priority == other.priority;
    }
    
    @Override
    public Behavior getBehavior() {
        return (this.goal instanceof Behavior) ? this.goal : ((this.goal instanceof ForwardingBehaviorGoalAdapter) ? ((ForwardingBehaviorGoalAdapter)this.goal).getWrapped() : null);
    }
    
    @Override
    public Goal getGoal() {
        return this.goal;
    }
    
    @Override
    public int getPriority() {
        return this.priority;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        return 31 * (31 + ((this.goal == null) ? 0 : this.goal.hashCode())) + this.priority;
    }
}
