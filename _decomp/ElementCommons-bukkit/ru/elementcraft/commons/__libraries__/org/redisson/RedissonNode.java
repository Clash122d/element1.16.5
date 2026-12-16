// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScheduledExecutorService;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.WorkerOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.redisson.config.RedissonNodeFileConfig;
import java.io.File;
import io.netty.buffer.ByteBufUtil;
import java.util.concurrent.ThreadLocalRandom;
import java.util.HashSet;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.config.RedissonNodeConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RExecutorService;
import java.util.Set;
import org.slf4j.Logger;

public final class RedissonNode
{
    private static final Logger log;
    private final Set<RExecutorService> executors;
    private final boolean hasRedissonInstance;
    private RedissonClient redisson;
    private final RedissonNodeConfig config;
    private final String id;
    private InetSocketAddress remoteAddress;
    private InetSocketAddress localAddress;
    
    private RedissonNode(final RedissonNodeConfig config, final RedissonClient redisson) {
        this.executors = new HashSet<RExecutorService>();
        this.config = new RedissonNodeConfig(config);
        this.id = this.generateId();
        this.redisson = redisson;
        this.hasRedissonInstance = (redisson == null);
    }
    
    public RedissonClient getRedisson() {
        return this.redisson;
    }
    
    @Deprecated
    public InetSocketAddress getLocalAddress() {
        return this.localAddress;
    }
    
    @Deprecated
    public InetSocketAddress getRemoteAddress() {
        return this.remoteAddress;
    }
    
    public String getId() {
        return this.id;
    }
    
    private String generateId() {
        final byte[] id = new byte[8];
        ThreadLocalRandom.current().nextBytes(id);
        return ByteBufUtil.hexDump(id);
    }
    
    public static void main(final String[] args) {
        if (args.length == 0) {
            throw new IllegalArgumentException("Config file not defined");
        }
        final String configPath = args[0];
        RedissonNodeFileConfig config = null;
        try {
            config = RedissonNodeFileConfig.fromYAML(new File(configPath));
        }
        catch (final IOException e) {
            try {
                config = RedissonNodeFileConfig.fromJSON(new File(configPath));
            }
            catch (final IOException e2) {
                e2.addSuppressed(e);
                throw new IllegalArgumentException("Can't parse config " + configPath, e2);
            }
        }
        final RedissonNode node = create(config);
        node.start();
        Runtime.getRuntime().addShutdownHook(new Thread() {
            @Override
            public void run() {
                node.shutdown();
            }
        });
    }
    
    public void shutdown() {
        if (this.hasRedissonInstance) {
            try {
                for (final RExecutorService executor : this.executors) {
                    executor.shutdown();
                }
            }
            catch (final Exception ex) {}
            this.redisson.shutdown(0L, 15L, TimeUnit.SECONDS);
            RedissonNode.log.info("Redisson node has been shutdown successfully");
        }
    }
    
    public void start() {
        if (this.hasRedissonInstance) {
            this.redisson = Redisson.create(this.config);
        }
        this.retrieveAddresses();
        if (this.config.getRedissonNodeInitializer() != null) {
            this.config.getRedissonNodeInitializer().onStartup(this);
        }
        int mapReduceWorkers = this.config.getMapReduceWorkers();
        if (mapReduceWorkers != -1) {
            if (mapReduceWorkers == 0) {
                mapReduceWorkers = Runtime.getRuntime().availableProcessors();
            }
            final WorkerOptions options = WorkerOptions.defaults().workers(mapReduceWorkers).beanFactory(this.config.getBeanFactory());
            final RScheduledExecutorService e = this.redisson.getExecutorService("redisson_mapreduce");
            e.registerWorkers(options);
            this.executors.add(e);
            RedissonNode.log.info("{} map reduce worker(s) registered", (Object)mapReduceWorkers);
        }
        for (final Map.Entry<String, Integer> entry : this.config.getExecutorServiceWorkers().entrySet()) {
            final String name = entry.getKey();
            final int workers = entry.getValue();
            final WorkerOptions options2 = WorkerOptions.defaults().workers(workers).beanFactory(this.config.getBeanFactory());
            final RScheduledExecutorService e2 = this.redisson.getExecutorService(name);
            e2.registerWorkers(options2);
            this.executors.add(e2);
            RedissonNode.log.info("{} worker(s) registered for ExecutorService with '{}' name", (Object)workers, (Object)name);
        }
        RedissonNode.log.info("Redisson node started!");
    }
    
    private void retrieveAddresses() {
        final ConnectionManager connectionManager = ((Redisson)this.redisson).getCommandExecutor().getConnectionManager();
        for (final MasterSlaveEntry entry : connectionManager.getEntrySet()) {
            final CompletionStage<RedisConnection> readFuture = entry.connectionReadOp(null, false);
            RedisConnection readConnection = null;
            try {
                readConnection = readFuture.toCompletableFuture().get(connectionManager.getServiceManager().getConfig().getConnectTimeout(), TimeUnit.MILLISECONDS);
            }
            catch (final InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            catch (final Exception ex) {}
            if (readConnection != null) {
                entry.releaseRead(readConnection);
                this.remoteAddress = (InetSocketAddress)readConnection.getChannel().remoteAddress();
                this.localAddress = (InetSocketAddress)readConnection.getChannel().localAddress();
                return;
            }
            final CompletionStage<RedisConnection> writeFuture = entry.connectionWriteOp(null);
            RedisConnection writeConnection = null;
            try {
                writeConnection = writeFuture.toCompletableFuture().get(connectionManager.getServiceManager().getConfig().getConnectTimeout(), TimeUnit.MILLISECONDS);
            }
            catch (final InterruptedException e2) {
                Thread.currentThread().interrupt();
            }
            catch (final Exception ex2) {}
            if (writeConnection != null) {
                entry.releaseWrite(writeConnection);
                this.remoteAddress = (InetSocketAddress)writeConnection.getChannel().remoteAddress();
                this.localAddress = (InetSocketAddress)writeConnection.getChannel().localAddress();
            }
        }
    }
    
    public static RedissonNode create(final RedissonNodeConfig config) {
        return create(config, null);
    }
    
    public static RedissonNode create(final RedissonNodeFileConfig config) {
        return create(new RedissonNodeConfig((Config)config), null);
    }
    
    public static RedissonNode create(final RedissonNodeConfig config, final RedissonClient redisson) {
        return new RedissonNode(config, redisson);
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonNode.class);
    }
}
