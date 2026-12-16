// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.data.skill;

public enum SkillType
{
    A, 
    B, 
    C, 
    D, 
    E, 
    F, 
    G, 
    H, 
    U;
    
    public char getSkillChar() {
        return this.name().toUpperCase().charAt(0);
    }
    
    public char getUpgradeChar() {
        return this.name().toLowerCase().charAt(0);
    }
}
