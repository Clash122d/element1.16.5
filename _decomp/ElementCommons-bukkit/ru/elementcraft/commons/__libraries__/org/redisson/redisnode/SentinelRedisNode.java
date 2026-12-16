// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.redisnode;

import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.RedisURIDecoder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisNode;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Map;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSentinelAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSentinel;

public class SentinelRedisNode implements RedisSentinel, RedisSentinelAsync
{
    private final RedisClient client;
    private final CommandAsyncExecutor commandAsyncService;
    
    public SentinelRedisNode(final RedisClient client, final CommandAsyncExecutor commandAsyncService) {
        this.client = client;
        this.commandAsyncService = commandAsyncService;
    }
    
    public RedisClient getClient() {
        return this.client;
    }
    
    @Override
    public InetSocketAddress getAddr() {
        return this.client.getAddr();
    }
    
    @Override
    public Map<String, String> getMemoryStatistics() {
        return this.getMemoryStatisticsAsync().toCompletableFuture().join();
    }
    
    @Override
    public RFuture<Map<String, String>> getMemoryStatisticsAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.MEMORY_STATS, new Object[0]);
    }
    
    @Override
    public RFuture<Boolean> pingAsync() {
        return this.pingAsync(1L, TimeUnit.SECONDS);
    }
    
    @Override
    public RFuture<Boolean> pingAsync(final long timeout, final TimeUnit timeUnit) {
        return this.executeAsync(false, null, timeUnit.toMillis(timeout), RedisCommands.PING_BOOL, new Object[0]);
    }
    
    @Override
    public boolean ping() {
        return this.pingAsync().toCompletableFuture().join();
    }
    
    @Override
    public boolean ping(final long timeout, final TimeUnit timeUnit) {
        return this.pingAsync(timeout, timeUnit).toCompletableFuture().join();
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.client == null) ? 0 : this.client.getAddr().hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final SentinelRedisNode other = (SentinelRedisNode)obj;
        if (this.client == null) {
            if (other.client != null) {
                return false;
            }
        }
        else if (!this.client.getAddr().equals(other.client.getAddr())) {
            return false;
        }
        return true;
    }
    
    private <T> RFuture<T> executeAsync(final T defaultValue, final Codec codec, final long timeout, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<RedisConnection> connectionFuture = this.client.connectAsync().toCompletableFuture();
        final CompletableFuture<Object> f = connectionFuture.thenCompose(connection -> connection.async(timeout, codec, (RedisCommand<Object>)command, params)).handle((r, e) -> {
            if (connectionFuture.isDone() && !connectionFuture.isCompletedExceptionally()) {
                connectionFuture.getNow(null).closeAsync();
            }
            if (e != null) {
                if (defaultValue != null) {
                    return defaultValue;
                }
                else {
                    throw new CompletionException(e);
                }
            }
            else {
                return r;
            }
        });
        return new CompletableFutureWrapper<T>((CompletionStage<T>)f);
    }
    
    @Override
    public RFuture<Time> timeAsync() {
        return this.executeAsync(null, LongCodec.INSTANCE, -1L, RedisCommands.TIME, new Object[0]);
    }
    
    @Override
    public Time time() {
        return this.timeAsync().toCompletableFuture().join();
    }
    
    @Override
    public String toString() {
        return this.getClass().toString() + " [client=" + this.client + "]";
    }
    
    @Override
    public Map<String, String> info(final RedisNode.InfoSection section) {
        return this.infoAsync(section).toCompletableFuture().join();
    }
    
    @Override
    public RFuture<Map<String, String>> infoAsync(final RedisNode.InfoSection section) {
        if (section == RedisNode.InfoSection.ALL) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_ALL, new Object[0]);
        }
        if (section == RedisNode.InfoSection.DEFAULT) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_DEFAULT, new Object[0]);
        }
        if (section == RedisNode.InfoSection.SERVER) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_SERVER, new Object[0]);
        }
        if (section == RedisNode.InfoSection.CLIENTS) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_CLIENTS, new Object[0]);
        }
        if (section == RedisNode.InfoSection.MEMORY) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_MEMORY, new Object[0]);
        }
        if (section == RedisNode.InfoSection.PERSISTENCE) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_PERSISTENCE, new Object[0]);
        }
        if (section == RedisNode.InfoSection.STATS) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_STATS, new Object[0]);
        }
        if (section == RedisNode.InfoSection.REPLICATION) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_REPLICATION, new Object[0]);
        }
        if (section == RedisNode.InfoSection.CPU) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_CPU, new Object[0]);
        }
        if (section == RedisNode.InfoSection.COMMANDSTATS) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_COMMANDSTATS, new Object[0]);
        }
        if (section == RedisNode.InfoSection.CLUSTER) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_CLUSTER, new Object[0]);
        }
        if (section == RedisNode.InfoSection.KEYSPACE) {
            return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.INFO_KEYSPACE, new Object[0]);
        }
        throw new IllegalStateException();
    }
    
    @Override
    public RedisURI getMasterAddr(final String masterName) {
        return this.commandAsyncService.get(this.getMasterAddrAsync(masterName));
    }
    
    @Override
    public List<Map<String, String>> getSentinels(final String masterName) {
        return this.commandAsyncService.get(this.getSentinelsAsync(masterName));
    }
    
    @Override
    public List<Map<String, String>> getMasters() {
        return this.commandAsyncService.get(this.getMastersAsync());
    }
    
    @Override
    public List<Map<String, String>> getSlaves(final String masterName) {
        return this.commandAsyncService.get(this.getSlavesAsync(masterName));
    }
    
    @Override
    public Map<String, String> getMaster(final String masterName) {
        return this.commandAsyncService.get(this.getMasterAsync(masterName));
    }
    
    @Override
    public void failover(final String masterName) {
        this.commandAsyncService.get(this.failoverAsync(masterName));
    }
    
    @Override
    public RFuture<RedisURI> getMasterAddrAsync(final String masterName) {
        final RedisStrictCommand<RedisURI> masterHostCommand = new RedisStrictCommand<RedisURI>("SENTINEL", "GET-MASTER-ADDR-BY-NAME", new RedisURIDecoder(this.client.getConfig().getAddress().getScheme()));
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, masterHostCommand, masterName);
    }
    
    @Override
    public RFuture<List<Map<String, String>>> getSentinelsAsync(final String masterName) {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.SENTINEL_SENTINELS, masterName);
    }
    
    @Override
    public RFuture<List<Map<String, String>>> getMastersAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.SENTINEL_MASTERS, new Object[0]);
    }
    
    @Override
    public RFuture<List<Map<String, String>>> getSlavesAsync(final String masterName) {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.SENTINEL_SLAVES, masterName);
    }
    
    @Override
    public RFuture<Map<String, String>> getMasterAsync(final String masterName) {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.SENTINEL_MASTER, masterName);
    }
    
    @Override
    public RFuture<Void> failoverAsync(final String masterName) {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.SENTINEL_FAILOVER, masterName);
    }
    
    @Override
    public Map<String, String> getConfig(final String parameter) {
        return this.getConfigAsync(parameter).toCompletableFuture().join();
    }
    
    @Override
    public void setConfig(final String parameter, final String value) {
        this.setConfigAsync(parameter, value).toCompletableFuture().join();
    }
    
    @Override
    public RFuture<Map<String, String>> getConfigAsync(final String parameter) {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.CONFIG_GET_MAP, parameter);
    }
    
    @Override
    public RFuture<Void> setConfigAsync(final String parameter, final String value) {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.CONFIG_SET, parameter, value);
    }
    
    @Override
    public void bgSave() {
        this.commandAsyncService.get(this.bgSaveAsync());
    }
    
    @Override
    public void scheduleBgSave() {
        this.commandAsyncService.get(this.scheduleBgSaveAsync());
    }
    
    @Override
    public void save() {
        this.commandAsyncService.get(this.saveAsync());
    }
    
    @Override
    public Instant getLastSaveTime() {
        return this.commandAsyncService.get(this.getLastSaveTimeAsync());
    }
    
    @Override
    public RFuture<Void> bgSaveAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.BGSAVE, new Object[0]);
    }
    
    @Override
    public RFuture<Void> scheduleBgSaveAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.BGSAVE, "SCHEDULE");
    }
    
    @Override
    public RFuture<Void> saveAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.SAVE, new Object[0]);
    }
    
    @Override
    public RFuture<Instant> getLastSaveTimeAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.LASTSAVE_INSTANT, new Object[0]);
    }
    
    @Override
    public void bgRewriteAOF() {
        this.commandAsyncService.get(this.bgRewriteAOFAsync());
    }
    
    @Override
    public RFuture<Void> bgRewriteAOFAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.BGREWRITEAOF, new Object[0]);
    }
    
    @Override
    public long size() {
        return this.commandAsyncService.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        return this.executeAsync(null, StringCodec.INSTANCE, -1L, RedisCommands.DBSIZE, new Object[0]);
    }
}
