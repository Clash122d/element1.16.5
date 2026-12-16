// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RQueue;

public class RedissonQueue<V> extends BaseRedissonList<V> implements RQueue<V>
{
    public RedissonQueue(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(commandExecutor, name, redisson);
    }
    
    public RedissonQueue(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(codec, commandExecutor, name, redisson);
    }
    
    @Override
    public boolean offer(final V e) {
        return this.get(this.offerAsync(e));
    }
    
    @Override
    public RFuture<Boolean> offerAsync(final V e) {
        return this.addAsync(e);
    }
    
    public V getFirst() {
        final V value = this.getValue(0);
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    public V removeFirst() {
        final V value = this.poll();
        if (value == null) {
            throw new NoSuchElementException();
        }
        return value;
    }
    
    @Override
    public V remove() {
        return this.removeFirst();
    }
    
    @Override
    public RFuture<V> pollAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPOP, this.getRawName());
    }
    
    @Override
    public List<V> poll(final int limit) {
        return this.get(this.pollAsync(limit));
    }
    
    @Override
    public RFuture<List<V>> pollAsync(final int limit) {
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_LIST, "local result = {};for i = 1, ARGV[1], 1 do local value = redis.call('lpop', KEYS[1]);if value ~= false then table.insert(result, value);else return result;end;end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), limit);
    }
    
    @Override
    public V poll() {
        return this.get(this.pollAsync());
    }
    
    @Override
    public V element() {
        return this.getFirst();
    }
    
    @Override
    public RFuture<V> peekAsync() {
        return this.getAsync(0);
    }
    
    @Override
    public V peek() {
        return this.getValue(0);
    }
    
    @Override
    public V pollLastAndOfferFirstTo(final String queueName) {
        return this.get(this.pollLastAndOfferFirstToAsync(queueName));
    }
    
    @Override
    public RFuture<V> pollLastAndOfferFirstToAsync(final String queueName) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.RPOPLPUSH, this.getRawName(), queueName);
    }
}
