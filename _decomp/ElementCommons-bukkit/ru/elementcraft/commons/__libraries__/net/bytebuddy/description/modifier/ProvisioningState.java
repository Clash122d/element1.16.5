// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum ProvisioningState implements ModifierContributor.ForParameter
{
    PLAIN(0), 
    MANDATED(32768);
    
    private final int mask;
    
    private ProvisioningState(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 32768;
    }
    
    public boolean isDefault() {
        return this == ProvisioningState.PLAIN;
    }
    
    public boolean isMandated() {
        return this == ProvisioningState.MANDATED;
    }
}
