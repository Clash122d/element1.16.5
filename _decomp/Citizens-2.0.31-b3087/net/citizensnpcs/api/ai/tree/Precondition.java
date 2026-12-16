// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

public abstract class Precondition extends BehaviorGoalAdapter
{
    protected final Condition condition;
    
    protected Precondition(final Condition condition) {
        this.condition = condition;
    }
    
    public static Precondition runPrecondition(final Condition condition) {
        return new RunPrecondition(condition);
    }
    
    public static Precondition wrappingPrecondition(final Behavior wrapping, final Condition condition) {
        return new WrappingPrecondition(wrapping, condition);
    }
    
    private static class RunPrecondition extends Precondition
    {
        public RunPrecondition(final Condition condition) {
            super(condition);
        }
        
        @Override
        public void reset() {
        }
        
        @Override
        public BehaviorStatus run() {
            return this.condition.get() ? BehaviorStatus.SUCCESS : BehaviorStatus.FAILURE;
        }
        
        @Override
        public boolean shouldExecute() {
            return true;
        }
    }
    
    private static class WrappingPrecondition extends Precondition
    {
        private final Behavior wrapping;
        
        public WrappingPrecondition(final Behavior wrapping, final Condition condition) {
            super(condition);
            this.wrapping = wrapping;
        }
        
        @Override
        public void reset() {
            this.wrapping.reset();
        }
        
        @Override
        public BehaviorStatus run() {
            return this.wrapping.run();
        }
        
        @Override
        public boolean shouldExecute() {
            return this.condition.get() && this.wrapping.shouldExecute();
        }
    }
}
