// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_9_3to1_10.storage;

import com.viaversion.viaversion.api.connection.StorableObject;

public class ResourcePackTracker implements StorableObject
{
    private String lastHash;
    
    public ResourcePackTracker() {
        this.lastHash = "";
    }
    
    public String getLastHash() {
        return this.lastHash;
    }
    
    public void setLastHash(final String lastHash) {
        this.lastHash = lastHash;
    }
}
