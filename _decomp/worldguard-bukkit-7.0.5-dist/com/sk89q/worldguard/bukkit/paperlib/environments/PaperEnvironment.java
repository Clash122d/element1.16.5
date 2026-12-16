// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.paperlib.environments;

import com.sk89q.worldguard.bukkit.paperlib.features.bedspawnlocation.BedSpawnLocationPaper;
import org.bukkit.entity.HumanEntity;
import com.sk89q.worldguard.bukkit.paperlib.features.asyncchunks.AsyncChunksPaper_15;
import org.bukkit.Location;
import org.bukkit.World;
import com.sk89q.worldguard.bukkit.paperlib.features.blockstatesnapshot.BlockStateSnapshotOptionalSnapshots;
import com.sk89q.worldguard.bukkit.paperlib.features.chunkisgenerated.ChunkIsGeneratedApiExists;
import com.sk89q.worldguard.bukkit.paperlib.features.asyncteleport.AsyncTeleportPaper;
import com.sk89q.worldguard.bukkit.paperlib.features.asyncchunks.AsyncChunksPaper_9_12;
import com.sk89q.worldguard.bukkit.paperlib.features.asyncteleport.AsyncTeleportPaper_13;
import com.sk89q.worldguard.bukkit.paperlib.features.asyncchunks.AsyncChunksPaper_13;

public class PaperEnvironment extends SpigotEnvironment
{
    public PaperEnvironment() {
        if (this.isVersion(13, 1)) {
            this.asyncChunksHandler = new AsyncChunksPaper_13();
            this.asyncTeleportHandler = new AsyncTeleportPaper_13();
        }
        else if (this.isVersion(9) && !this.isVersion(13)) {
            this.asyncChunksHandler = new AsyncChunksPaper_9_12();
            this.asyncTeleportHandler = new AsyncTeleportPaper();
        }
        if (this.isVersion(12)) {
            this.isGeneratedHandler = new ChunkIsGeneratedApiExists();
            this.blockStateSnapshotHandler = new BlockStateSnapshotOptionalSnapshots();
        }
        if (this.isVersion(15, 2)) {
            try {
                World.class.getDeclaredMethod("getChunkAtAsyncUrgently", Location.class);
                this.asyncChunksHandler = new AsyncChunksPaper_15();
                HumanEntity.class.getDeclaredMethod("getPotentialBedLocation", (Class<?>[])new Class[0]);
                this.bedSpawnLocationHandler = new BedSpawnLocationPaper();
            }
            catch (final NoSuchMethodException ex) {}
        }
    }
    
    @Override
    public String getName() {
        return "Paper";
    }
    
    @Override
    public boolean isPaper() {
        return true;
    }
}
