// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum Mandate implements ModifierContributor.ForField, ModifierContributor.ForMethod, ModifierContributor.ForParameter
{
    PLAIN(0), 
    MANDATED(32768);
    
    private final int mask;
    
    private Mandate(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 32768;
    }
    
    public boolean isDefault() {
        return this == Mandate.PLAIN;
    }
    
    public boolean isMandated() {
        return this == Mandate.MANDATED;
    }
}
