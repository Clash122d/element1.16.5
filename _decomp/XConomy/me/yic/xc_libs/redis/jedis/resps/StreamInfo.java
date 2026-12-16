// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.io.Serializable;

public class StreamInfo implements Serializable
{
    public static final String LENGTH = "length";
    public static final String RADIX_TREE_KEYS = "radix-tree-keys";
    public static final String RADIX_TREE_NODES = "radix-tree-nodes";
    public static final String GROUPS = "groups";
    public static final String LAST_GENERATED_ID = "last-generated-id";
    public static final String FIRST_ENTRY = "first-entry";
    public static final String LAST_ENTRY = "last-entry";
    private final long length;
    private final long radixTreeKeys;
    private final long radixTreeNodes;
    private final long groups;
    private final StreamEntryID lastGeneratedId;
    private final StreamEntry firstEntry;
    private final StreamEntry lastEntry;
    private final Map<String, Object> streamInfo;
    
    public StreamInfo(final Map<String, Object> map) {
        this.streamInfo = map;
        this.length = map.get("length");
        this.radixTreeKeys = map.get("radix-tree-keys");
        this.radixTreeNodes = map.get("radix-tree-nodes");
        this.groups = map.get("groups");
        this.lastGeneratedId = map.get("last-generated-id");
        this.firstEntry = map.get("first-entry");
        this.lastEntry = map.get("last-entry");
    }
    
    public long getLength() {
        return this.length;
    }
    
    public long getRadixTreeKeys() {
        return this.radixTreeKeys;
    }
    
    public long getRadixTreeNodes() {
        return this.radixTreeNodes;
    }
    
    public long getGroups() {
        return this.groups;
    }
    
    public StreamEntryID getLastGeneratedId() {
        return this.lastGeneratedId;
    }
    
    public StreamEntry getFirstEntry() {
        return this.firstEntry;
    }
    
    public StreamEntry getLastEntry() {
        return this.lastEntry;
    }
    
    public Map<String, Object> getStreamInfo() {
        return this.streamInfo;
    }
}
