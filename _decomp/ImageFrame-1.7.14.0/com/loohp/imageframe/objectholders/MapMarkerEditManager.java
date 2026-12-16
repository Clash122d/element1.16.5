// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.List;
import org.bukkit.event.Event;
import com.loohp.imageframe.api.events.ImageMapUpdatedEvent;
import org.bukkit.event.Cancellable;
import org.bukkit.event.player.PlayerEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import org.bukkit.util.RayTraceResult;
import org.bukkit.Location;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.Material;
import org.bukkit.entity.ItemFrame;
import com.loohp.imageframe.utils.MapUtils;
import org.bukkit.event.HandlerList;
import org.bukkit.map.MapView;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import java.util.LinkedList;
import org.bukkit.map.MapCursor;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.event.Listener;

public class MapMarkerEditManager implements Listener, AutoCloseable
{
    private final Map<Player, MapMarkerEditData> activeEditing;
    private final ImageMapRenderEventListener renderEventListener;
    private final Scheduler.ScheduledTask task;
    
    public MapMarkerEditManager() {
        this.activeEditing = new ConcurrentHashMap<Player, MapMarkerEditData>();
        this.renderEventListener = ((manager, imageMap, map, player, renderData) -> {
            final Collection<MapCursor> cursors = renderData.getSecond();
            final LinkedList additionCursors = new LinkedList<MapCursor>();
            this.activeEditing.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final MapMarkerEditData data = iterator.next();
                final MapView targetMap = data.getCurrentTargetMap();
                if (targetMap != null && targetMap.equals((Object)map) && data.getImageMap().equals(imageMap)) {
                    additionCursors.add(data.getMapCursor());
                }
            }
            if (!additionCursors.isEmpty()) {
                additionCursors.addAll(cursors);
                renderData.setSecond(additionCursors);
            }
            return;
        });
        ImageFrame.imageMapManager.appendRenderEventListener(this.renderEventListener);
        this.task = Scheduler.runTaskTimer((Plugin)ImageFrame.plugin, () -> this.editTask(), 0L, 1L);
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ImageFrame.plugin);
    }
    
    public void close() {
        ImageFrame.imageMapManager.removeRenderEventListener(this.renderEventListener);
        this.task.cancel();
        HandlerList.unregisterAll((Listener)this);
    }
    
    private void editTask() {
        for (final Map.Entry<Player, MapMarkerEditData> entry : this.activeEditing.entrySet()) {
            final Player player = entry.getKey();
            if (!player.isOnline()) {
                continue;
            }
            final Location location = player.getEyeLocation();
            final RayTraceResult result = MapUtils.rayTraceItemFrame(location, location.getDirection(), 5.0);
            if (result == null) {
                continue;
            }
            final ItemFrame itemFrame = (ItemFrame)result.getHitEntity();
            if (itemFrame == null) {
                continue;
            }
            final Vector hitPosition = result.getHitPosition();
            final ItemStack itemStack = itemFrame.getItem();
            if (itemStack == null) {
                continue;
            }
            if (itemStack.getType().equals((Object)Material.AIR)) {
                continue;
            }
            if (!itemStack.hasItemMeta()) {
                continue;
            }
            final ItemMeta itemMeta = itemStack.getItemMeta();
            if (!(itemMeta instanceof MapMeta)) {
                continue;
            }
            final MapMeta mapMeta = (MapMeta)itemMeta;
            final MapView mapView = mapMeta.getMapView();
            if (mapView == null) {
                continue;
            }
            final MapMarkerEditData editData = entry.getValue();
            final ImageMap imageMap = editData.getImageMap();
            if (!imageMap.isValid()) {
                this.leaveActiveEditing(player);
            }
            else {
                if (!imageMap.getMapViews().contains(mapView)) {
                    continue;
                }
                final IntPosition target = MapUtils.getTargetPixelOnItemFrame(itemFrame.getLocation().toVector(), itemFrame.getFacing().getDirection(), hitPosition, itemFrame.getRotation());
                editData.setCurrentTargetMap(mapView);
                editData.getMapCursor().setX((byte)target.getX());
                editData.getMapCursor().setY((byte)target.getY());
                Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> imageMap.send(imageMap.getViewers()));
            }
        }
    }
    
    public void setActiveEditing(final Player player, final String name, final MapCursor mapCursor, final ImageMap imageMap) {
        this.activeEditing.put(player, new MapMarkerEditData(name, mapCursor, imageMap));
    }
    
    public boolean isActiveEditing(final Player player) {
        return this.activeEditing.containsKey(player);
    }
    
    public MapMarkerEditData getActiveEditing(final Player player) {
        return this.activeEditing.get(player);
    }
    
    public MapMarkerEditData leaveActiveEditing(final Player player) {
        return this.activeEditing.remove(player);
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        this.leaveActiveEditing(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteract(final PlayerInteractEntityEvent event) {
        this.handlePlayerInteract(event);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (event.getAction().equals((Object)Action.RIGHT_CLICK_AIR) || event.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK)) {
            this.handlePlayerInteract(event);
        }
    }
    
    public <T extends PlayerEvent & Cancellable> void handlePlayerInteract(final T event) {
        final Player player = event.getPlayer();
        final MapMarkerEditData editData = this.activeEditing.get(player);
        if (editData == null) {
            return;
        }
        final Location location = player.getEyeLocation();
        final RayTraceResult result = MapUtils.rayTraceItemFrame(location, location.getDirection(), 5.0);
        if (result == null) {
            return;
        }
        final ItemFrame itemFrame = (ItemFrame)result.getHitEntity();
        if (itemFrame == null) {
            return;
        }
        final ItemStack itemStack = itemFrame.getItem();
        if (itemStack == null || itemStack.getType().equals((Object)Material.AIR)) {
            return;
        }
        if (!itemStack.hasItemMeta()) {
            return;
        }
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (!(itemMeta instanceof MapMeta)) {
            return;
        }
        final MapMeta mapMeta = (MapMeta)itemMeta;
        final MapView mapView = mapMeta.getMapView();
        if (mapView == null) {
            return;
        }
        final ImageMap imageMap = editData.getImageMap();
        if (!imageMap.getMapViews().contains(mapView)) {
            return;
        }
        event.setCancelled(true);
        this.activeEditing.remove(player);
        Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
            try {
                final Map<String, MapCursor> markers = imageMap.getMapMarkers(mapView);
                if (!player.hasPermission("imageframe.marker.unlimited") && markers.size() >= ImageFrame.mapMarkerLimit) {
                    player.sendMessage(ImageFrame.messageMarkersLimitReached.replace("{Limit}", ImageFrame.mapMarkerLimit + ""));
                }
                else {
                    final MapCursor mapCursor = editData.getMapCursor();
                    markers.put(editData.getName(), mapCursor);
                    Bukkit.getPluginManager().callEvent((Event)new ImageMapUpdatedEvent(imageMap));
                    imageMap.send(imageMap.getViewers());
                    imageMap.save();
                    player.sendMessage(ImageFrame.messageMarkersAddConfirm);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        });
    }
    
    public static class MapMarkerEditData
    {
        private final String name;
        private final MapCursor mapCursor;
        private final ImageMap imageMap;
        private MapView currentTargetMap;
        
        public MapMarkerEditData(final String name, final MapCursor mapCursor, final ImageMap imageMap) {
            this.name = name;
            this.mapCursor = mapCursor;
            this.imageMap = imageMap;
        }
        
        public String getName() {
            return this.name;
        }
        
        public MapCursor getMapCursor() {
            return this.mapCursor;
        }
        
        public ImageMap getImageMap() {
            return this.imageMap;
        }
        
        public MapView getCurrentTargetMap() {
            return this.currentTargetMap;
        }
        
        protected void setCurrentTargetMap(final MapView currentTargetMap) {
            this.currentTargetMap = currentTargetMap;
        }
    }
}
