// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

import net.citizensnpcs.api.ai.GoalSelector;
import net.citizensnpcs.api.ai.Goal;

public abstract class BehaviorGoalAdapter implements Goal, Behavior
{
    @Override
    public void run(final GoalSelector selector) {
        final BehaviorStatus status = this.run();
        if (status == BehaviorStatus.RESET_AND_REMOVE) {
            selector.finishAndRemove();
        }
        else if (status == BehaviorStatus.FAILURE || status == BehaviorStatus.SUCCESS) {
            selector.finish();
        }
    }
    
    @Override
    public boolean shouldExecute(final GoalSelector selector) {
        return this.shouldExecute();
    }
    
    public static Goal create(final Behavior behavior) {
        return new ForwardingBehaviorGoalAdapter(behavior);
    }
}
