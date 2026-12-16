// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.custom.registry;

import java.util.Objects;
import org.by1337.blib.world.BlockPosition;
import org.by1337.blib.util.Pair;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import java.util.HashMap;
import java.util.Map;
import org.by1337.blib.block.custom.data.CustomBlockData;

public class WorldRegistry<T>
{
    public static final WorldRegistry<CustomBlockData> CUSTOM_BLOCK_REGISTRY;
    private final Map<String, WorldData<T>> worldDataMap;
    
    public WorldRegistry() {
        this.worldDataMap = new HashMap<String, WorldData<T>>();
    }
    
    public void add(final Location location, final T data) {
        this.add(location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ(), data);
    }
    
    public void add(final String world, final int x, final int y, final int z, final T value) {
        this.worldDataMap.computeIfAbsent(world, k -> new WorldData()).add(x, y, z, value);
    }
    
    public void clear() {
        this.worldDataMap.clear();
    }
    
    @Nullable
    @CanIgnoreReturnValue
    public T remove(final String world, final int x, final int y, final int z) {
        final WorldData<T> worldData = this.worldDataMap.get(world);
        if (worldData != null) {
            return worldData.remove(x, y, z);
        }
        return null;
    }
    
    @Nullable
    @CanIgnoreReturnValue
    public T remove(final Location location) {
        return this.remove(location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    @Nullable
    public T get(final Location location) {
        return this.get(location.getWorld().getName(), location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    @Nullable
    public T get(final String world, final int x, final int y, final int z) {
        final WorldData<T> worldData = this.worldDataMap.get(world);
        return (worldData != null) ? worldData.get(x, y, z) : null;
    }
    
    public Collection<T> getAllInWorld(final String world) {
        final WorldData<T> data = this.worldDataMap.get(world);
        if (data == null) {
            return new ArrayList<T>();
        }
        final Collection<T> list = new ArrayList<T>();
        for (final WorldData.PosData<WorldData.PosData<T>> value : data.xData.values()) {
            for (final WorldData.PosData<T> tPosData : value.data.values()) {
                list.addAll((Collection<? extends T>)tPosData.data.values());
            }
        }
        return list;
    }
    
    public Map<String, List<Pair<BlockPosition, T>>> getAll() {
        final Map<String, List<Pair<BlockPosition, T>>> map = new HashMap<String, List<Pair<BlockPosition, T>>>();
        for (final String s : this.worldDataMap.keySet()) {
            final WorldData<T> data = this.worldDataMap.get(s);
            final List<Pair<BlockPosition, T>> list = data.getAll();
            if (!list.isEmpty()) {
                final List<Pair<BlockPosition, T>> list2 = new ArrayList<Pair<BlockPosition, T>>(list);
                map.put(s, list2);
            }
        }
        return map;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WorldRegistry<?> that = (WorldRegistry<?>)o;
        return Objects.equals(this.worldDataMap, that.worldDataMap);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.worldDataMap);
    }
    
    static {
        CUSTOM_BLOCK_REGISTRY = new WorldRegistry<CustomBlockData>();
    }
    
    static class WorldData<T>
    {
        private final Map<Integer, PosData<PosData<T>>> xData;
        
        WorldData() {
            this.xData = new HashMap<Integer, PosData<PosData<T>>>();
        }
        
        public void add(final int x, final int y, final int z, final T value) {
            final PosData<PosData<T>> yData = this.xData.getOrDefault(x, new PosData<PosData<T>>());
            final PosData<T> zData = yData.data.getOrDefault(y, new PosData<T>());
            zData.add(z, value);
            yData.data.put(y, zData);
            this.xData.put(x, yData);
        }
        
        public List<Pair<BlockPosition, T>> getAll() {
            final List<Pair<BlockPosition, T>> list = new ArrayList<Pair<BlockPosition, T>>();
            for (final Map.Entry<Integer, PosData<PosData<T>>> xData : this.xData.entrySet()) {
                for (final Map.Entry<Integer, PosData<T>> yData : xData.getValue().data.entrySet()) {
                    for (final Map.Entry<Integer, T> zData : yData.getValue().data.entrySet()) {
                        list.add(Pair.of(new BlockPosition(xData.getKey(), yData.getKey(), zData.getKey()), zData.getValue()));
                    }
                }
            }
            return list;
        }
        
        @Nullable
        public T get(final int x, final int y, final int z) {
            final PosData<PosData<T>> yData = this.xData.get(x);
            if (yData == null) {
                return null;
            }
            final PosData<T> zData = yData.data.get(y);
            if (zData == null) {
                return null;
            }
            return zData.get(z);
        }
        
        public T remove(final int x, final int y, final int z) {
            final PosData<PosData<T>> yData = this.xData.get(x);
            if (yData == null) {
                return null;
            }
            final PosData<T> zData = yData.data.get(y);
            if (zData == null) {
                return null;
            }
            final T val = zData.data.remove(z);
            if (zData.data.isEmpty()) {
                yData.data.remove(y);
                if (yData.data.isEmpty()) {
                    this.xData.remove(x);
                }
            }
            return val;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final WorldData<?> worldData = (WorldData<?>)o;
            return Objects.equals(this.xData, worldData.xData);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.xData);
        }
        
        static class PosData<T>
        {
            private final Map<Integer, T> data;
            
            PosData() {
                this.data = new HashMap<Integer, T>();
            }
            
            public void add(final int i, final T value) {
                this.data.put(i, value);
            }
            
            @Nullable
            public T get(final int i) {
                return this.data.get(i);
            }
            
            @Override
            public boolean equals(final Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null || this.getClass() != o.getClass()) {
                    return false;
                }
                final PosData<?> posData = (PosData<?>)o;
                return Objects.equals(this.data, posData.data);
            }
            
            @Override
            public int hashCode() {
                return Objects.hash(this.data);
            }
        }
    }
}
