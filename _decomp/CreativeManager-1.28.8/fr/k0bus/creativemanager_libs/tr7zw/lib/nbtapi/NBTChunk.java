// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import java.lang.invoke.SerializedLambda;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.AvailableSince;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.FAUtil;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.CheckUtil;
import org.bukkit.Chunk;

public class NBTChunk
{
    private final Chunk chunk;
    
    public NBTChunk(final Chunk chunk) {
        this.chunk = chunk;
    }
    
    @AvailableSince(version = MinecraftVersion.MC1_16_R3)
    public NBTCompound getPersistentDataContainer() {
        FAUtil.check(this::getPersistentDataContainer, CheckUtil::isAvaliable);
        return new NBTPersistentDataContainer(this.chunk.getPersistentDataContainer());
    }
}
