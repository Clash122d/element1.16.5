// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum TypeManifestation implements ModifierContributor.ForType
{
    PLAIN(0), 
    FINAL(16), 
    ABSTRACT(1024), 
    INTERFACE(1536), 
    ANNOTATION(9728);
    
    private final int mask;
    
    private TypeManifestation(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 9744;
    }
    
    public boolean isDefault() {
        return this == TypeManifestation.PLAIN;
    }
    
    public boolean isFinal() {
        return (this.mask & 0x10) != 0x0;
    }
    
    public boolean isAbstract() {
        return (this.mask & 0x400) != 0x0 && !this.isInterface();
    }
    
    public boolean isInterface() {
        return (this.mask & 0x200) != 0x0;
    }
    
    public boolean isAnnotation() {
        return (this.mask & 0x2000) != 0x0;
    }
}
