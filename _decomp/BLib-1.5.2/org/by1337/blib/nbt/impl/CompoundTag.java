// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import java.util.Set;
import java.util.function.Supplier;
import org.by1337.blib.nbt.CompressedNBT;
import java.util.Objects;
import org.by1337.blib.nbt.NbtType;
import java.nio.charset.StandardCharsets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.jetbrains.annotations.Nullable;
import java.util.UUID;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import org.by1337.blib.nbt.NBT;

public class CompoundTag extends NBT
{
    private final Map<String, NBT> tags;
    
    public CompoundTag() {
        this.tags = new HashMap<String, NBT>();
    }
    
    private CompoundTag(final Map<String, NBT> tags) {
        this.tags = tags;
    }
    
    public void putTag(final String id, final NBT nbt) {
        this.tags.put(id, nbt);
    }
    
    public void putString(final String id, final String s) {
        this.tags.put(id, new StringNBT(s));
    }
    
    public void putBoolean(final String id, final boolean v) {
        this.tags.put(id, ByteNBT.valueOf((byte)(v ? 1 : 0)));
    }
    
    public void putByteArray(final String id, final byte[] byteArray) {
        this.tags.put(id, new ByteArrNBT(byteArray));
    }
    
    public void putByte(final String id, final byte v) {
        this.tags.put(id, ByteNBT.valueOf(v));
    }
    
    public void putDouble(final String id, final double v) {
        this.tags.put(id, new DoubleNBT(v));
    }
    
    public void putFloat(final String id, final float v) {
        this.tags.put(id, new FloatNBT(v));
    }
    
    public void putIntArray(final String id, final int[] intArray) {
        this.tags.put(id, new IntArrNBT(intArray));
    }
    
    public void putInt(final String id, final int v) {
        this.tags.put(id, IntNBT.valueOf(v));
    }
    
    public void putList(final String id, final List<? extends NBT> list) {
        this.tags.put(id, new ListNBT((List<NBT>)list));
    }
    
    public <T> void putList(final String id, final List<T> list, final Function<T, NBT> function) {
        final List<NBT> list2 = new ArrayList<NBT>();
        for (final T raw : list) {
            list2.add(function.apply(raw));
        }
        this.tags.put(id, new ListNBT(list2));
    }
    
    public void putLongArray(final String id, final long[] longArray) {
        this.tags.put(id, new LongArrNBT(longArray));
    }
    
    public void putLong(final String id, final long v) {
        this.tags.put(id, LongNBT.valueOf(v));
    }
    
    public void putShort(final String id, final short v) {
        this.tags.put(id, ShortNBT.valueOf(v));
    }
    
    public void putUUID(final String key, final UUID uuid) {
        this.tags.put(key, new LongArrNBT(new long[] { uuid.getMostSignificantBits(), uuid.getLeastSignificantBits() }));
    }
    
    public void putMojangUUID(final String key, final UUID uuid) {
        final long most = uuid.getMostSignificantBits();
        final long least = uuid.getLeastSignificantBits();
        this.tags.put(key, new IntArrNBT(leastMostToIntArray(most, least)));
    }
    
    private static int[] leastMostToIntArray(final long most, final long least) {
        return new int[] { (int)(most >> 32), (int)most, (int)(least >> 32), (int)least };
    }
    
    @Nullable
    @CanIgnoreReturnValue
    public NBT remove(final String key) {
        return this.tags.remove(key);
    }
    
    public int getSizeInBytes() {
        int size = 0;
        for (final Map.Entry<String, NBT> entry : this.tags.entrySet()) {
            size += entry.getKey().getBytes(StandardCharsets.UTF_8).length;
            size += getSizeInBytes(entry.getValue());
        }
        return size;
    }
    
    @Deprecated
    public int getSize() {
        return this.getSizeInBytes();
    }
    
    public int getTagCount() {
        return this.tags.size();
    }
    
    public static int getSizeInBytes(final NBT nbt) {
        if (nbt instanceof final ByteArrNBT arr) {
            return arr.getValue().length;
        }
        if (nbt instanceof ByteNBT) {
            return 1;
        }
        if (nbt instanceof final CompoundTag compoundTag) {
            return compoundTag.getSizeInBytes();
        }
        if (nbt instanceof DoubleNBT) {
            return 8;
        }
        if (nbt instanceof FloatNBT) {
            return 4;
        }
        if (nbt instanceof final IntArrNBT arr2) {
            return arr2.getValue().length * 4;
        }
        if (nbt instanceof IntNBT) {
            return 4;
        }
        if (nbt instanceof final LongArrNBT arr3) {
            return arr3.getValue().length * 8;
        }
        if (nbt instanceof LongNBT) {
            return 8;
        }
        if (nbt instanceof ShortNBT) {
            return 2;
        }
        if (nbt instanceof final StringNBT stringNBT) {
            return stringNBT.getValue().getBytes(StandardCharsets.UTF_8).length;
        }
        if (nbt instanceof final ListNBT list) {
            int size = 0;
            for (final NBT nbt2 : list) {
                size += getSizeInBytes(nbt2);
            }
            return size;
        }
        return 0;
    }
    
    public boolean has(final String key) {
        return this.get(key) != null;
    }
    
    public boolean has(final String key, final Class<? extends NBT> type) {
        final NBT nbt = this.get(key);
        return nbt != null && nbt.getClass() == type;
    }
    
    public boolean has(final String key, final NbtType type) {
        final NBT nbt = this.get(key);
        return nbt != null && nbt.getType() == type;
    }
    
    @Nullable
    public NBT get(final String key) {
        return this.tags.get(key);
    }
    
    public NBT getOrThrow(final String key) {
        return Objects.requireNonNull((NBT)this.tags.get(key), "unknown tag " + key);
    }
    
    public NBT getOrDefault(final String key, final NBT def) {
        return this.tags.getOrDefault(key, def);
    }
    
    public NBT getAndDecompress(final String key, final NBT def) {
        return this.has(key) ? this.getAndDecompress(key) : def;
    }
    
    public NBT getAndDecompress(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        if (v instanceof final CompressedNBT compressedNBT) {
            return compressedNBT.decompress();
        }
        if (v instanceof final ByteArrNBT byteArrNBT) {
            return new CompressedNBT(byteArrNBT.getValue()).decompress();
        }
        throw new IllegalStateException("it is impossible to apply decompress to this type! " + v.getClass().getSimpleName());
    }
    
    public byte getAsByte(final String key, final byte def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return ((Number)v.getAsObject()).byteValue();
    }
    
    public byte getAsByte(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        if (v instanceof final StringNBT stringNBT) {
            return (byte)(stringNBT.getValue().equals("true") ? 1 : 0);
        }
        return ((Number)v.getAsObject()).byteValue();
    }
    
    public boolean getAsBoolean(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        if (v instanceof final StringNBT stringNBT) {
            return stringNBT.getValue().equals("true");
        }
        return ((Number)v.getAsObject()).byteValue() == 1;
    }
    
    public boolean getAsBoolean(final String key, final boolean def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        if (v instanceof final StringNBT stringNBT) {
            return stringNBT.getValue().equals("true");
        }
        return ((Number)v.getAsObject()).byteValue() == 1;
    }
    
    public double getAsDouble(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return ((Number)v.getAsObject()).doubleValue();
    }
    
    public double getAsDouble(final String key, final double def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return ((Number)v.getAsObject()).doubleValue();
    }
    
    public float getAsFloat(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return ((Number)v.getAsObject()).floatValue();
    }
    
    public float getAsFloat(final String key, final float def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return ((Number)v.getAsObject()).floatValue();
    }
    
    public int getAsInt(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return ((Number)v.getAsObject()).intValue();
    }
    
    public int getAsInt(final String key, final int def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return ((Number)v.getAsObject()).intValue();
    }
    
    public long getAsLong(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return ((Number)v.getAsObject()).longValue();
    }
    
    public long getAsLong(final String key, final long def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return ((Number)v.getAsObject()).longValue();
    }
    
    public short getAsShort(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return ((Number)v.getAsObject()).shortValue();
    }
    
    public short getAsShort(final String key, final short def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return ((Number)v.getAsObject()).shortValue();
    }
    
    public String getAsString(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return String.valueOf(v.getAsObject());
    }
    
    public String getAsString(final String key, final String def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return String.valueOf(v.getAsObject());
    }
    
    public CompoundTag getAsCompoundTag(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return (CompoundTag)v;
    }
    
    public CompoundTag getAsCompoundTag(final String key, final CompoundTag def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return (CompoundTag)v;
    }
    
    public UUID getAsUUID(final String key, final UUID def) {
        if (!this.tags.containsKey(key)) {
            return def;
        }
        return this.getAsUUID(key);
    }
    
    public UUID getAsUUID(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        final LongArrNBT arr = (LongArrNBT)v;
        return new UUID(arr.getValue()[0], arr.getValue()[1]);
    }
    
    public UUID getAsUnknownUUID(final String key) {
        if (this.has(key, NbtType.LONG_ARR)) {
            return this.getAsUUID(key);
        }
        if (this.has(key, NbtType.INT_ARR)) {
            return this.getAsMojangUUID(key);
        }
        final NBT nbt = this.get(key);
        throw new IllegalStateException(String.format("Expected UUID-Tag to be of type %s or %s, but found %s", NbtType.LONG_ARR, NbtType.INT_ARR, (nbt == null) ? "null" : nbt.getType()));
    }
    
    public UUID getAsMojangUUID(final String key) {
        return uuidFromIntArray(this.getAsIntArray(key));
    }
    
    private static UUID uuidFromIntArray(final int[] arr) {
        if (arr.length != 4) {
            throw new IllegalArgumentException("Expected UUID-Array to be of length 4, but found " + arr.length);
        }
        return new UUID((long)arr[0] << 32 | ((long)arr[1] & 0xFFFFFFFFL), (long)arr[2] << 32 | ((long)arr[3] & 0xFFFFFFFFL));
    }
    
    public <R> List<R> getAsList(final String key, final Function<NBT, R> function) {
        final ListNBT v = (ListNBT)this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        final List<R> list = new ArrayList<R>();
        for (final NBT nbt : v) {
            list.add(function.apply(nbt));
        }
        return list;
    }
    
    public <T extends NBT, R> List<R> getAsList(final String key, final Class<T> type, final Function<T, R> function) {
        final ListNBT v = (ListNBT)this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        final List<R> list = new ArrayList<R>();
        for (final NBT nbt : v) {
            if (nbt.getClass() == type) {
                list.add(function.apply((T)nbt));
            }
        }
        return list;
    }
    
    public <R> List<R> getAsList(final String key, final Function<NBT, R> function, final List<R> def) {
        final ListNBT v = (ListNBT)this.get(key);
        if (v == null) {
            return def;
        }
        final List<R> list = new ArrayList<R>();
        for (final NBT nbt : v) {
            list.add(function.apply(nbt));
        }
        return list;
    }
    
    public <T extends NBT> T computeIfAbsent(final String key, final Supplier<T> mappingFunction) {
        return this.computeIfAbsent(key, k -> mappingFunction.get());
    }
    
    public <T extends NBT> T computeIfAbsent(final String key, final Function<String, T> mappingFunction) {
        NBT v = this.tags.get(key);
        if (v == null) {
            v = mappingFunction.apply(key);
            this.tags.put(key, v);
        }
        return (T)v;
    }
    
    public ListNBT getAsListNBT(final String key) {
        final NBT v = this.get(key);
        if (v == null) {
            throw new NullPointerException("unknown tag " + key);
        }
        return (ListNBT)v;
    }
    
    public ListNBT getAsListNBT(final String key, final ListNBT def) {
        final NBT v = this.get(key);
        if (v == null) {
            return def;
        }
        return (ListNBT)v;
    }
    
    public <T extends NBT> List<T> getAsList(final String key, final Class<T> tClass) {
        final ListNBT current = this.getAsListNBT(key, new ListNBT());
        final List<T> result = new ArrayList<T>();
        for (final NBT nbt : current) {
            if (nbt.getClass() == tClass) {
                result.add((T)nbt);
            }
        }
        return result;
    }
    
    public ListNBT getListNBT(final String key, final NbtType type) {
        final ListNBT current = this.getAsListNBT(key, new ListNBT());
        final ListNBT newList = new ListNBT();
        for (final NBT nbt : current) {
            if (nbt.getType() == type) {
                newList.add(nbt);
            }
        }
        return newList;
    }
    
    public int[] getAsIntArray(final String key, final int[] def) {
        if (!this.tags.containsKey(key)) {
            return def;
        }
        return this.getAsIntArray(key);
    }
    
    public int[] getAsIntArray(final String key) {
        return Objects.requireNonNull((IntArrNBT)this.tags.get(key), "unknown tag " + key).getValue();
    }
    
    public long[] getAsLongArray(final String key, final long[] def) {
        if (!this.tags.containsKey(key)) {
            return def;
        }
        return this.getAsLongArray(key);
    }
    
    public long[] getAsLongArray(final String key) {
        return Objects.requireNonNull((LongArrNBT)this.tags.get(key), "unknown tag " + key).getValue();
    }
    
    public boolean isEmpty() {
        return this.tags.isEmpty();
    }
    
    @Override
    public Object getAsObject() {
        return this.tags;
    }
    
    @Override
    public NbtType getType() {
        return NbtType.COMPOUND;
    }
    
    public Map<String, NBT> getTags() {
        return this.tags;
    }
    
    public Set<Map.Entry<String, NBT>> entrySet() {
        return this.tags.entrySet();
    }
    
    @Override
    public CompoundTag copy() {
        final Map<String, NBT> tags2 = new HashMap<String, NBT>(this.tags.size());
        for (final String s : this.tags.keySet()) {
            tags2.put(s, this.tags.get(s).copy());
        }
        return new CompoundTag(tags2);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompoundTag that = (CompoundTag)o;
        return Objects.equals(this.tags, that.tags);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.tags);
    }
}
