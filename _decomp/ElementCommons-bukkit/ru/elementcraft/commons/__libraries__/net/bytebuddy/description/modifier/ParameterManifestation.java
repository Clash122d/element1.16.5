// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum ParameterManifestation implements ModifierContributor.ForParameter
{
    PLAIN(0), 
    FINAL(16);
    
    private final int mask;
    
    private ParameterManifestation(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 16;
    }
    
    public boolean isDefault() {
        return this == ParameterManifestation.PLAIN;
    }
    
    public boolean isFinal() {
        return this == ParameterManifestation.FINAL;
    }
}
