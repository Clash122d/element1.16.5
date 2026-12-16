// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import io.netty.util.Timeout;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.slf4j.LoggerFactory;
import java.util.stream.Collectors;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Collection;
import java.util.Map;
import java.util.function.Predicate;
import java.util.Iterator;
import java.util.Deque;
import io.netty.util.Attribute;
import io.netty.channel.ChannelId;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.DateUtils;
import io.netty.channel.Channel;
import java.util.concurrent.TimeUnit;
import io.netty.util.TimerTask;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHttpClientConfig;
import io.netty.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentHashMap;
import io.netty.util.AttributeKey;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPool;

public final class DefaultChannelPool implements ChannelPool
{
    private static final Logger LOGGER;
    private static final AttributeKey<ChannelCreation> CHANNEL_CREATION_ATTRIBUTE_KEY;
    private final ConcurrentHashMap<Object, ConcurrentLinkedDeque<IdleChannel>> partitions;
    private final AtomicBoolean isClosed;
    private final Timer nettyTimer;
    private final int connectionTtl;
    private final boolean connectionTtlEnabled;
    private final int maxIdleTime;
    private final boolean maxIdleTimeEnabled;
    private final long cleanerPeriod;
    private final PoolLeaseStrategy poolLeaseStrategy;
    
    public DefaultChannelPool(final AsyncHttpClientConfig config, final Timer hashedWheelTimer) {
        this(config.getPooledConnectionIdleTimeout(), config.getConnectionTtl(), hashedWheelTimer, config.getConnectionPoolCleanerPeriod());
    }
    
    public DefaultChannelPool(final int maxIdleTime, final int connectionTtl, final Timer nettyTimer, final int cleanerPeriod) {
        this(maxIdleTime, connectionTtl, PoolLeaseStrategy.LIFO, nettyTimer, cleanerPeriod);
    }
    
    public DefaultChannelPool(final int maxIdleTime, final int connectionTtl, final PoolLeaseStrategy poolLeaseStrategy, final Timer nettyTimer, final int cleanerPeriod) {
        this.partitions = new ConcurrentHashMap<Object, ConcurrentLinkedDeque<IdleChannel>>();
        this.isClosed = new AtomicBoolean(false);
        this.maxIdleTime = maxIdleTime;
        this.connectionTtl = connectionTtl;
        this.connectionTtlEnabled = (connectionTtl > 0);
        this.nettyTimer = nettyTimer;
        this.maxIdleTimeEnabled = (maxIdleTime > 0);
        this.poolLeaseStrategy = poolLeaseStrategy;
        this.cleanerPeriod = Math.min(cleanerPeriod, Math.min(this.connectionTtlEnabled ? connectionTtl : Integer.MAX_VALUE, this.maxIdleTimeEnabled ? maxIdleTime : Integer.MAX_VALUE));
        if (this.connectionTtlEnabled || this.maxIdleTimeEnabled) {
            this.scheduleNewIdleChannelDetector((TimerTask)new IdleChannelDetector());
        }
    }
    
    private void scheduleNewIdleChannelDetector(final TimerTask task) {
        this.nettyTimer.newTimeout(task, this.cleanerPeriod, TimeUnit.MILLISECONDS);
    }
    
    private boolean isTtlExpired(final Channel channel, final long now) {
        if (!this.connectionTtlEnabled) {
            return false;
        }
        final ChannelCreation creation = (ChannelCreation)channel.attr((AttributeKey)DefaultChannelPool.CHANNEL_CREATION_ATTRIBUTE_KEY).get();
        return creation != null && now - creation.creationTime >= this.connectionTtl;
    }
    
    @Override
    public boolean offer(final Channel channel, final Object partitionKey) {
        if (this.isClosed.get()) {
            return false;
        }
        final long now = DateUtils.unpreciseMillisTime();
        if (this.isTtlExpired(channel, now)) {
            return false;
        }
        final boolean offered = this.offer0(channel, partitionKey, now);
        if (this.connectionTtlEnabled && offered) {
            this.registerChannelCreation(channel, partitionKey, now);
        }
        return offered;
    }
    
    private boolean offer0(final Channel channel, final Object partitionKey, final long now) {
        ConcurrentLinkedDeque<IdleChannel> partition = this.partitions.get(partitionKey);
        if (partition == null) {
            partition = this.partitions.computeIfAbsent(partitionKey, pk -> new ConcurrentLinkedDeque());
        }
        return partition.offerFirst(new IdleChannel(channel, now));
    }
    
    private void registerChannelCreation(final Channel channel, final Object partitionKey, final long now) {
        final ChannelId id = channel.id();
        final Attribute<ChannelCreation> channelCreationAttribute = (Attribute<ChannelCreation>)channel.attr((AttributeKey)DefaultChannelPool.CHANNEL_CREATION_ATTRIBUTE_KEY);
        if (channelCreationAttribute.get() == null) {
            channelCreationAttribute.set((Object)new ChannelCreation(now, partitionKey));
        }
    }
    
    @Override
    public Channel poll(final Object partitionKey) {
        IdleChannel idleChannel = null;
        final ConcurrentLinkedDeque<IdleChannel> partition = this.partitions.get(partitionKey);
        if (partition != null) {
            while (idleChannel == null) {
                idleChannel = this.poolLeaseStrategy.lease(partition);
                if (idleChannel == null) {
                    break;
                }
                if (!Channels.isChannelActive(idleChannel.channel)) {
                    idleChannel = null;
                    DefaultChannelPool.LOGGER.trace("Channel is inactive, probably remotely closed!");
                }
                else {
                    if (idleChannel.takeOwnership()) {
                        continue;
                    }
                    idleChannel = null;
                    DefaultChannelPool.LOGGER.trace("Couldn't take ownership of channel, probably in the process of being expired!");
                }
            }
        }
        return (idleChannel != null) ? idleChannel.channel : null;
    }
    
    @Override
    public boolean removeAll(final Channel channel) {
        final ChannelCreation creation = this.connectionTtlEnabled ? ((ChannelCreation)channel.attr((AttributeKey)DefaultChannelPool.CHANNEL_CREATION_ATTRIBUTE_KEY).get()) : null;
        return !this.isClosed.get() && creation != null && this.partitions.get(creation.partitionKey).remove(new IdleChannel(channel, Long.MIN_VALUE));
    }
    
    @Override
    public boolean isOpen() {
        return !this.isClosed.get();
    }
    
    @Override
    public void destroy() {
        if (this.isClosed.getAndSet(true)) {
            return;
        }
        this.partitions.clear();
    }
    
    private void close(final Channel channel) {
        Channels.setDiscard(channel);
        Channels.silentlyCloseChannel(channel);
    }
    
    private void flushPartition(final Object partitionKey, final ConcurrentLinkedDeque<IdleChannel> partition) {
        if (partition != null) {
            this.partitions.remove(partitionKey);
            for (final IdleChannel idleChannel : partition) {
                this.close(idleChannel.channel);
            }
        }
    }
    
    @Override
    public void flushPartitions(final Predicate<Object> predicate) {
        for (final Map.Entry<Object, ConcurrentLinkedDeque<IdleChannel>> partitionsEntry : this.partitions.entrySet()) {
            final Object partitionKey = partitionsEntry.getKey();
            if (predicate.test(partitionKey)) {
                this.flushPartition(partitionKey, partitionsEntry.getValue());
            }
        }
    }
    
    @Override
    public Map<String, Long> getIdleChannelCountPerHost() {
        return this.partitions.values().stream().flatMap((Function<? super ConcurrentLinkedDeque<IdleChannel>, ? extends Stream<?>>)Collection::stream).map(idle -> idle.getChannel().remoteAddress()).filter(a -> a.getClass() == InetSocketAddress.class).map(a -> a).map((Function<? super Object, ?>)InetSocketAddress::getHostString).collect(Collectors.groupingBy((Function<? super Object, ? extends String>)Function.identity(), Collectors.counting()));
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)DefaultChannelPool.class);
        CHANNEL_CREATION_ATTRIBUTE_KEY = AttributeKey.valueOf("channelCreation");
    }
    
    public enum PoolLeaseStrategy
    {
        LIFO {
            public <E> E lease(final Deque<E> d) {
                return d.pollFirst();
            }
        }, 
        FIFO {
            public <E> E lease(final Deque<E> d) {
                return d.pollLast();
            }
        };
        
        abstract <E> E lease(final Deque<E> p0);
    }
    
    private static final class ChannelCreation
    {
        final long creationTime;
        final Object partitionKey;
        
        ChannelCreation(final long creationTime, final Object partitionKey) {
            this.creationTime = creationTime;
            this.partitionKey = partitionKey;
        }
    }
    
    private static final class IdleChannel
    {
        private static final AtomicIntegerFieldUpdater<IdleChannel> ownedField;
        final Channel channel;
        final long start;
        private volatile int owned;
        
        IdleChannel(final Channel channel, final long start) {
            this.owned = 0;
            this.channel = Assertions.assertNotNull(channel, "channel");
            this.start = start;
        }
        
        public boolean takeOwnership() {
            return IdleChannel.ownedField.getAndSet(this, 1) == 0;
        }
        
        public Channel getChannel() {
            return this.channel;
        }
        
        @Override
        public boolean equals(final Object o) {
            return this == o || (o instanceof IdleChannel && this.channel.equals(IdleChannel.class.cast(o).channel));
        }
        
        @Override
        public int hashCode() {
            return this.channel.hashCode();
        }
        
        static {
            ownedField = AtomicIntegerFieldUpdater.newUpdater(IdleChannel.class, "owned");
        }
    }
    
    private final class IdleChannelDetector implements TimerTask
    {
        private boolean isIdleTimeoutExpired(final IdleChannel idleChannel, final long now) {
            return DefaultChannelPool.this.maxIdleTimeEnabled && now - idleChannel.start >= DefaultChannelPool.this.maxIdleTime;
        }
        
        private List<IdleChannel> expiredChannels(final ConcurrentLinkedDeque<IdleChannel> partition, final long now) {
            List<IdleChannel> idleTimeoutChannels = null;
            for (final IdleChannel idleChannel : partition) {
                final boolean isIdleTimeoutExpired = this.isIdleTimeoutExpired(idleChannel, now);
                final boolean isRemotelyClosed = !Channels.isChannelActive(idleChannel.channel);
                final boolean isTtlExpired = DefaultChannelPool.this.isTtlExpired(idleChannel.channel, now);
                if (isIdleTimeoutExpired || isRemotelyClosed || isTtlExpired) {
                    DefaultChannelPool.LOGGER.debug("Adding Candidate expired Channel {} isIdleTimeoutExpired={} isRemotelyClosed={} isTtlExpired={}", new Object[] { idleChannel.channel, isIdleTimeoutExpired, isRemotelyClosed, isTtlExpired });
                    if (idleTimeoutChannels == null) {
                        idleTimeoutChannels = new ArrayList<IdleChannel>(1);
                    }
                    idleTimeoutChannels.add(idleChannel);
                }
            }
            return (idleTimeoutChannels != null) ? idleTimeoutChannels : Collections.emptyList();
        }
        
        private List<IdleChannel> closeChannels(final List<IdleChannel> candidates) {
            List<IdleChannel> closedChannels = null;
            for (int i = 0; i < candidates.size(); ++i) {
                final IdleChannel idleChannel = candidates.get(i);
                if (idleChannel.takeOwnership()) {
                    DefaultChannelPool.LOGGER.debug("Closing Idle Channel {}", (Object)idleChannel.channel);
                    DefaultChannelPool.this.close(idleChannel.channel);
                    if (closedChannels != null) {
                        closedChannels.add(idleChannel);
                    }
                }
                else if (closedChannels == null) {
                    closedChannels = new ArrayList<IdleChannel>(candidates.size());
                    for (int j = 0; j < i; ++j) {
                        closedChannels.add(candidates.get(j));
                    }
                }
            }
            return (closedChannels != null) ? closedChannels : candidates;
        }
        
        public void run(final Timeout timeout) {
            if (DefaultChannelPool.this.isClosed.get()) {
                return;
            }
            if (DefaultChannelPool.LOGGER.isDebugEnabled()) {
                for (final Object key : DefaultChannelPool.this.partitions.keySet()) {
                    final int size = DefaultChannelPool.this.partitions.get(key).size();
                    if (size > 0) {
                        DefaultChannelPool.LOGGER.debug("Entry count for : {} : {}", key, (Object)size);
                    }
                }
            }
            final long start = DateUtils.unpreciseMillisTime();
            int closedCount = 0;
            int totalCount = 0;
            for (final ConcurrentLinkedDeque<IdleChannel> partition : DefaultChannelPool.this.partitions.values()) {
                if (DefaultChannelPool.LOGGER.isDebugEnabled()) {
                    totalCount += partition.size();
                }
                final List<IdleChannel> closedChannels = this.closeChannels(this.expiredChannels(partition, start));
                if (!closedChannels.isEmpty()) {
                    partition.removeAll(closedChannels);
                    closedCount += closedChannels.size();
                }
            }
            if (DefaultChannelPool.LOGGER.isDebugEnabled()) {
                final long duration = DateUtils.unpreciseMillisTime() - start;
                if (closedCount > 0) {
                    DefaultChannelPool.LOGGER.debug("Closed {} connections out of {} in {} ms", new Object[] { closedCount, totalCount, duration });
                }
            }
            DefaultChannelPool.this.scheduleNewIdleChannelDetector(timeout.task());
        }
    }
}
