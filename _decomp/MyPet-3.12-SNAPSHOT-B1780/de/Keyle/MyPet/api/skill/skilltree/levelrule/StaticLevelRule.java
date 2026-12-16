// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree.levelrule;

import java.util.Collection;
import java.util.HashSet;

public class StaticLevelRule implements LevelRule
{
    HashSet<Integer> levels;
    
    public StaticLevelRule(final int... levels) {
        this.levels = new HashSet<Integer>();
        for (final int level : levels) {
            this.levels.add(level);
        }
    }
    
    public StaticLevelRule(final Collection<Integer> levels) {
        (this.levels = new HashSet<Integer>()).addAll((Collection<?>)levels);
    }
    
    public StaticLevelRule(final int level) {
        (this.levels = new HashSet<Integer>()).add(level);
    }
    
    @Override
    public boolean check(final int level) {
        return this.levels.contains(level);
    }
    
    @Override
    public int getPriority() {
        return 1;
    }
    
    @Override
    public String toString() {
        return "StaticLevelRule{levels=" + this.levels + '}';
    }
}
