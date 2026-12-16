// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.data;

public enum FreezeReason
{
    TPS, 
    PASSIVE, 
    COMMAND, 
    CUSTOM, 
    DEFAULT;
    
    public static FreezeReason valueOfOrDefault(final String name) {
        try {
            return valueOf(name);
        }
        catch (final IllegalArgumentException e) {
            return FreezeReason.DEFAULT;
        }
    }
}
