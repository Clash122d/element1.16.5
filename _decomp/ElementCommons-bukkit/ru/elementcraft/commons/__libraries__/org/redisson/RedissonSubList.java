// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.Convertor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisStrictCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.IntegerReplayConvertor;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RList;

public class RedissonSubList<V> extends RedissonList<V> implements RList<V>
{
    final int fromIndex;
    AtomicInteger toIndex;
    int size;
    
    protected RedissonSubList(final Codec codec, final CommandAsyncExecutor commandExecutor, final String name, final int fromIndex, final int toIndex) {
        super(codec, commandExecutor, name, null);
        this.toIndex = new AtomicInteger();
        this.size = -1;
        this.fromIndex = fromIndex;
        this.toIndex.set(toIndex);
    }
    
    @Override
    public RFuture<Integer> sizeAsync() {
        if (this.size != -1) {
            return new CompletableFutureWrapper<Integer>(this.size);
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, new RedisStrictCommand<Object>("LLEN", (Convertor<Object>)new IntegerReplayConvertor() {
            @Override
            public Integer convert(final Object obj) {
                final int size = ((Long)obj).intValue();
                final int subListLen = Math.min(size, RedissonSubList.this.toIndex.get()) - RedissonSubList.this.fromIndex;
                return Math.max(subListLen, 0);
            }
        }), this.getRawName());
    }
    
    @Override
    public RFuture<List<V>> readAllAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LRANGE, this.getRawName(), this.fromIndex, this.toIndex.get() - 1);
    }
    
    @Override
    public RFuture<Boolean> addAsync(final V e) {
        return this.addAllAsync(this.toIndex.get() - this.fromIndex, (Collection<? extends V>)Collections.singleton(e));
    }
    
    @Override
    public RFuture<Boolean> removeAsync(final Object o) {
        return this.removeAllAsync(Collections.singleton(o), 1);
    }
    
    @Override
    public RFuture<Boolean> containsAllAsync(final Collection<?> c) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.fromIndex);
        params.add(this.toIndex.get() - 1);
        this.encode(params, c);
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local fromIndex = table.remove(ARGV, 1);local toIndex = table.remove(ARGV, 1);local items = redis.call('lrange', KEYS[1], tonumber(fromIndex), tonumber(toIndex)) for i=1, #items do for j = #ARGV, 1, -1 do if items[i] == ARGV[j] then table.remove(ARGV, j) end end end return #ARGV == 0 and 1 or 0", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends V> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        return this.addAllAsync(this.toIndex.get() - this.fromIndex, c);
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final int index, final Collection<? extends V> coll) {
        this.checkIndex(index);
        if (coll.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        if (index == 0) {
            final List<Object> elements = new ArrayList<Object>();
            this.encode(elements, coll);
            Collections.reverse(elements);
            elements.add(0, this.getRawName());
            return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPUSH_BOOLEAN, elements.toArray());
        }
        final List<Object> args = new ArrayList<Object>(coll.size() + 1);
        args.add(index);
        this.encode(args, coll);
        return this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local ind = table.remove(ARGV, 1); local size = redis.call('llen', KEYS[1]); assert(tonumber(ind) <= size, 'index: ' .. ind .. ' but current size: ' .. size); local tail = redis.call('lrange', KEYS[1], ind, -1); redis.call('ltrim', KEYS[1], 0, ind - 1); for i=1, #ARGV, 5000 do redis.call('rpush', KEYS[1], unpack(ARGV, i, math.min(i+4999, #ARGV))); end; if #tail > 0 then for i=1, #tail, 5000 do redis.call('rpush', KEYS[1], unpack(tail, i, math.min(i+4999, #tail))); end end;return 1;", (List<Object>)Collections.singletonList(this.getRawName()), args.toArray());
    }
    
    @Override
    public RFuture<Boolean> removeAllAsync(final Collection<?> c) {
        return this.removeAllAsync(c, 0);
    }
    
    private RFuture<Boolean> removeAllAsync(final Collection<?> c, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.fromIndex);
        params.add(this.toIndex.get() - 1);
        params.add(count);
        this.encode(params, c);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local v = 0; local fromIndex = table.remove(ARGV, 1);local toIndex = table.remove(ARGV, 1);local count = table.remove(ARGV, 1);local items = redis.call('lrange', KEYS[1], fromIndex, toIndex); for i=1, #items do for j = 1, #ARGV, 1 do if items[i] == ARGV[j] then redis.call('lrem', KEYS[1], count, ARGV[j]); v = 1; end; end; end; return v; ", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public RFuture<Boolean> retainAllAsync(final Collection<?> c) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.fromIndex);
        params.add(this.toIndex.get() - 1);
        this.encode(params, c);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local changed = 0 local fromIndex = table.remove(ARGV, 1);local toIndex = table.remove(ARGV, 1);local items = redis.call('lrange', KEYS[1], fromIndex, toIndex) local i = 1 while i <= #items do local element = items[i] local isInAgrs = false for j = 1, #ARGV, 1 do if ARGV[j] == element then isInAgrs = true break end end if isInAgrs == false then redis.call('LREM', KEYS[1], 0, element) changed = 1 end i = i + 1 end return changed ", (List<Object>)Collections.singletonList(this.getRawName()), params.toArray());
    }
    
    @Override
    public void clear() {
        if (this.fromIndex == 0) {
            this.get(this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LTRIM, this.getRawName(), this.toIndex, -1));
            this.size = 0;
            return;
        }
        this.get(this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_VOID, "local tail = redis.call('lrange', KEYS[1], ARGV[2], -1); redis.call('ltrim', KEYS[1], 0, ARGV[1] - 1); if #tail > 0 then for i=1, #tail, 5000 do redis.call('rpush', KEYS[1], unpack(tail, i, math.min(i+4999, #tail))); end end;", (List<Object>)Collections.singletonList(this.getRawName()), this.fromIndex, this.toIndex));
        this.size = 0;
    }
    
    @Override
    public RFuture<V> getAsync(final int index) {
        this.checkIndex(index);
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.LINDEX, this.getRawName(), index);
    }
    
    @Override
    public V get(final int index) {
        return this.getValue(index);
    }
    
    @Override
    V getValue(final int index) {
        return this.get(this.getAsync(index));
    }
    
    private void checkIndex(final int index) {
        if (index < this.fromIndex || index >= this.toIndex.get()) {
            throw new IndexOutOfBoundsException("index: " + index + " but current fromIndex: " + this.fromIndex + " toIndex: " + this.toIndex);
        }
    }
    
    @Override
    public V set(final int index, final V element) {
        return this.get((RFuture<V>)this.setAsync(index, (V)element));
    }
    
    @Override
    public RFuture<V> setAsync(final int index, final V element) {
        this.checkIndex(index);
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('lindex', KEYS[1], ARGV[1]); redis.call('lset', KEYS[1], ARGV[1], ARGV[2]); return v", (List<Object>)Collections.singletonList(this.getRawName()), index, this.encode(element));
    }
    
    @Override
    public void fastSet(final int index, final V element) {
        this.get(this.fastSetAsync(index, element));
    }
    
    @Override
    public RFuture<Void> fastSetAsync(final int index, final V element) {
        this.checkIndex(index);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LSET, this.getRawName(), index, this.encode(element));
    }
    
    @Override
    public void add(final int index, final V element) {
        this.addAll(index, (Collection<? extends V>)Collections.singleton(element));
    }
    
    @Override
    public V remove(final int index) {
        this.checkIndex(index);
        final V v = this.removeInner(index);
        this.toIndex.decrementAndGet();
        return v;
    }
    
    private V removeInner(final int index) {
        if (index == 0) {
            final RFuture<V> f = this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.LPOP, this.getRawName());
            return this.get(f);
        }
        final RFuture<V> f = this.commandExecutor.evalWriteNoRetryAsync(this.getRawName(), this.codec, RedisCommands.EVAL_OBJECT, "local v = redis.call('lindex', KEYS[1], ARGV[1]); local tail = redis.call('lrange', KEYS[1], ARGV[1] + 1, -1);redis.call('ltrim', KEYS[1], 0, ARGV[1] - 1);if #tail > 0 then for i=1, #tail, 5000 do redis.call('rpush', KEYS[1], unpack(tail, i, math.min(i+4999, #tail))); end end;return v", (List<Object>)Collections.singletonList(this.getRawName()), this.fromIndex + index);
        return this.get(f);
    }
    
    @Override
    public <R> RFuture<R> indexOfAsync(final Object o, final Convertor<R> convertor) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, new RedisCommand<Object>("EVAL", (Convertor<Object>)convertor), "local items = redis.call('lrange', KEYS[1], tonumber(ARGV[2]), tonumber(ARGV[3])) for i=1,#items do if items[i] == ARGV[1] then return tonumber(ARGV[2]) + i - 1; end; end; return -1; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(o), this.fromIndex, this.toIndex.get() - 1);
    }
    
    @Override
    public RFuture<Integer> lastIndexOfAsync(final Object o) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedisCommands.EVAL_INTEGER, "local key = KEYS[1] local obj = table.remove(ARGV, 1);local fromIndex = table.remove(ARGV, 1);local toIndex = table.remove(ARGV, 1);local items = redis.call('lrange', key, fromIndex, toIndex) for i = #items, 1, -1 do if items[i] == obj then return tonumber(fromIndex) + i - 1; end; end; return -1; ", (List<Object>)Collections.singletonList(this.getRawName()), this.encode(o), this.fromIndex, this.toIndex.get() - 1);
    }
    
    @Override
    public ListIterator<V> listIterator() {
        return this.listIterator(this.fromIndex);
    }
    
    @Override
    public ListIterator<V> listIterator(final int fromIndex) {
        this.checkIndex(fromIndex);
        return new ListIterator<V>() {
            private V prevCurrentValue;
            private V nextCurrentValue;
            private V currentValueHasRead;
            private int currentIndex = fromIndex - 1;
            private boolean hasBeenModified = true;
            
            @Override
            public boolean hasNext() {
                if (this.currentIndex == RedissonSubList.this.toIndex.get() - 1) {
                    return false;
                }
                final V val = RedissonSubList.this.getValue(this.currentIndex + 1);
                if (val != null) {
                    this.nextCurrentValue = val;
                }
                return val != null;
            }
            
            @Override
            public V next() {
                if (this.nextCurrentValue == null && !this.hasNext()) {
                    throw new NoSuchElementException("No such element at index " + this.currentIndex);
                }
                ++this.currentIndex;
                this.currentValueHasRead = this.nextCurrentValue;
                this.nextCurrentValue = null;
                this.hasBeenModified = false;
                return this.currentValueHasRead;
            }
            
            @Override
            public void remove() {
                if (this.currentValueHasRead == null) {
                    throw new IllegalStateException("Neither next nor previous have been called");
                }
                if (this.hasBeenModified) {
                    throw new IllegalStateException("Element been already deleted");
                }
                RedissonSubList.this.removeInner(this.currentIndex - fromIndex);
                RedissonSubList.this.toIndex.decrementAndGet();
                this.hasBeenModified = true;
                this.currentValueHasRead = null;
            }
            
            @Override
            public boolean hasPrevious() {
                if (this.currentIndex <= fromIndex - 1) {
                    return false;
                }
                final V val = RedissonSubList.this.getValue(this.currentIndex);
                if (val != null) {
                    this.prevCurrentValue = val;
                }
                return val != null;
            }
            
            @Override
            public V previous() {
                if (this.prevCurrentValue == null && !this.hasPrevious()) {
                    throw new NoSuchElementException("No such element at index " + this.currentIndex);
                }
                --this.currentIndex;
                this.hasBeenModified = false;
                this.currentValueHasRead = this.prevCurrentValue;
                this.prevCurrentValue = null;
                return this.currentValueHasRead;
            }
            
            @Override
            public int nextIndex() {
                return this.currentIndex + 1;
            }
            
            @Override
            public int previousIndex() {
                return this.currentIndex;
            }
            
            @Override
            public void set(final V e) {
                if (this.hasBeenModified) {
                    throw new IllegalStateException();
                }
                RedissonSubList.this.set(this.currentIndex, e);
            }
            
            @Override
            public void add(final V e) {
                RedissonSubList.this.add(this.currentIndex + 1, e);
                ++this.currentIndex;
                this.hasBeenModified = true;
            }
        };
    }
    
    @Override
    public RList<V> subList(final int fromIndex, final int toIndex) {
        if (fromIndex < this.fromIndex || toIndex >= this.toIndex.get()) {
            throw new IndexOutOfBoundsException("fromIndex: " + fromIndex + " toIndex: " + toIndex);
        }
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("fromIndex: " + fromIndex + " toIndex: " + toIndex);
        }
        return new RedissonSubList(this.codec, this.commandExecutor, this.getRawName(), fromIndex, toIndex);
    }
    
    @Override
    public RFuture<Void> trimAsync(final int fromIndex, final int toIndex) {
        if (fromIndex < this.fromIndex || toIndex >= this.toIndex.get()) {
            throw new IndexOutOfBoundsException("fromIndex: " + fromIndex + " toIndex: " + toIndex);
        }
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("fromIndex: " + fromIndex + " toIndex: " + toIndex);
        }
        return super.trimAsync(fromIndex, toIndex);
    }
    
    @Override
    public void trim(final int fromIndex, final int toIndex) {
        this.get(this.trimAsync(fromIndex, toIndex));
    }
    
    @Override
    public String toString() {
        final Iterator<V> it = this.iterator();
        if (!it.hasNext()) {
            return "[]";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            final V e = it.next();
            sb.append((e == this) ? "(this Collection)" : e);
            if (!it.hasNext()) {
                break;
            }
            sb.append(',').append(' ');
        }
        return sb.append(']').toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        final Iterator<V> e1 = this.iterator();
        final Iterator<?> e2 = ((List)o).iterator();
        while (e1.hasNext() && e2.hasNext()) {
            final V o2 = e1.next();
            final Object o3 = e2.next();
            if (o2 == null) {
                if (o3 == null) {
                    continue;
                }
                return false;
            }
            else {
                if (!o2.equals(o3)) {
                    return false;
                }
                continue;
            }
        }
        return !e1.hasNext() && !e2.hasNext();
    }
    
    @Override
    public int hashCode() {
        int hashCode = 1;
        for (final V e : this) {
            hashCode = 31 * hashCode + ((e == null) ? 0 : e.hashCode());
        }
        return hashCode;
    }
}
