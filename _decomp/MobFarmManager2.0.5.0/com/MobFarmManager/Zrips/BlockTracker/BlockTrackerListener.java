// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.BlockTracker;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.World;
import org.bukkit.Material;
import org.bukkit.block.Block;
import net.Zrips.CMILib.Version.Version;
import com.MobFarmManager.Zrips.Locale.MFMLC;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.Location;
import net.Zrips.CMILib.Container.CMIWorld;
import com.MobFarmManager.Zrips.MFM;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.Listener;

public class BlockTrackerListener implements Listener
{
    static int jumpBy;
    
    static {
        BlockTrackerListener.jumpBy = 2;
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void BlockPlaceEvent(final BlockPlaceEvent blockPlaceEvent) {
        if (blockPlaceEvent.isCancelled()) {
            return;
        }
        final Block block = blockPlaceEvent.getBlock();
        if (MFM.getInstance().getConfigManager().getIgnoredWorlds().contains(block.getWorld().getName())) {
            return;
        }
        if (!MFM.getInstance().getConfigManager().isBlockTypesLimit()) {
            return;
        }
        final Material type = block.getType();
        final Integer n = MFM.getInstance().getConfigManager().getBlockLimit().get(type);
        if (n == null) {
            return;
        }
        if (blockPlaceEvent.getPlayer().hasPermission("mfm.bypasslimit." + type.toString().toLowerCase())) {
            return;
        }
        final Location location = block.getLocation();
        final World world = block.getWorld();
        final int minHeight = CMIWorld.getMinHeight(block.getWorld());
        final int maxHeight = CMIWorld.getMaxHeight(block.getWorld());
        final Location location2 = new Location(block.getWorld(), (double)(block.getChunk().getX() * 16), (double)minHeight, (double)(block.getChunk().getZ() * 16));
        final Location clone = location2.clone();
        clone.setY((double)location.getBlockY());
        if (check(clone, type, 0, 0, n, minHeight, maxHeight) > n) {
            final CMIMaterial value = CMIMaterial.get(type);
            MFM.getInstance().sendMessage(blockPlaceEvent.getPlayer(), MFMLC.info_BlockLimit, "[type]", (value.getTranslatedName() == null) ? value.getName() : value.getTranslatedName(), "[amount]", n);
            blockPlaceEvent.setCancelled(true);
            return;
        }
        int n2 = 0;
        Label_0630: {
            if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                n2 = 0;
                final int blockX = location2.getBlockX();
                final int blockZ = location2.getBlockZ();
                for (int i = 0; i < 16; ++i) {
                    for (int j = 0; j < 16; ++j) {
                        for (int highestBlockYAt = world.getHighestBlockYAt(blockX + i, blockZ + j), k = minHeight; k <= highestBlockYAt; ++k) {
                            if (world.getBlockAt(blockX + i, k, blockZ + j).getType() == type) {
                                if (++n2 > n) {
                                    break Label_0630;
                                }
                            }
                        }
                    }
                }
            }
            else {
                n2 = 0;
                for (int l = 0; l < 16; ++l) {
                    for (int n3 = 0; n3 < 16; ++n3) {
                        final Location add = location2.clone().add((double)l, 0.0, (double)n3);
                        int n4 = getHighestBlockYAt(add);
                        if (add.getBlockX() == location.getBlockX() && add.getBlockZ() == location.getBlockZ() && location.getBlockY() >= n4) {
                            n4 = location.getBlockY();
                        }
                        for (int n5 = minHeight; n5 <= n4; ++n5) {
                            add.add(0.0, 1.0, 0.0);
                            if (add.getBlock().getType() == type) {
                                if (++n2 > n) {
                                    break Label_0630;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (n2 > n) {
            MFM.getInstance().sendMessage(blockPlaceEvent.getPlayer(), MFMLC.info_BlockLimit, "[type]", type.toString().toLowerCase(), "[amount]", n);
            blockPlaceEvent.setCancelled(true);
        }
    }
    
    private static int getHighestBlockYAt(Location clone) {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return clone.getWorld().getHighestBlockYAt(clone);
        }
        clone = clone.clone();
        for (int i = CMIWorld.getMaxHeight(clone.getWorld()); i >= CMIWorld.getMinHeight(clone.getWorld()); --i) {
            clone.setY((double)i);
            if (!clone.getBlock().getType().equals((Object)Material.AIR)) {
                return i;
            }
        }
        return 63;
    }
    
    public static int check(final Location location, final Material material, int n, int n2, final int n3, final int n4, final int n5) {
        if (++n > 4) {
            return n2;
        }
        final int n6 = location.getBlockY() / BlockTrackerListener.jumpBy * BlockTrackerListener.jumpBy;
        int n7;
        if (n % 2 == 0) {
            n7 = n6 + n / 2 * BlockTrackerListener.jumpBy;
        }
        else {
            n7 = n6 - n / 2 * BlockTrackerListener.jumpBy;
        }
        if (n7 < n4) {
            if (location.getBlockY() / BlockTrackerListener.jumpBy * BlockTrackerListener.jumpBy + n / 2 * BlockTrackerListener.jumpBy > n5) {
                return n2;
            }
            return check(location, material, n, n2, n3, n4, n5);
        }
        else if (n7 > n5) {
            if (location.getBlockY() / BlockTrackerListener.jumpBy * BlockTrackerListener.jumpBy - n / 2 * BlockTrackerListener.jumpBy < n4) {
                return n2;
            }
            return check(location, material, n, n2, n3, n4, n5);
        }
        else {
        Label_0259:
            for (int i = 0; i < 16; ++i) {
                for (int j = 0; j < 16; ++j) {
                    for (int k = n7; k < n7 + BlockTrackerListener.jumpBy; ++k) {
                        if (location.getWorld().getBlockAt(location.getBlockX() + i, k, location.getBlockZ() + j).getType() == material) {
                            if (++n2 > n3) {
                                break Label_0259;
                            }
                        }
                    }
                }
            }
            if (n2 > n3) {
                return n2;
            }
            return check(location, material, n, n2, n3, n4, n5);
        }
    }
    
    class feedback
    {
        private int place;
        private Location loc;
        
        public feedback(final int place, final Location loc) {
            this.place = 0;
            this.place = place;
            this.loc = loc;
        }
        
        public int getPlace() {
            return this.place;
        }
        
        public Location getLoc() {
            return this.loc;
        }
    }
}
