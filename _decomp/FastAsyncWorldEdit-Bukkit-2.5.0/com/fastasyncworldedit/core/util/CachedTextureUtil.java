// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.io.FileNotFoundException;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;

public class CachedTextureUtil extends DelegateTextureUtil
{
    private final TextureUtil parent;
    private final transient Int2ObjectOpenHashMap<BlockType> colorBlockMap;
    private final transient Int2ObjectOpenHashMap<Integer> colorBiomeMap;
    private final transient Int2ObjectOpenHashMap<BlockType[]> colorLayerMap;
    
    public CachedTextureUtil(final TextureUtil parent) throws FileNotFoundException {
        super(parent);
        this.parent = parent;
        this.colorBlockMap = new Int2ObjectOpenHashMap<BlockType>();
        this.colorLayerMap = new Int2ObjectOpenHashMap<BlockType[]>();
        this.colorBiomeMap = new Int2ObjectOpenHashMap<Integer>();
    }
    
    @Override
    public BlockType[] getNearestLayer(final int color) {
        BlockType[] closest = this.colorLayerMap.get(color);
        if (closest != null) {
            return closest;
        }
        closest = this.parent.getNearestLayer(color);
        if (closest != null) {
            this.colorLayerMap.put(color, closest.clone());
        }
        return closest;
    }
    
    @Override
    public BiomeColor getNearestBiome(final int color) {
        final Integer value = this.colorBiomeMap.get(color);
        if (value != null) {
            return this.getBiome(value);
        }
        final BiomeColor result = this.parent.getNearestBiome(color);
        if (result != null) {
            this.colorBiomeMap.put(color, result.id);
        }
        return result;
    }
    
    @Override
    public BlockType getNearestBlock(final int color) {
        final BlockType value = this.colorBlockMap.get(color);
        if (value != null) {
            return value;
        }
        final BlockType result = this.parent.getNearestBlock(color);
        if (result != null) {
            this.colorBlockMap.put(color, result);
        }
        return result;
    }
}
