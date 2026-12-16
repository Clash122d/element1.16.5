// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

public class OfflineSupportDisabled implements NotCreatedReason
{
    static final OfflineSupportDisabled INSTANCE;
    
    private OfflineSupportDisabled() {
    }
    
    @Override
    public String toString() {
        return "Offline support disabled";
    }
    
    static {
        INSTANCE = new OfflineSupportDisabled();
    }
}
