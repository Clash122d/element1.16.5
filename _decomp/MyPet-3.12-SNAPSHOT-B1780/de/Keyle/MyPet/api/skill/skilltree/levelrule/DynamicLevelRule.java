// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree.levelrule;

public class DynamicLevelRule implements LevelRule
{
    int modulo;
    int start;
    int end;
    
    public DynamicLevelRule(final int modulo, final int start, final int end) {
        this.modulo = 1;
        this.start = 1;
        this.end = 0;
        this.modulo = Math.max(1, modulo);
        this.start = Math.max(1, start);
        this.end = Math.max(0, end);
    }
    
    public DynamicLevelRule(final int modulo) {
        this.modulo = 1;
        this.start = 1;
        this.end = 0;
        this.modulo = modulo;
    }
    
    public DynamicLevelRule() {
        this.modulo = 1;
        this.start = 1;
        this.end = 0;
    }
    
    public int getModulo() {
        return this.modulo;
    }
    
    public int getStart() {
        return this.start;
    }
    
    public int getEnd() {
        return this.end;
    }
    
    @Override
    public boolean check(int level) {
        if (this.start > 1 && level < this.start) {
            return false;
        }
        if (this.end > 0 && level > this.end) {
            return false;
        }
        level -= this.start;
        return level % this.modulo == 0;
    }
    
    @Override
    public int getPriority() {
        return 0;
    }
    
    @Override
    public String toString() {
        return "DynamicLevelRule{every=" + this.modulo + ((this.start > 1) ? (", start=" + this.start) : "") + ((this.end > 0) ? (", end=" + this.end) : "") + '}';
    }
}
