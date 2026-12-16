// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import java.util.Iterator;
import net.citizensnpcs.api.ai.tree.ForwardingBehaviorGoalAdapter;
import java.util.Collections;
import com.google.common.base.Preconditions;
import net.citizensnpcs.api.ai.tree.BehaviorGoalAdapter;
import net.citizensnpcs.api.ai.tree.Behavior;
import com.google.common.collect.Lists;
import java.util.List;

public class SimpleGoalController implements GoalController
{
    private final List<Goal> executingGoals;
    private int executingPriority;
    private Goal executingRootGoal;
    private boolean hasPrioritisableGoal;
    private volatile boolean paused;
    private final List<GoalEntry> possibleGoals;
    private final GoalSelector selector;
    
    public SimpleGoalController() {
        this.executingGoals = Lists.newArrayList();
        this.executingPriority = -1;
        this.possibleGoals = Lists.newArrayList();
        this.selector = new SimpleGoalSelector();
    }
    
    @Override
    public void addBehavior(final Behavior behavior, final int priority) {
        if (behavior instanceof Goal) {
            this.addGoal((Goal)behavior, priority);
            return;
        }
        this.addGoal(BehaviorGoalAdapter.create(behavior), priority);
    }
    
    @Override
    public void addGoal(final Goal goal, final int priority) {
        Preconditions.checkNotNull((Object)goal, (Object)"goal cannot be null");
        Preconditions.checkState(priority > 0 && priority < Integer.MAX_VALUE, (Object)"priority must be greater than 0");
        final SimpleGoalEntry entry = new SimpleGoalEntry(goal, priority);
        if (this.possibleGoals.contains(entry)) {
            return;
        }
        this.possibleGoals.add(entry);
        Collections.sort(this.possibleGoals);
    }
    
    private void addGoalToExecution(final Goal goal) {
        this.executingGoals.add(goal);
        goal.run(this.selector);
    }
    
    @Override
    public void addPrioritisableGoal(final PrioritisableGoal goal) {
        Preconditions.checkNotNull((Object)goal, (Object)"goal cannot be null");
        this.possibleGoals.add(new GoalEntry() {
            @Override
            public int compareTo(final GoalEntry o) {
                final int priority = this.getPriority();
                return (o.getPriority() > priority) ? 1 : ((o.getPriority() < priority) ? -1 : 0);
            }
            
            @Override
            public Behavior getBehavior() {
                return (goal instanceof Behavior) ? goal : ((goal instanceof ForwardingBehaviorGoalAdapter) ? ((ForwardingBehaviorGoalAdapter)goal).getWrapped() : null);
            }
            
            @Override
            public Goal getGoal() {
                return goal;
            }
            
            @Override
            public int getPriority() {
                return goal.getPriority();
            }
        });
        this.hasPrioritisableGoal = true;
    }
    
    @Override
    public void cancelCurrentExecution() {
        this.finishCurrentGoalExecution();
    }
    
    @Override
    public void clear() {
        this.finishCurrentGoalExecution();
        this.possibleGoals.clear();
    }
    
    private void finishCurrentGoalExecution() {
        if (this.executingRootGoal == null) {
            return;
        }
        this.resetGoalList();
        this.executingPriority = -1;
        this.executingRootGoal = null;
    }
    
    @Override
    public boolean isExecutingGoal() {
        return this.executingRootGoal != null;
    }
    
    @Override
    public boolean isPaused() {
        return this.paused;
    }
    
    @Override
    public Iterator<GoalEntry> iterator() {
        final Iterator<GoalEntry> itr = this.possibleGoals.iterator();
        return new Iterator<GoalEntry>() {
            GoalEntry cur;
            
            @Override
            public boolean hasNext() {
                return itr.hasNext();
            }
            
            @Override
            public GoalEntry next() {
                return this.cur = itr.next();
            }
            
            @Override
            public void remove() {
                itr.remove();
                if (this.cur.getGoal() == SimpleGoalController.this.executingRootGoal) {
                    SimpleGoalController.this.finishCurrentGoalExecution();
                }
            }
        };
    }
    
    @Override
    public void removeBehavior(final Behavior behavior) {
        for (int i = 0; i < this.possibleGoals.size(); ++i) {
            final Goal test = this.possibleGoals.get(i).getGoal();
            if (test.equals(behavior)) {
                this.possibleGoals.remove(i--);
                if (test == this.executingRootGoal) {
                    this.finishCurrentGoalExecution();
                }
            }
        }
    }
    
    @Override
    public void removeGoal(final Goal goal) {
        Preconditions.checkNotNull((Object)goal, (Object)"goal cannot be null");
        for (int j = 0; j < this.possibleGoals.size(); ++j) {
            final Goal test = this.possibleGoals.get(j).getGoal();
            if (test.equals(goal)) {
                this.possibleGoals.remove(j--);
                if (test == this.executingRootGoal) {
                    this.finishCurrentGoalExecution();
                }
            }
        }
        if (goal instanceof PrioritisableGoal) {
            boolean foundOther = false;
            for (final GoalEntry test2 : this.possibleGoals) {
                if (test2.getGoal() instanceof PrioritisableGoal) {
                    foundOther = true;
                    break;
                }
            }
            if (!foundOther) {
                this.hasPrioritisableGoal = false;
            }
        }
    }
    
    private void resetGoalList() {
        for (int i = 0; i < this.executingGoals.size(); ++i) {
            this.executingGoals.get(i).reset();
        }
        this.executingGoals.clear();
    }
    
    @Override
    public void run() {
        if (this.possibleGoals.isEmpty() || this.paused) {
            return;
        }
        this.trySelectGoal();
        for (int i = 0; i < this.executingGoals.size(); ++i) {
            final Goal goal = this.executingGoals.get(i);
            goal.run(this.selector);
        }
    }
    
    @Override
    public void setPaused(final boolean paused) {
        this.paused = paused;
    }
    
    private void setupExecution(final GoalEntry entry) {
        this.finishCurrentGoalExecution();
        this.executingPriority = entry.getPriority();
        this.executingRootGoal = entry.getGoal();
        this.addGoalToExecution(entry.getGoal());
    }
    
    private void trySelectGoal() {
        final int searchPriority = Math.max(this.executingPriority, 1);
        if (this.hasPrioritisableGoal) {
            Collections.sort(this.possibleGoals);
        }
        int i = this.possibleGoals.size() - 1;
        while (i >= 0) {
            final GoalEntry entry = this.possibleGoals.get(i);
            if (searchPriority > entry.getPriority()) {
                return;
            }
            if (entry.getGoal() != this.executingRootGoal && entry.getGoal().shouldExecute(this.selector)) {
                if (i == 0) {
                    this.setupExecution(entry);
                    return;
                }
                int j = i - 1;
                while (j >= 0) {
                    final GoalEntry next = this.possibleGoals.get(j);
                    final boolean unequalPriorities = next.getPriority() != entry.getPriority();
                    if (unequalPriorities || j == 0) {
                        if (unequalPriorities) {
                            ++j;
                        }
                        final int ran = (int)Math.floor(Math.random() * (i - j + 1) + j);
                        if (ran >= this.possibleGoals.size() || ran < 0) {
                            this.setupExecution(entry);
                            break;
                        }
                        final GoalEntry selected = this.possibleGoals.get(ran);
                        if (selected.getPriority() != entry.getPriority()) {
                            this.setupExecution(entry);
                            break;
                        }
                        this.setupExecution(selected);
                        break;
                    }
                    else {
                        --j;
                    }
                }
            }
            else {
                --i;
            }
        }
    }
    
    public class SimpleGoalSelector implements GoalSelector
    {
        @Override
        public void finish() {
            SimpleGoalController.this.finishCurrentGoalExecution();
        }
        
        @Override
        public void finishAndRemove() {
            final Goal toRemove = SimpleGoalController.this.executingRootGoal;
            this.finish();
            if (toRemove != null) {
                SimpleGoalController.this.removeGoal(toRemove);
            }
        }
        
        @Override
        public void select(final Goal goal) {
            SimpleGoalController.this.resetGoalList();
            SimpleGoalController.this.addGoalToExecution(goal);
        }
        
        @Override
        public void selectAdditional(final Goal... goals) {
            for (final Goal goal : goals) {
                SimpleGoalController.this.addGoalToExecution(goal);
            }
        }
    }
}
