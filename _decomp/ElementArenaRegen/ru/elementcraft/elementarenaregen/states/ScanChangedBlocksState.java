// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.states;

import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.World;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import org.bukkit.Material;
import java.util.LinkedList;
import ru.elementcraft.elementarenaregen.region.Zone;
import ru.elementcraft.elementarenaregen.blocks.WrappedBlockData;
import java.util.Queue;

public class ScanChangedBlocksState extends ZoneState
{
    private final Queue<WrappedBlockData> changed;
    private int x;
    
    public ScanChangedBlocksState(final Zone zone) {
        super(zone);
        this.changed = new LinkedList<WrappedBlockData>();
        this.x = this.zone.getMin().getX();
    }
    
    @Override
    public void onAdded() {
        this.zone.getLogger().info("Started arena '" + this.zone.getName() + "' scan for block changes...");
    }
    
    @Override
    public void onRemove() {
        this.zone.getLogger().info("Block scan for changes for arena '" + this.zone.getName() + "' finished in " + (System.currentTimeMillis() - this.creationTime) + "ms");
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
        final BlockData air = Material.AIR.createBlockData();
        for (int y = min.getY(); y <= max.getY(); ++y) {
            for (int z = min.getZ(); z <= max.getZ(); ++z) {
                final Block block = world.getBlockAt(this.x, y, z);
                final BlockPosition position = new BlockPosition(block);
                final BlockData blockData = this.zone.getSavedBlockData(position);
                if (blockData == null) {
                    if (!block.getType().isAir()) {
                        this.changed.add(new WrappedBlockData(position, air));
                    }
                }
                else if (!blockData.equals(block.getBlockData())) {
                    this.changed.add(new WrappedBlockData(position, blockData));
                }
            }
        }
        ++this.x;
        if (this.x > max.getX()) {
            this.zone.setZoneState(new ResetBlockState(this.zone, this.changed));
        }
    }
}
