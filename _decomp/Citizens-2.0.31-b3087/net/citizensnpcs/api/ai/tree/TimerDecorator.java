// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

public class TimerDecorator extends BehaviorGoalAdapter
{
    private final int limit;
    private int ticks;
    private final Behavior wrapping;
    
    private TimerDecorator(final Behavior wrapping, final int tickLimit) {
        this.limit = tickLimit;
        this.wrapping = wrapping;
    }
    
    @Override
    public void reset() {
        this.ticks = 0;
        this.wrapping.reset();
    }
    
    @Override
    public BehaviorStatus run() {
        if (++this.ticks >= this.limit) {
            return BehaviorStatus.FAILURE;
        }
        return this.wrapping.run();
    }
    
    @Override
    public boolean shouldExecute() {
        return this.wrapping.shouldExecute();
    }
    
    public static TimerDecorator tickLimiter(final Behavior wrapping, final int tickLimit) {
        return new TimerDecorator(wrapping, tickLimit);
    }
}
