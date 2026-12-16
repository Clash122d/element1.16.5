// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.nbt.nbtapi;

import dev.lone.LoneLibs.nbt.nbtapi.utils.CheckUtil;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.Chunk;

public class NBTChunk
{
    private final Chunk chunk;
    
    public NBTChunk(final Chunk chunk) {
        this.chunk = chunk;
    }
    
    public NBTCompound getPersistentDataContainer() {
        CheckUtil.assertAvailable(MinecraftVersion.MC1_16_R3);
        return new NBTPersistentDataContainer(this.chunk.getPersistentDataContainer());
    }
}
