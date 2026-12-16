// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.storage;

import java.util.HashSet;
import java.util.Set;
import com.viaversion.viaversion.api.minecraft.ClientWorld;

public class ClientWorld1_9 extends ClientWorld
{
    private final Set<Long> loadedChunks;
    
    public ClientWorld1_9() {
        this.loadedChunks = new HashSet<Long>();
    }
    
    public Set<Long> getLoadedChunks() {
        return this.loadedChunks;
    }
}
