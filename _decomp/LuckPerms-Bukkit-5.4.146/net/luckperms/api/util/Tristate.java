// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.util;

public enum Tristate
{
    TRUE(true), 
    FALSE(false), 
    UNDEFINED(false);
    
    private final boolean booleanValue;
    
    public static Tristate of(final boolean val) {
        return val ? Tristate.TRUE : Tristate.FALSE;
    }
    
    public static Tristate of(final Boolean val) {
        return (val == null) ? Tristate.UNDEFINED : (val ? Tristate.TRUE : Tristate.FALSE);
    }
    
    private Tristate(final boolean booleanValue) {
        this.booleanValue = booleanValue;
    }
    
    public boolean asBoolean() {
        return this.booleanValue;
    }
}
