// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import java.io.Serializable;

public class FastAutoClaimResult implements Serializable
{
    private static final long serialVersionUID = -5525031552305408248L;
    private StreamMessageId nextId;
    private List<StreamMessageId> ids;
    
    public FastAutoClaimResult() {
    }
    
    public FastAutoClaimResult(final StreamMessageId nextId, final List<StreamMessageId> ids) {
        this.nextId = nextId;
        this.ids = ids;
    }
    
    public StreamMessageId getNextId() {
        return this.nextId;
    }
    
    public List<StreamMessageId> getIds() {
        return this.ids;
    }
}
