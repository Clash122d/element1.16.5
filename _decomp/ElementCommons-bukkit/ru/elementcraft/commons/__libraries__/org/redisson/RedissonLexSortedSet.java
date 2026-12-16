// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.SortedSet;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLexSortedSet;

public final class RedissonLexSortedSet extends RedissonScoredSortedSet<String> implements RLexSortedSet
{
    public RedissonLexSortedSet(final CommandAsyncExecutor commandExecutor, final String name, final RedissonClient redisson) {
        super(StringCodec.INSTANCE, commandExecutor, name, redisson);
    }
    
    @Override
    public int removeRange(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        return this.get(this.removeRangeAsync(fromElement, fromInclusive, toElement, toInclusive));
    }
    
    @Override
    public int removeRangeHead(final String toElement, final boolean toInclusive) {
        return this.get(this.removeRangeHeadAsync(toElement, toInclusive));
    }
    
    @Override
    public RFuture<Integer> removeRangeHeadAsync(final String toElement, final boolean toInclusive) {
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREMRANGEBYLEX, this.getRawName(), "-", toValue);
    }
    
    @Override
    public int removeRangeTail(final String fromElement, final boolean fromInclusive) {
        return this.get(this.removeRangeTailAsync(fromElement, fromInclusive));
    }
    
    @Override
    public RFuture<Integer> removeRangeTailAsync(final String fromElement, final boolean fromInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREMRANGEBYLEX, this.getRawName(), fromValue, "+");
    }
    
    @Override
    public RFuture<Integer> removeRangeAsync(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREMRANGEBYLEX, this.getRawName(), fromValue, toValue);
    }
    
    @Override
    public Collection<String> range(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        return this.get(this.rangeAsync(fromElement, fromInclusive, toElement, toInclusive));
    }
    
    @Override
    public Collection<String> rangeHead(final String toElement, final boolean toInclusive) {
        return this.get(this.rangeHeadAsync(toElement, toInclusive));
    }
    
    @Override
    public RFuture<Collection<String>> rangeHeadAsync(final String toElement, final boolean toInclusive) {
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZRANGEBYLEX, this.getRawName(), "-", toValue);
    }
    
    @Override
    public Collection<String> rangeTail(final String fromElement, final boolean fromInclusive) {
        return this.get(this.rangeTailAsync(fromElement, fromInclusive));
    }
    
    @Override
    public RFuture<Collection<String>> rangeTailAsync(final String fromElement, final boolean fromInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZRANGEBYLEX, this.getRawName(), fromValue, "+");
    }
    
    @Override
    public RFuture<Collection<String>> rangeAsync(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZRANGEBYLEX, this.getRawName(), fromValue, toValue);
    }
    
    @Override
    public Collection<String> range(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive, final int offset, final int count) {
        return this.get(this.rangeAsync(fromElement, fromInclusive, toElement, toInclusive, offset, count));
    }
    
    @Override
    public Collection<String> rangeHead(final String toElement, final boolean toInclusive, final int offset, final int count) {
        return this.get(this.rangeHeadAsync(toElement, toInclusive, offset, count));
    }
    
    @Override
    public RFuture<Collection<String>> rangeHeadAsync(final String toElement, final boolean toInclusive, final int offset, final int count) {
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZRANGEBYLEX, this.getRawName(), "-", toValue, "LIMIT", offset, count);
    }
    
    @Override
    public Collection<String> rangeTail(final String fromElement, final boolean fromInclusive, final int offset, final int count) {
        return this.get(this.rangeTailAsync(fromElement, fromInclusive, offset, count));
    }
    
    @Override
    public RFuture<Collection<String>> rangeTailAsync(final String fromElement, final boolean fromInclusive, final int offset, final int count) {
        final String fromValue = this.value(fromElement, fromInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZRANGEBYLEX, this.getRawName(), fromValue, "+", "LIMIT", offset, count);
    }
    
    @Override
    public RFuture<Collection<String>> rangeAsync(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive, final int offset, final int count) {
        final String fromValue = this.value(fromElement, fromInclusive);
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZRANGEBYLEX, this.getRawName(), fromValue, toValue, "LIMIT", offset, count);
    }
    
    @Override
    public Collection<String> rangeTailReversed(final String fromElement, final boolean fromInclusive) {
        return this.get(this.rangeTailReversedAsync(fromElement, fromInclusive));
    }
    
    @Override
    public Collection<String> rangeHeadReversed(final String toElement, final boolean toInclusive) {
        return this.get(this.rangeHeadReversedAsync(toElement, toInclusive));
    }
    
    @Override
    public Collection<String> rangeReversed(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        return this.get(this.rangeReversedAsync(fromElement, fromInclusive, toElement, toInclusive));
    }
    
    @Override
    public Collection<String> rangeTailReversed(final String fromElement, final boolean fromInclusive, final int offset, final int count) {
        return this.get(this.rangeTailReversedAsync(fromElement, fromInclusive, offset, count));
    }
    
    @Override
    public Collection<String> rangeHeadReversed(final String toElement, final boolean toInclusive, final int offset, final int count) {
        return this.get(this.rangeHeadReversedAsync(toElement, toInclusive, offset, count));
    }
    
    @Override
    public Collection<String> rangeReversed(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive, final int offset, final int count) {
        return this.get(this.rangeReversedAsync(fromElement, fromInclusive, toElement, toInclusive, offset, count));
    }
    
    @Override
    public RFuture<Collection<String>> rangeTailReversedAsync(final String fromElement, final boolean fromInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREVRANGEBYLEX, this.getRawName(), "+", fromValue);
    }
    
    @Override
    public RFuture<Collection<String>> rangeHeadReversedAsync(final String toElement, final boolean toInclusive) {
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREVRANGEBYLEX, this.getRawName(), toValue, "-");
    }
    
    @Override
    public RFuture<Collection<String>> rangeReversedAsync(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREVRANGEBYLEX, this.getRawName(), toValue, fromValue);
    }
    
    @Override
    public RFuture<Collection<String>> rangeTailReversedAsync(final String fromElement, final boolean fromInclusive, final int offset, final int count) {
        final String fromValue = this.value(fromElement, fromInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREVRANGEBYLEX, this.getRawName(), "+", fromValue, "LIMIT", offset, count);
    }
    
    @Override
    public RFuture<Collection<String>> rangeHeadReversedAsync(final String toElement, final boolean toInclusive, final int offset, final int count) {
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREVRANGEBYLEX, this.getRawName(), toValue, "-", "LIMIT", offset, count);
    }
    
    @Override
    public RFuture<Collection<String>> rangeReversedAsync(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive, final int offset, final int count) {
        final String fromValue = this.value(fromElement, fromInclusive);
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZREVRANGEBYLEX, this.getRawName(), toValue, fromValue, "LIMIT", offset, count);
    }
    
    @Override
    public int countTail(final String fromElement, final boolean fromInclusive) {
        return this.get(this.countTailAsync(fromElement, fromInclusive));
    }
    
    @Override
    public RFuture<Integer> countTailAsync(final String fromElement, final boolean fromInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZLEXCOUNT, this.getRawName(), fromValue, "+");
    }
    
    @Override
    public int countHead(final String toElement, final boolean toInclusive) {
        return this.get(this.countHeadAsync(toElement, toInclusive));
    }
    
    @Override
    public RFuture<Integer> countHeadAsync(final String toElement, final boolean toInclusive) {
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZLEXCOUNT, this.getRawName(), "-", toValue);
    }
    
    @Override
    public int count(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        return this.get(this.countAsync(fromElement, fromInclusive, toElement, toInclusive));
    }
    
    @Override
    public RFuture<Integer> countAsync(final String fromElement, final boolean fromInclusive, final String toElement, final boolean toInclusive) {
        final String fromValue = this.value(fromElement, fromInclusive);
        final String toValue = this.value(toElement, toInclusive);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZLEXCOUNT, this.getRawName(), fromValue, toValue);
    }
    
    private String value(final String fromElement, final boolean fromInclusive) {
        String fromValue = fromElement.toString();
        if (fromInclusive) {
            fromValue = "[" + fromValue;
        }
        else {
            fromValue = "(" + fromValue;
        }
        return fromValue;
    }
    
    @Override
    public RFuture<Boolean> addAsync(final String e) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZADD_BOOL_RAW, this.getRawName(), 0, e);
    }
    
    @Override
    public RFuture<Boolean> addAllAsync(final Collection<? extends String> c) {
        if (c.isEmpty()) {
            return new CompletableFutureWrapper<Boolean>(false);
        }
        final List<Object> params = new ArrayList<Object>(2 * c.size());
        params.add(this.getRawName());
        for (final Object param : c) {
            params.add(0);
            params.add(param);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.ZADD_BOOL_RAW, params.toArray());
    }
    
    @Override
    public boolean add(final String e) {
        return this.get(this.addAsync(e));
    }
    
    @Override
    public boolean addAll(final Collection<? extends String> c) {
        return this.get(this.addAllAsync(c));
    }
    
    @Override
    public Collection<String> range(final int startIndex, final int endIndex) {
        return this.valueRange(startIndex, endIndex);
    }
    
    @Override
    public RFuture<Collection<String>> rangeAsync(final int startIndex, final int endIndex) {
        return this.valueRangeAsync(startIndex, endIndex);
    }
    
    @Override
    public boolean trySetComparator(final Comparator<? super String> comparator) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Iterator<String> distributedIterator(final String iteratorName, final int count) {
        return this.distributedIterator(iteratorName, null, count);
    }
    
    @Override
    public Comparator<? super String> comparator() {
        return null;
    }
    
    @Override
    public SortedSet<String> subSet(final String fromElement, final String toElement) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SortedSet<String> headSet(final String toElement) {
        return this.subSet(null, toElement);
    }
    
    @Override
    public SortedSet<String> tailSet(final String fromElement) {
        return this.subSet(fromElement, null);
    }
}
