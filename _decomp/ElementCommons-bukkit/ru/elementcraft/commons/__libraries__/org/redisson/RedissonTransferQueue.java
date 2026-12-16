// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RRemoteAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectListReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.remote.RemoteServiceRequest;
import java.time.Instant;
import java.util.Date;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.Entry;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.ListDrainToDecoder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.iterator.RedissonListIterator;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutorService;
import io.netty.util.concurrent.ImmediateEventExecutor;
import java.util.NoSuchElementException;
import io.netty.util.Timeout;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.executor.RemotePromise;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RemoteInvocationOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RRemoteService;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTransferQueue;

public class RedissonTransferQueue<V> extends RedissonExpirable implements RTransferQueue<V>
{
    private static final Convertor<Object> CONVERTER;
    private static final RedisStrictCommand<Object> EVAL_REQUEST;
    private static final RedisCommand EVAL_LIST;
    private final String queueName;
    private final String mapName;
    private final TransferQueueServiceAsync service;
    private final RRemoteService remoteService;
    
    public RedissonTransferQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RRemoteService remoteService) {
        super(codec, commandExecutor, name);
        this.service = remoteService.get(TransferQueueServiceAsync.class, RemoteInvocationOptions.defaults().noAck());
        this.remoteService = remoteService;
        this.queueName = ((RedissonRemoteService)remoteService).getRequestQueueName(TransferQueueService.class);
        this.mapName = ((RedissonRemoteService)remoteService).getRequestTasksMapName(TransferQueueService.class);
    }
    
    public RedissonTransferQueue(final CommandAsyncExecutor commandExecutor, final String name, final RRemoteService remoteService) {
        super(commandExecutor, name);
        this.service = remoteService.get(TransferQueueServiceAsync.class, RemoteInvocationOptions.defaults().noAck());
        this.remoteService = remoteService;
        this.queueName = ((RedissonRemoteService)remoteService).getRequestQueueName(TransferQueueService.class);
        this.mapName = ((RedissonRemoteService)remoteService).getRequestTasksMapName(TransferQueueService.class);
    }
    
    @Override
    public boolean tryTransfer(final V v) {
        final RemotePromise<Void> future = (RemotePromise)this.service.invoke(v).toCompletableFuture();
        final boolean added = this.commandExecutor.get(future.getAddFuture());
        if (added && !future.cancel(false)) {
            this.commandExecutor.get(future);
            return true;
        }
        return false;
    }
    
    @Override
    public RFuture<Boolean> tryTransferAsync(final V v) {
        final RemotePromise<Void> future = (RemotePromise)this.service.invoke(v).toCompletableFuture();
        final CompletableFuture<Boolean> result = future.getAddFuture().thenCompose(added -> {
            if (!added) {
                return CompletableFuture.completedFuture(false);
            }
            else {
                return future.cancelAsync(false).thenCompose(canceled -> {
                    if (canceled) {
                        return CompletableFuture.completedFuture(false);
                    }
                    else {
                        return future.thenApply(res -> true);
                    }
                });
            }
        });
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    @Override
    public void transfer(final V v) throws InterruptedException {
        final RFuture<Void> future = this.service.invoke(v);
        this.commandExecutor.getInterrupted(future);
    }
    
    @Override
    public RFuture<Void> transferAsync(final V v) {
        return this.service.invoke(v);
    }
    
    @Override
    public boolean tryTransfer(final V v, final long timeout, final TimeUnit unit) throws InterruptedException {
        final RemotePromise<Void> future = (RemotePromise)this.service.invoke(v).toCompletableFuture();
        long remainTime = unit.toMillis(timeout);
        final long startTime = System.currentTimeMillis();
        final CompletableFuture<Boolean> addFuture = future.getAddFuture().toCompletableFuture();
        try {
            addFuture.get(remainTime, TimeUnit.MILLISECONDS);
        }
        catch (final ExecutionException | TimeoutException e) {
            if (!addFuture.cancel(false) && !future.cancel(false)) {
                this.commandExecutor.getInterrupted(future);
                return true;
            }
            return false;
        }
        remainTime -= System.currentTimeMillis() - startTime;
        try {
            future.toCompletableFuture().get(remainTime, TimeUnit.MILLISECONDS);
        }
        catch (final ExecutionException | TimeoutException e) {
            if (!future.cancel(false)) {
                this.commandExecutor.getInterrupted(future);
                return true;
            }
            return false;
        }
        this.commandExecutor.getInterrupted(future);
        return true;
    }
    
    @Override
    public RFuture<Boolean> tryTransferAsync(final V v, final long timeout, final TimeUnit unit) {
        final CompletableFuture<Boolean> result = new CompletableFuture<Boolean>();
        final RemotePromise<Void> future = (RemotePromise)this.service.invoke(v).toCompletableFuture();
        final long remainTime = unit.toMillis(timeout);
        final long startTime = System.currentTimeMillis();
        final Timeout timeoutFuture = this.getServiceManager().newTimeout(tt -> {
            if (!future.getAddFuture().cancel(false)) {
                future.cancelAsync(false);
            }
        }, remainTime, TimeUnit.MILLISECONDS);
        future.whenComplete((res, exc) -> {
            if (future.isCancelled()) {
                result.complete(false);
                return;
            }
            else {
                timeoutFuture.cancel();
                if (exc != null) {
                    result.completeExceptionally(exc);
                    return;
                }
                else {
                    result.complete(true);
                    return;
                }
            }
        });
        future.getAddFuture().whenComplete((added, e) -> {
            if (future.getAddFuture().isCancelled()) {
                result.complete(false);
                return;
            }
            else if (e != null) {
                timeoutFuture.cancel();
                result.completeExceptionally(e);
                return;
            }
            else if (!added) {
                timeoutFuture.cancel();
                result.complete(false);
                return;
            }
            else {
                final Runnable task = () -> future.cancelAsync(false).whenComplete((canceled, ex) -> {
                    if (ex != null) {
                        timeoutFuture.cancel();
                        result.completeExceptionally(ex);
                    }
                    else if (canceled) {
                        timeoutFuture.cancel();
                        result.complete(false);
                    }
                });
                final long time = remainTime - (System.currentTimeMillis() - startTime);
                if (time > 0L) {
                    this.getServiceManager().newTimeout(tt -> task.run(), time, TimeUnit.MILLISECONDS);
                }
                else {
                    task.run();
                }
                return;
            }
        });
        return new CompletableFutureWrapper<Boolean>(result);
    }
    
    @Override
    public boolean hasWaitingConsumer() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int getWaitingConsumerCount() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean add(final V v) {
        final RemotePromise<Void> future = (RemotePromise)this.service.invoke(v).toCompletableFuture();
        return this.commandExecutor.get(future.getAddFuture());
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V v) {
        final RemotePromise<Void> future = (RemotePromise)this.service.invoke(v).toCompletableFuture();
        return new CompletableFutureWrapper<Boolean>(future.getAddFuture());
    }
    
    @Override
    public boolean offer(final V v) {
        return this.add(v);
    }
    
    @Override
    public V remove() {
        final V value = this.poll();
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    @Override
    public V poll() {
        final TransferQueueServiceImpl s = new TransferQueueServiceImpl();
        final RFuture<Boolean> r = this.remoteService.tryExecuteAsync(TransferQueueService.class, s, (ExecutorService)ImmediateEventExecutor.INSTANCE, -1L, null);
        this.get(r);
        return (V)s.getResult();
    }
    
    @Override
    public RFuture<V> pollAsync() {
        final TransferQueueServiceImpl s = new TransferQueueServiceImpl();
        final RFuture<Boolean> future = this.remoteService.tryExecuteAsync(TransferQueueService.class, s, (ExecutorService)ImmediateEventExecutor.INSTANCE, -1L, null);
        final CompletionStage<V> f = future.thenApply(r -> s.getResult());
        return new CompletableFutureWrapper<V>(f);
    }
    
    @Override
    public V element() {
        final V value = this.peek();
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    @Override
    public V peek() {
        return this.get(this.peekAsync());
    }
    
    @Override
    public RFuture<V> peekAsync() {
        return this.commandExecutor.evalReadAsync(this.queueName, this.codec, RedissonTransferQueue.EVAL_REQUEST, "local id = redis.call('lindex', KEYS[1], 0); if id ~= false then return redis.call('hget', KEYS[2], id); end return nil;", Arrays.asList(this.queueName, this.mapName), new Object[0]);
    }
    
    @Override
    public void put(final V v) throws InterruptedException {
        this.add(v);
    }
    
    @Override
    public boolean offer(final V v, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.add(v);
    }
    
    @Override
    public V take() throws InterruptedException {
        return this.poll(0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public RFuture<V> takeAsync() {
        return this.pollAsync(0L, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public V poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        final TransferQueueServiceImpl s = new TransferQueueServiceImpl();
        this.remoteService.tryExecute(TransferQueueService.class, s, (ExecutorService)ImmediateEventExecutor.INSTANCE, timeout, unit);
        return (V)s.getResult();
    }
    
    @Override
    public RFuture<V> pollAsync(final long timeout, final TimeUnit unit) {
        final TransferQueueServiceImpl s = new TransferQueueServiceImpl();
        final RFuture<Boolean> future = this.remoteService.tryExecuteAsync(TransferQueueService.class, s, (ExecutorService)ImmediateEventExecutor.INSTANCE, timeout, unit);
        final CompletionStage<V> f = future.thenApply(r -> s.getResult());
        return new CompletableFutureWrapper<V>(f);
    }
    
    @Override
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        if (c.isEmpty()) {
            return true;
        }
        boolean all = true;
        for (final Object obj : c) {
            all &= this.contains(obj);
        }
        return all;
    }
    
    @Override
    public boolean addAll(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return false;
        }
        boolean added = false;
        for (final V obj : c) {
            added |= this.add(obj);
        }
        return added;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void clear() {
        final RedissonKeys keys = new RedissonKeys(this.commandExecutor);
        keys.delete(this.queueName, this.mapName);
    }
    
    public RFuture<Void> clearAsync() {
        final RedissonKeys keys = new RedissonKeys(this.commandExecutor);
        final CompletionStage<Void> f = keys.deleteAsync(this.queueName, this.mapName).thenApply(r -> null);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public int size() {
        return this.remoteService.getPendingInvocations(TransferQueueService.class);
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        return this.remoteService.getPendingInvocationsAsync(TransferQueueService.class);
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        final ByteBuf encodedObject = this.encode(o);
        final boolean result = this.stream().anyMatch(v -> {
            final ByteBuf encodedValue = this.encode(v);
            final boolean res = encodedValue.equals((Object)encodedObject);
            encodedValue.release();
            return res;
        });
        encodedObject.release();
        return result;
    }
    
    public RFuture<V> getValueAsync(final int index) {
        return this.commandExecutor.evalReadAsync(this.queueName, this.codec, RedissonTransferQueue.EVAL_REQUEST, "local id = redis.call('lindex', KEYS[1], ARGV[1]); if id ~= false then return redis.call('hget', KEYS[2], id); end return nil;", Arrays.asList(this.queueName, this.mapName), index);
    }
    
    @Override
    public Iterator<V> iterator() {
        return new RedissonListIterator<V>(0) {
            @Override
            public V getValue(final int index) {
                final RFuture<V> future = RedissonTransferQueue.this.getValueAsync(index);
                return RedissonTransferQueue.this.get(future);
            }
            
            @Override
            public V remove(final int index) {
                if (index == 0) {
                    final RFuture<V> future = RedissonTransferQueue.this.commandExecutor.evalWriteNoRetryAsync(RedissonTransferQueue.this.queueName, RedissonTransferQueue.this.codec, RedissonTransferQueue.EVAL_REQUEST, "local id = redis.call('lpop', KEYS[1]); if id ~= false then return redis.call('hget', KEYS[2], id); end return nil;", Arrays.asList(RedissonTransferQueue.this.queueName, RedissonTransferQueue.this.mapName), new Object[0]);
                    return RedissonTransferQueue.this.get(future);
                }
                final RFuture<V> future = RedissonTransferQueue.this.commandExecutor.evalWriteAsync(RedissonTransferQueue.this.queueName, RedissonTransferQueue.this.codec, RedissonTransferQueue.EVAL_REQUEST, "local id = redis.call('lindex', KEYS[1], ARGV[1]); if id ~= false then redis.call('lset', KEYS[1], ARGV[1], 'DELETED_BY_REDISSON');redis.call('lrem', KEYS[1], 1, 'DELETED_BY_REDISSON');local val = redis.call('hget', KEYS[2], id); redis.call('hdel', KEYS[2], id); return val; end; return nil;", Arrays.asList(RedissonTransferQueue.this.queueName, RedissonTransferQueue.this.mapName), index);
                return RedissonTransferQueue.this.get(future);
            }
            
            @Override
            public void fastSet(final int index, final V value) {
                throw new UnsupportedOperationException();
            }
            
            @Override
            public void add(final int index, final V value) {
                throw new UnsupportedOperationException();
            }
        };
    }
    
    @Override
    public Object[] toArray() {
        final List<V> list = this.readAll();
        return list.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        final List<V> list = this.readAll();
        return list.toArray(a);
    }
    
    @Override
    public int drainTo(final Collection<? super V> c) {
        return this.get(this.drainToAsync(c));
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c) {
        if (c == null) {
            throw new NullPointerException();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c), RedissonTransferQueue.CONVERTER), "local ids = redis.call('lrange', KEYS[1], 0, -1); local result = {};for i=1, #ids, 5000 do local vals = redis.call('hmget', KEYS[2], unpack(ids, i, math.min(i+4999, #ids))); for k,v in ipairs(vals) do table.insert(result, v); end; end; redis.call('del', KEYS[1], KEYS[2]); return result", Arrays.asList(this.queueName, this.mapName), new Object[0]);
    }
    
    @Override
    public int drainTo(final Collection<? super V> c, final int maxElements) {
        if (maxElements <= 0) {
            return 0;
        }
        return this.get(this.drainToAsync(c, maxElements));
    }
    
    @Override
    public RFuture<Integer> drainToAsync(final Collection<? super V> c, final int maxElements) {
        if (c == null) {
            throw new NullPointerException();
        }
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (MultiDecoder<Object>)new ListDrainToDecoder((Collection<Object>)c), RedissonTransferQueue.CONVERTER), "local elemNum = math.min(ARGV[1], redis.call('llen', KEYS[1])) - 1;local ids = redis.call('lrange', KEYS[1], 0, elemNum); redis.call('ltrim', KEYS[1], elemNum + 1, -1); local result = {};for i=1, #ids, 5000 do local vals = redis.call('hmget', KEYS[2], unpack(ids, i, math.min(i+4999, #ids))); redis.call('hdel', KEYS[2], unpack(ids, i, math.min(i+4999, #ids)));for k,v in ipairs(vals) do table.insert(result, v); end; end; return result", Arrays.asList(this.queueName, this.mapName), maxElements);
    }
    
    @Override
    public List<V> readAll() {
        return this.get(this.readAllAsync());
    }
    
    @Override
    public RFuture<List<V>> readAllAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, (RedisCommand<Object>)RedissonTransferQueue.EVAL_LIST, "local ids = redis.call('lrange', KEYS[1], 0, -1); local result = {};for i=1, #ids, 5000 do local vals = redis.call('hmget', KEYS[2], unpack(ids, i, math.min(i+4999, #ids))); for k,v in ipairs(vals) do table.insert(result, v); end; end; return result;", Arrays.asList(this.queueName, this.mapName), new Object[0]);
    }
    
    @Override
    public V pollFromAny(final long timeout, final TimeUnit unit, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Entry<String, V> pollFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Entry<String, V>> pollFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Entry<String, V> pollLastFromAnyWithName(final Duration timeout, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Entry<String, V>> pollLastFromAnyWithNameAsync(final Duration timeout, final String... queueNames) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Map<String, List<V>> pollFirstFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Map<String, List<V>> pollLastFromAny(final Duration duration, final int count, final String... queueNames) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollFirstFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Map<String, List<V>>> pollLastFromAnyAsync(final Duration duration, final int count, final String... queueNames) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public V pollLastAndOfferFirstTo(final String queueName, final long timeout, final TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public V takeLastAndOfferFirstTo(final String queueName) throws InterruptedException {
        throw new UnsupportedOperationException();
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
        this.commandExecutor.getServiceManager().getElementsSubscribeService().unsubscribe(listenerId);
    }
    
    @Override
    public V pollLastAndOfferFirstTo(final String queueName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<V> poll(final int limit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<V> pollFromAnyAsync(final long timeout, final TimeUnit unit, final String... queueNames) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName, final long timeout, final TimeUnit unit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<V> takeLastAndOfferFirstToAsync(final String queueName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Void> putAsync(final V value) {
        final RemotePromise<Void> future = (RemotePromise)this.service.invoke(value).toCompletableFuture();
        final CompletableFuture<Void> f = future.getAddFuture().thenApply(r -> null);
        return new CompletableFutureWrapper<Void>(f);
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e) {
        return this.addAsync(e);
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<List<V>> pollAsync(final int limit) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> containsAsync(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> containsAllAsync(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        throw new UnsupportedOperationException();
    }
    
    static {
        CONVERTER = (obj -> {
            if (obj != null) {
                final RemoteServiceRequest request = (RemoteServiceRequest)obj;
                return request.getArgs()[0];
            }
            else {
                return null;
            }
        });
        EVAL_REQUEST = new RedisStrictCommand<Object>("EVAL", RedissonTransferQueue.CONVERTER);
        EVAL_LIST = new RedisCommand("EVAL", (MultiDecoder<R>)new ObjectListReplayDecoder(), (Convertor<R>)RedissonTransferQueue.CONVERTER);
    }
    
    public static class TransferQueueServiceImpl implements TransferQueueService
    {
        private Object result;
        
        @Override
        public <V> void invoke(final V value) {
            this.result = value;
        }
        
        public Object getResult() {
            return this.result;
        }
    }
    
    @RRemoteAsync(TransferQueueService.class)
    public interface TransferQueueServiceAsync
    {
         <V> RFuture<Void> invoke(final V p0);
    }
    
    public interface TransferQueueService
    {
         <V> void invoke(final V p0);
    }
}
