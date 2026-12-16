// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

public class IfElse extends BehaviorGoalAdapter
{
    private final Condition condition;
    private Behavior executing;
    private final Behavior ifBehavior;
    private final Behavior elseBehavior;
    
    public IfElse(final Condition condition, final Behavior ifBehavior, final Behavior elseBehavior) {
        this.condition = condition;
        this.ifBehavior = ifBehavior;
        this.elseBehavior = elseBehavior;
    }
    
    @Override
    public void reset() {
        if (this.executing != null) {
            this.executing.reset();
            this.executing = null;
        }
    }
    
    @Override
    public BehaviorStatus run() {
        return this.executing.run();
    }
    
    @Override
    public boolean shouldExecute() {
        final boolean cond = this.condition.get();
        if (cond) {
            this.executing = this.ifBehavior;
        }
        else {
            this.executing = this.elseBehavior;
        }
        if (this.executing == null || !this.executing.shouldExecute()) {
            this.executing = null;
            return false;
        }
        return true;
    }
    
    public static IfElse create(final Condition condition, final Behavior ifBehavior, final Behavior elseBehavior) {
        return new IfElse(condition, ifBehavior, elseBehavior);
    }
}
