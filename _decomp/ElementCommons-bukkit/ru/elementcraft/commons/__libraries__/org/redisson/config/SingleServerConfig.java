// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

public class SingleServerConfig extends BaseConfig<SingleServerConfig>
{
    private String address;
    private int subscriptionConnectionMinimumIdleSize;
    private int subscriptionConnectionPoolSize;
    private int connectionMinimumIdleSize;
    private int connectionPoolSize;
    private int database;
    private long dnsMonitoringInterval;
    
    SingleServerConfig() {
        this.subscriptionConnectionMinimumIdleSize = 1;
        this.subscriptionConnectionPoolSize = 50;
        this.connectionMinimumIdleSize = 24;
        this.connectionPoolSize = 64;
        this.database = 0;
        this.dnsMonitoringInterval = 5000L;
    }
    
    SingleServerConfig(final SingleServerConfig config) {
        super(config);
        this.subscriptionConnectionMinimumIdleSize = 1;
        this.subscriptionConnectionPoolSize = 50;
        this.connectionMinimumIdleSize = 24;
        this.connectionPoolSize = 64;
        this.database = 0;
        this.dnsMonitoringInterval = 5000L;
        this.setAddress(config.getAddress());
        this.setConnectionPoolSize(config.getConnectionPoolSize());
        this.setSubscriptionConnectionPoolSize(config.getSubscriptionConnectionPoolSize());
        this.setDnsMonitoringInterval(config.getDnsMonitoringInterval());
        this.setSubscriptionConnectionMinimumIdleSize(config.getSubscriptionConnectionMinimumIdleSize());
        this.setConnectionMinimumIdleSize(config.getConnectionMinimumIdleSize());
        this.setDatabase(config.getDatabase());
    }
    
    public SingleServerConfig setConnectionPoolSize(final int connectionPoolSize) {
        this.connectionPoolSize = connectionPoolSize;
        return this;
    }
    
    public int getConnectionPoolSize() {
        return this.connectionPoolSize;
    }
    
    public SingleServerConfig setSubscriptionConnectionPoolSize(final int subscriptionConnectionPoolSize) {
        this.subscriptionConnectionPoolSize = subscriptionConnectionPoolSize;
        return this;
    }
    
    public int getSubscriptionConnectionPoolSize() {
        return this.subscriptionConnectionPoolSize;
    }
    
    public SingleServerConfig setAddress(final String address) {
        if (address != null) {
            this.address = address;
        }
        return this;
    }
    
    public String getAddress() {
        return this.address;
    }
    
    public SingleServerConfig setDnsMonitoringInterval(final long dnsMonitoringInterval) {
        this.dnsMonitoringInterval = dnsMonitoringInterval;
        return this;
    }
    
    public long getDnsMonitoringInterval() {
        return this.dnsMonitoringInterval;
    }
    
    public SingleServerConfig setSubscriptionConnectionMinimumIdleSize(final int subscriptionConnectionMinimumIdleSize) {
        this.subscriptionConnectionMinimumIdleSize = subscriptionConnectionMinimumIdleSize;
        return this;
    }
    
    public int getSubscriptionConnectionMinimumIdleSize() {
        return this.subscriptionConnectionMinimumIdleSize;
    }
    
    public SingleServerConfig setConnectionMinimumIdleSize(final int connectionMinimumIdleSize) {
        this.connectionMinimumIdleSize = connectionMinimumIdleSize;
        return this;
    }
    
    public int getConnectionMinimumIdleSize() {
        return this.connectionMinimumIdleSize;
    }
    
    public SingleServerConfig setDatabase(final int database) {
        this.database = database;
        return this;
    }
    
    public int getDatabase() {
        return this.database;
    }
}
