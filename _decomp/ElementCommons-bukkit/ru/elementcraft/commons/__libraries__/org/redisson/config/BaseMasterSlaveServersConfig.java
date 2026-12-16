// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import ru.elementcraft.commons.__libraries__.org.redisson.client.FailedConnectionDetector;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer.RoundRobinLoadBalancer;
import ru.elementcraft.commons.__libraries__.org.redisson.client.FailedNodeDetector;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer.LoadBalancer;

public class BaseMasterSlaveServersConfig<T extends BaseMasterSlaveServersConfig<T>> extends BaseConfig<T>
{
    private LoadBalancer loadBalancer;
    private int slaveConnectionMinimumIdleSize;
    private int slaveConnectionPoolSize;
    private int failedSlaveReconnectionInterval;
    @Deprecated
    private int failedSlaveCheckInterval;
    private int masterConnectionMinimumIdleSize;
    private int masterConnectionPoolSize;
    private ReadMode readMode;
    private SubscriptionMode subscriptionMode;
    private int subscriptionConnectionMinimumIdleSize;
    private int subscriptionConnectionPoolSize;
    private long dnsMonitoringInterval;
    private FailedNodeDetector failedSlaveNodeDetector;
    
    public BaseMasterSlaveServersConfig() {
        this.loadBalancer = new RoundRobinLoadBalancer();
        this.slaveConnectionMinimumIdleSize = 24;
        this.slaveConnectionPoolSize = 64;
        this.failedSlaveReconnectionInterval = 3000;
        this.failedSlaveCheckInterval = 180000;
        this.masterConnectionMinimumIdleSize = 24;
        this.masterConnectionPoolSize = 64;
        this.readMode = ReadMode.SLAVE;
        this.subscriptionMode = SubscriptionMode.MASTER;
        this.subscriptionConnectionMinimumIdleSize = 1;
        this.subscriptionConnectionPoolSize = 50;
        this.dnsMonitoringInterval = 5000L;
        this.failedSlaveNodeDetector = new FailedConnectionDetector();
    }
    
    BaseMasterSlaveServersConfig(final T config) {
        super(config);
        this.loadBalancer = new RoundRobinLoadBalancer();
        this.slaveConnectionMinimumIdleSize = 24;
        this.slaveConnectionPoolSize = 64;
        this.failedSlaveReconnectionInterval = 3000;
        this.failedSlaveCheckInterval = 180000;
        this.masterConnectionMinimumIdleSize = 24;
        this.masterConnectionPoolSize = 64;
        this.readMode = ReadMode.SLAVE;
        this.subscriptionMode = SubscriptionMode.MASTER;
        this.subscriptionConnectionMinimumIdleSize = 1;
        this.subscriptionConnectionPoolSize = 50;
        this.dnsMonitoringInterval = 5000L;
        this.failedSlaveNodeDetector = new FailedConnectionDetector();
        this.setLoadBalancer(config.getLoadBalancer());
        this.setMasterConnectionPoolSize(config.getMasterConnectionPoolSize());
        this.setSlaveConnectionPoolSize(config.getSlaveConnectionPoolSize());
        this.setSubscriptionConnectionPoolSize(config.getSubscriptionConnectionPoolSize());
        this.setMasterConnectionMinimumIdleSize(config.getMasterConnectionMinimumIdleSize());
        this.setSlaveConnectionMinimumIdleSize(config.getSlaveConnectionMinimumIdleSize());
        this.setSubscriptionConnectionMinimumIdleSize(config.getSubscriptionConnectionMinimumIdleSize());
        this.setReadMode(config.getReadMode());
        this.setSubscriptionMode(config.getSubscriptionMode());
        this.setDnsMonitoringInterval(config.getDnsMonitoringInterval());
        this.setFailedSlaveReconnectionInterval(config.getFailedSlaveReconnectionInterval());
        this.setFailedSlaveNodeDetector(config.getFailedSlaveNodeDetector());
    }
    
    public T setSlaveConnectionPoolSize(final int slaveConnectionPoolSize) {
        this.slaveConnectionPoolSize = slaveConnectionPoolSize;
        return (T)this;
    }
    
    public int getSlaveConnectionPoolSize() {
        return this.slaveConnectionPoolSize;
    }
    
    public T setFailedSlaveReconnectionInterval(final int failedSlavesReconnectionTimeout) {
        this.failedSlaveReconnectionInterval = failedSlavesReconnectionTimeout;
        return (T)this;
    }
    
    public int getFailedSlaveReconnectionInterval() {
        return this.failedSlaveReconnectionInterval;
    }
    
    @Deprecated
    public T setFailedSlaveCheckInterval(final int slaveFailsInterval) {
        BaseMasterSlaveServersConfig.log.error("failedSlaveCheckInterval setting is deprecated and will be removed in future releases. Use failedSlaveNodeDetector setting instead");
        this.failedSlaveCheckInterval = slaveFailsInterval;
        this.failedSlaveNodeDetector = new FailedConnectionDetector(slaveFailsInterval);
        return (T)this;
    }
    
    @Deprecated
    public int getFailedSlaveCheckInterval() {
        return this.failedSlaveCheckInterval;
    }
    
    public T setMasterConnectionPoolSize(final int masterConnectionPoolSize) {
        this.masterConnectionPoolSize = masterConnectionPoolSize;
        return (T)this;
    }
    
    public int getMasterConnectionPoolSize() {
        return this.masterConnectionPoolSize;
    }
    
    public T setLoadBalancer(final LoadBalancer loadBalancer) {
        this.loadBalancer = loadBalancer;
        return (T)this;
    }
    
    public LoadBalancer getLoadBalancer() {
        return this.loadBalancer;
    }
    
    public T setSubscriptionConnectionPoolSize(final int subscriptionConnectionPoolSize) {
        this.subscriptionConnectionPoolSize = subscriptionConnectionPoolSize;
        return (T)this;
    }
    
    public int getSubscriptionConnectionPoolSize() {
        return this.subscriptionConnectionPoolSize;
    }
    
    public T setSlaveConnectionMinimumIdleSize(final int slaveConnectionMinimumIdleSize) {
        this.slaveConnectionMinimumIdleSize = slaveConnectionMinimumIdleSize;
        return (T)this;
    }
    
    public int getSlaveConnectionMinimumIdleSize() {
        return this.slaveConnectionMinimumIdleSize;
    }
    
    public T setMasterConnectionMinimumIdleSize(final int masterConnectionMinimumIdleSize) {
        this.masterConnectionMinimumIdleSize = masterConnectionMinimumIdleSize;
        return (T)this;
    }
    
    public int getMasterConnectionMinimumIdleSize() {
        return this.masterConnectionMinimumIdleSize;
    }
    
    public T setSubscriptionConnectionMinimumIdleSize(final int subscriptionConnectionMinimumIdleSize) {
        this.subscriptionConnectionMinimumIdleSize = subscriptionConnectionMinimumIdleSize;
        return (T)this;
    }
    
    public int getSubscriptionConnectionMinimumIdleSize() {
        return this.subscriptionConnectionMinimumIdleSize;
    }
    
    public T setReadMode(final ReadMode readMode) {
        this.readMode = readMode;
        return (T)this;
    }
    
    public ReadMode getReadMode() {
        return this.readMode;
    }
    
    public boolean isSlaveNotUsed() {
        return this.getReadMode() == ReadMode.MASTER && this.getSubscriptionMode() == SubscriptionMode.MASTER;
    }
    
    public T setSubscriptionMode(final SubscriptionMode subscriptionMode) {
        this.subscriptionMode = subscriptionMode;
        return (T)this;
    }
    
    public SubscriptionMode getSubscriptionMode() {
        return this.subscriptionMode;
    }
    
    public T setDnsMonitoringInterval(final long dnsMonitoringInterval) {
        this.dnsMonitoringInterval = dnsMonitoringInterval;
        return (T)this;
    }
    
    public long getDnsMonitoringInterval() {
        return this.dnsMonitoringInterval;
    }
    
    public T setFailedSlaveNodeDetector(final FailedNodeDetector failedNodeDetector) {
        this.failedSlaveNodeDetector = failedNodeDetector;
        return (T)this;
    }
    
    public FailedNodeDetector getFailedSlaveNodeDetector() {
        return this.failedSlaveNodeDetector;
    }
}
