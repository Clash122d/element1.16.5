// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum FieldManifestation implements ModifierContributor.ForField
{
    PLAIN(0), 
    FINAL(16), 
    VOLATILE(64);
    
    private final int mask;
    
    private FieldManifestation(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 80;
    }
    
    public boolean isDefault() {
        return this == FieldManifestation.PLAIN;
    }
    
    public boolean isFinal() {
        return (this.mask & 0x10) != 0x0;
    }
    
    public boolean isVolatile() {
        return (this.mask & 0x40) != 0x0;
    }
    
    public boolean isPlain() {
        return !this.isFinal() && !this.isVolatile();
    }
}
