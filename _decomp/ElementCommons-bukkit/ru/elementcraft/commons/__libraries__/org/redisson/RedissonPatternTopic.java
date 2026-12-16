// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Collections;
import java.util.List;
import java.util.EventListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.PubSubType;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PubSubConnectionEntry;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternMessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternStatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.ChannelName;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopic;

public class RedissonPatternTopic implements RPatternTopic
{
    final PublishSubscribeService subscribeService;
    final CommandAsyncExecutor commandExecutor;
    private final String name;
    private final ChannelName channelName;
    private final Codec codec;
    
    protected RedissonPatternTopic(final CommandAsyncExecutor commandExecutor, final String name) {
        this(commandExecutor.getServiceManager().getCfg().getCodec(), commandExecutor, name);
    }
    
    public RedissonPatternTopic(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name) {
        this.commandExecutor = commandExecutor;
        this.name = name;
        this.channelName = new ChannelName(name);
        this.codec = commandExecutor.getServiceManager().getCodec(codec);
        this.subscribeService = commandExecutor.getConnectionManager().getSubscribeService();
    }
    
    @Override
    public int addListener(final PatternStatusListener listener) {
        return this.addListener(new PubSubPatternStatusListener(listener, this.name));
    }
    
    @Override
    public <T> int addListener(final Class<T> type, final PatternMessageListener<T> listener) {
        final PubSubPatternMessageListener<T> pubSubListener = new PubSubPatternMessageListener<T>(type, listener, this.name);
        return this.addListener(pubSubListener);
    }
    
    private int addListener(final RedisPubSubListener<?> pubSubListener) {
        final CompletableFuture<Collection<PubSubConnectionEntry>> future = this.subscribeService.psubscribe(this.channelName, this.codec, pubSubListener);
        this.commandExecutor.get(future);
        return System.identityHashCode(pubSubListener);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final PatternStatusListener listener) {
        final PubSubPatternStatusListener pubSubListener = new PubSubPatternStatusListener(listener, this.name);
        return this.addListenerAsync(pubSubListener);
    }
    
    @Override
    public <T> RFuture<Integer> addListenerAsync(final Class<T> type, final PatternMessageListener<T> listener) {
        final PubSubPatternMessageListener<T> pubSubListener = new PubSubPatternMessageListener<T>(type, listener, this.name);
        return this.addListenerAsync(pubSubListener);
    }
    
    private RFuture<Integer> addListenerAsync(final RedisPubSubListener<?> pubSubListener) {
        final CompletableFuture<Collection<PubSubConnectionEntry>> future = this.subscribeService.psubscribe(this.channelName, this.codec, pubSubListener);
        final CompletableFuture<Integer> f = future.thenApply(res -> System.identityHashCode(pubSubListener));
        return new CompletableFutureWrapper<Integer>(f);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final Integer... ids) {
        final CompletableFuture<Void> f = this.subscribeService.removeListenerAsync(PubSubType.PUNSUBSCRIBE, this.channelName, ids);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public void removeListener(final Integer... ids) {
        this.commandExecutor.get(this.removeListenerAsync(ids).toCompletableFuture());
    }
    
    @Override
    public void removeAllListeners() {
        this.commandExecutor.get(this.removeAllListenersAsync());
    }
    
    @Override
    public RFuture<Void> removeAllListenersAsync() {
        final CompletableFuture<Void> f = this.subscribeService.removeAllListenersAsync(PubSubType.PUNSUBSCRIBE, this.channelName);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public void removeListener(final PatternMessageListener<?> listener) {
        final CompletableFuture<Void> future = this.subscribeService.removeListenerAsync(PubSubType.PUNSUBSCRIBE, this.channelName, listener);
        this.commandExecutor.get(future);
    }
    
    @Override
    public List<String> getPatternNames() {
        return Collections.singletonList(this.name);
    }
    
    @Override
    public RFuture<List<String>> getActiveTopicsAsync() {
        return this.commandExecutor.writeAsync(this.name, StringCodec.INSTANCE, RedisCommands.PUBSUB_CHANNELS, this.name);
    }
    
    @Override
    public List<String> getActiveTopics() {
        return this.commandExecutor.get(this.getActiveTopicsAsync());
    }
}
