// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum FieldPersistence implements ModifierContributor.ForField
{
    PLAIN(0), 
    TRANSIENT(128);
    
    private final int mask;
    
    private FieldPersistence(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 128;
    }
    
    public boolean isDefault() {
        return this == FieldPersistence.PLAIN;
    }
    
    public boolean isTransient() {
        return (this.mask & 0x80) != 0x0;
    }
}
