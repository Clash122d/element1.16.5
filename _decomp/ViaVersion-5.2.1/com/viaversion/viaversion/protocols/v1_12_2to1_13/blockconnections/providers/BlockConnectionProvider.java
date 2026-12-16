// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.providers;

import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.providers.Provider;

public abstract class BlockConnectionProvider implements Provider
{
    public int getBlockData(final UserConnection connection, final int x, final int y, final int z) {
        final int oldId = this.getWorldBlockData(connection, x, y, z);
        return Protocol1_12_2To1_13.MAPPINGS.getBlockMappings().getNewId(oldId);
    }
    
    public int getWorldBlockData(final UserConnection connection, final int x, final int y, final int z) {
        return -1;
    }
    
    public void storeBlock(final UserConnection connection, final int x, final int y, final int z, final int blockState) {
    }
    
    public void removeBlock(final UserConnection connection, final int x, final int y, final int z) {
    }
    
    public void clearStorage(final UserConnection connection) {
    }
    
    public void modifiedBlock(final UserConnection connection, final BlockPosition position) {
    }
    
    public void unloadChunk(final UserConnection connection, final int x, final int z) {
    }
    
    public void unloadChunkSection(final UserConnection connection, final int chunkX, final int chunkY, final int chunkZ) {
    }
    
    public boolean storesBlocks(final UserConnection user, final BlockPosition position) {
        return false;
    }
    
    public UserBlockData forUser(final UserConnection connection) {
        return (x, y, z) -> this.getBlockData(connection, x, y, z);
    }
}
