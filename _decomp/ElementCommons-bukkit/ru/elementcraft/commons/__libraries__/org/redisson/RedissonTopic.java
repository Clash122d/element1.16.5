// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import java.util.EventListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PubSubConnectionEntry;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NameMapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;

public class RedissonTopic implements RTopic
{
    final PublishSubscribeService subscribeService;
    final CommandAsyncExecutor commandExecutor;
    final String name;
    final ChannelName channelName;
    final Codec codec;
    
    public RedissonTopic(final CommandAsyncExecutor commandExecutor, final String name) {
        this(commandExecutor.getServiceManager().getCfg().getCodec(), commandExecutor, name);
    }
    
    public static RedissonTopic createRaw(final CommandAsyncExecutor commandExecutor, final String name) {
        return new RedissonTopic(commandExecutor.getServiceManager().getCfg().getCodec(), commandExecutor, NameMapper.direct(), name);
    }
    
    public static RedissonTopic createRaw(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        return new RedissonTopic(codec, commandExecutor, NameMapper.direct(), name);
    }
    
    public RedissonTopic(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        this(codec, commandExecutor, commandExecutor.getServiceManager().getConfig().getNameMapper(), name);
    }
    
    public RedissonTopic(final Codec codec, final CommandAsyncExecutor commandExecutor, final NameMapper nameMapper, final String name) {
        this.commandExecutor = commandExecutor;
        this.name = nameMapper.map(name);
        this.channelName = new ChannelName(this.name);
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
        this.subscribeService = commandExecutor.getConnectionManager().getSubscribeService();
    }
    
    @Override
    public List<String> getChannelNames() {
        return Collections.singletonList(this.name);
    }
    
    @Override
    public long publish(final Object message) {
        return this.commandExecutor.get(this.publishAsync(message));
    }
    
    protected String getName() {
        return this.name;
    }
    
    @Override
    public RFuture<Long> publishAsync(final Object message) {
        final String name = this.getName();
        return this.commandExecutor.writeAsync(name, StringCodec.INSTANCE, RedisCommands.PUBLISH, name, this.commandExecutor.encode(this.codec, message));
    }
    
    @Override
    public int addListener(final StatusListener listener) {
        final RFuture<Integer> future = this.addListenerAsync(listener);
        return this.commandExecutor.get(future.toCompletableFuture());
    }
    
    @Override
    public <M> int addListener(final Class<M> type, final MessageListener<? extends M> listener) {
        final RFuture<Integer> future = this.addListenerAsync(type, listener);
        return this.commandExecutor.get(future.toCompletableFuture());
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final StatusListener listener) {
        final PubSubStatusListener pubSubListener = new PubSubStatusListener(listener, this.name);
        return this.addListenerAsync(pubSubListener);
    }
    
    @Override
    public <M> RFuture<Integer> addListenerAsync(final Class<M> type, final MessageListener<? extends M> listener) {
        final PubSubMessageListener<M> pubSubListener = new PubSubMessageListener<M>(type, (MessageListener<M>)listener, this.name);
        return this.addListenerAsync(pubSubListener);
    }
    
    protected RFuture<Integer> addListenerAsync(final RedisPubSubListener<?> pubSubListener) {
        final CompletableFuture<List<PubSubConnectionEntry>> future = this.subscribeService.subscribe(this.codec, this.channelName, pubSubListener);
        final CompletableFuture<Integer> f = future.thenApply(res -> {
            if (pubSubListener instanceof PubSubStatusListener && this.subscribeService.isMultiEntity(this.channelName)) {
                final Optional<RedisPubSubListener<?>> l = res.stream().flatMap(r -> r.getListeners(this.channelName).stream()).filter(r -> r instanceof PubSubStatusListener && ((PubSubStatusListener)pubSubListener).getListener() == ((PubSubStatusListener)r).getListener()).findAny();
                if (l.isPresent()) {
                    return Integer.valueOf(System.identityHashCode(l.get()));
                }
            }
            return Integer.valueOf(System.identityHashCode(pubSubListener));
        });
        return new CompletableFutureWrapper<Integer>(f);
    }
    
    @Override
    public void removeAllListeners() {
        this.commandExecutor.get(this.removeAllListenersAsync());
    }
    
    @Override
    public RFuture<Void> removeAllListenersAsync() {
        final CompletableFuture<Void> f = this.subscribeService.removeAllListenersAsync(PubSubType.UNSUBSCRIBE, this.channelName);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public void removeListener(final MessageListener<?> listener) {
        final RFuture<Void> future = this.removeListenerAsync(listener);
        this.commandExecutor.get(future.toCompletableFuture());
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final MessageListener<?> listener) {
        final CompletableFuture<Void> f = this.subscribeService.removeListenerAsync(PubSubType.UNSUBSCRIBE, this.channelName, listener);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final Integer... listenerIds) {
        final CompletableFuture<Void> f = this.subscribeService.removeListenerAsync(PubSubType.UNSUBSCRIBE, this.channelName, listenerIds);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public void removeListener(final Integer... listenerIds) {
        this.commandExecutor.get(this.removeListenerAsync(listenerIds).toCompletableFuture());
    }
    
    @Override
    public int countListeners() {
        return this.subscribeService.countListeners(this.channelName);
    }
    
    @Override
    public RFuture<Long> countSubscribersAsync() {
        return this.commandExecutor.writeAsync(this.name, LongCodec.INSTANCE, RedisCommands.PUBSUB_NUMSUB, this.name);
    }
    
    @Override
    public long countSubscribers() {
        return this.commandExecutor.get(this.countSubscribersAsync());
    }
}
