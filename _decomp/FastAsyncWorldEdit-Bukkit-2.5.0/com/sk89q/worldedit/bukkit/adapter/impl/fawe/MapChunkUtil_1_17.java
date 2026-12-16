// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import net.minecraft.network.protocol.game.PacketPlayOutMapChunk;
import com.fastasyncworldedit.bukkit.adapter.MapChunkUtil;

public class MapChunkUtil_1_17 extends MapChunkUtil<PacketPlayOutMapChunk>
{
    public MapChunkUtil_1_17() throws NoSuchFieldException {
        this.fieldX = PacketPlayOutMapChunk.class.getDeclaredField("a");
        this.fieldZ = PacketPlayOutMapChunk.class.getDeclaredField("b");
        this.fieldBitMask = PacketPlayOutMapChunk.class.getDeclaredField("c");
        this.fieldHeightMap = PacketPlayOutMapChunk.class.getDeclaredField("d");
        this.fieldChunkData = PacketPlayOutMapChunk.class.getDeclaredField("f");
        this.fieldBlockEntities = PacketPlayOutMapChunk.class.getDeclaredField("g");
        this.fieldFull = PacketPlayOutMapChunk.class.getDeclaredField("h");
        this.fieldX.setAccessible(true);
        this.fieldZ.setAccessible(true);
        this.fieldBitMask.setAccessible(true);
        this.fieldHeightMap.setAccessible(true);
        this.fieldChunkData.setAccessible(true);
        this.fieldBlockEntities.setAccessible(true);
        this.fieldFull.setAccessible(true);
    }
    
    public PacketPlayOutMapChunk createPacket() {
        throw new UnsupportedOperationException();
    }
}
