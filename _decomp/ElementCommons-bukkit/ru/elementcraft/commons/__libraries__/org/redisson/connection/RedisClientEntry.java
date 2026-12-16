// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisTimeoutException;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Node;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Time;
import java.util.concurrent.CompletableFuture;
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
import ru.elementcraft.commons.__libraries__.org.redisson.api.ClusterNode;

public class RedisClientEntry implements ClusterNode
{
    private final RedisClient client;
    private final CommandAsyncExecutor commandExecutor;
    private final NodeType type;
    
    public RedisClientEntry(final RedisClient client, final CommandAsyncExecutor commandExecutor, final NodeType type) {
        this.client = client;
        this.commandExecutor = commandExecutor;
        this.type = type;
    }
    
    @Override
    public NodeType getType() {
        return this.type;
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
        final CompletableFuture<Boolean> s = f.toCompletableFuture().handle((res, e) -> {
            if (e != null) {
                return Boolean.valueOf(false);
            }
            else {
                return res;
            }
        });
        this.commandExecutor.getServiceManager().newTimeout(t -> {
            final RedisTimeoutException ex = new RedisTimeoutException("Command execution timeout for command: PING, Redis client: " + this.client);
            s.completeExceptionally(ex);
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
        final RedisClientEntry other = (RedisClientEntry)obj;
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
    public RFuture<Map<String, String>> clusterInfoAsync() {
        return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.CLUSTER_INFO, new Object[0]);
    }
    
    @Override
    public Map<String, String> clusterInfo() {
        return this.commandExecutor.get(this.clusterInfoAsync());
    }
    
    @Override
    public Map<String, String> info(final Node.InfoSection section) {
        return this.commandExecutor.get(this.infoAsync(section));
    }
    
    @Override
    public RFuture<Map<String, String>> infoAsync(final Node.InfoSection section) {
        if (section == Node.InfoSection.ALL) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_ALL, new Object[0]);
        }
        if (section == Node.InfoSection.DEFAULT) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_DEFAULT, new Object[0]);
        }
        if (section == Node.InfoSection.SERVER) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_SERVER, new Object[0]);
        }
        if (section == Node.InfoSection.CLIENTS) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_CLIENTS, new Object[0]);
        }
        if (section == Node.InfoSection.MEMORY) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_MEMORY, new Object[0]);
        }
        if (section == Node.InfoSection.PERSISTENCE) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_PERSISTENCE, new Object[0]);
        }
        if (section == Node.InfoSection.STATS) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_STATS, new Object[0]);
        }
        if (section == Node.InfoSection.REPLICATION) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_REPLICATION, new Object[0]);
        }
        if (section == Node.InfoSection.CPU) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_CPU, new Object[0]);
        }
        if (section == Node.InfoSection.COMMANDSTATS) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_COMMANDSTATS, new Object[0]);
        }
        if (section == Node.InfoSection.CLUSTER) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_CLUSTER, new Object[0]);
        }
        if (section == Node.InfoSection.KEYSPACE) {
            return this.commandExecutor.readAsync(this.client, StringCodec.INSTANCE, RedisCommands.INFO_KEYSPACE, new Object[0]);
        }
        throw new IllegalStateException();
    }
    
    @Override
    public String toString() {
        return "RedisClientEntry [client=" + this.client + ", type=" + this.type + "]";
    }
}
