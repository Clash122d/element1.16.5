// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum SyntheticState implements ModifierContributor.ForType, ModifierContributor.ForMethod, ModifierContributor.ForField, ModifierContributor.ForParameter
{
    PLAIN(0), 
    SYNTHETIC(4096);
    
    private final int mask;
    
    private SyntheticState(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 4096;
    }
    
    public boolean isDefault() {
        return this == SyntheticState.PLAIN;
    }
    
    public boolean isSynthetic() {
        return this == SyntheticState.SYNTHETIC;
    }
}
