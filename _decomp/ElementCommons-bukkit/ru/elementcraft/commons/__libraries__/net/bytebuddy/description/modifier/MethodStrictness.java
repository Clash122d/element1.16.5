// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum MethodStrictness implements ModifierContributor.ForMethod, ModifierContributor.ForType
{
    PLAIN(0), 
    STRICT(2048);
    
    private final int mask;
    
    private MethodStrictness(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 2048;
    }
    
    public boolean isDefault() {
        return this == MethodStrictness.PLAIN;
    }
    
    public boolean isStrict() {
        return this == MethodStrictness.STRICT;
    }
}
