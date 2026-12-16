// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletableFuture;
import java.util.Collection;
import java.util.function.Function;
import java.util.concurrent.CompletionStage;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Entry;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityBlockingDeque;

public class RedissonPriorityBlockingDeque<V> extends RedissonPriorityDeque<V> implements RPriorityBlockingDeque<V>
{
    private final RedissonPriorityBlockingQueue<V> blockingQueue;
    
    protected RedissonPriorityBlockingDeque(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
        this.blockingQueue = new RedissonPriorityBlockingQueue<V>(commandExecutor, name, redisson);
    }
    
    protected RedissonPriorityBlockingDeque(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
        this.blockingQueue = new RedissonPriorityBlockingQueue<V>(codec, commandExecutor, name, redisson);
    }
    
    @Override
    public void put(final V e) throws InterruptedException {
        this.add(e);
    }
    
    @Override
    public boolean offer(final V e, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.offer(e);
    }
    
    @Override
    public RFuture<V> takeAsync() {
        return this.blockingQueue.takeAsync();
    }
    
    @Override
    public V take() throws InterruptedException {
        return this.blockingQueue.take();
    }
    
    @Override
    public RFuture<V> pollAsync(final long timeout, final TimeUnit unit) {
        return this.blockingQueue.pollAsync(timeout, unit);
    }
    
    @Override
    public V poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.blockingQueue.poll(timeout, unit);
    }
    
    @Override
    public V pollFromAny(final long timeout, final TimeUnit unit, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Entry<String, V> pollFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Entry<String, V>> pollFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Entry<String, V> pollLastFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Entry<String, V>> pollLastFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Map<String, List<V>> pollFirstFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public Map<String, List<V>> pollLastFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollFirstFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollLastFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName, final long timeout, final TimeUnit unit) {
        return this.blockingQueue.pollLastAndOfferFirstToAsync(queueName, timeout, unit);
    }
    
    @Override
    public V pollLastAndOfferFirstTo(final String queueName, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.blockingQueue.pollLastAndOfferFirstTo(queueName, timeout, unit);
    }
    
    @Override
    public V takeLastAndOfferFirstTo(final String queueName) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.takeLastAndOfferFirstToAsync(queueName));
    }
    
    @Override
    public int subscribeOnElements(final Consumer<V> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeAsync, consumer);
    }
    
    @Override
    public int subscribeOnElements(final Function<V, CompletionStage<Void>> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeAsync, consumer);
    }
    
    @Override
    public void unsubscribe(final int listenerId) {
        this.getServiceManager().getElementsSubscribeService().unsubscribe(listenerId);
    }
    
    @Override
    public RFuture<V> takeLastAndOfferFirstToAsync(final String queueName) {
        return this.pollLastAndOfferFirstToAsync(queueName, 0L, TimeUnit.SECONDS);
    }
    
    @Override
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int drainTo(final Collection<? super V> c) {
        return this.blockingQueue.drainTo(c);
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c) {
        return this.blockingQueue.drainToAsync(c);
    }
    
    @Override
    public int drainTo(final Collection<? super V> c, final int maxElements) {
        return this.blockingQueue.drainTo(c, maxElements);
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c, final int maxElements) {
        return this.blockingQueue.drainToAsync(c, maxElements);
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e) {
        throw new UnsupportedOperationException("use offer method");
    }
    
    @Override
    public RFuture<List<V>> pollAsync(final int limit) {
        return null;
    }
    
    @Override
    public RFuture<V> pollFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        throw new UnsupportedOperationException("use poll method");
    }
    
    @Override
    public RFuture<Void> putAsync(final V e) {
        throw new UnsupportedOperationException("use add method");
    }
    
    @Override
    public RFuture<Void> putFirstAsync(final V e) {
        return this.addFirstAsync(e);
    }
    
    @Override
    public RFuture<Void> putLastAsync(final V e) {
        return this.addLastAsync(e);
    }
    
    @Override
    public void putFirst(final V e) throws InterruptedException {
        this.addFirst(e);
    }
    
    @Override
    public void putLast(final V e) throws InterruptedException {
        this.addLast(e);
    }
    
    @Override
    public boolean offerFirst(final V e, final long timeout, final TimeUnit unit) throws InterruptedException {
        this.addFirst(e);
        return true;
    }
    
    @Override
    public boolean offerLast(final V e, final long timeout, final TimeUnit unit) throws InterruptedException {
        this.addLast(e);
        return true;
    }
    
    @Override
    public V takeFirst() throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.takeFirstAsync());
    }
    
    @Override
    public RFuture<V> takeFirstAsync() {
        return this.takeAsync();
    }
    
    @Override
    public RFuture<V> takeLastAsync() {
        final CompletableFuture<V> result = new CompletableFuture<V>();
        this.blockingQueue.takeAsync(result, 0L, 0L, RedisCommands.RPOP, this.getRawName());
        return new CompletableFutureWrapper<V>(result);
    }
    
    @Override
    public V takeLast() throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.takeLastAsync());
    }
    
    @Override
    public RFuture<V> pollFirstAsync(final long timeout, final TimeUnit unit) {
        return this.pollAsync(timeout, unit);
    }
    
    @Override
    public V pollFirstFromAny(final long timeout, final TimeUnit unit, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollFirstFromAnyAsync(timeout, unit, queueNames));
    }
    
    @Override
    public RFuture<V> pollFirstFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        return this.pollFromAnyAsync(timeout, unit, queueNames);
    }
    
    @Override
    public V pollLastFromAny(final long timeout, final TimeUnit unit, final String... queueNames) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollLastFromAnyAsync(timeout, unit, queueNames));
    }
    
    @Override
    public int subscribeOnFirstElements(final Consumer<V> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeFirstAsync, consumer);
    }
    
    @Override
    public int subscribeOnLastElements(final Consumer<V> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeLastAsync, consumer);
    }
    
    @Override
    public int subscribeOnLastElements(final Function<V, CompletionStage<Void>> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeLastAsync, consumer);
    }
    
    @Override
    public int subscribeOnFirstElements(final Function<V, CompletionStage<Void>> consumer) {
        return this.getServiceManager().getElementsSubscribeService().subscribeOnElements((Supplier<CompletionStage<V>>)this::takeFirstAsync, consumer);
    }
    
    @Override
    public RFuture<V> pollLastFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public V pollFirst(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollFirstAsync(timeout, unit));
    }
    
    @Override
    public RFuture<V> pollLastAsync(final long timeout, final TimeUnit unit) {
        final CompletableFuture<V> result = new CompletableFuture<V>();
        this.blockingQueue.takeAsync(result, 0L, unit.toMicros(timeout), RedisCommands.RPOP, this.getRawName());
        return new CompletableFutureWrapper<V>(result);
    }
    
    @Override
    public V pollLast(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.commandExecutor.getInterrupted(this.pollLastAsync(timeout, unit));
    }
    
    @Override
    public List<V> poll(final int limit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<V> pollLast(final int limit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<V> pollFirst(final int limit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<List<V>> pollFirstAsync(final int limit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<List<V>> pollLastAsync(final int limit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public V move(final Duration timeout, final DequeMoveArgs args) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<V> moveAsync(final Duration timeout, final DequeMoveArgs args) {
        throw new UnsupportedOperationException();
    }
}
