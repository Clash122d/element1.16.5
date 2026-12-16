// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.config.SubscriptionMode;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReadMode;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseMasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SingleServerConfig;

public class SingleConnectionManager extends MasterSlaveConnectionManager
{
    SingleConnectionManager(final SingleServerConfig cfg, final Config configCopy) {
        super(create(cfg), configCopy);
    }
    
    private static MasterSlaveServersConfig create(final SingleServerConfig cfg) {
        final MasterSlaveServersConfig newconfig = new MasterSlaveServersConfig();
        newconfig.setPingConnectionInterval(cfg.getPingConnectionInterval());
        newconfig.setSslProvider(cfg.getSslProvider());
        newconfig.setSslKeystoreType(cfg.getSslKeystoreType());
        newconfig.setSslTruststore(cfg.getSslTruststore());
        newconfig.setSslTruststorePassword(cfg.getSslTruststorePassword());
        newconfig.setSslKeystore(cfg.getSslKeystore());
        newconfig.setSslKeystorePassword(cfg.getSslKeystorePassword());
        newconfig.setSslProtocols(cfg.getSslProtocols());
        newconfig.setSslCiphers(cfg.getSslCiphers());
        newconfig.setSslKeyManagerFactory(cfg.getSslKeyManagerFactory());
        newconfig.setSslTrustManagerFactory(cfg.getSslTrustManagerFactory());
        newconfig.setRetryAttempts(cfg.getRetryAttempts());
        newconfig.setRetryInterval(cfg.getRetryInterval());
        newconfig.setTimeout(cfg.getTimeout());
        newconfig.setPassword(cfg.getPassword());
        newconfig.setUsername(cfg.getUsername());
        newconfig.setDatabase(cfg.getDatabase());
        newconfig.setClientName(cfg.getClientName());
        newconfig.setMasterAddress(cfg.getAddress());
        newconfig.setMasterConnectionPoolSize(cfg.getConnectionPoolSize());
        newconfig.setSubscriptionsPerConnection(cfg.getSubscriptionsPerConnection());
        newconfig.setSubscriptionConnectionPoolSize(cfg.getSubscriptionConnectionPoolSize());
        newconfig.setConnectTimeout(cfg.getConnectTimeout());
        newconfig.setIdleConnectionTimeout(cfg.getIdleConnectionTimeout());
        newconfig.setDnsMonitoringInterval(cfg.getDnsMonitoringInterval());
        newconfig.setMasterConnectionMinimumIdleSize(cfg.getConnectionMinimumIdleSize());
        newconfig.setSubscriptionConnectionMinimumIdleSize(cfg.getSubscriptionConnectionMinimumIdleSize());
        newconfig.setReadMode(ReadMode.MASTER);
        newconfig.setSubscriptionMode(SubscriptionMode.MASTER);
        newconfig.setKeepAlive(cfg.isKeepAlive());
        newconfig.setTcpKeepAliveCount(cfg.getTcpKeepAliveCount());
        newconfig.setTcpKeepAliveIdle(cfg.getTcpKeepAliveIdle());
        newconfig.setTcpKeepAliveInterval(cfg.getTcpKeepAliveInterval());
        newconfig.setTcpUserTimeout(cfg.getTcpUserTimeout());
        newconfig.setTcpNoDelay(cfg.isTcpNoDelay());
        newconfig.setNameMapper(cfg.getNameMapper());
        newconfig.setCredentialsResolver(cfg.getCredentialsResolver());
        newconfig.setCommandMapper(cfg.getCommandMapper());
        newconfig.setSslVerificationMode(cfg.getSslVerificationMode());
        newconfig.setSubscriptionTimeout(cfg.getSubscriptionTimeout());
        return newconfig;
    }
}
