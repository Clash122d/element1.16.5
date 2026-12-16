// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import java.util.Objects;
import java.util.stream.Stream;
import java.util.AbstractCollection;
import java.util.NoSuchElementException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectMaps;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.AbstractSet;
import java.util.function.BiFunction;
import java.util.function.BiConsumer;
import java.util.function.Function;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMaps;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectOpenHashMap;
import com.sk89q.worldedit.math.BitMath;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMap;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectMap;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.AbstractMap;

public class BlockMap<V> extends AbstractMap<BlockVector3, V>
{
    private static final long BITS_24;
    private static final long BITS_20;
    private static final int BITS_8;
    private static final int BITS_6;
    private static final long GROUP_X;
    private static final long GROUP_Z;
    private static final long GROUP_Y;
    private static final int INNER_X;
    private static final int INNER_Z;
    private static final int INNER_Y;
    private final Long2ObjectMap<Int2ObjectMap<V>> maps;
    private final Supplier<Int2ObjectMap<V>> subMapSupplier;
    private Set<Map.Entry<BlockVector3, V>> entrySet;
    private Collection<V> values;
    
    public static <V> BlockMap<V> create() {
        return create(() -> new Int2ObjectOpenHashMap(64, 0.9f));
    }
    
    public static BlockMap<BaseBlock> createForBaseBlock() {
        return create((Supplier<Int2ObjectMap<BaseBlock>>)Int2BaseBlockMap::new);
    }
    
    private static <V> BlockMap<V> create(final Supplier<Int2ObjectMap<V>> subMapSupplier) {
        return new BlockMap<V>(subMapSupplier);
    }
    
    public static <V> BlockMap<V> copyOf(final Map<? extends BlockVector3, ? extends V> source) {
        return new BlockMap<V>((Supplier<Int2ObjectMap<V>>)Int2ObjectOpenHashMap::new, source);
    }
    
    private static long toGroupKey(final BlockVector3 location) {
        return ((long)(location.getX() >>> 6) & BlockMap.BITS_20) | ((long)(location.getZ() >>> 6) & BlockMap.BITS_20) << 20 | ((long)(location.getY() >>> 8) & BlockMap.BITS_24) << 40;
    }
    
    private static int toInnerKey(final BlockVector3 location) {
        return (location.getX() & BlockMap.BITS_6) | (location.getZ() & BlockMap.BITS_6) << 6 | (location.getY() & BlockMap.BITS_8) << 12;
    }
    
    private static BlockVector3 reconstructLocation(final long group, final int inner) {
        final int groupX = (int)((group & BlockMap.GROUP_X) << 6);
        final int x = BitMath.fixSign(groupX | (inner & BlockMap.INNER_X), 26);
        final int groupZ = (int)((group & BlockMap.GROUP_Z) >>> 14);
        final int z = BitMath.fixSign(groupZ | (inner & BlockMap.INNER_Z) >>> 6, 26);
        final int groupY = (int)((group & BlockMap.GROUP_Y) >>> 32);
        final int y = groupY | (inner & BlockMap.INNER_Y) >>> 12;
        return BlockVector3.at(x, y, z);
    }
    
    private BlockMap(final Supplier<Int2ObjectMap<V>> subMapSupplier) {
        this.maps = new Long2ObjectOpenHashMap<Int2ObjectMap<V>>(4, 0.75f);
        this.subMapSupplier = subMapSupplier;
    }
    
    private BlockMap(final Supplier<Int2ObjectMap<V>> subMapSupplier, final Map<? extends BlockVector3, ? extends V> source) {
        this.maps = new Long2ObjectOpenHashMap<Int2ObjectMap<V>>(4, 0.75f);
        this.subMapSupplier = subMapSupplier;
        this.putAll(source);
    }
    
    private Int2ObjectMap<V> getOrCreateMap(final long groupKey) {
        return this.maps.computeIfAbsent(groupKey, k -> this.subMapSupplier.get());
    }
    
    private Int2ObjectMap<V> getOrEmptyMap(final long groupKey) {
        return this.maps.getOrDefault(groupKey, Int2ObjectMaps.emptyMap());
    }
    
    private <R> R cleanlyModifyMap(final long groupKey, final Function<Int2ObjectMap<V>, R> func) {
        Int2ObjectMap<V> map = this.maps.get(groupKey);
        if (map != null) {
            final R result = func.apply(map);
            if (map.isEmpty()) {
                this.maps.remove(groupKey);
            }
            return result;
        }
        map = this.subMapSupplier.get();
        final R result = func.apply(map);
        if (!map.isEmpty()) {
            this.maps.put(groupKey, map);
        }
        return result;
    }
    
    @Override
    public V put(final BlockVector3 key, final V value) {
        return this.getOrCreateMap(toGroupKey(key)).put(toInnerKey(key), value);
    }
    
    @Override
    public V getOrDefault(final Object key, final V defaultValue) {
        final BlockVector3 vec = (BlockVector3)key;
        return this.getOrEmptyMap(toGroupKey(vec)).getOrDefault(toInnerKey(vec), defaultValue);
    }
    
    @Override
    public void forEach(final BiConsumer<? super BlockVector3, ? super V> action) {
        this.maps.forEach((groupKey, m) -> m.forEach((innerKey, block) -> action.accept(reconstructLocation(groupKey, innerKey), block)));
    }
    
    @Override
    public void replaceAll(final BiFunction<? super BlockVector3, ? super V, ? extends V> function) {
        this.maps.forEach((groupKey, m) -> m.replaceAll((innerKey, block) -> function.apply(reconstructLocation(groupKey, innerKey), block)));
    }
    
    @Override
    public V putIfAbsent(final BlockVector3 key, final V value) {
        return this.getOrCreateMap(toGroupKey(key)).putIfAbsent(toInnerKey(key), value);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        final BlockVector3 vec = (BlockVector3)key;
        return this.cleanlyModifyMap(toGroupKey(vec), map -> map.remove(toInnerKey(vec), value));
    }
    
    @Override
    public boolean replace(final BlockVector3 key, final V oldValue, final V newValue) {
        return this.cleanlyModifyMap(toGroupKey(key), map -> map.replace(toInnerKey(key), oldValue, newValue));
    }
    
    @Override
    public V replace(final BlockVector3 key, final V value) {
        return this.getOrCreateMap(toGroupKey(key)).replace(toInnerKey(key), value);
    }
    
    @Override
    public V computeIfAbsent(final BlockVector3 key, final Function<? super BlockVector3, ? extends V> mappingFunction) {
        return this.cleanlyModifyMap(toGroupKey(key), map -> map.computeIfAbsent(toInnerKey(key), ik -> mappingFunction.apply(key)));
    }
    
    @Override
    public V computeIfPresent(final BlockVector3 key, final BiFunction<? super BlockVector3, ? super V, ? extends V> remappingFunction) {
        return this.cleanlyModifyMap(toGroupKey(key), map -> map.computeIfPresent(toInnerKey(key), (ik, block) -> remappingFunction.apply(key, block)));
    }
    
    @Override
    public V compute(final BlockVector3 key, final BiFunction<? super BlockVector3, ? super V, ? extends V> remappingFunction) {
        return this.cleanlyModifyMap(toGroupKey(key), map -> map.compute(toInnerKey(key), (ik, block) -> remappingFunction.apply(key, block)));
    }
    
    @Override
    public V merge(final BlockVector3 key, final V value, final BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        return this.cleanlyModifyMap(toGroupKey(key), map -> map.merge(toInnerKey(key), value, remappingFunction));
    }
    
    @Override
    public Set<Map.Entry<BlockVector3, V>> entrySet() {
        Set<Map.Entry<BlockVector3, V>> es = this.entrySet;
        if (es == null) {
            es = (this.entrySet = new AbstractSet<Map.Entry<BlockVector3, V>>() {
                @Override
                public Iterator<Map.Entry<BlockVector3, V>> iterator() {
                    return new Iterator<Map.Entry<BlockVector3, V>>() {
                        private final ObjectIterator<Long2ObjectMap.Entry<Int2ObjectMap<V>>> primaryIterator = Long2ObjectMaps.fastIterator(BlockMap.this.maps);
                        private Long2ObjectMap.Entry<Int2ObjectMap<V>> currentPrimaryEntry;
                        private ObjectIterator<Int2ObjectMap.Entry<V>> secondaryIterator;
                        private boolean finished;
                        private LazyEntry next;
                        
                        @Override
                        public boolean hasNext() {
                            if (this.finished) {
                                return false;
                            }
                            if (this.next == null) {
                                final LazyEntry proposedNext = this.computeNext();
                                if (proposedNext == null) {
                                    this.finished = true;
                                    return false;
                                }
                                this.next = proposedNext;
                            }
                            return true;
                        }
                        
                        private LazyEntry computeNext() {
                            if (this.secondaryIterator == null || !this.secondaryIterator.hasNext()) {
                                if (!this.primaryIterator.hasNext()) {
                                    return null;
                                }
                                this.currentPrimaryEntry = this.primaryIterator.next();
                                this.secondaryIterator = Int2ObjectMaps.fastIterator(this.currentPrimaryEntry.getValue());
                                Preconditions.checkState(this.secondaryIterator.hasNext(), (Object)"Should not have an empty map entry, it should have been removed!");
                            }
                            final Int2ObjectMap.Entry<V> next = this.secondaryIterator.next();
                            return new LazyEntry(this.currentPrimaryEntry.getLongKey(), next.getIntKey(), next.getValue());
                        }
                        
                        @Override
                        public Map.Entry<BlockVector3, V> next() {
                            if (!this.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            final LazyEntry tmp = this.next;
                            this.next = null;
                            return tmp;
                        }
                        
                        @Override
                        public void remove() {
                            this.secondaryIterator.remove();
                            if (this.currentPrimaryEntry.getValue().isEmpty()) {
                                this.primaryIterator.remove();
                            }
                        }
                    };
                }
                
                @Override
                public int size() {
                    return BlockMap.this.size();
                }
            });
        }
        return es;
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.maps.values().stream().anyMatch(m -> m.containsValue(value));
    }
    
    @Override
    public boolean containsKey(final Object key) {
        final BlockVector3 vec = (BlockVector3)key;
        final Int2ObjectMap<V> activeMap = this.maps.get(toGroupKey(vec));
        return activeMap != null && activeMap.containsKey(toInnerKey(vec));
    }
    
    @Override
    public V get(final Object key) {
        final BlockVector3 vec = (BlockVector3)key;
        final Int2ObjectMap<V> activeMap = this.maps.get(toGroupKey(vec));
        if (activeMap == null) {
            return null;
        }
        return activeMap.get(toInnerKey(vec));
    }
    
    @Override
    public V remove(final Object key) {
        final BlockVector3 vec = (BlockVector3)key;
        final long groupKey = toGroupKey(vec);
        final Int2ObjectMap<V> activeMap = this.maps.get(groupKey);
        if (activeMap == null) {
            return null;
        }
        final V removed = activeMap.remove(toInnerKey(vec));
        if (activeMap.isEmpty()) {
            this.maps.remove(groupKey);
        }
        return removed;
    }
    
    @Override
    public void putAll(final Map<? extends BlockVector3, ? extends V> m) {
        if (m instanceof final BlockMap blockMap) {
            blockMap.maps.forEach((groupKey, map) -> this.getOrCreateMap(groupKey).putAll((Map<?, ?>)map));
        }
        else {
            super.putAll(m);
        }
    }
    
    @Override
    public void clear() {
        this.maps.clear();
    }
    
    @Override
    public int size() {
        return this.maps.values().stream().mapToInt(Map::size).sum();
    }
    
    @Override
    public Collection<V> values() {
        Collection<V> vs = this.values;
        if (vs == null) {
            vs = (this.values = new AbstractCollection<V>() {
                @Override
                public Iterator<V> iterator() {
                    return (Iterator<V>)BlockMap.this.maps.values().stream().flatMap(m -> m.values().stream()).iterator();
                }
                
                @Override
                public int size() {
                    return BlockMap.this.size();
                }
            });
        }
        return vs;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof BlockMap) {
            final BlockMap<V> other = (BlockMap<V>)o;
            return this.maps.equals(other.maps);
        }
        return super.equals(o);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    
    static {
        BITS_24 = BitMath.mask(24);
        BITS_20 = BitMath.mask(20);
        BITS_8 = BitMath.mask(8);
        BITS_6 = BitMath.mask(6);
        GROUP_X = BlockMap.BITS_20;
        GROUP_Z = BlockMap.BITS_20 << 20;
        GROUP_Y = BlockMap.BITS_24 << 40;
        INNER_X = BlockMap.BITS_6;
        INNER_Z = BlockMap.BITS_6 << 6;
        INNER_Y = BlockMap.BITS_8 << 12;
    }
    
    private final class LazyEntry implements Map.Entry<BlockVector3, V>
    {
        private final long groupKey;
        private final int innerKey;
        private BlockVector3 lazyKey;
        private V value;
        
        private LazyEntry(final long groupKey, final int innerKey, final V value) {
            this.groupKey = groupKey;
            this.innerKey = innerKey;
            this.value = value;
        }
        
        @Override
        public BlockVector3 getKey() {
            BlockVector3 result = this.lazyKey;
            if (result == null) {
                result = (this.lazyKey = BlockMap.reconstructLocation(this.groupKey, this.innerKey));
            }
            return result;
        }
        
        @Override
        public V getValue() {
            return this.value;
        }
        
        @Override
        public V setValue(final V value) {
            this.value = value;
            return BlockMap.this.getOrCreateMap(this.groupKey).put(this.innerKey, value);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry<?, ?> e = (Map.Entry<?, ?>)o;
            if (o instanceof final LazyEntry otherE) {
                return otherE.groupKey == this.groupKey && otherE.innerKey == this.innerKey && Objects.equals(this.value, e.getValue());
            }
            return Objects.equals(this.getKey(), e.getKey()) && Objects.equals(this.value, e.getValue());
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.getKey()) ^ Objects.hashCode(this.value);
        }
        
        @Override
        public String toString() {
            return this.getKey() + "=" + this.getValue();
        }
    }
}
