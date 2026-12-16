// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum EnumerationState implements ModifierContributor.ForType, ModifierContributor.ForField
{
    PLAIN(0), 
    ENUMERATION(16384);
    
    private final int mask;
    
    private EnumerationState(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 16384;
    }
    
    public boolean isDefault() {
        return this == EnumerationState.PLAIN;
    }
    
    public boolean isEnumeration() {
        return this == EnumerationState.ENUMERATION;
    }
}
