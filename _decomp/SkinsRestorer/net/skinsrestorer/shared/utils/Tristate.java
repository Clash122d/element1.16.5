// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

public enum Tristate
{
    FALSE, 
    TRUE, 
    UNDEFINED;
    
    public static Tristate fromBoolean(final boolean value) {
        return value ? Tristate.TRUE : Tristate.FALSE;
    }
    
    public boolean asBoolean() {
        return this == Tristate.TRUE;
    }
}
