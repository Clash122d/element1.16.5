// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class ReplicatedServersConfig extends BaseMasterSlaveServersConfig<ReplicatedServersConfig>
{
    private List<String> nodeAddresses;
    private int scanInterval;
    private int database;
    private boolean monitorIPChanges;
    
    public ReplicatedServersConfig() {
        this.nodeAddresses = new ArrayList<String>();
        this.scanInterval = 1000;
        this.database = 0;
        this.monitorIPChanges = false;
    }
    
    ReplicatedServersConfig(final ReplicatedServersConfig config) {
        super(config);
        this.nodeAddresses = new ArrayList<String>();
        this.scanInterval = 1000;
        this.database = 0;
        this.monitorIPChanges = false;
        this.setNodeAddresses(config.getNodeAddresses());
        this.setScanInterval(config.getScanInterval());
        this.setDatabase(config.getDatabase());
        this.setMonitorIPChanges(config.isMonitorIPChanges());
    }
    
    public ReplicatedServersConfig addNodeAddress(final String... addresses) {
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
    
    public ReplicatedServersConfig setScanInterval(final int scanInterval) {
        this.scanInterval = scanInterval;
        return this;
    }
    
    public ReplicatedServersConfig setDatabase(final int database) {
        this.database = database;
        return this;
    }
    
    public int getDatabase() {
        return this.database;
    }
    
    public ReplicatedServersConfig setMonitorIPChanges(final boolean monitorIPChanges) {
        this.monitorIPChanges = monitorIPChanges;
        return this;
    }
    
    public boolean isMonitorIPChanges() {
        return this.monitorIPChanges;
    }
}
