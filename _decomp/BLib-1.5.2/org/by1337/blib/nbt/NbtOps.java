// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt;

import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import blib.com.mojang.datafixers.util.Pair;
import java.util.stream.Stream;
import java.util.List;
import com.google.common.collect.Lists;
import blib.com.mojang.serialization.MapLike;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.nbt.impl.LongArrNBT;
import org.by1337.blib.text.MessageFormatter;
import java.util.Objects;
import org.by1337.blib.nbt.impl.ListNBT;
import blib.com.mojang.serialization.DataResult;
import java.util.Arrays;
import org.by1337.blib.nbt.impl.IntArrNBT;
import java.nio.ByteBuffer;
import org.by1337.blib.nbt.impl.ByteArrNBT;
import org.by1337.blib.nbt.impl.StringNBT;
import org.by1337.blib.nbt.impl.ShortNBT;
import org.by1337.blib.nbt.impl.LongNBT;
import org.by1337.blib.nbt.impl.IntNBT;
import org.by1337.blib.nbt.impl.FloatNBT;
import org.by1337.blib.nbt.impl.DoubleNBT;
import org.by1337.blib.nbt.impl.ByteNBT;
import blib.com.mojang.serialization.DynamicOps;

public class NbtOps implements DynamicOps<NBT>
{
    public static final NbtOps INSTANCE;
    public static final NBT EMPTY;
    
    protected NbtOps() {
    }
    
    @Override
    public NBT empty() {
        return NbtOps.EMPTY;
    }
    
    @Override
    public <U> U convertTo(final DynamicOps<U> outOps, final NBT nbt) {
        return switch (nbt.getType()) {
            default -> throw new IncompatibleClassChangeError();
            case BYTE -> outOps.createByte(((ByteNBT)nbt).getValue());
            case DOUBLE -> outOps.createDouble(((DoubleNBT)nbt).getValue());
            case FLOAT -> outOps.createFloat(((FloatNBT)nbt).getValue());
            case INT -> outOps.createInt(((IntNBT)nbt).getValue());
            case LONG -> outOps.createLong(((LongNBT)nbt).getValue());
            case SHORT -> outOps.createShort(((ShortNBT)nbt).getValue());
            case STRING -> outOps.createString(((StringNBT)nbt).getValue());
            case BYTE_ARR -> outOps.createByteList(ByteBuffer.wrap(((ByteArrNBT)nbt).getValue()));
            case INT_ARR -> outOps.createIntList(Arrays.stream(((IntArrNBT)nbt).getValue()));
            case LONG_ARR -> outOps.createLongList(Arrays.stream(((IntArrNBT)nbt).getValue()).asLongStream());
            case LIST -> this.convertList(outOps, nbt);
            case COMPOUND -> this.convertMap(outOps, nbt);
        };
    }
    
    @Override
    public DataResult<Number> getNumberValue(final NBT nbt) {
        if (nbt instanceof final NumericNBT n) {
            return DataResult.success(n.getAsNumber());
        }
        return DataResult.error(() -> "Not a number");
    }
    
    @Override
    public NBT createNumeric(final Number number) {
        return new DoubleNBT(number.doubleValue());
    }
    
    @Override
    public NBT createByte(final byte value) {
        return ByteNBT.valueOf(value);
    }
    
    @Override
    public NBT createShort(final short value) {
        return ShortNBT.valueOf(value);
    }
    
    @Override
    public NBT createInt(final int value) {
        return IntNBT.valueOf(value);
    }
    
    @Override
    public NBT createLong(final long value) {
        return LongNBT.valueOf(value);
    }
    
    @Override
    public NBT createFloat(final float value) {
        return new FloatNBT(value);
    }
    
    @Override
    public NBT createDouble(final double value) {
        return new DoubleNBT(value);
    }
    
    @Override
    public DataResult<String> getStringValue(final NBT nbt) {
        if (nbt instanceof final StringNBT n) {
            return DataResult.success(n.getValue());
        }
        return DataResult.error(() -> "Not a string");
    }
    
    @Override
    public NBT createString(final String s) {
        return new StringNBT(s);
    }
    
    @Override
    public DataResult<NBT> mergeToList(final NBT list, final NBT val) {
        if (list instanceof ListNBT || list == NbtOps.EMPTY) {
            ListNBT listNBT;
            if (list instanceof final ListNBT l) {
                listNBT = new ListNBT(l.getList(), l.isAllowMultipleType());
            }
            else {
                listNBT = new ListNBT();
            }
            try {
                listNBT.add(val);
            }
            catch (final ListNBT.NBTCastException e) {
                final ListNBT.NBTCastException obj = e;
                Objects.requireNonNull(obj);
                return (DataResult<NBT>)DataResult.error(obj::getMessage);
            }
            return (DataResult<NBT>)DataResult.success(listNBT);
        }
        if (!(val instanceof NumericNBT)) {
            return DataResult.error(() -> MessageFormatter.apply("Unable to add {} to {}", val.getType(), list.getType()));
        }
        final NumericNBT num = (NumericNBT)val;
        if (list instanceof final ByteArrNBT arr) {
            final byte[] res = new byte[arr.getValue().length + 1];
            System.arraycopy(arr.getValue(), 0, res, 0, arr.getValue().length);
            res[res.length - 1] = num.byteValue();
            return (DataResult<NBT>)DataResult.success(new ByteArrNBT(res));
        }
        if (list instanceof final IntArrNBT arr2) {
            final int[] res2 = new int[arr2.getValue().length + 1];
            System.arraycopy(arr2.getValue(), 0, res2, 0, arr2.getValue().length);
            res2[res2.length - 1] = num.byteValue();
            return (DataResult<NBT>)DataResult.success(new IntArrNBT(res2));
        }
        if (list instanceof final LongArrNBT arr3) {
            final long[] res3 = new long[arr3.getValue().length + 1];
            System.arraycopy(arr3.getValue(), 0, res3, 0, arr3.getValue().length);
            res3[res3.length - 1] = num.byteValue();
            return (DataResult<NBT>)DataResult.success(new LongArrNBT(res3));
        }
        return DataResult.error(() -> MessageFormatter.apply("Unable to add {} to {}", val.getType(), list.getType()));
    }
    
    @Override
    public DataResult<NBT> mergeToMap(final NBT map, final NBT key, final NBT value) {
        if (!(map instanceof CompoundTag) && map != NbtOps.EMPTY) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(map), map);
        }
        if (!(key instanceof StringNBT)) {
            return DataResult.error(() -> "key is not a string: " + String.valueOf(key), map);
        }
        CompoundTag newTag;
        if (map instanceof CompoundTag) {
            newTag = (CompoundTag)map.copy();
        }
        else {
            newTag = new CompoundTag();
        }
        newTag.putTag(((StringNBT)key).getValue(), value);
        return (DataResult<NBT>)DataResult.success(newTag);
    }
    
    @Override
    public DataResult<NBT> mergeToMap(final NBT map, final MapLike<NBT> values) {
        if (!(map instanceof CompoundTag) && map != NbtOps.EMPTY) {
            return DataResult.error(() -> "mergeToMap called with not a map: " + String.valueOf(map), map);
        }
        CompoundTag newTag;
        if (map instanceof CompoundTag) {
            newTag = (CompoundTag)map.copy();
        }
        else {
            newTag = new CompoundTag();
        }
        final List<NBT> missed = Lists.newArrayList();
        values.entries().forEach(entry -> {
            final NBT key = entry.getFirst();
            if (!(key instanceof StringNBT)) {
                missed.add(key);
                return;
            }
            else {
                newTag.putTag(((StringNBT)key).getValue(), entry.getSecond());
                return;
            }
        });
        if (!missed.isEmpty()) {
            return (DataResult<NBT>)DataResult.error(() -> "some keys are not string: " + String.valueOf(missed), newTag);
        }
        return (DataResult<NBT>)DataResult.success(newTag);
    }
    
    @Override
    public DataResult<Stream<Pair<NBT, NBT>>> getMapValues(final NBT map) {
        if (!(map instanceof CompoundTag) && map != NbtOps.EMPTY) {
            return DataResult.error(() -> "Not a map: " + String.valueOf(map));
        }
        if (map instanceof final CompoundTag tag) {
            return DataResult.success(tag.getTags().entrySet().stream().map(e -> Pair.of(new StringNBT(e.getKey()), (NBT)((e.getValue() == NbtOps.EMPTY) ? null : e.getValue()))));
        }
        return DataResult.success(Stream.empty());
    }
    
    @Override
    public NBT createMap(final Stream<Pair<NBT, NBT>> stream) {
        final CompoundTag newTag = new CompoundTag();
        stream.forEach(p -> newTag.putTag(String.valueOf(p.getFirst().getAsObject()), p.getSecond()));
        return newTag;
    }
    
    @Override
    public DataResult<MapLike<NBT>> getMap(final NBT map) {
        if (!(map instanceof CompoundTag) && map != NbtOps.EMPTY) {
            return DataResult.error(() -> "Not a map: " + String.valueOf(map));
        }
        Map<String, NBT> nbtMap;
        if (map instanceof final CompoundTag tag) {
            nbtMap = new HashMap<String, NBT>(tag.getTags());
        }
        else {
            nbtMap = Collections.emptyMap();
        }
        return (DataResult<MapLike<NBT>>)DataResult.success(new MapLike<NBT>() {
            @Nullable
            @Override
            public NBT get(final NBT nbt) {
                if (nbt instanceof final StringNBT s) {
                    return nbtMap.get(s.getValue());
                }
                return null;
            }
            
            @Nullable
            @Override
            public NBT get(final String s) {
                return nbtMap.get(s);
            }
            
            @Override
            public Stream<Pair<NBT, NBT>> entries() {
                return nbtMap.entrySet().stream().map(e -> Pair.of(new StringNBT(e.getKey()), (Object)e.getValue()));
            }
        });
    }
    
    @Override
    public DataResult<Stream<NBT>> getStream(final NBT nbt) {
        if (nbt == NbtOps.EMPTY) {
            return DataResult.success(Stream.empty());
        }
        if (nbt instanceof final ListNBT listNBT) {
            return DataResult.success(listNBT.stream());
        }
        if (nbt instanceof final ByteArrNBT arr) {
            return DataResult.success(arr.stream().map((Function<? super Byte, ? extends NBT>)ByteNBT::valueOf));
        }
        if (nbt instanceof final IntArrNBT arr2) {
            return DataResult.success(arr2.stream().map((Function<? super Integer, ? extends NBT>)IntNBT::valueOf));
        }
        if (nbt instanceof final LongArrNBT arr3) {
            return DataResult.success(arr3.stream().map((Function<? super Long, ? extends NBT>)LongNBT::valueOf));
        }
        return DataResult.error(() -> "Not a list: " + String.valueOf(nbt.getType()));
    }
    
    @Override
    public NBT createList(final Stream<NBT> stream) {
        final ArrayList obj;
        final List<NBT> list = obj = new ArrayList();
        Objects.requireNonNull(obj);
        stream.forEach(obj::add);
        if (list.isEmpty()) {
            return new ListNBT();
        }
        if (list.stream().allMatch(n -> n.getType() == NbtType.BYTE)) {
            final byte[] arr = new byte[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                arr[i] = list.get(i).byteValue();
            }
            return new ByteArrNBT(arr);
        }
        if (list.stream().allMatch(n -> n.getType() == NbtType.INT)) {
            final int[] arr2 = new int[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                arr2[i] = list.get(i).byteValue();
            }
            return new IntArrNBT(arr2);
        }
        if (list.stream().allMatch(n -> n.getType() == NbtType.LONG)) {
            final long[] arr3 = new long[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                arr3[i] = list.get(i).byteValue();
            }
            return new LongArrNBT(arr3);
        }
        return new ListNBT(list);
    }
    
    @Override
    public NBT remove(final NBT nbt, final String s) {
        if (nbt instanceof final CompoundTag tag) {
            final CompoundTag t = tag.copy();
            t.remove(s);
            return t;
        }
        return nbt;
    }
    
    @Override
    public NBT emptyMap() {
        return new CompoundTag();
    }
    
    @Override
    public NBT emptyList() {
        return new ListNBT();
    }
    
    @Override
    public DataResult<ByteBuffer> getByteBuffer(final NBT input) {
        if (input instanceof final ByteArrNBT arr) {
            return DataResult.success(ByteBuffer.wrap(arr.getValue()));
        }
        return super.getByteBuffer(input);
    }
    
    @Override
    public NBT createByteList(final ByteBuffer input) {
        return new ByteArrNBT(input.array());
    }
    
    static {
        INSTANCE = new NbtOps();
        EMPTY = new StringNBT(null);
    }
}
