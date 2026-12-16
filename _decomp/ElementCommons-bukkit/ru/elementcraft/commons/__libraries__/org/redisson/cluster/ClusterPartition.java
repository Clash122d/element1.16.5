// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.cluster;

import java.util.stream.IntStream;
import java.util.Objects;
import java.util.Iterator;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.BitSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public class ClusterPartition
{
    private Type type;
    private final String nodeId;
    private boolean masterFail;
    private RedisURI masterAddress;
    private final Set<RedisURI> slaveAddresses;
    private final Set<RedisURI> failedSlaves;
    private BitSet slots;
    private Set<ClusterSlotRange> slotRanges;
    private ClusterPartition parent;
    private int references;
    private long time;
    
    public ClusterPartition(final String nodeId) {
        this.type = Type.MASTER;
        this.slaveAddresses = Collections.newSetFromMap(new ConcurrentHashMap<RedisURI, Boolean>());
        this.failedSlaves = Collections.newSetFromMap(new ConcurrentHashMap<RedisURI, Boolean>());
        this.slotRanges = Collections.emptySet();
        this.time = System.currentTimeMillis();
        this.nodeId = nodeId;
    }
    
    public ClusterPartition getParent() {
        return this.parent;
    }
    
    public void setParent(final ClusterPartition parent) {
        this.parent = parent;
    }
    
    public void setType(final Type type) {
        this.type = type;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public String getNodeId() {
        return this.nodeId;
    }
    
    public void setMasterFail(final boolean masterFail) {
        this.masterFail = masterFail;
    }
    
    public boolean isMasterFail() {
        return this.masterFail;
    }
    
    public void updateSlotRanges(final Set<ClusterSlotRange> ranges, final BitSet slots) {
        this.slotRanges = ranges;
        this.slots = slots;
    }
    
    public void setSlotRanges(final Set<ClusterSlotRange> ranges) {
        this.slots = new BitSet(16384);
        for (final ClusterSlotRange clusterSlotRange : ranges) {
            this.slots.set(clusterSlotRange.getStartSlot(), clusterSlotRange.getEndSlot() + 1);
        }
        this.slotRanges = ranges;
    }
    
    public Set<ClusterSlotRange> getSlotRanges() {
        return Collections.unmodifiableSet((Set<? extends ClusterSlotRange>)this.slotRanges);
    }
    
    public Iterable<Integer> getSlots() {
        final IntStream stream = this.slots.stream();
        Objects.requireNonNull(stream);
        return (Iterable<Integer>)stream::iterator;
    }
    
    public BitSet slots() {
        return this.slots;
    }
    
    public BitSet copySlots() {
        return (BitSet)this.slots.clone();
    }
    
    public boolean hasSlot(final int slot) {
        return this.slots.get(slot);
    }
    
    public int getSlotsAmount() {
        return this.slots.cardinality();
    }
    
    public RedisURI getMasterAddress() {
        return this.masterAddress;
    }
    
    public void setMasterAddress(final RedisURI masterAddress) {
        this.masterAddress = masterAddress;
    }
    
    public void addFailedSlaveAddress(final RedisURI address) {
        this.failedSlaves.add(address);
    }
    
    public Set<RedisURI> getFailedSlaveAddresses() {
        return Collections.unmodifiableSet((Set<? extends RedisURI>)this.failedSlaves);
    }
    
    public void removeFailedSlaveAddress(final RedisURI uri) {
        this.failedSlaves.remove(uri);
    }
    
    public void addSlaveAddress(final RedisURI address) {
        this.slaveAddresses.add(address);
    }
    
    public Set<RedisURI> getSlaveAddresses() {
        return Collections.unmodifiableSet((Set<? extends RedisURI>)this.slaveAddresses);
    }
    
    public void removeSlaveAddress(final RedisURI uri) {
        this.slaveAddresses.remove(uri);
        this.failedSlaves.remove(uri);
    }
    
    public void incReference() {
        ++this.references;
    }
    
    public int decReference() {
        return --this.references;
    }
    
    public long getTime() {
        return this.time;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.nodeId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClusterPartition that = (ClusterPartition)o;
        return Objects.equals(this.nodeId, that.nodeId);
    }
    
    @Override
    public String toString() {
        return "ClusterPartition [nodeId=" + this.nodeId + ", masterFail=" + this.masterFail + ", masterAddress=" + this.masterAddress + ", slaveAddresses=" + this.slaveAddresses + ", failedSlaves=" + this.failedSlaves + ", slotRanges=" + this.slotRanges + "]";
    }
    
    public enum Type
    {
        MASTER, 
        SLAVE;
    }
}
