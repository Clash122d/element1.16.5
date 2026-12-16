// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

import java.util.Arrays;
import java.util.Collection;
import java.util.Random;
import java.util.List;
import java.util.function.Function;

public class Selector extends Composite
{
    private Behavior executing;
    private boolean retryChildren;
    private final Function<List<Behavior>, Behavior> selectionFunction;
    private static final Random RANDOM;
    private static final Function<List<Behavior>, Behavior> RANDOM_SELECTION;
    
    private Selector(final Function<List<Behavior>, Behavior> selectionFunction, final boolean retryChildren, final Collection<Behavior> behaviors) {
        super(behaviors);
        this.retryChildren = false;
        this.selectionFunction = selectionFunction;
        this.retryChildren = retryChildren;
    }
    
    public Behavior getNextBehavior() {
        return this.selectionFunction.apply(this.getBehaviors());
    }
    
    public Function<List<Behavior>, Behavior> getSelectionFunction() {
        return this.selectionFunction;
    }
    
    @Override
    public void reset() {
        super.reset();
        if (this.executing != null) {
            this.stopExecution(this.executing);
        }
        this.executing = null;
    }
    
    public boolean retryChildren() {
        return this.retryChildren;
    }
    
    @Override
    public BehaviorStatus run() {
        this.tickParallel();
        BehaviorStatus status = null;
        if (this.executing == null) {
            if ((this.executing = this.getNextBehavior()) == null) {
                return BehaviorStatus.FAILURE;
            }
            if (!this.executing.shouldExecute()) {
                status = BehaviorStatus.FAILURE;
            }
        }
        if (status == null) {
            status = this.executing.run();
        }
        if (status == BehaviorStatus.FAILURE) {
            if (this.retryChildren) {
                this.stopExecution(this.executing);
                this.executing = null;
                return BehaviorStatus.RUNNING;
            }
        }
        else if (status == BehaviorStatus.RESET_AND_REMOVE) {
            this.getBehaviors().remove(this.executing);
            this.stopExecution(this.executing);
            this.executing = null;
            return BehaviorStatus.SUCCESS;
        }
        return status;
    }
    
    @Override
    public String toString() {
        return "Selector [executing=" + this.executing + ", retryChildren=" + this.retryChildren + ", selectionFunction=" + this.selectionFunction + ", getBehaviors()=" + this.getBehaviors() + "]";
    }
    
    public static Builder selecting(final Behavior... behaviors) {
        return selecting(Arrays.asList(behaviors));
    }
    
    public static Builder selecting(final Collection<Behavior> behaviors) {
        return new Builder((Collection)behaviors);
    }
    
    static {
        RANDOM = new Random();
        RANDOM_SELECTION = new Function<List<Behavior>, Behavior>() {
            @Override
            public Behavior apply(final List<Behavior> behaviors) {
                return behaviors.get(Selector.RANDOM.nextInt(behaviors.size()));
            }
        };
    }
    
    public static class Builder
    {
        private final Collection<Behavior> behaviors;
        private boolean retryChildren;
        private Function<List<Behavior>, Behavior> selectionFunction;
        
        private Builder(final Collection<Behavior> behaviors) {
            this.selectionFunction = Selector.RANDOM_SELECTION;
            this.behaviors = behaviors;
        }
        
        public Selector build() {
            return new Selector(this.selectionFunction, this.retryChildren, this.behaviors, null);
        }
        
        public Builder retryChildren() {
            this.retryChildren = true;
            return this;
        }
        
        public Builder retryChildren(final boolean b) {
            this.retryChildren = b;
            return this;
        }
        
        public Builder selectionFunction(final Function<List<Behavior>, Behavior> function) {
            this.selectionFunction = function;
            return this;
        }
    }
}
