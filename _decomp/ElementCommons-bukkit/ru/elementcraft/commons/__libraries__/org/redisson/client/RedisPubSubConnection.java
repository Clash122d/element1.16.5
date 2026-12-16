// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import io.netty.util.concurrent.Future;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubPatternMessageDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubMessageDecoder;
import io.netty.channel.ChannelFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubPatternMessage;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubMessage;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubStatusMessage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CompletableFuture;
import io.netty.channel.Channel;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.Map;
import java.util.Queue;

public class RedisPubSubConnection extends RedisConnection
{
    final Queue<RedisPubSubListener<Object>> listeners;
    final Map<ChannelName, Codec> channels;
    final Map<ChannelName, Codec> shardedChannels;
    final Map<ChannelName, Codec> patternChannels;
    final Map<ChannelName, PubSubType> unsubscribedChannels;
    
    public RedisPubSubConnection(final RedisClient redisClient, final Channel channel, final CompletableFuture<RedisPubSubConnection> connectionPromise) {
        super(redisClient, channel, connectionPromise);
        this.listeners = new ConcurrentLinkedQueue<RedisPubSubListener<Object>>();
        this.channels = new ConcurrentHashMap<ChannelName, Codec>();
        this.shardedChannels = new ConcurrentHashMap<ChannelName, Codec>();
        this.patternChannels = new ConcurrentHashMap<ChannelName, Codec>();
        this.unsubscribedChannels = new ConcurrentHashMap<ChannelName, PubSubType>();
    }
    
    public void addListener(final RedisPubSubListener<?> listener) {
        this.listeners.add((RedisPubSubListener<Object>)listener);
    }
    
    public void removeListener(final RedisPubSubListener<?> listener) {
        this.listeners.remove(listener);
    }
    
    public void onMessage(final PubSubStatusMessage message) {
        for (final RedisPubSubListener<Object> redisPubSubListener : this.listeners) {
            redisPubSubListener.onStatus(message.getType(), message.getChannel());
        }
    }
    
    public void onMessage(final PubSubMessage message) {
        for (final RedisPubSubListener<Object> redisPubSubListener : this.listeners) {
            redisPubSubListener.onMessage(message.getChannel(), message.getValue());
        }
    }
    
    public void onMessage(final PubSubPatternMessage message) {
        for (final RedisPubSubListener<Object> redisPubSubListener : this.listeners) {
            redisPubSubListener.onPatternMessage(message.getPattern(), message.getChannel(), message.getValue());
        }
    }
    
    public ChannelFuture subscribe(final CompletableFuture<Void> promise, final Codec codec, final ChannelName... channels) {
        for (final ChannelName ch : channels) {
            this.channels.put(ch, codec);
        }
        return this.async(promise, new PubSubMessageDecoder(codec.getValueDecoder()), RedisCommands.SUBSCRIBE, (Object[])channels);
    }
    
    public ChannelFuture ssubscribe(final CompletableFuture<Void> promise, final Codec codec, final ChannelName... channels) {
        for (final ChannelName ch : channels) {
            this.shardedChannels.put(ch, codec);
        }
        return this.async(promise, new PubSubMessageDecoder(codec.getValueDecoder()), RedisCommands.SSUBSCRIBE, (Object[])channels);
    }
    
    public ChannelFuture psubscribe(final CompletableFuture<Void> promise, final Codec codec, final ChannelName... channels) {
        for (final ChannelName ch : channels) {
            this.patternChannels.put(ch, codec);
        }
        return this.async(promise, new PubSubPatternMessageDecoder(codec.getValueDecoder()), RedisCommands.PSUBSCRIBE, (Object[])channels);
    }
    
    public ChannelFuture subscribe(final Codec codec, final ChannelName... channels) {
        for (final ChannelName ch : channels) {
            this.channels.put(ch, codec);
        }
        return this.async(new PubSubMessageDecoder(codec.getValueDecoder()), RedisCommands.SUBSCRIBE, (Object[])channels);
    }
    
    public ChannelFuture ssubscribe(final Codec codec, final ChannelName... channels) {
        for (final ChannelName ch : channels) {
            this.shardedChannels.put(ch, codec);
        }
        return this.async(new PubSubMessageDecoder(codec.getValueDecoder()), RedisCommands.SSUBSCRIBE, (Object[])channels);
    }
    
    public ChannelFuture psubscribe(final Codec codec, final ChannelName... channels) {
        for (final ChannelName ch : channels) {
            this.patternChannels.put(ch, codec);
        }
        return this.async(new PubSubPatternMessageDecoder(codec.getValueDecoder()), RedisCommands.PSUBSCRIBE, (Object[])channels);
    }
    
    public ChannelFuture unsubscribe(final PubSubType type, final ChannelName... channels) {
        RedisCommand<Object> command;
        if (type == PubSubType.UNSUBSCRIBE) {
            command = RedisCommands.UNSUBSCRIBE;
            for (final ChannelName ch : channels) {
                this.channels.remove(ch);
                this.unsubscribedChannels.put(ch, type);
            }
        }
        else if (type == PubSubType.SUNSUBSCRIBE) {
            command = RedisCommands.SUNSUBSCRIBE;
            for (final ChannelName ch : channels) {
                this.shardedChannels.remove(ch);
                this.unsubscribedChannels.put(ch, type);
            }
        }
        else {
            command = RedisCommands.PUNSUBSCRIBE;
            for (final ChannelName ch : channels) {
                this.patternChannels.remove(ch);
                this.unsubscribedChannels.put(ch, type);
            }
        }
        final ChannelFuture future = this.async((MultiDecoder<Object>)null, command, (Object[])channels);
        future.addListener((GenericFutureListener)(f -> {
            if (!f.isSuccess()) {
                for (final ChannelName channel : channels) {
                    this.removeDisconnectListener(channel);
                    this.onMessage(new PubSubStatusMessage(type, channel));
                }
            }
        }));
        return future;
    }
    
    public void removeDisconnectListener(final ChannelName channel) {
        this.unsubscribedChannels.remove(channel);
    }
    
    @Override
    public void fireDisconnected() {
        super.fireDisconnected();
        this.unsubscribedChannels.forEach((key, value) -> this.onMessage(new PubSubStatusMessage(value, key)));
    }
    
    private <T, R> ChannelFuture async(final MultiDecoder<Object> messageDecoder, final RedisCommand<T> command, final Object... params) {
        final CompletableFuture<Void> promise = new CompletableFuture<Void>();
        return this.channel.writeAndFlush((Object)new CommandData((CompletableFuture<Object>)promise, messageDecoder, null, (RedisCommand<Object>)command, params));
    }
    
    private <T, R> ChannelFuture async(final CompletableFuture<Void> promise, final MultiDecoder<Object> messageDecoder, final RedisCommand<T> command, final Object... params) {
        return this.channel.writeAndFlush((Object)new CommandData((CompletableFuture<Object>)promise, messageDecoder, null, (RedisCommand<Object>)command, params));
    }
    
    public Map<ChannelName, Codec> getShardedChannels() {
        return Collections.unmodifiableMap((Map<? extends ChannelName, ? extends Codec>)this.shardedChannels);
    }
    
    public Map<ChannelName, Codec> getChannels() {
        return Collections.unmodifiableMap((Map<? extends ChannelName, ? extends Codec>)this.channels);
    }
    
    public Map<ChannelName, Codec> getPatternChannels() {
        return Collections.unmodifiableMap((Map<? extends ChannelName, ? extends Codec>)this.patternChannels);
    }
}
