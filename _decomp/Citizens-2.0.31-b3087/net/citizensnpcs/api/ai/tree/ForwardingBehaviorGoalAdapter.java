// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

public class ForwardingBehaviorGoalAdapter extends BehaviorGoalAdapter
{
    private final Behavior behavior;
    
    public ForwardingBehaviorGoalAdapter(final Behavior behavior) {
        this.behavior = behavior;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final ForwardingBehaviorGoalAdapter other = (ForwardingBehaviorGoalAdapter)obj;
        if (this.behavior == null) {
            if (other.behavior != null) {
                return false;
            }
        }
        else if (!this.behavior.equals(other.behavior)) {
            return false;
        }
        return true;
    }
    
    public Behavior getWrapped() {
        return this.behavior;
    }
    
    @Override
    public int hashCode() {
        return 31 + ((this.behavior == null) ? 0 : this.behavior.hashCode());
    }
    
    @Override
    public void reset() {
        this.behavior.reset();
    }
    
    @Override
    public BehaviorStatus run() {
        return this.behavior.run();
    }
    
    @Override
    public boolean shouldExecute() {
        return this.behavior.shouldExecute();
    }
    
    @Override
    public String toString() {
        return "ForwardingBehaviorGoalAdapter [behavior=" + this.behavior + "]";
    }
}
