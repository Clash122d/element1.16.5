// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum MethodArguments implements ModifierContributor.ForMethod
{
    PLAIN(0), 
    VARARGS(128);
    
    private final int mask;
    
    private MethodArguments(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 128;
    }
    
    public boolean isDefault() {
        return this == MethodArguments.PLAIN;
    }
    
    public boolean isVarArgs() {
        return this == MethodArguments.VARARGS;
    }
}
