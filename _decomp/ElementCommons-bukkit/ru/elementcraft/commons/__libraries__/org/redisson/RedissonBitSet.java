// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.TimeUnit;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import java.util.Collections;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.ByteArrayCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBitSet;

public class RedissonBitSet extends RedissonExpirable implements RBitSet
{
    public RedissonBitSet(final CommandAsyncExecutor connectionManager, final String name) {
        super(null, connectionManager, name);
    }
    
    @Override
    public long getSigned(final int size, final long offset) {
        return this.get(this.getSignedAsync(size, offset));
    }
    
    @Override
    public long setSigned(final int size, final long offset, final long value) {
        return this.get(this.setSignedAsync(size, offset, value));
    }
    
    @Override
    public long incrementAndGetSigned(final int size, final long offset, final long increment) {
        return this.get(this.incrementAndGetSignedAsync(size, offset, increment));
    }
    
    @Override
    public long getUnsigned(final int size, final long offset) {
        return this.get(this.getUnsignedAsync(size, offset));
    }
    
    @Override
    public long setUnsigned(final int size, final long offset, final long value) {
        return this.get(this.setUnsignedAsync(size, offset, value));
    }
    
    @Override
    public long incrementAndGetUnsigned(final int size, final long offset, final long increment) {
        return this.get(this.incrementAndGetUnsignedAsync(size, offset, increment));
    }
    
    @Override
    public RFuture<Long> getSignedAsync(final int size, final long offset) {
        if (size > 64) {
            throw new IllegalArgumentException("Size can't be greater than 64 bits");
        }
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "GET", "i" + size, offset);
    }
    
    @Override
    public RFuture<Long> setSignedAsync(final int size, final long offset, final long value) {
        if (size > 64) {
            throw new IllegalArgumentException("Size can't be greater than 64 bits");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "SET", "i" + size, offset, value);
    }
    
    @Override
    public RFuture<Long> incrementAndGetSignedAsync(final int size, final long offset, final long increment) {
        if (size > 64) {
            throw new IllegalArgumentException("Size can't be greater than 64 bits");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "INCRBY", "i" + size, offset, increment);
    }
    
    @Override
    public RFuture<Long> getUnsignedAsync(final int size, final long offset) {
        if (size > 63) {
            throw new IllegalArgumentException("Size can't be greater than 63 bits");
        }
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "GET", "u" + size, offset);
    }
    
    @Override
    public RFuture<Long> setUnsignedAsync(final int size, final long offset, final long value) {
        if (size > 63) {
            throw new IllegalArgumentException("Size can't be greater than 63 bits");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "SET", "u" + size, offset, value);
    }
    
    @Override
    public RFuture<Long> incrementAndGetUnsignedAsync(final int size, final long offset, final long increment) {
        if (size > 63) {
            throw new IllegalArgumentException("Size can't be greater than 63 bits");
        }
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "INCRBY", "u" + size, offset, increment);
    }
    
    @Override
    public byte getByte(final long offset) {
        return this.get(this.getByteAsync(offset));
    }
    
    @Override
    public byte setByte(final long offset, final byte value) {
        return this.get(this.setByteAsync(offset, value));
    }
    
    @Override
    public byte incrementAndGetByte(final long offset, final byte increment) {
        return this.get(this.incrementAndGetByteAsync(offset, increment));
    }
    
    @Override
    public short getShort(final long offset) {
        return this.get(this.getShortAsync(offset));
    }
    
    @Override
    public short setShort(final long offset, final short value) {
        return this.get(this.setShortAsync(offset, value));
    }
    
    @Override
    public short incrementAndGetShort(final long offset, final short increment) {
        return this.get(this.incrementAndGetShortAsync(offset, increment));
    }
    
    @Override
    public int getInteger(final long offset) {
        return this.get(this.getIntegerAsync(offset));
    }
    
    @Override
    public int setInteger(final long offset, final int value) {
        return this.get(this.setIntegerAsync(offset, value));
    }
    
    @Override
    public int incrementAndGetInteger(final long offset, final int increment) {
        return this.get(this.incrementAndGetIntegerAsync(offset, increment));
    }
    
    @Override
    public long getLong(final long offset) {
        return this.get(this.getLongAsync(offset));
    }
    
    @Override
    public long setLong(final long offset, final long value) {
        return this.get(this.setLongAsync(offset, value));
    }
    
    @Override
    public long incrementAndGetLong(final long offset, final long increment) {
        return this.get(this.incrementAndGetLongAsync(offset, increment));
    }
    
    @Override
    public RFuture<Byte> getByteAsync(final long offset) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_BYTE, this.getRawName(), "GET", "i8", offset);
    }
    
    @Override
    public RFuture<Byte> setByteAsync(final long offset, final byte value) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_BYTE, this.getRawName(), "SET", "i8", offset, value);
    }
    
    @Override
    public RFuture<Byte> incrementAndGetByteAsync(final long offset, final byte increment) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_BYTE, this.getRawName(), "INCRBY", "i8", offset, increment);
    }
    
    @Override
    public RFuture<Short> getShortAsync(final long offset) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_SHORT, this.getRawName(), "GET", "i16", offset);
    }
    
    @Override
    public RFuture<Short> setShortAsync(final long offset, final short value) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_SHORT, this.getRawName(), "SET", "i16", offset, value);
    }
    
    @Override
    public RFuture<Short> incrementAndGetShortAsync(final long offset, final short increment) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_SHORT, this.getRawName(), "INCRBY", "i16", offset, increment);
    }
    
    @Override
    public RFuture<Integer> getIntegerAsync(final long offset) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_INT, this.getRawName(), "GET", "i32", offset);
    }
    
    @Override
    public RFuture<Integer> setIntegerAsync(final long offset, final int value) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_INT, this.getRawName(), "SET", "i32", offset, value);
    }
    
    @Override
    public RFuture<Integer> incrementAndGetIntegerAsync(final long offset, final int increment) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_INT, this.getRawName(), "INCRBY", "i32", offset, increment);
    }
    
    @Override
    public RFuture<Long> getLongAsync(final long offset) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "GET", "i64", offset);
    }
    
    @Override
    public RFuture<Long> setLongAsync(final long offset, final long value) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "SET", "i64", offset, value);
    }
    
    @Override
    public RFuture<Long> incrementAndGetLongAsync(final long offset, final long increment) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_LONG, this.getRawName(), "INCRBY", "i64", offset, increment);
    }
    
    @Override
    public long length() {
        return this.get(this.lengthAsync());
    }
    
    @Override
    public void set(final BitSet bs) {
        this.get(this.setAsync(bs));
    }
    
    @Override
    public void set(final long[] indexArray, final boolean value) {
        this.get(this.setAsync(indexArray, value));
    }
    
    @Override
    public boolean get(final long bitIndex) {
        return this.get(this.getAsync(bitIndex));
    }
    
    @Override
    public RFuture<Boolean> getAsync(final long bitIndex) {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GETBIT, this.getRawName(), bitIndex);
    }
    
    @Override
    public boolean[] get(final long... bitIndexes) {
        return this.get(this.getAsync(bitIndexes));
    }
    
    @Override
    public RFuture<boolean[]> getAsync(final long... bitIndexes) {
        final Object[] indexes = new Object[bitIndexes.length * 3 + 1];
        int j = 0;
        indexes[j++] = this.getRawName();
        for (final long l : bitIndexes) {
            indexes[j++] = "get";
            indexes[j++] = "u1";
            indexes[j++] = l;
        }
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITFIELD_BOOLEANS, indexes);
    }
    
    @Override
    public boolean set(final long bitIndex) {
        return this.get(this.setAsync(bitIndex, true));
    }
    
    @Override
    public void set(final long fromIndex, final long toIndex, final boolean value) {
        this.get(this.setAsync(fromIndex, toIndex, value));
    }
    
    @Override
    public void set(final long fromIndex, final long toIndex) {
        this.get(this.setAsync(fromIndex, toIndex));
    }
    
    @Override
    public boolean set(final long bitIndex, final boolean value) {
        return this.get(this.setAsync(bitIndex, value));
    }
    
    @Override
    public RFuture<Boolean> setAsync(final long bitIndex, final boolean value) {
        final int val = this.toInt(value);
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.SETBIT, this.getRawName(), bitIndex, val);
    }
    
    protected int toInt(final boolean value) {
        return Boolean.compare(value, false);
    }
    
    @Override
    public RFuture<Void> setAsync(final long[] indexArray, final boolean value) {
        final int val = this.toInt(value);
        final Object[] paramArray = new Object[indexArray.length * 4 + 1];
        int j = 0;
        paramArray[j++] = this.getRawName();
        for (final long l : indexArray) {
            paramArray[j++] = "set";
            paramArray[j++] = "u1";
            paramArray[j++] = l;
            paramArray[j++] = val;
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.BITFIELD_VOID, paramArray);
    }
    
    @Override
    public byte[] toByteArray() {
        return this.get(this.toByteArrayAsync());
    }
    
    @Override
    public RFuture<byte[]> toByteArrayAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), ByteArrayCodec.INSTANCE, RedisCommands.GET, this.getRawName());
    }
    
    @Override
    public long cardinality() {
        return this.get(this.cardinalityAsync());
    }
    
    @Override
    public long size() {
        return this.get(this.sizeAsync());
    }
    
    @Override
    public void clear(final long fromIndex, final long toIndex) {
        this.get(this.clearAsync(fromIndex, toIndex));
    }
    
    @Override
    public boolean clear(final long bitIndex) {
        return this.get(this.clearAsync(bitIndex));
    }
    
    @Override
    public void clear() {
        this.get(this.clearAsync());
    }
    
    @Override
    public void or(final String... bitSetNames) {
        this.get(this.orAsync(bitSetNames));
    }
    
    @Override
    public void and(final String... bitSetNames) {
        this.get(this.andAsync(bitSetNames));
    }
    
    @Override
    public void xor(final String... bitSetNames) {
        this.get(this.xorAsync(bitSetNames));
    }
    
    @Override
    public void not() {
        this.get(this.notAsync());
    }
    
    private RFuture<Void> opAsync(final String op, final String... bitSetNames) {
        final List<Object> params = new ArrayList<Object>(bitSetNames.length + 3);
        params.add(op);
        params.add(this.getRawName());
        params.add(this.getRawName());
        params.addAll(Arrays.asList(bitSetNames));
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.BITOP, params.toArray());
    }
    
    @Override
    public BitSet asBitSet() {
        return fromByteArrayReverse(this.toByteArray());
    }
    
    private static BitSet fromByteArrayReverse(final byte[] bytes) {
        if (bytes == null) {
            return new BitSet();
        }
        final BitSet bits = new BitSet();
        for (int i = 0; i < bytes.length * 8; ++i) {
            if ((bytes[i / 8] & 1 << 7 - i % 8) != 0x0) {
                bits.set(i);
            }
        }
        return bits;
    }
    
    private static byte[] toByteArrayReverse(final BitSet bits) {
        final byte[] bytes = new byte[bits.length() / 8 + 1];
        for (int i = 0; i < bits.length(); ++i) {
            if (bits.get(i)) {
                final int value = bytes[i / 8] | 1 << 7 - i % 8;
                bytes[i / 8] = (byte)value;
            }
        }
        return bytes;
    }
    
    @Override
    public String toString() {
        return this.asBitSet().toString();
    }
    
    @Override
    public RFuture<Long> lengthAsync() {
        return this.commandExecutor.evalReadAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.EVAL_LONG, "local i = redis.call('bitpos', KEYS[1], 1, -1); local pos = i < 0 and redis.call('bitpos', KEYS[1], 0, -1) or math.floor(i / 8) * 8; while  (pos >= 0) do i = redis.call('bitpos', KEYS[1], 1, math.floor(pos / 8), math.floor(pos / 8)); if i < 0 then pos = pos - 8; else for j = pos + 7, pos, -1 do if redis.call('getbit', KEYS[1], j) == 1 then return j + 1; end; end; end; end; return 0; ", (List<Object>)Collections.singletonList(this.getRawName()), new Object[0]);
    }
    
    @Override
    public RFuture<Void> setAsync(final long fromIndex, final long toIndex, final boolean value) {
        final int val = this.toInt(value);
        final CommandBatchService executorService = new CommandBatchService(this.commandExecutor);
        for (long i = fromIndex; i < toIndex; ++i) {
            executorService.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.SETBIT_VOID, this.getRawName(), i, val);
        }
        return executorService.executeAsyncVoid();
    }
    
    @Override
    public RFuture<Void> clearAsync(final long fromIndex, final long toIndex) {
        return this.setAsync(fromIndex, toIndex, false);
    }
    
    @Override
    public RFuture<Void> setAsync(final BitSet bs) {
        return this.commandExecutor.writeAsync(this.getRawName(), ByteArrayCodec.INSTANCE, RedisCommands.SET, this.getRawName(), toByteArrayReverse(bs));
    }
    
    @Override
    public RFuture<Void> notAsync() {
        return this.opAsync("NOT", new String[0]);
    }
    
    @Override
    public RFuture<Void> setAsync(final long fromIndex, final long toIndex) {
        return this.setAsync(fromIndex, toIndex, true);
    }
    
    @Override
    public RFuture<Long> sizeAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITS_SIZE, this.getRawName());
    }
    
    @Override
    public RFuture<Boolean> setAsync(final long bitIndex) {
        return this.setAsync(bitIndex, true);
    }
    
    @Override
    public RFuture<Long> cardinalityAsync() {
        return this.commandExecutor.readAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.BITCOUNT, this.getRawName());
    }
    
    @Override
    public RFuture<Boolean> clearAsync(final long bitIndex) {
        return this.setAsync(bitIndex, false);
    }
    
    @Override
    public RFuture<Void> clearAsync() {
        return this.commandExecutor.writeAsync(this.getRawName(), RedisCommands.DEL_VOID, this.getRawName());
    }
    
    @Override
    public RFuture<Void> orAsync(final String... bitSetNames) {
        return this.opAsync("OR", bitSetNames);
    }
    
    @Override
    public RFuture<Void> andAsync(final String... bitSetNames) {
        return this.opAsync("AND", bitSetNames);
    }
    
    @Override
    public RFuture<Void> xorAsync(final String... bitSetNames) {
        return this.opAsync("XOR", bitSetNames);
    }
}
