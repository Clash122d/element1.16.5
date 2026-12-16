// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree.levelrule;

public interface LevelRule
{
    boolean check(final int p0);
    
    int getPriority();
}
