// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.states;

import org.bukkit.block.data.BlockData;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import org.bukkit.World;
import ru.elementcraft.elementarenaregen.utils.FastBlockInteraction;
import ru.elementcraft.elementarenaregen.region.Zone;
import ru.elementcraft.elementarenaregen.blocks.WrappedBlockData;
import java.util.Queue;

public class ResetBlockState extends ZoneState
{
    private final Queue<WrappedBlockData> changed;
    
    public ResetBlockState(final Zone zone, final Queue<WrappedBlockData> changed) {
        super(zone);
        this.changed = changed;
    }
    
    @Override
    public void onAdded() {
        this.zone.getLogger().info("Starting block reset for arena '" + this.zone.getName() + "'...");
    }
    
    @Override
    public void onRemove() {
        this.zone.getLogger().info("Block reset for arena '" + this.zone.getName() + "' finished in " + (System.currentTimeMillis() - this.creationTime) + "ms");
    }
    
    @Override
    public void handle() {
        if (!this.zone.isLoaded()) {
            this.zone.getLogger().info("Arena with name '" + this.zone.getName() + "' is not loaded and can not be regenerated.");
            this.zone.setZoneState(new WaitingState(this.zone));
            return;
        }
        final World world = this.zone.getWorld();
        int count = 0;
        WrappedBlockData current;
        while ((current = this.changed.poll()) != null) {
            final BlockPosition position = current.getPosition();
            final BlockData blockData = current.getBlockData();
            FastBlockInteraction.setBlockFast(world, position.getX(), position.getY(), position.getZ(), blockData);
            if (++count >= this.zone.getBlocksPerTick()) {
                return;
            }
        }
        this.zone.setZoneState(new RelightState(this.zone));
    }
}
