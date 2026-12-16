// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import ru.elementcraft.commons.__libraries__.org.redisson.api.HostPortNatMapper;
import java.util.Map;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NatMapper;
import java.util.List;

public class SentinelServersConfig extends BaseMasterSlaveServersConfig<SentinelServersConfig>
{
    private List<String> sentinelAddresses;
    private NatMapper natMapper;
    private String masterName;
    private String sentinelUsername;
    private String sentinelPassword;
    private int database;
    private int scanInterval;
    private boolean checkSentinelsList;
    private boolean checkSlaveStatusWithSyncing;
    private boolean sentinelsDiscovery;
    
    public SentinelServersConfig() {
        this.sentinelAddresses = new ArrayList<String>();
        this.natMapper = NatMapper.direct();
        this.database = 0;
        this.scanInterval = 1000;
        this.checkSentinelsList = true;
        this.checkSlaveStatusWithSyncing = true;
        this.sentinelsDiscovery = true;
    }
    
    SentinelServersConfig(final SentinelServersConfig config) {
        super(config);
        this.sentinelAddresses = new ArrayList<String>();
        this.natMapper = NatMapper.direct();
        this.database = 0;
        this.scanInterval = 1000;
        this.checkSentinelsList = true;
        this.checkSlaveStatusWithSyncing = true;
        this.sentinelsDiscovery = true;
        this.setSentinelAddresses(config.getSentinelAddresses());
        this.setMasterName(config.getMasterName());
        this.setDatabase(config.getDatabase());
        this.setScanInterval(config.getScanInterval());
        this.setNatMapper(config.getNatMapper());
        this.setCheckSentinelsList(config.isCheckSentinelsList());
        this.setSentinelUsername(config.getSentinelUsername());
        this.setSentinelPassword(config.getSentinelPassword());
        this.setCheckSlaveStatusWithSyncing(config.isCheckSlaveStatusWithSyncing());
        this.setSentinelsDiscovery(config.isSentinelsDiscovery());
    }
    
    public SentinelServersConfig setMasterName(final String masterName) {
        this.masterName = masterName;
        return this;
    }
    
    public String getMasterName() {
        return this.masterName;
    }
    
    public SentinelServersConfig setSentinelUsername(final String sentinelUsername) {
        this.sentinelUsername = sentinelUsername;
        return this;
    }
    
    public String getSentinelUsername() {
        return this.sentinelUsername;
    }
    
    public SentinelServersConfig setSentinelPassword(final String sentinelPassword) {
        this.sentinelPassword = sentinelPassword;
        return this;
    }
    
    public String getSentinelPassword() {
        return this.sentinelPassword;
    }
    
    public SentinelServersConfig addSentinelAddress(final String... addresses) {
        this.sentinelAddresses.addAll(Arrays.asList(addresses));
        return this;
    }
    
    public List<String> getSentinelAddresses() {
        return this.sentinelAddresses;
    }
    
    public void setSentinelAddresses(final List<String> sentinelAddresses) {
        this.sentinelAddresses = sentinelAddresses;
    }
    
    public SentinelServersConfig setDatabase(final int database) {
        this.database = database;
        return this;
    }
    
    public int getDatabase() {
        return this.database;
    }
    
    public int getScanInterval() {
        return this.scanInterval;
    }
    
    public SentinelServersConfig setScanInterval(final int scanInterval) {
        this.scanInterval = scanInterval;
        return this;
    }
    
    @Deprecated
    public SentinelServersConfig setNatMap(final Map<String, String> natMap) {
        final HostPortNatMapper mapper = new HostPortNatMapper();
        mapper.setHostsPortMap(natMap);
        this.natMapper = mapper;
        return this;
    }
    
    public NatMapper getNatMapper() {
        return this.natMapper;
    }
    
    public SentinelServersConfig setNatMapper(final NatMapper natMapper) {
        this.natMapper = natMapper;
        return this;
    }
    
    public boolean isCheckSentinelsList() {
        return this.checkSentinelsList;
    }
    
    public SentinelServersConfig setCheckSentinelsList(final boolean checkSentinelsList) {
        this.checkSentinelsList = checkSentinelsList;
        return this;
    }
    
    public boolean isCheckSlaveStatusWithSyncing() {
        return this.checkSlaveStatusWithSyncing;
    }
    
    public SentinelServersConfig setCheckSlaveStatusWithSyncing(final boolean checkSlaveStatusWithSyncing) {
        this.checkSlaveStatusWithSyncing = checkSlaveStatusWithSyncing;
        return this;
    }
    
    public boolean isSentinelsDiscovery() {
        return this.sentinelsDiscovery;
    }
    
    public SentinelServersConfig setSentinelsDiscovery(final boolean sentinelsDiscovery) {
        this.sentinelsDiscovery = sentinelsDiscovery;
        return this;
    }
}
