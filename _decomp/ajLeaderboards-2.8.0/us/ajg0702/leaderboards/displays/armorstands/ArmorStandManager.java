// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.armorstands;

import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import java.util.logging.Level;
import org.bukkit.block.data.type.WallSign;
import org.bukkit.block.data.type.Sign;
import org.bukkit.inventory.ItemStack;
import us.ajg0702.leaderboards.libs.utils.spigot.VersionSupport;
import us.ajg0702.leaderboards.Debug;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.Iterator;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import java.util.concurrent.TimeUnit;
import java.util.Collection;
import java.util.UUID;
import us.ajg0702.leaderboards.displays.signs.BoardSign;
import org.bukkit.Location;
import java.util.HashMap;
import us.ajg0702.leaderboards.LeaderboardPlugin;

public class ArmorStandManager
{
    private final LeaderboardPlugin plugin;
    private final HashMap<Location, ArmorStandCache> armorStandCache;
    
    public ArmorStandManager(final LeaderboardPlugin plugin) {
        this.armorStandCache = new HashMap<Location, ArmorStandCache>();
        this.plugin = plugin;
    }
    
    private void checkArmorstand(final BoardSign sign, final Location loc, final String name, final UUID id) throws ExecutionException, InterruptedException, TimeoutException {
        final ArmorStandCache cache = this.armorStandCache.get(sign.getLocation());
        if (cache != null) {
            final ArmorStand cacheEntity = cache.getEntity();
            if (cacheEntity != null && !cacheEntity.isDead()) {
                if (id != null && id.equals(cache.getId())) {
                    return;
                }
                cache.setId(id);
                this.setArmorstandHead(cacheEntity, name, id);
                return;
            }
        }
        if (this.plugin.isShuttingDown()) {
            return;
        }
        for (final Entity entity : this.getNearbyEntities(loc).get(2L, TimeUnit.SECONDS)) {
            if (!(entity instanceof ArmorStand)) {
                continue;
            }
            final Location entityLoc = entity.getLocation();
            if (entityLoc.getBlockX() != loc.getBlockX()) {
                continue;
            }
            if (entityLoc.getBlockZ() != loc.getBlockZ()) {
                continue;
            }
            final ArmorStand armorStand = (ArmorStand)entity;
            this.armorStandCache.put(sign.getLocation(), new ArmorStandCache(armorStand));
            break;
        }
    }
    
    private void setArmorstandHead(final ArmorStand stand, final String name, final UUID uuid) {
        Debug.info("Updating armorstand");
        if (VersionSupport.getMinorVersion() >= 10) {
            stand.setSilent(true);
        }
        ItemStack item;
        if (this.plugin.getHeadUtils().getVersionedHeadUtils() != null) {
            item = this.plugin.getHeadUtils().getVersionedHeadUtils().getHeadItem(uuid, name);
        }
        else {
            item = this.plugin.getHeadUtils().getHeadItem(uuid, name);
        }
        stand.setHelmet(item);
    }
    
    public void search(final BoardSign sign, final String name, final UUID id) {
        if (!sign.getLocation().getBlock().getType().toString().contains("SIGN")) {
            return;
        }
        if (!this.plugin.getTopManager().getBoards().contains(sign.getBoard())) {
            return;
        }
        if (id == null) {
            return;
        }
        final org.bukkit.block.Sign ss = sign.getSign();
        if (ss == null) {
            return;
        }
        BlockFace face;
        if (VersionSupport.getMinorVersion() > 12) {
            final BlockData bd = ss.getBlockData();
            if (bd instanceof final Sign bs) {
                face = bs.getRotation();
            }
            else {
                if (!(bd instanceof WallSign)) {
                    Debug.info("Skipping getting face for sign because it is an unknown type! " + bd.getClass());
                    return;
                }
                final WallSign bs2 = (WallSign)bd;
                face = bs2.getFacing();
            }
        }
        else {
            final org.bukkit.material.Sign bs3 = (org.bukkit.material.Sign)ss.getData();
            face = bs3.getFacing();
        }
        final Location sl = sign.getLocation();
        try {
            switch (face) {
                case NORTH:
                case NORTH_EAST:
                case NORTH_NORTH_EAST:
                case NORTH_NORTH_WEST:
                case NORTH_WEST: {
                    for (int z = sl.getBlockZ() + 1; z > sl.getBlockZ() - 1; --z) {
                        for (int y = sl.getBlockY() + 1; y > sl.getBlockY() - 1; --y) {
                            final Location curloc = new Location(sl.getWorld(), sl.getX(), (double)y, (double)z);
                            this.checkArmorstand(sign, curloc, name, id);
                            debugParticles(curloc);
                        }
                    }
                    break;
                }
                case SOUTH:
                case SOUTH_EAST:
                case SOUTH_SOUTH_EAST:
                case SOUTH_SOUTH_WEST:
                case SOUTH_WEST: {
                    for (int z = sl.getBlockZ(); z > sl.getBlockZ() - 2; --z) {
                        for (int y = sl.getBlockY() + 1; y > sl.getBlockY() - 1; --y) {
                            final Location curloc = new Location(sl.getWorld(), sl.getX(), (double)y, (double)z);
                            this.checkArmorstand(sign, curloc, name, id);
                            debugParticles(curloc);
                        }
                    }
                    break;
                }
                case EAST:
                case EAST_NORTH_EAST:
                case EAST_SOUTH_EAST: {
                    for (int x = sl.getBlockX(); x > sl.getBlockX() - 2; --x) {
                        for (int y = sl.getBlockY() + 1; y > sl.getBlockY() - 1; --y) {
                            final Location curloc = new Location(sl.getWorld(), (double)x, (double)y, sl.getZ());
                            this.checkArmorstand(sign, curloc, name, id);
                            debugParticles(curloc);
                        }
                    }
                    break;
                }
                case WEST:
                case WEST_NORTH_WEST:
                case WEST_SOUTH_WEST: {
                    for (int x = sl.getBlockX() + 1; x > sl.getBlockX() - 1; --x) {
                        for (int y = sl.getBlockY() + 1; y > sl.getBlockY() - 1; --y) {
                            final Location curloc = new Location(sl.getWorld(), (double)x, (double)y, sl.getZ());
                            this.checkArmorstand(sign, curloc, name, id);
                            debugParticles(curloc);
                        }
                    }
                    break;
                }
            }
        }
        catch (final ExecutionException | InterruptedException e) {
            if (this.plugin.isShuttingDown()) {
                return;
            }
            this.plugin.getLogger().log(Level.WARNING, "Interupted while scanning for armorstand:", e);
        }
        catch (final TimeoutException ex) {}
    }
    
    private Future<Collection<Entity>> getNearbyEntities(final Location loc) {
        final CompletableFuture<Collection<Entity>> future = new CompletableFuture<Collection<Entity>>();
        final World world = loc.getWorld();
        if (world == null) {
            throw new IllegalArgumentException("Invalid world");
        }
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> future.complete(world.getNearbyEntities(loc, 1.0, 1.0, 1.0)));
        return future;
    }
    
    public static void debugParticles(final Location curloc) {
        if (!Debug.particles()) {
            return;
        }
        final World world = curloc.getWorld();
        if (world == null) {
            return;
        }
        world.spawnParticle(Particle.FLAME, curloc.add(0.5, 0.5, 0.5).toVector().toLocation(curloc.getWorld()), 20, 0.25, 0.25, 0.25, 0.0);
    }
}
