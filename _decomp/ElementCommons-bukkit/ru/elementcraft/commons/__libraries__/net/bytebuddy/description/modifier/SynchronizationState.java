// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum SynchronizationState implements ModifierContributor.ForMethod
{
    PLAIN(0), 
    SYNCHRONIZED(32);
    
    private final int mask;
    
    private SynchronizationState(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 32;
    }
    
    public boolean isDefault() {
        return this == SynchronizationState.PLAIN;
    }
    
    public boolean isSynchronized() {
        return this == SynchronizationState.SYNCHRONIZED;
    }
}
