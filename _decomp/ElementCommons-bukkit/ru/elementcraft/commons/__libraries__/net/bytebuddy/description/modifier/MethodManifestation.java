// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum MethodManifestation implements ModifierContributor.ForMethod
{
    PLAIN(0), 
    NATIVE(256), 
    ABSTRACT(1024), 
    FINAL(16), 
    FINAL_NATIVE(272), 
    BRIDGE(64), 
    FINAL_BRIDGE(80);
    
    private final int mask;
    
    private MethodManifestation(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 1360;
    }
    
    public boolean isDefault() {
        return this == MethodManifestation.PLAIN;
    }
    
    public boolean isNative() {
        return (this.mask & 0x100) != 0x0;
    }
    
    public boolean isAbstract() {
        return (this.mask & 0x400) != 0x0;
    }
    
    public boolean isFinal() {
        return (this.mask & 0x10) != 0x0;
    }
    
    public boolean isBridge() {
        return (this.mask & 0x40) != 0x0;
    }
}
