// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.states;

import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import org.bukkit.Chunk;
import ru.elementcraft.elementarenaregen.utils.FastBlockInteraction;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.LinkedList;
import ru.elementcraft.elementarenaregen.region.Zone;
import ru.elementcraft.elementarenaregen.blocks.ChunkPosition;
import java.util.Queue;

public class ChunkRefreshState extends ZoneState
{
    private final Queue<ChunkPosition> chunks;
    
    public ChunkRefreshState(final Zone zone) {
        super(zone);
        this.chunks = new LinkedList<ChunkPosition>(this.getChunks(zone.getMin(), zone.getMax()));
    }
    
    @Override
    public void onAdded() {
        this.zone.getLogger().info("Starting chunk refresh for arena '" + this.zone.getName() + "'...");
    }
    
    @Override
    public void onRemove() {
        this.zone.getLogger().info("Chunk refresh for arena '" + this.zone.getName() + "' finished in " + (System.currentTimeMillis() - this.creationTime) + "ms");
    }
    
    @Override
    public void handle() {
        if (!this.zone.isLoaded()) {
            this.zone.getLogger().info("Arena with name '" + this.zone.getName() + "' is not loaded and can not be regenerated.");
            this.zone.setZoneState(new WaitingState(this.zone));
            return;
        }
        final ChunkPosition current = this.chunks.poll();
        if (current == null) {
            this.zone.setZoneState(new ReleasePlayersState(this.zone));
            return;
        }
        final Chunk chunk = this.zone.getWorld().getChunkAt(current.getX(), current.getZ());
        if (!chunk.isLoaded()) {
            return;
        }
        Bukkit.getOnlinePlayers().stream().filter(player -> player.getWorld() == chunk.getWorld()).forEach(online -> {
            final Location chunkLocation = new Location(chunk.getWorld(), (chunk.getX() << 4) + 7.5, 0.0, (chunk.getZ() << 4) + 7.5);
            final Location playerLocation = online.getLocation().clone();
            playerLocation.setY(0.0);
            if (chunkLocation.distanceSquared(playerLocation) <= 2304.0) {
                FastBlockInteraction.sendChunkUpdate(online, chunk);
            }
        });
    }
    
    private List<ChunkPosition> getChunks(final BlockPosition min, final BlockPosition max) {
        final List<ChunkPosition> chunks = new ArrayList<ChunkPosition>();
        for (int x = min.getX() >> 4; x <= max.getX() >> 4; ++x) {
            for (int z = min.getZ() >> 4; z <= max.getZ() >> 4; ++z) {
                chunks.add(new ChunkPosition(x, z));
            }
        }
        return chunks;
    }
}
