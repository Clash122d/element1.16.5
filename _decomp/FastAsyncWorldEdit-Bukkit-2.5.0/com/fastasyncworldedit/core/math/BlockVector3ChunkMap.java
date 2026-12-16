// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import com.fastasyncworldedit.core.util.MathMan;
import java.util.Map;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectArrayMap;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.collection.IAdaptedMap;

public class BlockVector3ChunkMap<T> implements IAdaptedMap<BlockVector3, T, Integer, T>
{
    private final Int2ObjectArrayMap<T> map;
    
    public BlockVector3ChunkMap() {
        this.map = new Int2ObjectArrayMap<T>();
    }
    
    @Override
    public Map<Integer, T> getParent() {
        return this.map;
    }
    
    @Override
    public Integer adaptKey(final BlockVector3 key) {
        return MathMan.tripleBlockCoord(key.getX(), key.getY(), key.getZ());
    }
    
    @Override
    public BlockVector3 adaptKey2(final Integer key) {
        final int x = MathMan.untripleBlockCoordX(key);
        final int y = MathMan.untripleBlockCoordY(key);
        final int z = MathMan.untripleBlockCoordZ(key);
        return BlockVector3.at(x, y, z);
    }
    
    @Override
    public T adaptValue2(final T value) {
        return value;
    }
    
    @Override
    public T adaptValue(final T value) {
        return value;
    }
    
    public T put(final int x, final int y, final int z, final T value) {
        final int key = MathMan.tripleBlockCoord(x, y, z);
        return this.map.put(key, value);
    }
    
    public T get(final int x, final int y, final int z) {
        final int key = MathMan.tripleBlockCoord(x, y, z);
        return this.map.get(key);
    }
    
    public T remove(final int x, final int y, final int z) {
        final int key = MathMan.tripleBlockCoord(x, y, z);
        return this.map.remove(key);
    }
    
    public boolean contains(final int x, final int y, final int z) {
        final int key = MathMan.tripleBlockCoord(x, y, z);
        return this.map.containsKey(key);
    }
}
