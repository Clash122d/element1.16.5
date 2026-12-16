// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;

public class StreamInfo<K, V>
{
    int length;
    int radixTreeKeys;
    int radixTreeNodes;
    int groups;
    StreamMessageId lastGeneratedId;
    Entry<K, V> firstEntry;
    Entry<K, V> lastEntry;
    StreamMessageId maxDeletedEntryId;
    int entriesAdded;
    StreamMessageId recordedFirstEntryId;
    
    public int getLength() {
        return this.length;
    }
    
    public void setLength(final int length) {
        this.length = length;
    }
    
    public int getRadixTreeKeys() {
        return this.radixTreeKeys;
    }
    
    public void setRadixTreeKeys(final int radixTreeKeys) {
        this.radixTreeKeys = radixTreeKeys;
    }
    
    public int getRadixTreeNodes() {
        return this.radixTreeNodes;
    }
    
    public void setRadixTreeNodes(final int radixTreeNodes) {
        this.radixTreeNodes = radixTreeNodes;
    }
    
    public int getGroups() {
        return this.groups;
    }
    
    public void setGroups(final int groups) {
        this.groups = groups;
    }
    
    public StreamMessageId getLastGeneratedId() {
        return this.lastGeneratedId;
    }
    
    public void setLastGeneratedId(final StreamMessageId lastGeneratedId) {
        this.lastGeneratedId = lastGeneratedId;
    }
    
    public Entry<K, V> getFirstEntry() {
        return this.firstEntry;
    }
    
    public void setFirstEntry(final Entry<K, V> firstEntry) {
        this.firstEntry = firstEntry;
    }
    
    public Entry<K, V> getLastEntry() {
        return this.lastEntry;
    }
    
    public void setLastEntry(final Entry<K, V> lastEntry) {
        this.lastEntry = lastEntry;
    }
    
    public StreamMessageId getMaxDeletedEntryId() {
        return this.maxDeletedEntryId;
    }
    
    public StreamInfo<K, V> setMaxDeletedEntryId(final StreamMessageId maxDeletedEntryId) {
        this.maxDeletedEntryId = maxDeletedEntryId;
        return this;
    }
    
    public int getEntriesAdded() {
        return this.entriesAdded;
    }
    
    public StreamInfo<K, V> setEntriesAdded(final int entriesAdded) {
        this.entriesAdded = entriesAdded;
        return this;
    }
    
    public StreamMessageId getRecordedFirstEntryId() {
        return this.recordedFirstEntryId;
    }
    
    public StreamInfo<K, V> setRecordedFirstEntryId(final StreamMessageId recordedFirstEntryId) {
        this.recordedFirstEntryId = recordedFirstEntryId;
        return this;
    }
    
    public static class Entry<K, V>
    {
        final StreamMessageId id;
        final Map<K, V> data;
        
        public Entry(final StreamMessageId id, final Map<K, V> data) {
            this.id = id;
            this.data = data;
        }
        
        public StreamMessageId getId() {
            return this.id;
        }
        
        public Map<K, V> getData() {
            return this.data;
        }
    }
}
