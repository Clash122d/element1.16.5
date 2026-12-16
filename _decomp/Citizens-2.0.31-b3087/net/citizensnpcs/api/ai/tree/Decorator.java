// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Collection;

public class Decorator extends BehaviorGoalAdapter
{
    private final Collection<Runnable> resetCallbacks;
    private final Collection<Runnable> runCallbacks;
    private final Collection<Predicate<Boolean>> shouldExecutePredicates;
    private final Collection<Function<BehaviorStatus, BehaviorStatus>> statusTransformers;
    private final Behavior wrapping;
    
    private Decorator(final Behavior toWrap, final Collection<Runnable> runCallbacks, final Collection<Function<BehaviorStatus, BehaviorStatus>> statusTransformers, final Collection<Predicate<Boolean>> shouldExecutePredicates, final Collection<Runnable> resetCallbacks) {
        this.wrapping = toWrap;
        this.runCallbacks = runCallbacks;
        this.statusTransformers = statusTransformers;
        this.shouldExecutePredicates = shouldExecutePredicates;
        this.resetCallbacks = resetCallbacks;
    }
    
    @Override
    public void reset() {
        for (final Runnable runnable : this.resetCallbacks) {
            runnable.run();
        }
        this.wrapping.reset();
    }
    
    @Override
    public BehaviorStatus run() {
        for (final Runnable runnable : this.runCallbacks) {
            runnable.run();
        }
        BehaviorStatus status = this.wrapping.run();
        for (final Function<BehaviorStatus, BehaviorStatus> transformer : this.statusTransformers) {
            status = transformer.apply(status);
        }
        return status;
    }
    
    @Override
    public boolean shouldExecute() {
        boolean shouldExecute = this.wrapping.shouldExecute();
        for (final Predicate<Boolean> transformer : this.shouldExecutePredicates) {
            shouldExecute = transformer.test(shouldExecute);
        }
        return shouldExecute;
    }
    
    public static Builder wrapping(final Behavior toWrap) {
        return new Builder(toWrap);
    }
    
    public static class Builder
    {
        private Collection<Runnable> resetCallbacks;
        private Collection<Runnable> runCallbacks;
        private Collection<Predicate<Boolean>> shouldExecutePredicates;
        private Collection<Function<BehaviorStatus, BehaviorStatus>> statusTransformers;
        private final Behavior toWrap;
        
        private Builder(final Behavior toWrap) {
            this.resetCallbacks = (Collection<Runnable>)Collections.emptyList();
            this.runCallbacks = (Collection<Runnable>)Collections.emptyList();
            this.shouldExecutePredicates = (Collection<Predicate<Boolean>>)Collections.emptyList();
            this.statusTransformers = (Collection<Function<BehaviorStatus, BehaviorStatus>>)Collections.emptyList();
            this.toWrap = toWrap;
        }
        
        public Decorator build() {
            return new Decorator(this.toWrap, this.runCallbacks, this.statusTransformers, this.shouldExecutePredicates, this.resetCallbacks, null);
        }
        
        public Builder withPreRunCallback(final Runnable callback) {
            if (this.runCallbacks == Collections.EMPTY_LIST) {
                this.runCallbacks = Lists.newArrayList();
            }
            this.runCallbacks.add(callback);
            return this;
        }
        
        public Builder withResetCallback(final Runnable callback) {
            if (this.resetCallbacks == Collections.EMPTY_LIST) {
                this.resetCallbacks = Lists.newArrayList();
            }
            this.resetCallbacks.add(callback);
            return this;
        }
        
        public Builder withShouldExecutePredicate(final Predicate<Boolean> predicate) {
            if (this.shouldExecutePredicates == Collections.EMPTY_LIST) {
                this.shouldExecutePredicates = Lists.newArrayList();
            }
            this.shouldExecutePredicates.add(predicate);
            return this;
        }
        
        public Builder withStatusTransformer(final Function<BehaviorStatus, BehaviorStatus> transformer) {
            if (this.statusTransformers == Collections.EMPTY_LIST) {
                this.statusTransformers = Lists.newArrayList();
            }
            this.statusTransformers.add(transformer);
            return this;
        }
    }
}
