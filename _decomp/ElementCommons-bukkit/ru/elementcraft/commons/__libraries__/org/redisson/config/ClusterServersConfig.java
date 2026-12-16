// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import ru.elementcraft.commons.__libraries__.org.redisson.api.HostPortNatMapper;
import java.util.Map;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NatMapper;

public class ClusterServersConfig extends BaseMasterSlaveServersConfig<ClusterServersConfig>
{
    private NatMapper natMapper;
    private List<String> nodeAddresses;
    private int scanInterval;
    private boolean checkSlotsCoverage;
    private ShardedSubscriptionMode shardedSubscriptionMode;
    
    public ClusterServersConfig() {
        this.natMapper = NatMapper.direct();
        this.nodeAddresses = new ArrayList<String>();
        this.scanInterval = 5000;
        this.checkSlotsCoverage = true;
        this.shardedSubscriptionMode = ShardedSubscriptionMode.AUTO;
    }
    
    ClusterServersConfig(final ClusterServersConfig config) {
        super(config);
        this.natMapper = NatMapper.direct();
        this.nodeAddresses = new ArrayList<String>();
        this.scanInterval = 5000;
        this.checkSlotsCoverage = true;
        this.shardedSubscriptionMode = ShardedSubscriptionMode.AUTO;
        this.setNodeAddresses(config.getNodeAddresses());
        this.setScanInterval(config.getScanInterval());
        this.setNatMapper(config.getNatMapper());
        this.setCheckSlotsCoverage(config.isCheckSlotsCoverage());
        this.setShardedSubscriptionMode(config.getShardedSubscriptionMode());
    }
    
    public ClusterServersConfig addNodeAddress(final String... addresses) {
        this.nodeAddresses.addAll(Arrays.asList(addresses));
        return this;
    }
    
    public List<String> getNodeAddresses() {
        return this.nodeAddresses;
    }
    
    public void setNodeAddresses(final List<String> nodeAddresses) {
        this.nodeAddresses = nodeAddresses;
    }
    
    public int getScanInterval() {
        return this.scanInterval;
    }
    
    public ClusterServersConfig setScanInterval(final int scanInterval) {
        this.scanInterval = scanInterval;
        return this;
    }
    
    public boolean isCheckSlotsCoverage() {
        return this.checkSlotsCoverage;
    }
    
    public ClusterServersConfig setCheckSlotsCoverage(final boolean checkSlotsCoverage) {
        this.checkSlotsCoverage = checkSlotsCoverage;
        return this;
    }
    
    @Deprecated
    public ClusterServersConfig setNatMap(final Map<String, String> natMap) {
        final HostPortNatMapper mapper = new HostPortNatMapper();
        mapper.setHostsPortMap(natMap);
        this.natMapper = mapper;
        return this;
    }
    
    public NatMapper getNatMapper() {
        return this.natMapper;
    }
    
    public ClusterServersConfig setNatMapper(final NatMapper natMapper) {
        this.natMapper = natMapper;
        return this;
    }
    
    public ShardedSubscriptionMode getShardedSubscriptionMode() {
        return this.shardedSubscriptionMode;
    }
    
    public ClusterServersConfig setShardedSubscriptionMode(final ShardedSubscriptionMode shardedSubscriptionMode) {
        this.shardedSubscriptionMode = shardedSubscriptionMode;
        return this;
    }
}
