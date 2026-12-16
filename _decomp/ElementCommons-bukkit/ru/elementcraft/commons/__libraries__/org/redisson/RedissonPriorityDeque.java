// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListFirstObjectDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.NoSuchElementException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPriorityDeque;

public class RedissonPriorityDeque<V> extends RedissonPriorityQueue<V> implements RPriorityDeque<V>
{
    private static final RedisCommand<Object> LRANGE_SINGLE;
    
    protected RedissonPriorityDeque(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
    }
    
    public RedissonPriorityDeque(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
    }
    
    @Override
    public int addFirstIfExists(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public int addLastIfExists(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public int addFirst(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public int addLast(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Integer> addFirstAsync(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Integer> addLastAsync(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Integer> addFirstIfExistsAsync(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Integer> addLastIfExistsAsync(final V... elements) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Void> addFirstAsync(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Void> addLastAsync(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public void addFirst(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public void addLast(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public Iterator<V> descendingIterator() {
        return new Iterator<V>() {
            private int currentIndex = RedissonPriorityDeque.this.size();
            private boolean removeExecuted;
            
            @Override
            public boolean hasNext() {
                final int size = RedissonPriorityDeque.this.size();
                return this.currentIndex > 0 && size > 0;
            }
            
            @Override
            public V next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException("No such element at index " + this.currentIndex);
                }
                --this.currentIndex;
                this.removeExecuted = false;
                return RedissonPriorityDeque.this.get(this.currentIndex);
            }
            
            @Override
            public void remove() {
                if (this.removeExecuted) {
                    throw new IllegalStateException("Element been already deleted");
                }
                RedissonPriorityDeque.this.remove(this.currentIndex);
                ++this.currentIndex;
                this.removeExecuted = true;
            }
        };
    }
    
    @Override
    public RFuture<V> getLastAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonPriorityDeque.LRANGE_SINGLE, this.getRawName(), -1, -1);
    }
    
    @Override
    public V getLast() {
        final V result = this.get(this.getLastAsync());
        if (result == null) {
            throw new NoSuchElementException();
        }
        return result;
    }
    
    @Override
    public boolean offerFirst(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Boolean> offerFirstAsync(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public boolean offerLast(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Boolean> offerLastAsync(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<V> peekFirstAsync() {
        return this.getAsync(0);
    }
    
    @Override
    public V peekFirst() {
        return this.get(this.peekFirstAsync());
    }
    
    @Override
    public V peekLast() {
        return this.get(this.peekLastAsync());
    }
    
    @Override
    public RFuture<V> peekLastAsync() {
        return this.getLastAsync();
    }
    
    @Override
    public V pollFirst() {
        return this.get(this.pollFirstAsync());
    }
    
    @Override
    public RFuture<V> pollFirstAsync() {
        return this.pollAsync();
    }
    
    @Override
    public RFuture<V> pollLastAsync() {
        return this.wrapLockedAsync(RedisCommands.RPOP, this.getRawName());
    }
    
    @Override
    public V pollLast() {
        return this.get(this.pollLastAsync());
    }
    
    @Override
    public RFuture<V> popAsync() {
        return this.pollAsync();
    }
    
    @Override
    public V pop() {
        return this.removeFirst();
    }
    
    @Override
    public void push(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Void> pushAsync(final V e) {
        throw new UnsupportedOperationException("use add or put method");
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o, final int count) {
        return this.wrapLockedAsync(() -> super.removeAsync(o, count));
    }
    
    @Override
    public RFuture<Boolean> removeFirstOccurrenceAsync(final Object o) {
        return this.removeAsync(o, 1);
    }
    
    @Override
    public boolean removeFirstOccurrence(final Object o) {
        return this.remove(o, 1);
    }
    
    @Override
    public RFuture<V> removeFirstAsync() {
        return this.pollAsync();
    }
    
    @Override
    public RFuture<V> removeLastAsync() {
        return this.pollLastAsync();
    }
    
    @Override
    public V removeLast() {
        final V value = this.get(this.removeLastAsync());
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    @Override
    public RFuture<Boolean> removeLastOccurrenceAsync(final Object o) {
        return this.removeAsync(o, -1);
    }
    
    @Override
    public boolean removeLastOccurrence(final Object o) {
        return this.remove(o, -1);
    }
    
    @Override
    public Stream<V> descendingStream() {
        return this.toStream(this.descendingIterator());
    }
    
    @Override
    public RFuture<List<V>> pollFirstAsync(final int limit) {
        return this.pollAsync(limit);
    }
    
    @Override
    public List<V> pollFirst(final int limit) {
        return this.poll(limit);
    }
    
    @Override
    public List<V> pollLast(final int limit) {
        return this.get(this.pollLastAsync(limit));
    }
    
    @Override
    public RFuture<List<V>> pollLastAsync(final int limit) {
        return this.wrapLockedAsync(() -> this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {};for i = 1, ARGV[1], 1 do local value = redis.call('rpop', KEYS[1]);if value ~= false then table.insert(result, value);else return result;end;end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), limit));
    }
    
    @Override
    public V move(final DequeMoveArgs args) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RFuture<V> moveAsync(final DequeMoveArgs args) {
        throw new UnsupportedOperationException();
    }
    
    static {
        LRANGE_SINGLE = new RedisCommand<Object>("LRANGE", new ListFirstObjectDecoder());
    }
}
