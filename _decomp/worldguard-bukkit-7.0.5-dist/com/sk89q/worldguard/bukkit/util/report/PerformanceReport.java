// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util.report;

import org.bukkit.Chunk;
import java.util.Iterator;
import java.util.List;
import org.bukkit.block.BlockState;
import java.util.Map;
import org.bukkit.entity.Entity;
import com.google.common.collect.Maps;
import org.bukkit.World;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.util.report.DataReport;

public class PerformanceReport extends DataReport
{
    public PerformanceReport() {
        super("Performance");
        final List<World> worlds = Bukkit.getServer().getWorlds();
        this.append("World Count", worlds.size());
        for (final World world : worlds) {
            final int loadedChunkCount = world.getLoadedChunks().length;
            final DataReport report = new DataReport("World: " + world.getName());
            report.append("Keep in Memory?", world.getKeepSpawnInMemory());
            report.append("Entity Count", world.getEntities().size());
            report.append("Chunk Count", loadedChunkCount);
            final Map<Class<? extends Entity>, Integer> entityCounts = Maps.newHashMap();
            final Map<Class<? extends BlockState>, Integer> tileEntityCounts = Maps.newHashMap();
            int teCount = 0;
            for (final Chunk chunk : world.getLoadedChunks()) {
                teCount += chunk.getTileEntities().length;
                for (final BlockState state : chunk.getTileEntities()) {
                    final Class<? extends BlockState> cls = state.getClass();
                    if (tileEntityCounts.containsKey(cls)) {
                        tileEntityCounts.put(cls, tileEntityCounts.get(cls) + 1);
                    }
                    else {
                        tileEntityCounts.put(cls, 1);
                    }
                }
            }
            report.append("Tile Entity Count", teCount);
            for (final Entity entity : world.getEntities()) {
                final Class<? extends Entity> cls2 = entity.getClass();
                if (entityCounts.containsKey(cls2)) {
                    entityCounts.put(cls2, entityCounts.get(cls2) + 1);
                }
                else {
                    entityCounts.put(cls2, 1);
                }
            }
            final DataReport entities = new DataReport("Entity Distribution");
            for (final Map.Entry<Class<? extends Entity>, Integer> entry : entityCounts.entrySet()) {
                entities.append(entry.getKey().getSimpleName(), "%d [%f/chunk]", new Object[] { entry.getValue(), (float)(entry.getValue() / (double)loadedChunkCount) });
            }
            report.append(entities.getTitle(), (Object)entities);
            final DataReport tileEntities = new DataReport("Tile Entity Distribution");
            for (final Map.Entry<Class<? extends BlockState>, Integer> entry2 : tileEntityCounts.entrySet()) {
                tileEntities.append(entry2.getKey().getSimpleName(), "%d [%f/chunk]", new Object[] { entry2.getValue(), (float)(entry2.getValue() / (double)loadedChunkCount) });
            }
            report.append(tileEntities.getTitle(), (Object)tileEntities);
            this.append(report.getTitle(), (Object)report);
        }
    }
}
