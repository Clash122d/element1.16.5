// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import java.util.Map;
import java.io.Serializable;

public class AutoClaimResult<K, V> implements Serializable
{
    private static final long serialVersionUID = -5525031552305408248L;
    private StreamMessageId nextId;
    private Map<StreamMessageId, Map<K, V>> messages;
    private List<StreamMessageId> deletedIds;
    
    public AutoClaimResult() {
    }
    
    public AutoClaimResult(final StreamMessageId nextId, final Map<StreamMessageId, Map<K, V>> messages, final List<StreamMessageId> deletedIds) {
        this.nextId = nextId;
        this.messages = messages;
        this.deletedIds = deletedIds;
    }
    
    public StreamMessageId getNextId() {
        return this.nextId;
    }
    
    public Map<StreamMessageId, Map<K, V>> getMessages() {
        return this.messages;
    }
    
    public List<StreamMessageId> getDeletedIds() {
        return this.deletedIds;
    }
}
