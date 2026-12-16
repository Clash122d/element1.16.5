// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

import com.google.common.base.Supplier;

public class StatusMapper extends BehaviorGoalAdapter
{
    private final Supplier<BehaviorStatus> to;
    private final Behavior wrapping;
    
    private StatusMapper(final Behavior wrapping, final Supplier<BehaviorStatus> to) {
        this.wrapping = wrapping;
        this.to = to;
    }
    
    @Override
    public void reset() {
        this.wrapping.reset();
    }
    
    @Override
    public BehaviorStatus run() {
        return (BehaviorStatus)this.to.get();
    }
    
    @Override
    public boolean shouldExecute() {
        return this.wrapping.shouldExecute();
    }
    
    public static StatusMapper mapping(final Behavior wrapping, final Supplier<BehaviorStatus> to) {
        return new StatusMapper(wrapping, to);
    }
    
    public static Behavior singleUse(final Behavior base) {
        return new Behavior() {
            @Override
            public void reset() {
                base.reset();
            }
            
            @Override
            public BehaviorStatus run() {
                final BehaviorStatus status = base.run();
                switch (status) {
                    case FAILURE:
                    case SUCCESS: {
                        return BehaviorStatus.RESET_AND_REMOVE;
                    }
                    default: {
                        return status;
                    }
                }
            }
            
            @Override
            public boolean shouldExecute() {
                return base.shouldExecute();
            }
        };
    }
}
