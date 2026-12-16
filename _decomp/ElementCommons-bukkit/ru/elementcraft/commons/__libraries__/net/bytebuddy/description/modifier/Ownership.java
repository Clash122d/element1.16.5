// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum Ownership implements ModifierContributor.ForField, ModifierContributor.ForMethod, ModifierContributor.ForType
{
    MEMBER(0), 
    STATIC(8);
    
    private final int mask;
    
    private Ownership(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 8;
    }
    
    public boolean isDefault() {
        return this == Ownership.MEMBER;
    }
    
    public boolean isStatic() {
        return this == Ownership.STATIC;
    }
}
