// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

import java.util.Iterator;
import com.google.common.collect.Sets;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.Arrays;
import java.util.Set;
import java.util.List;

public abstract class Composite extends BehaviorGoalAdapter
{
    private final List<Behavior> behaviors;
    private final List<Behavior> parallel;
    private final Set<Behavior> parallelExecuting;
    
    public Composite(final Behavior... behaviors) {
        this(Arrays.asList(behaviors));
    }
    
    public Composite(final Collection<Behavior> behaviors) {
        this.parallel = Lists.newArrayListWithCapacity(0);
        this.parallelExecuting = Sets.newHashSetWithExpectedSize(0);
        this.behaviors = Lists.newArrayList((Iterable)behaviors);
        final Iterator<Behavior> itr = this.behaviors.iterator();
        while (itr.hasNext()) {
            final Behavior b = itr.next();
            if (b instanceof ParallelBehavior) {
                this.parallel.add(b);
                itr.remove();
            }
        }
    }
    
    public void addBehavior(final Behavior behavior) {
        this.behaviors.add(behavior);
    }
    
    public List<Behavior> getBehaviors() {
        return this.behaviors;
    }
    
    public void removeBehavior(final Behavior behavior) {
        this.behaviors.remove(behavior);
    }
    
    @Override
    public void reset() {
        if (this.parallelExecuting.size() > 0) {
            for (final Behavior behavior : this.parallelExecuting) {
                this.stopExecution(behavior);
            }
            this.parallelExecuting.clear();
        }
    }
    
    @Override
    public boolean shouldExecute() {
        return this.behaviors.size() > 0;
    }
    
    protected void stopExecution(final Behavior behavior) {
        if (behavior == null) {
            return;
        }
        behavior.reset();
    }
    
    protected void tickParallel() {
        for (final Behavior b : this.parallel) {
            this.tryAddParallel(b);
        }
        final Iterator<Behavior> itr = this.parallelExecuting.iterator();
        while (itr.hasNext()) {
            final Behavior behavior = itr.next();
            final BehaviorStatus status = behavior.run();
            switch (status) {
                case RESET_AND_REMOVE: {
                    this.behaviors.remove(behavior);
                }
                case FAILURE:
                case SUCCESS: {
                    itr.remove();
                    this.stopExecution(behavior);
                    continue;
                }
            }
        }
    }
    
    private void tryAddParallel(final Behavior behavior) {
        if (behavior.shouldExecute() && !this.parallelExecuting.contains(behavior)) {
            this.parallelExecuting.add(behavior);
        }
    }
}
