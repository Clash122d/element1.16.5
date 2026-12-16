// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

public class UnknownReason implements NotCreatedReason, NotOpenedReason
{
    static final UnknownReason INSTANCE;
    
    private UnknownReason() {
    }
    
    @Override
    public String toString() {
        return "Unknown";
    }
    
    static {
        INSTANCE = new UnknownReason();
    }
}
