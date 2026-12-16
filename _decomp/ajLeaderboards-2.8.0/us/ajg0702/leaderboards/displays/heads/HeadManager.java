// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.heads;

import org.bukkit.block.BlockState;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;
import org.bukkit.block.Skull;
import org.bukkit.Bukkit;
import org.apache.commons.lang.Validate;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import us.ajg0702.leaderboards.Debug;
import org.bukkit.block.data.type.WallSign;
import org.bukkit.block.data.type.Sign;
import us.ajg0702.leaderboards.libs.utils.spigot.VersionSupport;
import us.ajg0702.leaderboards.displays.signs.BoardSign;
import java.util.UUID;
import org.bukkit.Location;
import java.util.HashMap;
import us.ajg0702.leaderboards.LeaderboardPlugin;

public class HeadManager
{
    private final LeaderboardPlugin plugin;
    private final HashMap<Location, UUID> headLocationCache;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public HeadManager(final LeaderboardPlugin plugin) {
        this.headLocationCache = new HashMap<Location, UUID>();
        this.plugin = plugin;
    }
    
    public void search(final BoardSign sign, final String name, final UUID id) {
        if (this.plugin.isShuttingDown()) {
            return;
        }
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
                    Debug.info("Skipping searching for heads around sign because its an unknown type! " + bd.getClass());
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
        switch (face) {
            case NORTH:
            case NORTH_EAST:
            case NORTH_NORTH_EAST:
            case NORTH_NORTH_WEST:
            case NORTH_WEST: {
                for (int z = sl.getBlockZ() + 1; z > sl.getBlockZ() - 1; --z) {
                    for (int y = sl.getBlockY() + 1; y > sl.getBlockY() - 1; --y) {
                        final Location curloc = new Location(sl.getWorld(), sl.getX(), (double)y, (double)z);
                        this.checkHead(curloc, name, id);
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
                        this.checkHead(curloc, name, id);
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
                        this.checkHead(curloc, name, id);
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
                        this.checkHead(curloc, name, id);
                    }
                }
                break;
            }
        }
    }
    
    public void checkHead(final Location loc, final String name, final UUID id) {
        Validate.notNull((Object)loc);
        Validate.notNull((Object)id, "UUID is null!");
        final String blockType = loc.getBlock().getType().toString();
        if (this.headLocationCache.containsKey(loc) && blockType.contains("AIR")) {
            this.headLocationCache.remove(loc);
            Debug.info("Removed air from cache");
        }
        if (id.equals(this.headLocationCache.get(loc))) {
            return;
        }
        if (!blockType.contains("SKULL") && (!blockType.contains("HEAD") || blockType.contains("PISTON"))) {
            return;
        }
        Debug.info("Updating head with " + id);
        final OfflinePlayer op = (VersionSupport.getMinorVersion() > 9) ? Bukkit.getOfflinePlayer(id) : null;
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> {
            if (this.plugin.getHeadUtils().getVersionedHeadUtils() != null) {
                this.plugin.getHeadUtils().getVersionedHeadUtils().setHeadBlock(loc.getBlock(), id, name);
            }
            else {
                final BlockState bs = loc.getBlock().getState();
                if (!(bs instanceof Skull)) {
                    return;
                }
                else {
                    final Skull skull = (Skull)bs;
                    if (VersionSupport.getMinorVersion() > 9) {
                        if (!HeadManager.$assertionsDisabled && op == null) {
                            throw new AssertionError();
                        }
                        else {
                            skull.setOwningPlayer(op);
                        }
                    }
                    else {
                        skull.setOwner(name);
                    }
                    skull.update();
                }
            }
            this.headLocationCache.put(loc, id);
        });
    }
}
