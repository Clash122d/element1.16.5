// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import ru.elementcraft.commons.__libraries__.nbtapi.utils.CheckUtil;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.MinecraftVersion;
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
