// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.redisnode;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTimeoutException;
import io.netty.util.Timeout;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.stream.IntStream;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.cluster.ClusterSlotRange;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.SetSlotCommand;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.net.InetSocketAddress;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSlaveAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisMasterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisClusterSlaveAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisClusterMasterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSlave;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisMaster;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisClusterSlave;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisClusterMaster;

public class RedisNode implements RedisClusterMaster, RedisClusterSlave, RedisMaster, RedisSlave, RedisClusterMasterAsync, RedisClusterSlaveAsync, RedisMasterAsync, RedisSlaveAsync
{
    final RedisClient client;
    final CommandAsyncExecutor commandExecutor;
    private final NodeType type;
    
    public RedisNode(final RedisClient client, final CommandAsyncExecutor commandExecutor, final NodeType type) {
        this.client = client;
        this.commandExecutor = commandExecutor;
        this.type = type;
    }
    
    public RedisClient getClient() {
        return this.client;
    }
    
    @Override
    public InetSocketAddress getAddr() {
        return this.client.getAddr();
    }
    
    @Override
    public RFuture<Boolean> pingAsync() {
        return this.pingAsync(1L, TimeUnit.SECONDS);
    }
    
    @Override
    public RFuture<Boolean> pingAsync(final long timeout, final TimeUnit timeUnit) {
        final RFuture<Boolean> f = this.commandExecutor.readAsync(this.client, null, RedisCommands.PING_BOOL, new Object[0]);
        final CompletionStage<Boolean> s = f.exceptionally(e -> false);
        this.commandExecutor.getServiceManager().newTimeout(t -> {
            final RedisTimeoutException ex = new RedisTimeoutException("Command execution timeout (" + timeUnit.toMillis(timeout) + "ms) for command: PING, Redis client: " + this.client);
            s.toCompletableFuture().completeExceptionally(ex);
        }, timeout, timeUnit);
        return new CompletableFutureWrapper<Boolean>(s);
    }
    
    @Override
    public boolean ping() {
        return this.commandExecutor.get(this.pingAsync());
    }
    
    @Override
    public boolean ping(final long timeout, final TimeUnit timeUnit) {
        return this.commandExecutor.get(this.pingAsync(timeout, timeUnit));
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
        final RedisNode other = (RedisNode)obj;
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
    
    @Override
    public RFuture<Time> timeAsync() {
        return this.commandExecutor.readAsync(this.client, LongCodec.INSTANCE, RedisCommands.TIME, new Object[0]);
    }
    
    @Override
    public Time time() {
        return this.commandExecutor.get(this.timeAsync());
    }
    
    @Override
    public String toString() {
        return "RedisClientEntry [client=" + this.client + ", type=" + this.type + "]";
    }
    
    @Override
    public RFuture<Map<String, String>> clusterInfoAsync() {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_INFO, new Object[0]);
    }
    
    @Override
    public Map<String, String> clusterInfo() {
        return this.commandExecutor.get(this.clusterInfoAsync());
    }
    
    @Override
    public String clusterId() {
        return this.commandExecutor.get(this.clusterIdAsync());
    }
    
    @Override
    public void clusterAddSlots(final int... slots) {
        this.commandExecutor.get(this.clusterAddSlotsAsync(slots));
    }
    
    @Override
    public void clusterReplicate(final String nodeId) {
        this.commandExecutor.get(this.clusterReplicateAsync(nodeId));
    }
    
    @Override
    public void clusterForget(final String nodeId) {
        this.commandExecutor.get(this.clusterForgetAsync(nodeId));
    }
    
    @Override
    public void clusterDeleteSlots(final int... slots) {
        this.commandExecutor.get(this.clusterDeleteSlotsAsync(slots));
    }
    
    @Override
    public long clusterCountKeysInSlot(final int slot) {
        return this.commandExecutor.get(this.clusterCountKeysInSlotAsync(slot));
    }
    
    @Override
    public List<String> clusterGetKeysInSlot(final int slot, final int count) {
        return this.commandExecutor.get(this.clusterGetKeysInSlotAsync(slot, count));
    }
    
    @Override
    public void clusterSetSlot(final int slot, final SetSlotCommand command) {
        this.commandExecutor.get(this.clusterSetSlotAsync(slot, command));
    }
    
    @Override
    public void clusterSetSlot(final int slot, final SetSlotCommand command, final String nodeId) {
        this.commandExecutor.get(this.clusterSetSlotAsync(slot, command, nodeId));
    }
    
    @Override
    public void clusterMeet(final String address) {
        this.commandExecutor.get(this.clusterMeetAsync(address));
    }
    
    @Override
    public long clusterCountFailureReports(final String nodeId) {
        return this.commandExecutor.get(this.clusterCountFailureReportsAsync(nodeId));
    }
    
    @Override
    public void clusterFlushSlots() {
        this.commandExecutor.get(this.clusterFlushSlotsAsync());
    }
    
    @Override
    public Map<ClusterSlotRange, Set<String>> clusterSlots() {
        return this.commandExecutor.get(this.clusterSlotsAsync());
    }
    
    @Override
    public Map<String, String> info(final InfoSection section) {
        return this.commandExecutor.get(this.infoAsync(section));
    }
    
    @Override
    public Map<String, String> getMemoryStatistics() {
        return this.commandExecutor.get(this.getMemoryStatisticsAsync());
    }
    
    @Override
    public RFuture<Map<String, String>> getMemoryStatisticsAsync() {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.MEMORY_STATS, new Object[0]);
    }
    
    @Override
    public RFuture<String> clusterIdAsync() {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_MYID, new Object[0]);
    }
    
    @Override
    public RFuture<Void> clusterAddSlotsAsync(final int... slots) {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_ADDSLOTS, IntStream.of(slots).boxed().toArray());
    }
    
    @Override
    public RFuture<Void> clusterReplicateAsync(final String nodeId) {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_REPLICATE, nodeId);
    }
    
    @Override
    public RFuture<Void> clusterForgetAsync(final String nodeId) {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_FORGET, nodeId);
    }
    
    @Override
    public RFuture<Void> clusterDeleteSlotsAsync(final int... slots) {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_DELSLOTS, IntStream.of(slots).boxed().toArray());
    }
    
    @Override
    public RFuture<Long> clusterCountKeysInSlotAsync(final int slot) {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_COUNTKEYSINSLOT, slot);
    }
    
    @Override
    public RFuture<List<String>> clusterGetKeysInSlotAsync(final int slot, final int count) {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_GETKEYSINSLOT, slot, count);
    }
    
    @Override
    public RFuture<Void> clusterSetSlotAsync(final int slot, final SetSlotCommand command) {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_SETSLOT, slot, command);
    }
    
    @Override
    public RFuture<Void> clusterSetSlotAsync(final int slot, final SetSlotCommand command, final String nodeId) {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_SETSLOT, slot, command, nodeId);
    }
    
    @Override
    public RFuture<Void> clusterMeetAsync(final String address) {
        final RedisURI uri = new RedisURI(address);
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_MEET, uri.getHost(), uri.getPort());
    }
    
    @Override
    public RFuture<Long> clusterCountFailureReportsAsync(final String nodeId) {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_COUNTFAILUREREPORTS, nodeId);
    }
    
    @Override
    public RFuture<Void> clusterFlushSlotsAsync() {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_FLUSHSLOTS, new Object[0]);
    }
    
    @Override
    public RFuture<Map<ClusterSlotRange, Set<String>>> clusterSlotsAsync() {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_SLOTS, new Object[0]);
    }
    
    @Override
    public RFuture<Map<String, String>> infoAsync(final InfoSection section) {
        if (section == InfoSection.ALL) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_ALL, new Object[0]);
        }
        if (section == InfoSection.DEFAULT) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_DEFAULT, new Object[0]);
        }
        if (section == InfoSection.SERVER) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_SERVER, new Object[0]);
        }
        if (section == InfoSection.CLIENTS) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_CLIENTS, new Object[0]);
        }
        if (section == InfoSection.MEMORY) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_MEMORY, new Object[0]);
        }
        if (section == InfoSection.PERSISTENCE) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_PERSISTENCE, new Object[0]);
        }
        if (section == InfoSection.STATS) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_STATS, new Object[0]);
        }
        if (section == InfoSection.REPLICATION) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_REPLICATION, new Object[0]);
        }
        if (section == InfoSection.CPU) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_CPU, new Object[0]);
        }
        if (section == InfoSection.COMMANDSTATS) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_COMMANDSTATS, new Object[0]);
        }
        if (section == InfoSection.CLUSTER) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_CLUSTER, new Object[0]);
        }
        if (section == InfoSection.KEYSPACE) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_KEYSPACE, new Object[0]);
        }
        throw new IllegalStateException();
    }
    
    @Override
    public Map<String, String> getConfig(final String parameter) {
        return this.commandExecutor.get(this.getConfigAsync(parameter));
    }
    
    @Override
    public void setConfig(final String parameter, final String value) {
        this.commandExecutor.get(this.setConfigAsync(parameter, value));
    }
    
    @Override
    public RFuture<Map<String, String>> getConfigAsync(final String parameter) {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CONFIG_GET_MAP, parameter);
    }
    
    @Override
    public RFuture<Void> setConfigAsync(final String parameter, final String value) {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.CONFIG_SET, parameter, value);
    }
    
    @Override
    public void bgSave() {
        this.commandExecutor.get(this.bgSaveAsync());
    }
    
    @Override
    public void scheduleBgSave() {
        this.commandExecutor.get(this.scheduleBgSaveAsync());
    }
    
    @Override
    public void save() {
        this.commandExecutor.get(this.saveAsync());
    }
    
    @Override
    public Instant getLastSaveTime() {
        return this.commandExecutor.get(this.getLastSaveTimeAsync());
    }
    
    @Override
    public RFuture<Void> bgSaveAsync() {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.BGSAVE, new Object[0]);
    }
    
    @Override
    public RFuture<Void> scheduleBgSaveAsync() {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.BGSAVE, "SCHEDULE");
    }
    
    @Override
    public RFuture<Void> saveAsync() {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.SAVE, new Object[0]);
    }
    
    @Override
    public RFuture<Instant> getLastSaveTimeAsync() {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.LASTSAVE_INSTANT, new Object[0]);
    }
    
    @Override
    public void bgRewriteAOF() {
        this.commandExecutor.get(this.bgRewriteAOFAsync());
    }
    
    @Override
    public RFuture<Void> bgRewriteAOFAsync() {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.BGREWRITEAOF, new Object[0]);
    }
    
    @Override
    public long size() {
        return this.commandExecutor.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        return this.commandExecutor.writeAsync(this.client, StringCodec.INSTANCE, RedisCommands.DBSIZE, new Object[0]);
    }
}
