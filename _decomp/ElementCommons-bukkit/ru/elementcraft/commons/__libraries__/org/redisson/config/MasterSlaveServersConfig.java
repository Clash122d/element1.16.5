// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MasterSlaveServersConfig extends BaseMasterSlaveServersConfig<MasterSlaveServersConfig>
{
    private Set<String> slaveAddresses;
    private String masterAddress;
    private int database;
    
    public MasterSlaveServersConfig() {
        this.slaveAddresses = new HashSet<String>();
        this.database = 0;
    }
    
    MasterSlaveServersConfig(final MasterSlaveServersConfig config) {
        super(config);
        this.slaveAddresses = new HashSet<String>();
        this.database = 0;
        this.setLoadBalancer(config.getLoadBalancer());
        this.setMasterAddress(config.getMasterAddress());
        this.setSlaveAddresses(config.getSlaveAddresses());
        this.setDatabase(config.getDatabase());
    }
    
    public MasterSlaveServersConfig setMasterAddress(final String masterAddress) {
        this.masterAddress = masterAddress;
        return this;
    }
    
    public String getMasterAddress() {
        return this.masterAddress;
    }
    
    public MasterSlaveServersConfig addSlaveAddress(final String... addresses) {
        this.slaveAddresses.addAll(Arrays.asList(addresses));
        return this;
    }
    
    public MasterSlaveServersConfig addSlaveAddress(final String slaveAddress) {
        this.slaveAddresses.add(slaveAddress);
        return this;
    }
    
    public Set<String> getSlaveAddresses() {
        return this.slaveAddresses;
    }
    
    public void setSlaveAddresses(final Set<String> readAddresses) {
        this.slaveAddresses = readAddresses;
    }
    
    public MasterSlaveServersConfig setDatabase(final int database) {
        this.database = database;
        return this;
    }
    
    public int getDatabase() {
        return this.database;
    }
}
