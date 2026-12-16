// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.environments;

import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot.InventoryHolderSnapshotOptionalSnapshots;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.bedspawnlocation.BedSpawnLocationPaper;
import org.bukkit.entity.HumanEntity;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks.AsyncChunksPaper_15;
import org.bukkit.Location;
import org.bukkit.World;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.blockstatesnapshot.BlockStateSnapshotOptionalSnapshots;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.chunkisgenerated.ChunkIsGeneratedApiExists;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncteleport.AsyncTeleportPaper;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks.AsyncChunksPaper_9_12;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncteleport.AsyncTeleportPaper_13;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncchunks.AsyncChunksPaper_13;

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
        if (this.isVersion(16)) {
            this.inventoryHolderSnapshotHandler = new InventoryHolderSnapshotOptionalSnapshots();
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
