// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import java.util.Iterator;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import java.util.ArrayList;
import com.sk89q.jnbt.Tag;
import com.fastasyncworldedit.core.queue.implementation.packet.ChunkPacket;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import java.lang.reflect.Field;

public abstract class MapChunkUtil<T>
{
    protected Field fieldX;
    protected Field fieldZ;
    protected Field fieldHeightMap;
    protected Field fieldBitMask;
    protected Field fieldChunkData;
    protected Field fieldBlockEntities;
    protected Field fieldFull;
    
    protected abstract T createPacket();
    
    public T create(final BukkitImplAdapter adapter, final ChunkPacket packet) {
        try {
            final int bitMask = packet.getChunk().getBitMask();
            final T nmsPacket = this.createPacket();
            this.fieldX.setInt(nmsPacket, packet.getChunkX());
            this.fieldZ.setInt(nmsPacket, packet.getChunkZ());
            this.fieldBitMask.set(nmsPacket, packet.getChunk().getBitMask());
            if (this.fieldHeightMap != null) {
                final Object heightMap = adapter.fromNative(packet.getHeightMap());
                this.fieldHeightMap.set(nmsPacket, heightMap);
            }
            this.fieldChunkData.set(nmsPacket, packet.getSectionBytes());
            final Map<BlockVector3, CompoundTag> tiles = packet.getChunk().getTiles();
            final ArrayList<Object> nmsTiles = new ArrayList<Object>(tiles.size());
            for (final Map.Entry<BlockVector3, CompoundTag> entry : tiles.entrySet()) {
                final Object nmsTag = adapter.fromNative(entry.getValue());
                nmsTiles.add(nmsTag);
            }
            this.fieldBlockEntities.set(nmsPacket, nmsTiles);
            this.fieldFull.set(nmsPacket, packet.isFull());
            return nmsPacket;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
