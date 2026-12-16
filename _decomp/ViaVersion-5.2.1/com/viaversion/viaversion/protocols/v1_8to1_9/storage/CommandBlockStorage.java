// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.storage;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.ByteTag;
import java.util.Optional;
import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import java.util.HashMap;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import java.util.Map;
import com.viaversion.viaversion.api.connection.StorableObject;

public class CommandBlockStorage implements StorableObject
{
    private final Map<Long, Map<BlockPosition, CompoundTag>> storedCommandBlocks;
    private boolean permissions;
    
    public CommandBlockStorage() {
        this.storedCommandBlocks = new HashMap<Long, Map<BlockPosition, CompoundTag>>();
    }
    
    public void unloadChunk(final int x, final int z) {
        this.storedCommandBlocks.remove(ChunkPosition.chunkKey(x, z));
    }
    
    public void addOrUpdateBlock(final BlockPosition position, final CompoundTag tag) {
        final long chunkKey = ChunkPosition.chunkKeyForBlock(position.x(), position.z());
        final Map<BlockPosition, CompoundTag> blocks = this.storedCommandBlocks.computeIfAbsent(Long.valueOf(chunkKey), k -> new HashMap());
        blocks.put(position, tag);
    }
    
    public Optional<CompoundTag> getCommandBlock(final BlockPosition position) {
        final Map<BlockPosition, CompoundTag> blocks = this.storedCommandBlocks.get(ChunkPosition.chunkKeyForBlock(position.x(), position.z()));
        if (blocks == null) {
            return Optional.empty();
        }
        CompoundTag tag = blocks.get(position);
        if (tag == null) {
            return Optional.empty();
        }
        tag = tag.copy();
        tag.put("powered", new ByteTag((byte)0));
        tag.put("auto", new ByteTag((byte)0));
        tag.put("conditionMet", new ByteTag((byte)0));
        return Optional.of(tag);
    }
    
    public void unloadChunks() {
        this.storedCommandBlocks.clear();
    }
    
    public boolean isPermissions() {
        return this.permissions;
    }
    
    public void setPermissions(final boolean permissions) {
        this.permissions = permissions;
    }
}
