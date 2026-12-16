// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.AsyncSemaphore;
import java.util.stream.Stream;
import io.netty.util.concurrent.Future;
import java.util.ArrayList;
import io.netty.channel.ChannelFuture;
import java.util.Iterator;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import io.netty.channel.EventLoopGroup;
import io.netty.util.concurrent.ScheduledFuture;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;

public class IdleConnectionWatcher
{
    private final Logger log;
    private final Map<ClientConnectionsEntry, List<Entry>> entries;
    private final ScheduledFuture<?> monitorFuture;
    
    public IdleConnectionWatcher(final EventLoopGroup group, final MasterSlaveServersConfig config) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.entries = new ConcurrentHashMap<ClientConnectionsEntry, List<Entry>>();
        this.monitorFuture = (ScheduledFuture<?>)group.scheduleWithFixedDelay(() -> {
            final long currTime = System.nanoTime();
            this.entries.values().stream().flatMap(m -> m.stream()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Entry entry = iterator.next();
                if (!this.validateAmount(entry)) {
                    continue;
                }
                else {
                    entry.connections.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final RedisConnection c = iterator2.next();
                        final long timeInPool = TimeUnit.NANOSECONDS.toMillis(currTime - c.getLastUsageTime());
                        if (c instanceof RedisPubSubConnection) {
                            if (((RedisPubSubConnection)c).getChannels().isEmpty() && ((RedisPubSubConnection)c).getPatternChannels().isEmpty()) {
                                if (!((RedisPubSubConnection)c).getShardedChannels().isEmpty()) {
                                    continue;
                                }
                            }
                            else {
                                continue;
                            }
                        }
                        if (timeInPool > config.getIdleConnectionTimeout() && this.validateAmount(entry) && entry.holder.remove(c)) {
                            final ChannelFuture future = c.closeIdleAsync();
                            future.addListener((GenericFutureListener)(f -> this.log.debug("Connection {} has been closed due to idle timeout. Not used for {} ms", (Object)c.getChannel(), (Object)timeInPool)));
                        }
                    }
                }
            }
        }, (long)config.getIdleConnectionTimeout(), (long)config.getIdleConnectionTimeout(), TimeUnit.MILLISECONDS);
    }
    
    private boolean validateAmount(final Entry entry) {
        return entry.maximumAmount - entry.freeConnectionsCounter.getCounter() + entry.connections.size() > entry.minimumAmount;
    }
    
    public void remove(final ClientConnectionsEntry entry) {
        this.entries.remove(entry);
    }
    
    public void add(final ClientConnectionsEntry entry, final int minimumAmount, final int maximumAmount, final ConnectionsHolder<? extends RedisConnection> holder) {
        final List<Entry> list = this.entries.computeIfAbsent(entry, k -> new ArrayList(2));
        list.add(new Entry(minimumAmount, maximumAmount, holder));
    }
    
    public void stop() {
        if (this.monitorFuture != null) {
            this.monitorFuture.cancel(true);
        }
    }
    
    public static class Entry
    {
        private final int minimumAmount;
        private final int maximumAmount;
        private final ConnectionsHolder<? extends RedisConnection> holder;
        private final AsyncSemaphore freeConnectionsCounter;
        private final Collection<? extends RedisConnection> connections;
        
        public Entry(final int minimumAmount, final int maximumAmount, final ConnectionsHolder<? extends RedisConnection> holder) {
            this.minimumAmount = minimumAmount;
            this.maximumAmount = maximumAmount;
            this.connections = holder.getFreeConnections();
            this.freeConnectionsCounter = holder.getFreeConnectionsCounter();
            this.holder = holder;
        }
    }
}
