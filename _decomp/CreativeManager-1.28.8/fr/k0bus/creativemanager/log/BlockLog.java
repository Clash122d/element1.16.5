// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.log;

import org.bukkit.block.Block;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import org.bukkit.Location;

public class BlockLog
{
    private Location location;
    private final UUID uuid;
    private final OfflinePlayer player;
    private boolean saved;
    
    public BlockLog(final Block block, final OfflinePlayer player) {
        this.location = block.getLocation();
        this.player = player;
        this.uuid = UUID.randomUUID();
    }
    
    public BlockLog(final Location location, final OfflinePlayer player, final UUID uuid) {
        this.location = location;
        this.player = player;
        this.uuid = uuid;
    }
    
    public void setLocation(final Location location) {
        this.location = location;
        this.saved = false;
    }
    
    public boolean isCreative() {
        return this.player != null;
    }
    
    public boolean isSaved() {
        return this.saved;
    }
    
    public void setSaved(final boolean saved) {
        this.saved = saved;
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public OfflinePlayer getPlayer() {
        return this.player;
    }
}
