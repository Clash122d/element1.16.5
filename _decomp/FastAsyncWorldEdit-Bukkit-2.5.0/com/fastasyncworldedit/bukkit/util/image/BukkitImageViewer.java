// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util.image;

import java.io.IOException;
import org.bukkit.inventory.PlayerInventory;
import org.inventivetalent.mapmanager.controller.MapController;
import org.inventivetalent.mapmanager.wrapper.MapWrapper;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.fastasyncworldedit.core.util.TaskManager;
import org.inventivetalent.mapmanager.controller.MultiMapController;
import com.fastasyncworldedit.core.util.image.ImageUtil;
import java.awt.RenderingHints;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.util.image.Drawable;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.World;
import org.bukkit.Rotation;
import org.bukkit.entity.Entity;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.inventivetalent.mapmanager.MapManagerPlugin;
import org.bukkit.entity.ItemFrame;
import java.awt.image.BufferedImage;
import org.bukkit.entity.Player;
import org.inventivetalent.mapmanager.manager.MapManager;
import com.fastasyncworldedit.core.util.image.ImageViewer;

public class BukkitImageViewer implements ImageViewer
{
    private final MapManager mapManager;
    private final Player player;
    private BufferedImage last;
    private ItemFrame[][] frames;
    private boolean reverse;
    
    public BukkitImageViewer(final Player player) {
        this.mapManager = ((MapManagerPlugin)Bukkit.getPluginManager().getPlugin("MapManager")).getMapManager();
        this.player = player;
    }
    
    public void selectFrame(final ItemFrame start) {
        Location pos1 = start.getLocation().clone();
        Location pos2 = start.getLocation().clone();
        final BlockFace facing = start.getFacing();
        final int planeX = (facing.getModX() == 0) ? 1 : 0;
        final int planeY = (facing.getModY() == 0) ? 1 : 0;
        final int planeZ = (facing.getModZ() == 0) ? 1 : 0;
        ItemFrame[][] res = this.find(pos1, pos2, facing);
        while (true) {
            if (res != null) {
                this.frames = res;
            }
            Location tmp = pos1.clone().subtract((double)planeX, (double)planeY, (double)planeZ);
            if ((res = this.find(tmp, pos2, facing)) != null) {
                pos1 = tmp;
            }
            else {
                tmp = pos2.clone().add((double)planeX, (double)planeY, (double)planeZ);
                if ((res = this.find(pos1, tmp, facing)) != null) {
                    pos2 = tmp;
                }
                else {
                    tmp = pos1.clone().subtract((double)planeX, 0.0, (double)planeZ);
                    if ((res = this.find(tmp, pos2, facing)) != null) {
                        pos1 = tmp;
                    }
                    else {
                        tmp = pos2.clone().add((double)planeX, 0.0, (double)planeZ);
                        if ((res = this.find(pos1, tmp, facing)) != null) {
                            pos2 = tmp;
                        }
                        else {
                            tmp = pos1.clone().subtract(0.0, 1.0, 0.0);
                            if ((res = this.find(tmp, pos2, facing)) != null) {
                                pos1 = tmp;
                            }
                            else {
                                tmp = pos2.clone().add(0.0, 1.0, 0.0);
                                if ((res = this.find(pos1, tmp, facing)) == null) {
                                    break;
                                }
                                pos2 = tmp;
                            }
                        }
                    }
                }
            }
        }
    }
    
    public ItemFrame[][] getItemFrames() {
        return this.frames;
    }
    
    private ItemFrame[][] find(final Location pos1, final Location pos2, final BlockFace facing) {
        try {
            final Location distance = pos2.clone().subtract(pos1).add(1.0, 1.0, 1.0);
            final int width = Math.max(distance.getBlockX(), distance.getBlockZ());
            final ItemFrame[][] frames = new ItemFrame[width][distance.getBlockY()];
            final World world = pos1.getWorld();
            this.reverse = (facing == BlockFace.NORTH || facing == BlockFace.EAST);
            int v = 0;
            for (double y = pos1.getY(); y <= pos2.getY(); ++y, ++v) {
                int h = 0;
                for (double z = pos1.getZ(); z <= pos2.getZ(); ++z) {
                    for (double x = pos1.getX(); x <= pos2.getX(); ++x, ++h) {
                        final Location pos3 = new Location(world, x, y, z);
                        final Collection<Entity> entities = world.getNearbyEntities(pos3, 0.1, 0.1, 0.1);
                        boolean contains = false;
                        for (final Entity ent : entities) {
                            if (ent instanceof ItemFrame && ent.getFacing() == facing) {
                                final ItemFrame itemFrame = (ItemFrame)ent;
                                itemFrame.setRotation(Rotation.NONE);
                                contains = true;
                                frames[this.reverse ? (width - 1 - h) : h][v] = (ItemFrame)ent;
                                break;
                            }
                        }
                        if (!contains) {
                            return null;
                        }
                    }
                }
            }
            return frames;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public void view(final Drawable drawable) {
        this.view(null, drawable);
    }
    
    private void view(@Nullable BufferedImage image, @Nullable final Drawable drawable) {
        if (image == null && drawable == null) {
            throw new IllegalArgumentException("An image or drawable must be provided. Both cannot be null");
        }
        final boolean initializing = this.last == null;
        if (this.frames != null) {
            if (image == null && drawable != null) {
                image = drawable.draw();
            }
            this.last = image;
            final int width = this.frames.length;
            final int height = this.frames[0].length;
            final BufferedImage scaled = ImageUtil.getScaledInstance(image, 128 * width, 128 * height, RenderingHints.VALUE_INTERPOLATION_BILINEAR, false);
            final MapWrapper mapWrapper = this.mapManager.wrapMultiImage(scaled, width, height);
            final MultiMapController controller = (MultiMapController)mapWrapper.getController();
            controller.addViewer(this.player);
            controller.sendContent(this.player);
            controller.showInFrames(this.player, this.frames, true);
        }
        else {
            final int slot = this.getMapSlot(this.player);
            TaskManager.taskManager().sync(() -> {
                if (slot == -1) {
                    if (initializing) {
                        this.player.getInventory().setItemInMainHand(new ItemStack(Material.MAP));
                    }
                    else {
                        return null;
                    }
                }
                else if (this.player.getInventory().getHeldItemSlot() != slot) {
                    this.player.getInventory().setHeldItemSlot(slot);
                }
                return null;
            });
            if (image == null && drawable != null) {
                image = drawable.draw();
            }
            this.last = image;
            final BufferedImage scaled2 = ImageUtil.getScaledInstance(image, 128, 128, RenderingHints.VALUE_INTERPOLATION_BILINEAR, false);
            final MapWrapper mapWrapper2 = this.mapManager.wrapImage(scaled2);
            final MapController controller2 = mapWrapper2.getController();
            controller2.addViewer(this.player);
            controller2.sendContent(this.player);
            controller2.showInHand(this.player, true);
        }
    }
    
    private int getMapSlot(final Player player) {
        final PlayerInventory inventory = player.getInventory();
        for (int i = 0; i < 9; ++i) {
            final ItemStack item = inventory.getItem(i);
            if (item != null && item.getType() == Material.MAP) {
                return i;
            }
        }
        return -1;
    }
    
    public void refresh() {
        if (this.last != null) {
            this.view(this.last, null);
        }
    }
    
    @Override
    public void close() throws IOException {
        this.last = null;
    }
}
