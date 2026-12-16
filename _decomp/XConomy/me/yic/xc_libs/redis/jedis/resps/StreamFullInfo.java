// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.util.List;
import java.io.Serializable;

public class StreamFullInfo implements Serializable
{
    public static final String LENGTH = "length";
    public static final String RADIX_TREE_KEYS = "radix-tree-keys";
    public static final String RADIX_TREE_NODES = "radix-tree-nodes";
    public static final String GROUPS = "groups";
    public static final String LAST_GENERATED_ID = "last-generated-id";
    public static final String ENTRIES = "entries";
    private final long length;
    private final long radixTreeKeys;
    private final long radixTreeNodes;
    private final List<StreamGroupFullInfo> groups;
    private final StreamEntryID lastGeneratedId;
    private final List<StreamEntry> entries;
    private final Map<String, Object> streamFullInfo;
    
    public StreamFullInfo(final Map<String, Object> map) {
        this.streamFullInfo = map;
        this.length = map.get("length");
        this.radixTreeKeys = map.get("radix-tree-keys");
        this.radixTreeNodes = map.get("radix-tree-nodes");
        this.groups = map.get("groups");
        this.lastGeneratedId = map.get("last-generated-id");
        this.entries = map.get("entries");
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
    
    public List<StreamGroupFullInfo> getGroups() {
        return this.groups;
    }
    
    public StreamEntryID getLastGeneratedId() {
        return this.lastGeneratedId;
    }
    
    public List<StreamEntry> getEntries() {
        return this.entries;
    }
    
    public Map<String, Object> getStreamFullInfo() {
        return this.streamFullInfo;
    }
}
