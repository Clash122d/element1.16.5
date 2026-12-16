// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListFirstObjectDecoder;
import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.queue.DequeMoveArgs;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RDeque;

public class RedissonDeque<V> extends RedissonQueue<V> implements RDeque<V>
{
    private static final RedisCommand<Object> LRANGE_SINGLE;
    
    public RedissonDeque(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
    }
    
    public RedissonDeque(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
    }
    
    @Override
    public int addFirstIfExists(final V... elements) {
        return this.get(this.addFirstIfExistsAsync(elements));
    }
    
    @Override
    public int addLastIfExists(final V... elements) {
        return this.get(this.addLastIfExistsAsync(elements));
    }
    
    @Override
    public int addFirst(final V... elements) {
        return this.get(this.addFirstAsync(elements));
    }
    
    @Override
    public int addLast(final V... elements) {
        return this.get(this.addLastAsync(elements));
    }
    
    @Override
    public RFuture<Integer> addFirstAsync(final V... elements) {
        final List<Object> args = new ArrayList<Object>(elements.length + 1);
        args.add(this.getRawName());
        this.encode(args, Arrays.asList(elements));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPUSH, args.toArray());
    }
    
    @Override
    public RFuture<Integer> addLastAsync(final V... elements) {
        final List<Object> args = new ArrayList<Object>(elements.length + 1);
        args.add(this.getRawName());
        this.encode(args, Arrays.asList(elements));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.RPUSH, args.toArray());
    }
    
    @Override
    public RFuture<Integer> addFirstIfExistsAsync(final V... elements) {
        final List<Object> args = new ArrayList<Object>(elements.length + 1);
        args.add(this.getRawName());
        this.encode(args, Arrays.asList(elements));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPUSHX, args.toArray());
    }
    
    @Override
    public RFuture<Integer> addLastIfExistsAsync(final V... elements) {
        final List<Object> args = new ArrayList<Object>(elements.length + 1);
        args.add(this.getRawName());
        this.encode(args, Arrays.asList(elements));
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.RPUSHX, args.toArray());
    }
    
    @Override
    public void addFirst(final V e) {
        this.get(this.addFirstAsync(e));
    }
    
    @Override
    public RFuture<Void> addFirstAsync(final V e) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPUSH_VOID, this.getRawName(), this.encode(e));
    }
    
    @Override
    public void addLast(final V e) {
        this.get(this.addLastAsync(e));
    }
    
    @Override
    public RFuture<Void> addLastAsync(final V e) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.RPUSH_VOID, this.getRawName(), this.encode(e));
    }
    
    @Override
    public V move(final DequeMoveArgs args) {
        return this.get(this.moveAsync(args));
    }
    
    @Override
    public RFuture<V> moveAsync(final DequeMoveArgs args) {
        final DequeMoveParams pp = (DequeMoveParams)args;
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LMOVE, this.getRawName(), pp.getDestName(), pp.getSourceDirection(), pp.getDestDirection());
    }
    
    @Override
    public Iterator<V> descendingIterator() {
        return new Iterator<V>() {
            private int currentIndex = RedissonDeque.this.size();
            private boolean removeExecuted;
            
            @Override
            public boolean hasNext() {
                final int size = RedissonDeque.this.size();
                return this.currentIndex > 0 && size > 0;
            }
            
            @Override
            public V next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException("No such element at index " + this.currentIndex);
                }
                --this.currentIndex;
                this.removeExecuted = false;
                return RedissonDeque.this.get(this.currentIndex);
            }
            
            @Override
            public void remove() {
                if (this.removeExecuted) {
                    throw new IllegalStateException("Element been already deleted");
                }
                RedissonDeque.this.remove(this.currentIndex);
                ++this.currentIndex;
                this.removeExecuted = true;
            }
        };
    }
    
    @Override
    public RFuture<V> getLastAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonDeque.LRANGE_SINGLE, this.getRawName(), -1, -1);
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
        return this.get(this.offerFirstAsync(e));
    }
    
    @Override
    public RFuture<Boolean> offerFirstAsync(final V e) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPUSH_BOOLEAN, this.getRawName(), this.encode(e));
    }
    
    @Override
    public RFuture<Boolean> offerLastAsync(final V e) {
        return this.offerAsync(e);
    }
    
    @Override
    public boolean offerLast(final V e) {
        return this.get(this.offerLastAsync(e));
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
    public RFuture<V> peekLastAsync() {
        return this.getLastAsync();
    }
    
    @Override
    public V peekLast() {
        return this.get(this.getLastAsync());
    }
    
    @Override
    public RFuture<V> pollFirstAsync() {
        return this.pollAsync();
    }
    
    @Override
    public V pollFirst() {
        return this.poll();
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
    public RFuture<V> pollLastAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.RPOP, this.getRawName());
    }
    
    @Override
    public List<V> pollLast(final int limit) {
        return this.get(this.pollLastAsync(limit));
    }
    
    @Override
    public RFuture<List<V>> pollLastAsync(final int limit) {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {};for i = 1, ARGV[1], 1 do local value = redis.call('rpop', KEYS[1]);if value ~= false then table.insert(result, value);else return result;end;end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), limit);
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
    public RFuture<Void> pushAsync(final V e) {
        return this.addFirstAsync(e);
    }
    
    @Override
    public void push(final V e) {
        this.addFirst(e);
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
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.RPOP, this.getRawName());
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
    
    static {
        LRANGE_SINGLE = new RedisCommand<Object>("LRANGE", new ListFirstObjectDecoder());
    }
}
