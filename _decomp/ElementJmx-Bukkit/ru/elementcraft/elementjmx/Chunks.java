// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementjmx;

import java.util.function.ToIntFunction;
import org.bukkit.World;
import org.bukkit.Bukkit;

public class Chunks implements ChunksMBean
{
    @Override
    public int getChunks() {
        return Bukkit.getWorlds().stream().mapToInt(World::getChunkCount).sum();
    }
}
