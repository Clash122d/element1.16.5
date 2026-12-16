// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StreamTrimListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.TrackingListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StreamRemoveGroupListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StreamCreateGroupListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StreamRemoveConsumerListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StreamCreateConsumerListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StreamRemoveListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StreamAddListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ObjectListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamTrimParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamTrimArgs;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamConsumer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapReplayDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.CodecDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.StreamInfoDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamInfo;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamAddParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamAddArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamReadParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamReadArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamMultiReadParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamMultiReadArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamReadGroupParams;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamMultiReadGroupParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamReadGroupArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamMultiReadGroupArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.api.FastAutoClaimResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.AutoClaimResult;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.PendingEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.api.PendingResult;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.LinkedList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamCreateGroupParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.stream.StreamCreateGroupArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RStream;

public class RedissonStream<K, V> extends RedissonExpirable implements RStream<K, V>
{
    private static final RedisCommand<Map<StreamMessageId, Map<Object, Object>>> EVAL_XRANGE;
    
    public RedissonStream(final Codec codec, final CommandAsyncExecutor connectionManager, final String name) {
        super(codec, connectionManager, name);
    }
    
    public RedissonStream(final CommandAsyncExecutor connectionManager, final String name) {
        super(connectionManager, name);
    }
    
    protected void checkKey(final Object key) {
        if (key == null) {
            throw new NullPointerException("key can't be null");
        }
    }
    
    protected void checkValue(final Object value) {
        if (value == null) {
            throw new NullPointerException("value can't be null");
        }
    }
    
    @Override
    public void createGroup(final StreamCreateGroupArgs args) {
        this.get(this.createGroupAsync(args));
    }
    
    @Override
    public RFuture<Void> createGroupAsync(final StreamCreateGroupArgs args) {
        final StreamCreateGroupParams pps = (StreamCreateGroupParams)args;
        final List<Object> params = new LinkedList<Object>();
        params.add("CREATE");
        params.add(this.getRawName());
        params.add(pps.getName());
        params.add(pps.getId());
        if (pps.isMakeStream()) {
            params.add("MKSTREAM");
        }
        if (pps.getEntriesRead() > 0) {
            params.add("ENTRIESREAD");
            params.add(pps.getEntriesRead());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XGROUP, params.toArray());
    }
    
    @Override
    public RFuture<Long> ackAsync(final String groupName, final StreamMessageId... ids) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        params.add(groupName);
        params.addAll(Arrays.asList(ids));
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XACK, params.toArray());
    }
    
    @Override
    public long ack(final String groupName, final StreamMessageId... id) {
        return this.get(this.ackAsync(groupName, id));
    }
    
    @Override
    public RFuture<PendingResult> getPendingInfoAsync(final String groupName) {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XPENDING, this.getRawName(), groupName);
    }
    
    @Override
    public PendingResult getPendingInfo(final String groupName) {
        return this.get(this.getPendingInfoAsync(groupName));
    }
    
    @Override
    public RFuture<List<PendingEntry>> listPendingAsync(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XPENDING_ENTRIES, this.getRawName(), groupName, startId, endId, count, consumerName);
    }
    
    @Override
    public RFuture<List<PendingEntry>> listPendingAsync(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XPENDING_ENTRIES, this.getRawName(), groupName, startId, endId, count);
    }
    
    @Override
    public RFuture<List<PendingEntry>> listPendingAsync(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XPENDING_ENTRIES, this.getRawName(), groupName, "IDLE", idleTimeUnit.toMillis(idleTime), startId, endId, count);
    }
    
    @Override
    public RFuture<List<PendingEntry>> listPendingAsync(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XPENDING_ENTRIES, this.getRawName(), groupName, "IDLE", idleTimeUnit.toMillis(idleTime), startId, endId, count, consumerName);
    }
    
    @Override
    public List<PendingEntry> listPending(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.get(this.listPendingAsync(groupName, startId, endId, count));
    }
    
    @Override
    public List<PendingEntry> listPending(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.get(this.listPendingAsync(groupName, consumerName, startId, endId, count));
    }
    
    @Override
    public List<PendingEntry> listPending(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.get(this.listPendingAsync(groupName, startId, endId, idleTime, idleTimeUnit, count));
    }
    
    @Override
    public List<PendingEntry> listPending(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.get(this.listPendingAsync(groupName, consumerName, startId, endId, idleTime, idleTimeUnit, count));
    }
    
    @Override
    public List<StreamMessageId> fastClaim(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId... ids) {
        return this.get(this.fastClaimAsync(groupName, consumerName, idleTime, idleTimeUnit, ids));
    }
    
    @Override
    public RFuture<List<StreamMessageId>> fastClaimAsync(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId... ids) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        params.add(groupName);
        params.add(consumerName);
        params.add(idleTimeUnit.toMillis(idleTime));
        for (final StreamMessageId id : ids) {
            params.add(id.toString());
        }
        params.add("JUSTID");
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XCLAIM_IDS, params.toArray());
    }
    
    @Override
    public AutoClaimResult<K, V> autoClaim(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId startId, final int count) {
        return this.get(this.autoClaimAsync(groupName, consumerName, idleTime, idleTimeUnit, startId, count));
    }
    
    @Override
    public RFuture<AutoClaimResult<K, V>> autoClaimAsync(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId startId, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        params.add(groupName);
        params.add(consumerName);
        params.add(idleTimeUnit.toMillis(idleTime));
        params.add(startId.toString());
        params.add("COUNT");
        params.add(count);
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.XAUTOCLAIM, params.toArray());
    }
    
    @Override
    public FastAutoClaimResult fastAutoClaim(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId startId, final int count) {
        return this.get(this.fastAutoClaimAsync(groupName, consumerName, idleTime, idleTimeUnit, startId, count));
    }
    
    @Override
    public Map<String, Map<StreamMessageId, Map<K, V>>> readGroup(final String groupName, final String consumerName, final StreamMultiReadGroupArgs args) {
        return this.get(this.readGroupAsync(groupName, consumerName, args));
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> readGroup(final String groupName, final String consumerName, final StreamReadGroupArgs args) {
        return this.get(this.readGroupAsync(groupName, consumerName, args));
    }
    
    @Override
    public RFuture<Map<String, Map<StreamMessageId, Map<K, V>>>> readGroupAsync(final String groupName, final String consumerName, final StreamMultiReadGroupArgs args) {
        final StreamMultiReadGroupParams rp = (StreamMultiReadGroupParams)args;
        final List<Object> params = new ArrayList<Object>();
        params.add("GROUP");
        params.add(groupName);
        params.add(consumerName);
        if (rp.getCount() > 0) {
            params.add("COUNT");
            params.add(rp.getCount());
        }
        if (rp.getTimeout() != null) {
            params.add("BLOCK");
            params.add(rp.getTimeout().toMillis());
        }
        if (rp.isNoAck()) {
            params.add("NOACK");
        }
        params.add("STREAMS");
        params.add(this.getRawName());
        params.addAll(rp.getOffsets().keySet());
        if (rp.getId1() == null) {
            params.add(">");
        }
        else {
            params.add(rp.getId1().toString());
        }
        for (final StreamMessageId nextId : rp.getOffsets().values()) {
            params.add(nextId.toString());
        }
        if (rp.getTimeout() != null) {
            return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.XREADGROUP_BLOCKING, params.toArray());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.XREADGROUP, params.toArray());
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> readGroupAsync(final String groupName, final String consumerName, final StreamReadGroupArgs args) {
        final StreamReadGroupParams rp = (StreamReadGroupParams)args;
        final List<Object> params = new ArrayList<Object>();
        params.add("GROUP");
        params.add(groupName);
        params.add(consumerName);
        if (rp.getCount() > 0) {
            params.add("COUNT");
            params.add(rp.getCount());
        }
        if (rp.getTimeout() != null) {
            params.add("BLOCK");
            params.add(rp.getTimeout().toMillis());
        }
        if (rp.isNoAck()) {
            params.add("NOACK");
        }
        params.add("STREAMS");
        params.add(this.getRawName());
        if (rp.getId1() == null) {
            params.add(">");
        }
        else {
            params.add(rp.getId1().toString());
        }
        if (rp.getTimeout() != null) {
            return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.XREADGROUP_BLOCKING_SINGLE, params.toArray());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.XREADGROUP_SINGLE, params.toArray());
    }
    
    @Override
    public RFuture<FastAutoClaimResult> fastAutoClaimAsync(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId startId, final int count) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        params.add(groupName);
        params.add(consumerName);
        params.add(idleTimeUnit.toMillis(idleTime));
        params.add(startId.toString());
        params.add("COUNT");
        params.add(count);
        params.add("JUSTID");
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.XAUTOCLAIM_IDS, params.toArray());
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> claimAsync(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId... ids) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        params.add(groupName);
        params.add(consumerName);
        params.add(idleTimeUnit.toMillis(idleTime));
        for (final StreamMessageId id : ids) {
            params.add(id.toString());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.XCLAIM, params.toArray());
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> claim(final String groupName, final String consumerName, final long idleTime, final TimeUnit idleTimeUnit, final StreamMessageId... ids) {
        return this.get(this.claimAsync(groupName, consumerName, idleTime, idleTimeUnit, ids));
    }
    
    private <R> RFuture<R> addAllCustomAsync(final StreamMessageId id, final Map<K, V> entries, final int trimLen, final boolean trimStrict) {
        final List<Object> params = new ArrayList<Object>(entries.size() * 2 + 1);
        params.add(this.getRawName());
        if (trimLen > 0) {
            params.add("MAXLEN");
            if (!trimStrict) {
                params.add("~");
            }
            params.add(trimLen);
        }
        if (id == null) {
            params.add("*");
        }
        else {
            params.add(id.toString());
        }
        for (final Map.Entry<? extends K, ? extends V> t : entries.entrySet()) {
            this.checkKey(t.getKey());
            this.checkValue(t.getValue());
            params.add(this.encodeMapKey(t.getKey()));
            params.add(this.encodeMapValue(t.getValue()));
        }
        if (id == null) {
            return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XADD, params.toArray());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XADD_VOID, params.toArray());
    }
    
    @Override
    public long size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XLEN, this.getRawName());
    }
    
    @Override
    public Map<String, Map<StreamMessageId, Map<K, V>>> read(final StreamMultiReadArgs args) {
        return this.get(this.readAsync(args));
    }
    
    @Override
    public RFuture<Map<String, Map<StreamMessageId, Map<K, V>>>> readAsync(final StreamMultiReadArgs args) {
        final StreamMultiReadParams rp = (StreamMultiReadParams)args;
        final List<Object> params = new ArrayList<Object>();
        if (rp.getCount() > 0) {
            params.add("COUNT");
            params.add(rp.getCount());
        }
        if (rp.getTimeout() != null) {
            params.add("BLOCK");
            params.add(rp.getTimeout().toMillis());
        }
        params.add("STREAMS");
        params.add(this.getRawName());
        params.addAll(rp.getOffsets().keySet());
        params.add(rp.getId1());
        for (final StreamMessageId nextId : rp.getOffsets().values()) {
            params.add(nextId.toString());
        }
        if (rp.getTimeout() != null) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.XREAD_BLOCKING, params.toArray());
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.XREAD, params.toArray());
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> read(final StreamReadArgs args) {
        return this.get(this.readAsync(args));
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> readAsync(final StreamReadArgs args) {
        final StreamReadParams rp = (StreamReadParams)args;
        final List<Object> params = new ArrayList<Object>();
        if (rp.getCount() > 0) {
            params.add("COUNT");
            params.add(rp.getCount());
        }
        if (rp.getTimeout() != null) {
            params.add("BLOCK");
            params.add(rp.getTimeout().toMillis());
        }
        params.add("STREAMS");
        params.add(this.getRawName());
        params.add(rp.getId1());
        if (rp.getTimeout() != null) {
            return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.XREAD_BLOCKING_SINGLE, params.toArray());
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.XREAD_SINGLE, params.toArray());
    }
    
    @Override
    public StreamMessageId add(final StreamAddArgs<K, V> args) {
        return this.get(this.addAsync(args));
    }
    
    @Override
    public void add(final StreamMessageId id, final StreamAddArgs<K, V> args) {
        this.get(this.addAsync(id, args));
    }
    
    @Override
    public RFuture<StreamMessageId> addAsync(final StreamAddArgs<K, V> args) {
        return this.addCustomAsync(null, args);
    }
    
    @Override
    public RFuture<Void> addAsync(final StreamMessageId id, final StreamAddArgs<K, V> args) {
        return this.addCustomAsync(id, args);
    }
    
    public <R> RFuture<R> addCustomAsync(final StreamMessageId id, final StreamAddArgs<K, V> args) {
        final StreamAddParams<K, V> pps = (StreamAddParams)args;
        final List<Object> params = new LinkedList<Object>();
        params.add(this.getRawName());
        if (pps.isNoMakeStream()) {
            params.add("NOMKSTREAM");
        }
        if (pps.getMaxLen() > 0) {
            params.add("MAXLEN");
            if (!pps.isTrimStrict()) {
                params.add("~");
            }
            params.add(pps.getMaxLen());
        }
        if (pps.getMinId() != null) {
            params.add("MINID");
            if (!pps.isTrimStrict()) {
                params.add("~");
            }
            params.add(pps.getMinId());
        }
        if (pps.getLimit() > 0) {
            params.add("LIMIT");
            params.add(pps.getLimit());
        }
        if (id == null) {
            params.add("*");
        }
        else {
            params.add(id.toString());
        }
        for (final Map.Entry<? extends K, ? extends V> t : pps.getEntries().entrySet()) {
            this.checkKey(t.getKey());
            this.checkValue(t.getValue());
            params.add(this.encodeMapKey(t.getKey()));
            params.add(this.encodeMapValue(t.getValue()));
        }
        if (id == null) {
            return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XADD, params.toArray());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XADD_VOID, params.toArray());
    }
    
    private <R> RFuture<R> addCustomAsync(final StreamMessageId id, final K key, final V value, final int trimLen, final boolean trimStrict) {
        final List<Object> params = new LinkedList<Object>();
        params.add(this.getRawName());
        if (trimLen > 0) {
            params.add("MAXLEN");
            if (!trimStrict) {
                params.add("~");
            }
            params.add(trimLen);
        }
        if (id == null) {
            params.add("*");
        }
        else {
            params.add(id.toString());
        }
        this.checkKey(key);
        this.checkValue(value);
        params.add(this.encodeMapKey(key));
        params.add(this.encodeMapValue(value));
        if (id == null) {
            return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XADD, params.toArray());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XADD_VOID, params.toArray());
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> rangeAsync(final int count, final StreamMessageId startId, final StreamMessageId endId) {
        final List<Object> params = new LinkedList<Object>();
        params.add(this.getRawName());
        params.add(startId);
        params.add(endId);
        if (count > 0) {
            params.add("COUNT");
            params.add(count);
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.XRANGE, params.toArray());
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> range(final int count, final StreamMessageId startId, final StreamMessageId endId) {
        return this.get(this.rangeAsync(count, startId, endId));
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> rangeReversedAsync(final int count, final StreamMessageId startId, final StreamMessageId endId) {
        final List<Object> params = new LinkedList<Object>();
        params.add(this.getRawName());
        params.add(startId);
        params.add(endId);
        if (count > 0) {
            params.add("COUNT");
            params.add(count);
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.XREVRANGE, params.toArray());
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> rangeReversed(final int count, final StreamMessageId startId, final StreamMessageId endId) {
        return this.get(this.rangeReversedAsync(count, startId, endId));
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> rangeAsync(final StreamMessageId startId, final StreamMessageId endId) {
        return this.rangeAsync(0, startId, endId);
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> rangeReversedAsync(final StreamMessageId startId, final StreamMessageId endId) {
        return this.rangeReversedAsync(0, startId, endId);
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> range(final StreamMessageId startId, final StreamMessageId endId) {
        return this.range(0, startId, endId);
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> rangeReversed(final StreamMessageId startId, final StreamMessageId endId) {
        return this.rangeReversed(0, startId, endId);
    }
    
    @Override
    public RFuture<Long> removeAsync(final StreamMessageId... ids) {
        final List<Object> params = new ArrayList<Object>();
        params.add(this.getRawName());
        params.addAll(Arrays.asList(ids));
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XDEL, params.toArray());
    }
    
    @Override
    public long remove(final StreamMessageId... ids) {
        return this.get(this.removeAsync(ids));
    }
    
    @Override
    public RFuture<Void> removeGroupAsync(final String groupName) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XGROUP, "DESTROY", this.getRawName(), groupName);
    }
    
    @Override
    public void removeGroup(final String groupName) {
        this.get(this.removeGroupAsync(groupName));
    }
    
    @Override
    public void createConsumer(final String groupName, final String consumerName) {
        this.get(this.createConsumerAsync(groupName, consumerName));
    }
    
    @Override
    public RFuture<Void> createConsumerAsync(final String groupName, final String consumerName) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XGROUP, "CREATECONSUMER", this.getRawName(), groupName, consumerName);
    }
    
    @Override
    public RFuture<Long> removeConsumerAsync(final String groupName, final String consumerName) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XGROUP_LONG, "DELCONSUMER", this.getRawName(), groupName, consumerName);
    }
    
    @Override
    public long removeConsumer(final String groupName, final String consumerName) {
        return this.get(this.removeConsumerAsync(groupName, consumerName));
    }
    
    @Override
    public RFuture<Void> updateGroupMessageIdAsync(final String groupName, final StreamMessageId id) {
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XGROUP, "SETID", this.getRawName(), groupName, id);
    }
    
    @Override
    public void updateGroupMessageId(final String groupName, final StreamMessageId id) {
        this.get(this.updateGroupMessageIdAsync(groupName, id));
    }
    
    @Override
    public StreamInfo<K, V> getInfo() {
        return this.get(this.getInfoAsync());
    }
    
    @Override
    public RFuture<StreamInfo<K, V>> getInfoAsync() {
        final RedisCommand<StreamInfo<Object, Object>> xinfoStream = new RedisCommand<StreamInfo<Object, Object>>("XINFO", "STREAM", (MultiDecoder<StreamInfo<Object, Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new StreamInfoDecoder(), new CodecDecoder(), new ObjectMapReplayDecoder(this.codec) }));
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, xinfoStream, this.getRawName());
    }
    
    @Override
    public List<StreamGroup> listGroups() {
        return this.get(this.listGroupsAsync());
    }
    
    @Override
    public RFuture<List<StreamGroup>> listGroupsAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XINFO_GROUPS, this.getRawName());
    }
    
    @Override
    public List<StreamConsumer> listConsumers(final String groupName) {
        return this.get(this.listConsumersAsync(groupName));
    }
    
    @Override
    public RFuture<List<StreamConsumer>> listConsumersAsync(final String groupName) {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XINFO_CONSUMERS, this.getRawName(), groupName);
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedissonStream.EVAL_XRANGE, "local pendingData = redis.call('xpending', KEYS[1], ARGV[1], ARGV[2], ARGV[3], ARGV[4]);local result = {}; for i = 1, #pendingData, 1 do local value = redis.call('xrange', KEYS[1], pendingData[i][1], pendingData[i][1]);table.insert(result, value[1]);end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), groupName, startId, endId, count);
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedissonStream.EVAL_XRANGE, "local pendingData = redis.call('xpending', KEYS[1], ARGV[1], ARGV[2], ARGV[3], ARGV[4], ARGV[5]);local result = {}; for i = 1, #pendingData, 1 do local value = redis.call('xrange', KEYS[1], pendingData[i][1], pendingData[i][1]);table.insert(result, value[1]);end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), groupName, startId, endId, count, consumerName);
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedissonStream.EVAL_XRANGE, "local pendingData = redis.call('xpending', KEYS[1], ARGV[1], 'IDLE', ARGV[2], ARGV[3], ARGV[4], ARGV[5]);local result = {}; for i = 1, #pendingData, 1 do local value = redis.call('xrange', KEYS[1], pendingData[i][1], pendingData[i][1]);table.insert(result, value[1]);end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), groupName, idleTimeUnit.toMillis(idleTime), startId, endId, count);
    }
    
    @Override
    public RFuture<Map<StreamMessageId, Map<K, V>>> pendingRangeAsync(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.commandExecutor.evalReadAsync(this.getRawName(), this.codec, RedissonStream.EVAL_XRANGE, "local pendingData = redis.call('xpending', KEYS[1], ARGV[1], 'IDLE', ARGV[2], ARGV[3], ARGV[4], ARGV[5], ARGV[6]);local result = {}; for i = 1, #pendingData, 1 do local value = redis.call('xrange', KEYS[1], pendingData[i][1], pendingData[i][1]);table.insert(result, value[1]);end; return result;", (List<Object>)Collections.singletonList(this.getRawName()), groupName, idleTimeUnit.toMillis(idleTime), startId, endId, count, consumerName);
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> pendingRange(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.get(this.pendingRangeAsync(groupName, startId, endId, idleTime, idleTimeUnit, count));
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> pendingRange(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final long idleTime, final TimeUnit idleTimeUnit, final int count) {
        return this.get(this.pendingRangeAsync(groupName, consumerName, startId, endId, idleTime, idleTimeUnit, count));
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> pendingRange(final String groupName, final String consumerName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.get(this.pendingRangeAsync(groupName, consumerName, startId, endId, count));
    }
    
    @Override
    public Map<StreamMessageId, Map<K, V>> pendingRange(final String groupName, final StreamMessageId startId, final StreamMessageId endId, final int count) {
        return this.get(this.pendingRangeAsync(groupName, startId, endId, count));
    }
    
    @Override
    public long trim(final StreamTrimArgs args) {
        return this.get(this.trimAsync(args));
    }
    
    @Override
    public RFuture<Long> trimAsync(final StreamTrimArgs args) {
        return this.trimAsync(args, true);
    }
    
    private RFuture<Long> trimAsync(final StreamTrimArgs args, final boolean trimStrict) {
        final StreamTrimParams pps = (StreamTrimParams)args;
        final List<Object> params = new LinkedList<Object>();
        params.add(this.getRawName());
        if (pps.getMaxLen() != null) {
            params.add("MAXLEN");
            if (!trimStrict) {
                params.add("~");
            }
            params.add(pps.getMaxLen());
        }
        if (pps.getMinId() != null) {
            params.add("MINID");
            if (!trimStrict) {
                params.add("~");
            }
            params.add(pps.getMinId());
        }
        if (pps.getLimit() > 0) {
            params.add("LIMIT");
            params.add(pps.getLimit());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.XTRIM, params.toArray());
    }
    
    @Override
    public long trimNonStrict(final StreamTrimArgs args) {
        return this.get(this.trimNonStrictAsync(args));
    }
    
    @Override
    public RFuture<Long> trimNonStrictAsync(final StreamTrimArgs args) {
        return this.trimAsync(args, false);
    }
    
    @Override
    public RFuture<Integer> addListenerAsync(final ObjectListener listener) {
        if (listener instanceof StreamAddListener) {
            return this.addListenerAsync("__keyevent@*:xadd", (StreamAddListener)listener, StreamAddListener::onAdd);
        }
        if (listener instanceof StreamRemoveListener) {
            return this.addListenerAsync("__keyevent@*:xdel", (StreamRemoveListener)listener, StreamRemoveListener::onRemove);
        }
        if (listener instanceof StreamCreateConsumerListener) {
            return this.addListenerAsync("__keyevent@*:xgroup-createconsumer", (StreamCreateConsumerListener)listener, StreamCreateConsumerListener::onCreateConsumer);
        }
        if (listener instanceof StreamRemoveConsumerListener) {
            return this.addListenerAsync("__keyevent@*:xgroup-delconsumer", (StreamRemoveConsumerListener)listener, StreamRemoveConsumerListener::onRemoveConsumer);
        }
        if (listener instanceof StreamCreateGroupListener) {
            return this.addListenerAsync("__keyevent@*:xgroup-create", (StreamCreateGroupListener)listener, StreamCreateGroupListener::onCreateGroup);
        }
        if (listener instanceof StreamRemoveGroupListener) {
            return this.addListenerAsync("__keyevent@*:xgroup-destroy", (StreamRemoveGroupListener)listener, StreamRemoveGroupListener::onRemoveGroup);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListenerAsync((TrackingListener)listener);
        }
        return super.addListenerAsync(listener);
    }
    
    @Override
    public int addListener(final ObjectListener listener) {
        if (listener instanceof StreamAddListener) {
            return this.addListener("__keyevent@*:xadd", (StreamAddListener)listener, StreamAddListener::onAdd);
        }
        if (listener instanceof StreamRemoveListener) {
            return this.addListener("__keyevent@*:xdel", (StreamRemoveListener)listener, StreamRemoveListener::onRemove);
        }
        if (listener instanceof StreamCreateConsumerListener) {
            return this.addListener("__keyevent@*:xgroup-createconsumer", (StreamCreateConsumerListener)listener, StreamCreateConsumerListener::onCreateConsumer);
        }
        if (listener instanceof StreamRemoveConsumerListener) {
            return this.addListener("__keyevent@*:xgroup-delconsumer", (StreamRemoveConsumerListener)listener, StreamRemoveConsumerListener::onRemoveConsumer);
        }
        if (listener instanceof StreamCreateGroupListener) {
            return this.addListener("__keyevent@*:xgroup-create", (StreamCreateGroupListener)listener, StreamCreateGroupListener::onCreateGroup);
        }
        if (listener instanceof StreamRemoveGroupListener) {
            return this.addListener("__keyevent@*:xgroup-destroy", (StreamRemoveGroupListener)listener, StreamRemoveGroupListener::onRemoveGroup);
        }
        if (listener instanceof StreamTrimListener) {
            return this.addListener("__keyevent@*:xtrim", (StreamTrimListener)listener, StreamTrimListener::onTrim);
        }
        if (listener instanceof TrackingListener) {
            return this.addTrackingListener((TrackingListener)listener);
        }
        return super.addListener(listener);
    }
    
    @Override
    public void removeListener(final int listenerId) {
        this.removeTrackingListener(listenerId);
        this.removeListener(listenerId, "__keyevent@*:xadd", "__keyevent@*:xdel", "__keyevent@*:xgroup-createconsumer", "__keyevent@*:xgroup-delconsumer", "__keyevent@*:xgroup-create", "__keyevent@*:xgroup-destroy", "__keyevent@*:xtrim");
        super.removeListener(listenerId);
    }
    
    @Override
    public RFuture<Void> removeListenerAsync(final int listenerId) {
        final RFuture<Void> f1 = this.removeTrackingListenerAsync(listenerId);
        final RFuture<Void> f2 = this.removeListenerAsync(listenerId, "__keyevent@*:xadd", "__keyevent@*:xdel", "__keyevent@*:xgroup-createconsumer", "__keyevent@*:xgroup-delconsumer", "__keyevent@*:xgroup-create", "__keyevent@*:xgroup-destroy", "__keyevent@*:xtrim");
        return new CompletableFutureWrapper<Void>(CompletableFuture.allOf(f1.toCompletableFuture(), f2.toCompletableFuture()));
    }
    
    static {
        EVAL_XRANGE = new RedisCommand<Map<StreamMessageId, Map<Object, Object>>>("EVAL", RedisCommands.XRANGE.getReplayMultiDecoder());
    }
}
