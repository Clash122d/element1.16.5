// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.states;

import org.bukkit.block.Block;
import org.bukkit.World;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import ru.elementcraft.elementarenaregen.utils.FastBlockInteraction;
import ru.elementcraft.elementarenaregen.region.Zone;

public class RelightState extends ZoneState
{
    private int x;
    
    public RelightState(final Zone zone) {
        super(zone);
        this.x = this.zone.getMin().getX();
    }
    
    @Override
    public void onAdded() {
        this.zone.getLogger().info("Starting block relight for arena '" + this.zone.getName() + "'...");
    }
    
    @Override
    public void onRemove() {
        this.zone.getLogger().info("Block relight for arena '" + this.zone.getName() + "' finished in " + (System.currentTimeMillis() - this.creationTime) + "ms");
    }
    
    @Override
    public void handle() {
        if (!this.zone.isLoaded()) {
            this.zone.getLogger().info("Arena with name '" + this.zone.getName() + "' is not loaded and can not be regenerated.");
            this.zone.setZoneState(new WaitingState(this.zone));
            return;
        }
        final BlockPosition min = this.zone.getMin();
        final BlockPosition max = this.zone.getMax();
        final World world = this.zone.getWorld();
        for (int y = min.getY(); y <= max.getY(); ++y) {
            for (int z = min.getZ(); z <= max.getZ(); ++z) {
                final Block block = world.getBlockAt(this.x, y, z);
                final boolean needUpdate = !block.getType().isAir() && !FastBlockInteraction.isSurrounded(block);
                if (needUpdate) {
                    FastBlockInteraction.updateLighting(world, this.x, y, z);
                }
            }
        }
        ++this.x;
        if (this.x > max.getX()) {
            this.zone.setZoneState(new ChunkRefreshState(this.zone));
        }
    }
}
