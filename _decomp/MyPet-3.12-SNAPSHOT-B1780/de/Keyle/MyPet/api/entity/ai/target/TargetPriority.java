// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.ai.target;

public enum TargetPriority
{
    None(Integer.MIN_VALUE), 
    Bukkit(0), 
    Farm(3), 
    Control(4), 
    GetHurt(5), 
    OwnerHurts(6), 
    OwnerGetsHurt(7), 
    Aggressive(9), 
    Duel(10), 
    Overwrite(Integer.MAX_VALUE);
    
    private int priority;
    
    private TargetPriority(final int priority) {
        this.priority = priority;
    }
    
    public int getPriority() {
        return this.priority;
    }
}
