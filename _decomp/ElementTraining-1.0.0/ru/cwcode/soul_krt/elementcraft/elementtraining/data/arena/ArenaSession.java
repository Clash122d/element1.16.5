// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena;

import java.util.function.Consumer;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;

record ArenaSession(int id, WorldSession worldSession, Level level, Player player) {
    private static ElementTraining elementTraining;
    
    public Location modifyLocation(final Location location) {
        if (location == null) {
            return null;
        }
        return location.toCenterLocation().add((double)((this.id - 1) * this.level().getSchematicOffsetX()), this.level().getSchematicOffsetY() - 0.5, (double)((this.id - 1) * this.level().getSchematicOffsetZ()));
    }
    
    public Location unmodifyLocation(final Location location) {
        if (location == null) {
            return null;
        }
        return location.toCenterLocation().add((double)(-(this.id - 1) * this.level().getSchematicOffsetX()), -this.level().getSchematicOffsetY() - 0.5, (double)(-(this.id - 1) * this.level().getSchematicOffsetZ()));
    }
    
    public Location getPasteLocation() {
        final Location location = new Location(this.worldSession.getWorld(), 0.0, 0.0, 0.0);
        return this.modifyLocation(location);
    }
    
    public CompletableFuture<Void> paste(final Location location) {
        return CompletableFuture.runAsync(() -> {
            if (location.getWorld() == this.worldSession.getWorld()) {
                final BlockVector3 bv3 = BlockVector3.at(location.getBlockX(), location.getBlockY(), location.getBlockZ());
                this.worldSession.getClipboard().paste(BukkitAdapter.adapt(this.worldSession.getWorld()), bv3).close();
            }
        }).thenRun(this::clear);
    }
    
    public CompletableFuture<Void> paste() {
        final Location location = this.getPasteLocation();
        return this.paste(location);
    }
    
    public void clear() {
        if (!Bukkit.isPrimaryThread()) {
            Bukkit.getScheduler().runTask((Plugin)ArenaSession.elementTraining, this::clear);
            return;
        }
        this.getPasteLocation().getNearbyEntities((double)this.level().getMaxDistance(), (double)this.level().getMaxDistance(), (double)this.level().getMaxDistance()).stream().filter(entity -> !(entity instanceof Player)).forEach(Entity::remove);
    }
    
    public void remove() {
        this.worldSession.removeSession(this.id());
    }
}
