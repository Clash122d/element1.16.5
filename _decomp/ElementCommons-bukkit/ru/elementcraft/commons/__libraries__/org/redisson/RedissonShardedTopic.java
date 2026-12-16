// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.EventListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PubSubConnectionEntry;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NameMapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RShardedTopic;

public class RedissonShardedTopic extends RedissonTopic implements RShardedTopic
{
    public RedissonShardedTopic(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
    }
    
    public RedissonShardedTopic(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        super(codec, commandExecutor, name);
    }
    
    public RedissonShardedTopic(final Codec codec, final CommandAsyncExecutor commandExecutor, final NameMapper nameMapper, final String name) {
        super(codec, commandExecutor, nameMapper, name);
    }
    
    public static RedissonTopic createRaw(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        return new RedissonShardedTopic(codec, commandExecutor, NameMapper.direct(), name);
    }
    
    @Override
    protected RFuture<Integer> addListenerAsync(final RedisPubSubListener<?> pubSubListener) {
        final CompletableFuture<PubSubConnectionEntry> future = this.subscribeService.ssubscribe(this.codec, this.channelName, pubSubListener);
        final CompletableFuture<Integer> f = future.thenApply(res -> System.identityHashCode(pubSubListener));
        return new CompletableFutureWrapper<Integer>(f);
    }
    
    @Override
    public RFuture<Long> publishAsync(final Object message) {
        final String name = this.getName();
        return this.commandExecutor.writeAsync(name, StringCodec.INSTANCE, RedisCommands.SPUBLISH, name, this.commandExecutor.encode(this.codec, message));
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final MessageListener<?> listener) {
        final CompletableFuture<Void> f = this.subscribeService.removeListenerAsync(PubSubType.SUNSUBSCRIBE, this.channelName, listener);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final Integer... listenerIds) {
        final CompletableFuture<Void> f = this.subscribeService.removeListenerAsync(PubSubType.SUNSUBSCRIBE, this.channelName, listenerIds);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public RFuture<Void> removeAllListenersAsync() {
        final CompletableFuture<Void> f = this.subscribeService.removeAllListenersAsync(PubSubType.SUNSUBSCRIBE, this.channelName);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public RFuture<Long> countSubscribersAsync() {
        return this.commandExecutor.writeAsync(this.name, LongCodec.INSTANCE, RedisCommands.PUBSUB_SHARDNUMSUB, this.channelName);
    }
}
