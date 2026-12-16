// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

import java.util.List;
import java.util.Collection;
import java.util.Arrays;

public class Sequence extends Composite
{
    private final boolean continueRunning;
    private Behavior executing;
    private int executingIndex;
    
    private Sequence(final boolean retryChildren, final Behavior... behaviors) {
        this(retryChildren, Arrays.asList(behaviors));
    }
    
    private Sequence(final boolean retryChildren, final Collection<Behavior> behaviors) {
        super(behaviors);
        this.executingIndex = -1;
        this.continueRunning = retryChildren;
    }
    
    private BehaviorStatus getContinuationStatus() {
        this.resetCurrent();
        if (!this.continueRunning) {
            return BehaviorStatus.FAILURE;
        }
        if (++this.executingIndex >= this.getBehaviors().size()) {
            return BehaviorStatus.FAILURE;
        }
        return BehaviorStatus.RUNNING;
    }
    
    @Override
    public void reset() {
        super.reset();
        this.resetCurrent();
        this.executingIndex = -1;
    }
    
    private void resetCurrent() {
        this.stopExecution(this.executing);
        this.executing = null;
    }
    
    public boolean retryChildren() {
        return this.continueRunning;
    }
    
    @Override
    public BehaviorStatus run() {
        this.tickParallel();
        final List<Behavior> behaviors = this.getBehaviors();
        if (this.executing == null) {
            final BehaviorStatus next = this.selectNext(behaviors);
            if (next != BehaviorStatus.RUNNING) {
                this.resetCurrent();
                return next;
            }
        }
        final BehaviorStatus status = this.executing.run();
        switch (status) {
            case RUNNING: {
                return BehaviorStatus.RUNNING;
            }
            case FAILURE: {
                return this.getContinuationStatus();
            }
            case RESET_AND_REMOVE: {
                behaviors.remove(this.executingIndex--);
                return this.selectNext(behaviors);
            }
            case SUCCESS: {
                this.resetCurrent();
                return this.selectNext(behaviors);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    private BehaviorStatus selectNext(final List<Behavior> behaviors) {
        if (++this.executingIndex >= behaviors.size()) {
            return BehaviorStatus.SUCCESS;
        }
        this.executing = behaviors.get(this.executingIndex);
        if (!this.executing.shouldExecute()) {
            return this.getContinuationStatus();
        }
        return BehaviorStatus.RUNNING;
    }
    
    @Override
    public String toString() {
        return "Sequence [executing=" + this.executing + ", executingIndex=" + this.executingIndex + ", retryChildren=" + this.continueRunning + ", getBehaviors()=" + this.getBehaviors() + "]";
    }
    
    public static Sequence createRetryingSequence(final Behavior... behaviors) {
        return createRetryingSequence(Arrays.asList(behaviors));
    }
    
    public static Sequence createRetryingSequence(final Collection<Behavior> behaviors) {
        return new Sequence(true, behaviors);
    }
    
    public static Sequence createSequence(final Behavior... behaviors) {
        return createSequence(Arrays.asList(behaviors));
    }
    
    public static Sequence createSequence(final Collection<Behavior> behaviors) {
        return new Sequence(false, behaviors);
    }
}
