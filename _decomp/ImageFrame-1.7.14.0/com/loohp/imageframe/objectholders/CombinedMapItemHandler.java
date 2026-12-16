// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.HashMap;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.EquipmentSlot;
import java.util.UUID;
import com.loohp.imageframe.utils.PlayerUtils;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import java.util.Comparator;
import java.util.ArrayList;
import org.bukkit.util.BoundingBox;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import com.loohp.imageframe.utils.ItemFrameUtils;
import java.util.function.Predicate;
import org.bukkit.entity.ItemFrame;
import org.bukkit.event.HandlerList;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.inventory.meta.ItemMeta;
import com.loohp.imageframe.nms.NMS;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Date;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import org.bukkit.Bukkit;
import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.event.Listener;

public class CombinedMapItemHandler implements Listener, AutoCloseable
{
    private final Set<Player> entityInteractionChecking;
    private final Set<Player> entityDamageChecking;
    
    public CombinedMapItemHandler() {
        this.entityInteractionChecking = new HashSet<Player>();
        this.entityDamageChecking = new HashSet<Player>();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ImageFrame.plugin);
    }
    
    public ItemStack getCombinedMap(final ImageMap imageMap) {
        final ItemStack itemStack = new ItemStack(Material.PAPER);
        final ItemMeta meta = itemStack.getItemMeta();
        meta.setDisplayName(ImageFrame.combinedMapItemNameFormat.replace("{ImageID}", imageMap.getImageIndex() + "").replace("{Name}", imageMap.getName()).replace("{Width}", imageMap.getWidth() + "").replace("{Height}", imageMap.getHeight() + "").replace("{DitheringType}", imageMap.getDitheringType().getName()).replace("{CreatorName}", imageMap.getCreatorName()).replace("{CreatorUUID}", imageMap.getCreator().toString()).replace("{TimeCreated}", ImageFrame.dateFormat.format(new Date(imageMap.getCreationTime()))));
        meta.setLore((List)ImageFrame.combinedMapItemLoreFormat.stream().map(each -> each.replace("{ImageID}", imageMap.getImageIndex() + "").replace("{Name}", imageMap.getName()).replace("{Width}", imageMap.getWidth() + "").replace("{Height}", imageMap.getHeight() + "").replace("{DitheringType}", imageMap.getDitheringType().getName()).replace("{CreatorName}", imageMap.getCreatorName()).replace("{CreatorUUID}", imageMap.getCreator().toString()).replace("{TimeCreated}", ImageFrame.dateFormat.format(new Date(imageMap.getCreationTime())))).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        itemStack.setItemMeta(meta);
        return NMS.getInstance().withCombinedMapItemInfo(itemStack, new CombinedMapItemInfo(imageMap.getImageIndex()));
    }
    
    public void giveCombinedMap(final ImageMap imageMap, final Player player) {
        this.giveCombinedMap(imageMap, Collections.singleton(player));
    }
    
    public void giveCombinedMap(final ImageMap imageMap, final Collection<? extends Player> players) {
        final ItemStack map = this.getCombinedMap(imageMap);
        players.forEach(p -> Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
            final Map<Integer, ItemStack> result = p.getInventory().addItem(new ItemStack[] { map.clone() });
            result.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ItemStack stack = iterator.next();
                p.getWorld().dropItem(p.getEyeLocation(), stack).setVelocity(new Vector(0, 0, 0));
            }
        }, (Entity)p));
    }
    
    public void close() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    public ItemFrameSelectionManager.SelectedItemFrameResult findItemFrames(ItemFrame itemFrame, final float yaw, final int width, final int height, final Predicate<ItemStack> itemCheck) {
        final BlockFace facing = itemFrame.getFacing();
        Vector up;
        Vector left;
        if (ItemFrameUtils.isOnWalls(itemFrame)) {
            up = new Vector(0, 1, 0);
            left = facing.getDirection().rotateAroundY(Math.toRadians(-90.0));
        }
        else if (ItemFrameUtils.isOnCeiling(itemFrame)) {
            up = ItemFrameUtils.getClosestCardinalDirection(yaw + 180.0f);
            left = up.clone().rotateAroundY(Math.toRadians(-90.0));
        }
        else {
            up = ItemFrameUtils.getClosestCardinalDirection(yaw);
            left = up.clone().rotateAroundY(Math.toRadians(90.0));
        }
        final List<Location> checkingLocations = this.getCheckingLocations(itemFrame.getLocation(), up, left, width, height);
    Label_0132:
        for (final Location location : checkingLocations) {
            itemFrame = this.getItemFrame(location, facing);
            if (itemFrame == null) {
                continue;
            }
            final ItemFrame opposite = this.getOppositeItemFrameCorner(itemFrame, up, left, width, height);
            if (opposite == null) {
                continue;
            }
            final ItemFrameSelectionManager.SelectedItemFrameResult result = ImageFrame.itemFrameSelectionManager.getSelectedItemFrames(yaw, itemFrame, opposite);
            if (result == null) {
                continue;
            }
            final List<ItemFrame> selectedFrames = result.getItemFrames();
            if (selectedFrames.size() != width * height) {
                continue;
            }
            for (final ItemFrame frame : selectedFrames) {
                final ItemStack item = frame.getItem();
                if (!itemCheck.test(item)) {
                    continue Label_0132;
                }
            }
            return result;
        }
        return null;
    }
    
    public ItemFrame getOppositeItemFrameCorner(final ItemFrame itemFrame, final Vector up, final Vector left, final int width, final int height) {
        final Location location = itemFrame.getLocation().add(left.clone().multiply(-(width - 1))).add(up.clone().multiply(-(height - 1)));
        final BoundingBox boundingBox = BoundingBox.of(location.getBlock(), location.getBlock());
        final Collection<Entity> entities = location.getWorld().getNearbyEntities(boundingBox, e -> e instanceof ItemFrame);
        for (final Entity entity : entities) {
            if (itemFrame.getFacing().equals((Object)entity.getFacing())) {
                return (ItemFrame)entity;
            }
        }
        return null;
    }
    
    public ItemFrame getItemFrame(final Location location, final BlockFace facing) {
        final BoundingBox boundingBox = BoundingBox.of(location.getBlock(), location.getBlock());
        final Collection<Entity> entities = location.getWorld().getNearbyEntities(boundingBox, e -> e instanceof ItemFrame);
        for (final Entity entity : entities) {
            if (facing.equals((Object)entity.getFacing())) {
                return (ItemFrame)entity;
            }
        }
        return null;
    }
    
    public List<Location> getCheckingLocations(final Location origin, final Vector up, final Vector left, final int width, final int height) {
        final List<Location> locations = new ArrayList<Location>(width * height);
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                locations.add(origin.clone().add(up.clone().multiply(y)).add(left.clone().multiply(x)));
            }
        }
        locations.sort(Comparator.comparing(each -> each.distanceSquared(origin)));
        return locations;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInteractEntity(final PlayerInteractEntityEvent event) {
        final Player player = event.getPlayer();
        if (!this.entityInteractionChecking.add(player)) {
            return;
        }
        try {
            final EquipmentSlot slot = event.getHand();
            final ItemStack itemStack = player.getEquipment().getItem(slot);
            if (itemStack == null || !itemStack.getType().equals((Object)Material.PAPER)) {
                return;
            }
            final CombinedMapItemInfo mapItemInfo = NMS.getInstance().getCombinedMapItemInfo(itemStack);
            if (mapItemInfo == null) {
                return;
            }
            final Entity entity = event.getRightClicked();
            if (!(entity instanceof ItemFrame)) {
                event.setCancelled(true);
                return;
            }
            final ItemFrame itemFrame = (ItemFrame)entity;
            final int id = mapItemInfo.getImageMapIndex();
            final ImageMap imageMap = ImageFrame.imageMapManager.getFromImageId(id);
            if (imageMap == null) {
                player.sendMessage(ImageFrame.messageInvalidImageMap);
                event.setCancelled(true);
                return;
            }
            final float yaw = player.getLocation().getYaw();
            ItemStack item = null;
            final ItemFrameSelectionManager.SelectedItemFrameResult selection = this.findItemFrames(itemFrame, yaw, imageMap.getWidth(), imageMap.getHeight(), item -> item == null || item.getType().equals((Object)Material.AIR));
            if (selection == null) {
                event.setCancelled(true);
                player.sendMessage(ImageFrame.messageNotEnoughSpace);
                return;
            }
            final List<ItemFrame> selectedFrames = selection.getItemFrames();
            for (final ItemFrame frame : selectedFrames) {
                item = frame.getItem();
                if ((item != null && !item.getType().equals((Object)Material.AIR)) || !PlayerUtils.isInteractionAllowed(player, (Entity)frame)) {
                    event.setCancelled(true);
                    player.sendMessage(ImageFrame.messageItemFrameOccupied);
                    return;
                }
            }
            final UUID uuid = UUID.randomUUID();
            imageMap.fillItemFrames(selectedFrames, selection.getRotation(), (frame, item) -> true, (frame, item) -> {}, ImageFrame.mapItemFormat, item -> {
                new CombinedMapItemInfo(imageMap.getImageIndex(), new CombinedMapItemInfo.PlacementInfo(yaw, uuid));
                final CombinedMapItemInfo combinedMapItemInfo;
                final CombinedMapItemInfo newInfo = combinedMapItemInfo;
                return NMS.getInstance().withCombinedMapItemInfo(item, newInfo);
            });
        }
        finally {
            this.entityInteractionChecking.remove(player);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDamageHanging(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof ItemFrame)) {
            return;
        }
        final ItemFrame itemFrame = (ItemFrame)entity;
        Player player = null;
        if (event instanceof EntityDamageByEntityEvent) {
            final EntityDamageByEntityEvent entityDamageByEntityEvent = (EntityDamageByEntityEvent)event;
            final Entity damager = entityDamageByEntityEvent.getDamager();
            if (damager instanceof Player) {
                player = (Player)damager;
            }
        }
        this.handleItemFrameBreak(player, itemFrame);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onRemoveHanging(final HangingBreakEvent event) {
        final Entity entity = (Entity)event.getEntity();
        if (!(entity instanceof ItemFrame)) {
            return;
        }
        final ItemFrame itemFrame = (ItemFrame)entity;
        this.handleItemFrameBreak(null, itemFrame);
    }
    
    public void handleItemFrameBreak(final Player player, final ItemFrame itemFrame) {
        if (player != null && !this.entityDamageChecking.add(player)) {
            return;
        }
        final ItemStack itemStack = itemFrame.getItem();
        if (itemStack == null || !itemStack.getType().equals((Object)Material.FILLED_MAP)) {
            this.entityDamageChecking.remove(player);
            return;
        }
        final CombinedMapItemInfo mapItemInfo = NMS.getInstance().getCombinedMapItemInfo(itemStack);
        if (mapItemInfo == null || !mapItemInfo.hasPlacement()) {
            this.entityDamageChecking.remove(player);
            return;
        }
        final CombinedMapItemInfo.PlacementInfo placement = mapItemInfo.getPlacement();
        final int id = mapItemInfo.getImageMapIndex();
        final float yaw = placement.getYaw();
        final UUID uuid = placement.getUniqueId();
        final ImageMap imageMap = ImageFrame.imageMapManager.getFromImageId(id);
        if (imageMap == null) {
            this.entityDamageChecking.remove(player);
            return;
        }
        final ItemFrameSelectionManager.SelectedItemFrameResult selection = this.findItemFrames(itemFrame, yaw, imageMap.getWidth(), imageMap.getHeight(), item -> {
            if (item == null || !item.getType().equals((Object)Material.FILLED_MAP)) {
                return false;
            }
            else {
                final CombinedMapItemInfo info = NMS.getInstance().getCombinedMapItemInfo(item);
                if (info == null || !info.hasPlacement()) {
                    return false;
                }
                else {
                    return info.getImageMapIndex() == id && info.getPlacement().getUniqueId().equals(uuid);
                }
            }
        });
        if (selection == null) {
            this.entityDamageChecking.remove(player);
            return;
        }
        final List<ItemFrame> itemFrames = selection.getItemFrames();
        if (player == null || itemFrames.stream().allMatch(each -> PlayerUtils.isDamageAllowed(player, (Entity)each))) {
            itemFrames.forEach(each -> each.setItem((ItemStack)null, false));
            itemFrame.setItem(this.getCombinedMap(imageMap), false);
        }
        else {
            player.sendMessage(ImageFrame.messageItemFrameOccupied);
        }
        this.entityDamageChecking.remove(player);
    }
}
