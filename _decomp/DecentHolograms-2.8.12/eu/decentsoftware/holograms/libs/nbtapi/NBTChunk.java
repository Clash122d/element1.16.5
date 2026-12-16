// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.nbtapi;

import eu.decentsoftware.holograms.libs.nbtapi.utils.CheckUtil;
import eu.decentsoftware.holograms.libs.nbtapi.utils.MinecraftVersion;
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
