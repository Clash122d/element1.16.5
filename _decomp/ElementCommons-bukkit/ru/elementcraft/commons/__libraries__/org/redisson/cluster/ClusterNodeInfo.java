// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.cluster;

import java.util.Collections;
import java.util.HashSet;
import java.util.EnumSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class ClusterNodeInfo
{
    private final String nodeInfo;
    private String nodeId;
    private RedisURI address;
    private final Set<Flag> flags;
    private String slaveOf;
    private final Set<ClusterSlotRange> slotRanges;
    
    public ClusterNodeInfo(final String nodeInfo) {
        this.flags = EnumSet.noneOf(Flag.class);
        this.slotRanges = new HashSet<ClusterSlotRange>();
        this.nodeInfo = nodeInfo;
    }
    
    public String getNodeId() {
        return this.nodeId;
    }
    
    public void setNodeId(final String nodeId) {
        this.nodeId = nodeId;
    }
    
    public RedisURI getAddress() {
        return this.address;
    }
    
    public void setAddress(final String address) {
        this.address = new RedisURI(address);
    }
    
    public void addSlotRange(final ClusterSlotRange range) {
        this.slotRanges.add(range);
    }
    
    public Set<ClusterSlotRange> getSlotRanges() {
        return Collections.unmodifiableSet((Set<? extends ClusterSlotRange>)this.slotRanges);
    }
    
    public boolean containsFlag(final Flag flag) {
        return this.flags.contains(flag);
    }
    
    public void addFlag(final Flag flag) {
        this.flags.add(flag);
    }
    
    public String getSlaveOf() {
        return this.slaveOf;
    }
    
    public void setSlaveOf(final String slaveOf) {
        this.slaveOf = slaveOf;
    }
    
    public String getNodeInfo() {
        return this.nodeInfo;
    }
    
    @Override
    public String toString() {
        return "ClusterNodeInfo [nodeId=" + this.nodeId + ", address=" + this.address + ", flags=" + this.flags + ", slaveOf=" + this.slaveOf + ", slotRanges=" + this.slotRanges + "]";
    }
    
    public enum Flag
    {
        NOFLAGS("noflags"), 
        SLAVE("slave"), 
        MASTER("master"), 
        MYSELF("myself"), 
        FAIL("fail"), 
        EVENTUAL_FAIL("fail?"), 
        HANDSHAKE("handshake"), 
        NOADDR("noaddr");
        
        private final String value;
        
        private Flag(final String value) {
            this.value = value;
        }
        
        public String getValue() {
            return this.value;
        }
    }
}
