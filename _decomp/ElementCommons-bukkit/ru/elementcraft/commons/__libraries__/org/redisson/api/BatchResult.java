// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;

public class BatchResult<E>
{
    private final List<E> responses;
    private final int syncedSlaves;
    
    public BatchResult(final List<E> responses, final int syncedSlaves) {
        this.responses = responses;
        this.syncedSlaves = syncedSlaves;
    }
    
    public List<E> getResponses() {
        return this.responses;
    }
    
    public int getSyncedSlaves() {
        return this.syncedSlaves;
    }
}
