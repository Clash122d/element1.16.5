// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.ai;

import java.util.ListIterator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AIGoalSelector
{
    private Map<String, AIGoal> AIGoalMap;
    private List<AIGoal> AIGoalList;
    private List<AIGoal> activeAIGoalList;
    int skippedTicks;
    private int skipTicks;
    
    public AIGoalSelector(final int skipTicks) {
        this.AIGoalMap = new HashMap<String, AIGoal>();
        this.AIGoalList = new LinkedList<AIGoal>();
        this.activeAIGoalList = new LinkedList<AIGoal>();
        this.skippedTicks = 0;
        this.skipTicks = skipTicks;
    }
    
    public void addGoal(final String name, final AIGoal myPetAIgoal) {
        if (this.AIGoalMap.containsKey(name)) {
            return;
        }
        this.AIGoalMap.put(name, myPetAIgoal);
        this.AIGoalList.add(myPetAIgoal);
    }
    
    public void addGoal(final String name, final int pos, final AIGoal myPetAIgoal) {
        if (this.AIGoalMap.containsKey(name)) {
            return;
        }
        this.AIGoalMap.put(name, myPetAIgoal);
        this.AIGoalList.add(pos, myPetAIgoal);
    }
    
    public void replaceGoal(final String name, final AIGoal myPetAIgoal) {
        if (this.AIGoalMap.containsKey(name)) {
            final AIGoal oldGoal = this.AIGoalMap.get(name);
            if (this.activeAIGoalList.contains(oldGoal)) {
                this.activeAIGoalList.remove(oldGoal);
                oldGoal.finish();
            }
            final int index = this.AIGoalList.indexOf(oldGoal);
            this.AIGoalList.add(index, myPetAIgoal);
            this.AIGoalList.remove(oldGoal);
            this.AIGoalMap.put(name, myPetAIgoal);
        }
        else {
            this.addGoal(name, myPetAIgoal);
        }
    }
    
    public void removeGoal(final String name) {
        if (this.AIGoalMap.containsKey(name)) {
            final AIGoal goal = this.AIGoalMap.get(name);
            this.AIGoalList.remove(goal);
            this.AIGoalMap.remove(name);
            if (this.activeAIGoalList.contains(goal)) {
                goal.finish();
            }
            this.activeAIGoalList.remove(goal);
        }
    }
    
    public boolean hasGoal(final String name) {
        return this.AIGoalMap.containsKey(name);
    }
    
    public AIGoal getGoal(final String name) {
        return this.AIGoalMap.get(name);
    }
    
    public void clearGoals() {
        this.AIGoalList.clear();
        this.AIGoalMap.clear();
        for (final AIGoal goal : this.activeAIGoalList) {
            goal.finish();
        }
        this.activeAIGoalList.clear();
    }
    
    public void finish() {
        for (final AIGoal goal : this.activeAIGoalList) {
            goal.finish();
        }
        this.activeAIGoalList.clear();
    }
    
    public void tick() {
        if (this.skipTicks > 0) {
            if (this.skippedTicks++ < this.skipTicks) {
                return;
            }
            this.skippedTicks = 0;
        }
        ListIterator iterator = this.AIGoalList.listIterator();
        while (iterator.hasNext()) {
            final AIGoal goal = iterator.next();
            if (!this.activeAIGoalList.contains(goal) && goal.shouldStart()) {
                goal.start();
                this.activeAIGoalList.add(goal);
            }
        }
        iterator = this.activeAIGoalList.listIterator();
        while (iterator.hasNext()) {
            final AIGoal goal = iterator.next();
            if (goal.shouldFinish()) {
                goal.finish();
                iterator.remove();
            }
        }
        iterator = this.activeAIGoalList.listIterator();
        while (iterator.hasNext()) {
            final AIGoal goal = iterator.next();
            goal.tick();
        }
    }
}
