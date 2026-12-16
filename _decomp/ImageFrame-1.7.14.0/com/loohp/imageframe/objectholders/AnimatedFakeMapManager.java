// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import org.bukkit.event.world.EntitiesLoadEvent;
import com.loohp.imageframe.api.events.ImageMapUpdatedEvent;
import org.bukkit.event.entity.EntityTeleportEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.hanging.HangingPlaceEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.Material;
import org.bukkit.map.MapView;
import org.bukkit.inventory.ItemStack;
import java.util.function.Consumer;
import java.util.Collections;
import com.loohp.imageframe.hooks.viaversion.ViaHook;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.HashSet;
import com.loohp.imageframe.utils.MapUtils;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import com.loohp.imageframe.utils.FakeItemUtils;
import java.util.List;
import org.bukkit.entity.ItemFrame;
import com.loohp.imageframe.nms.NMS;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import org.bukkit.World;
import com.loohp.imageframe.utils.ModernEventsUtils;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.Map;
import org.bukkit.event.Listener;

public class AnimatedFakeMapManager implements Listener, Runnable
{
    private final Map<UUID, TrackedItemFrameData> itemFrames;
    private final Map<Player, Set<Integer>> knownMapIds;
    private final Map<Player, Set<Integer>> pendingKnownMapIds;
    
    public AnimatedFakeMapManager() {
        this.itemFrames = new ConcurrentHashMap<UUID, TrackedItemFrameData>();
        this.knownMapIds = new ConcurrentHashMap<Player, Set<Integer>>();
        this.pendingKnownMapIds = new ConcurrentHashMap<Player, Set<Integer>>();
        Scheduler.runTaskTimerAsynchronously((Plugin)ImageFrame.plugin, this, 0L, 1L);
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ImageFrame.plugin);
        if (ModernEventsUtils.modernEventsExists()) {
            Bukkit.getPluginManager().registerEvents((Listener)new ModernEvents(), (Plugin)ImageFrame.plugin);
        }
        for (final World world : Bukkit.getWorlds()) {
            for (final Entity entity : world.getEntities()) {
                this.handleEntity(entity);
            }
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.knownMapIds.put(player, (Set<Integer>)ConcurrentHashMap.newKeySet());
            this.pendingKnownMapIds.put(player, (Set<Integer>)ConcurrentHashMap.newKeySet());
        }
    }
    
    private Map<UUID, CompletableFuture<ItemFrameInfo>> collectItemFramesInfo(final boolean async) {
        final Map<UUID, CompletableFuture<ItemFrameInfo>> futures = new HashMap<UUID, CompletableFuture<ItemFrameInfo>>();
        for (final Map.Entry<UUID, TrackedItemFrameData> entry : this.itemFrames.entrySet()) {
            final UUID uuid = entry.getKey();
            final ItemFrame itemFrame = entry.getValue().getItemFrame();
            final CompletableFuture<ItemFrameInfo> future = new CompletableFuture<ItemFrameInfo>();
            final Runnable task = () -> {
                try {
                    if (itemFrame.isValid()) {
                        Set<Player> trackedPlayers;
                        if (Scheduler.FOLIA) {
                            try {
                                trackedPlayers = itemFrame.getTrackedPlayers();
                            }
                            catch (final Throwable e) {
                                trackedPlayers = NMS.getInstance().getEntityTrackers((Entity)itemFrame);
                            }
                        }
                        else {
                            trackedPlayers = NMS.getInstance().getEntityTrackers((Entity)itemFrame);
                        }
                        future.complete(new ItemFrameInfo(itemFrame.getEntityId(), trackedPlayers, itemFrame.getItem()));
                    }
                    else {
                        future.complete(null);
                    }
                }
                catch (final Throwable e2) {
                    future.completeExceptionally(e2);
                }
                return;
            };
            if (async) {
                task.run();
            }
            else {
                Scheduler.executeOrScheduleSync((Plugin)ImageFrame.plugin, task, (Entity)itemFrame);
            }
            futures.put(uuid, future);
        }
        return futures;
    }
    
    public void run() {
        final Map<UUID, CompletableFuture<ItemFrameInfo>> entityTrackers = this.collectItemFramesInfo(!ImageFrame.handleAnimatedMapsOnMainThread);
        final Map<Player, List<FakeItemUtils.ItemFrameUpdateData>> updateData = new HashMap<Player, List<FakeItemUtils.ItemFrameUpdateData>>();
        final long deadline = System.currentTimeMillis() + 2000L;
        final Iterator<Map.Entry<UUID, CompletableFuture<ItemFrameInfo>>> iterator = entityTrackers.entrySet().iterator();
        Map.Entry<UUID, CompletableFuture<ItemFrameInfo>> entry = null;
        TrackedItemFrameData data = null;
        Player player = null;
        while (iterator.hasNext()) {
            entry = iterator.next();
            final UUID uuid = entry.getKey();
            ItemFrameInfo frameInfo;
            try {
                frameInfo = entry.getValue().get(Math.max(0L, deadline - System.currentTimeMillis()), TimeUnit.MILLISECONDS);
            }
            catch (final InterruptedException | ExecutionException | TimeoutException e) {
                frameInfo = null;
            }
            if (frameInfo == null) {
                this.itemFrames.remove(uuid);
            }
            else {
                final int entityId = frameInfo.getEntityId();
                final Set<Player> players = frameInfo.getTrackedPlayers();
                final ItemStack itemStack = frameInfo.getItemStack();
                data = this.itemFrames.get(uuid);
                if (data == null) {
                    continue;
                }
                AnimationData animationData = data.getAnimationData();
                final MapView mapView = MapUtils.getItemMapView(itemStack);
                if (mapView == null) {
                    data.setAnimationData(AnimationData.EMPTY);
                }
                else {
                    if (animationData.isEmpty() || !animationData.getMapView().equals((Object)mapView)) {
                        final ImageMap map = ImageFrame.imageMapManager.getFromMapView(mapView);
                        if (map == null || !map.requiresAnimationService()) {
                            if (!animationData.isEmpty()) {
                                data.setAnimationData(AnimationData.EMPTY);
                                continue;
                            }
                            continue;
                        }
                        else {
                            data.setAnimationData(animationData = new AnimationData(map, mapView, map.getMapViews().indexOf(mapView)));
                        }
                    }
                    else if (!animationData.isEmpty() && !animationData.getImageMap().isValid()) {
                        final Iterator<Player> iterator2 = players.iterator();
                        while (iterator2.hasNext()) {
                            player = iterator2.next();
                            FakeItemUtils.sendFakeItemChange(player, entityId, itemStack);
                        }
                        data.setAnimationData(AnimationData.EMPTY);
                        continue;
                    }
                    final ImageMap imageMap = animationData.getImageMap();
                    if (!imageMap.requiresAnimationService()) {
                        data.setAnimationData(AnimationData.EMPTY);
                    }
                    else {
                        final int index = animationData.getIndex();
                        final int currentPosition = imageMap.getCurrentPositionInSequence();
                        final int mapId = imageMap.getAnimationFakeMapId(currentPosition, index, imageMap.isAnimationPaused());
                        if (mapId < 0) {
                            continue;
                        }
                        final Set<Player> requiresSending = new HashSet<Player>();
                        final Set<Player> needReset = new HashSet<Player>();
                        final Iterator<Player> itr = players.iterator();
                        while (itr.hasNext()) {
                            final Player player2 = itr.next();
                            final MapMarkerEditManager.MapMarkerEditData edit = ImageFrame.mapMarkerEditManager.getActiveEditing(player2);
                            if (edit != null && Objects.equals(edit.getImageMap(), imageMap)) {
                                needReset.add(player2);
                                itr.remove();
                            }
                            else {
                                final Set<Integer> knownIds = this.knownMapIds.get(player2);
                                final Set<Integer> pendingKnownIds = this.pendingKnownMapIds.get(player2);
                                if (knownIds == null || knownIds.contains(mapId)) {
                                    continue;
                                }
                                if (pendingKnownIds != null && !pendingKnownIds.contains(mapId)) {
                                    pendingKnownIds.addAll(imageMap.getFakeMapIds());
                                    requiresSending.add(player2);
                                }
                                itr.remove();
                            }
                        }
                        if (!requiresSending.isEmpty()) {
                            imageMap.sendAnimationFakeMaps(requiresSending, (p, i, r) -> {
                                final Set<Integer> pendingKnownIds2 = this.pendingKnownMapIds.get(p);
                                if (pendingKnownIds2 != null && pendingKnownIds2.remove(i) && r) {
                                    final Set<Integer> knownIds2 = this.knownMapIds.get(p);
                                    if (knownIds2 != null) {
                                        knownIds2.add(i);
                                    }
                                }
                                return;
                            });
                        }
                        if (!needReset.isEmpty()) {
                            final FakeItemUtils.ItemFrameUpdateData itemFrameUpdateData = new FakeItemUtils.ItemFrameUpdateData(entityId, itemStack, mapView.getId(), mapView, currentPosition);
                            needReset.forEach(p -> updateData.computeIfAbsent(p, k -> new ArrayList()).add(itemFrameUpdateData));
                        }
                        final FakeItemUtils.ItemFrameUpdateData itemFrameUpdateData = new FakeItemUtils.ItemFrameUpdateData(entityId, this.getMapItem(mapId), mapView.getId(), mapView, currentPosition);
                        players.forEach(p -> updateData.computeIfAbsent(p, k -> new ArrayList()).add(itemFrameUpdateData));
                    }
                }
            }
        }
        final Map<Player, List<Runnable>> sendingTasks = new HashMap<Player, List<Runnable>>();
        for (final Map.Entry<Player, List<FakeItemUtils.ItemFrameUpdateData>> entry2 : updateData.entrySet()) {
            final Player player3 = entry2.getKey();
            if (ImageFrame.ifPlayerManager.getIFPlayer(player3.getUniqueId()).getPreference(IFPlayerPreference.VIEW_ANIMATED_MAPS, BooleanState.class).getCalculatedValue(() -> ImageFrame.getPreferenceUnsetValue(player, IFPlayerPreference.VIEW_ANIMATED_MAPS).getRawValue(true))) {
                if (ImageFrame.viaHook && ViaHook.isPlayerLegacy(player3)) {
                    if (ImageFrame.viaDisableSmoothAnimationForLegacyPlayers) {
                        continue;
                    }
                    final List<FakeItemUtils.ItemFrameUpdateData> list = entry2.getValue();
                    for (final FakeItemUtils.ItemFrameUpdateData data2 : list) {
                        sendingTasks.computeIfAbsent(player3, k -> new ArrayList()).add(() -> MapUtils.sendImageMap(data.getRealMapId(), data.getMapView(), data.getCurrentPosition(), Collections.singleton(player), true));
                    }
                }
                else {
                    sendingTasks.computeIfAbsent(player3, k -> new ArrayList()).add(() -> FakeItemUtils.sendFakeItemChange(player, entry.getValue()));
                }
            }
        }
        for (final Player player4 : Bukkit.getOnlinePlayers()) {
            if (ImageFrame.ifPlayerManager.getIFPlayer(player4.getUniqueId()).getPreference(IFPlayerPreference.VIEW_ANIMATED_MAPS, BooleanState.class).getCalculatedValue(() -> ImageFrame.getPreferenceUnsetValue(player, IFPlayerPreference.VIEW_ANIMATED_MAPS).getRawValue(true))) {
                final ItemStack mainhand = player4.getEquipment().getItemInMainHand();
                final ItemStack offhand = player4.getEquipment().getItemInOffHand();
                final MapView mainHandView = MapUtils.getItemMapView(mainhand);
                final MapView offhandView = MapUtils.getItemMapView(offhand);
                if (mainHandView != null) {
                    final ImageMap mainHandMap = ImageFrame.imageMapManager.getFromMapView(mainHandView);
                    if (mainHandMap != null && mainHandMap.requiresAnimationService()) {
                        sendingTasks.computeIfAbsent(player4, k -> new ArrayList()).add(() -> mainHandMap.send(player));
                    }
                }
                if (offhandView == null || offhandView.equals((Object)mainHandView)) {
                    continue;
                }
                final ImageMap offHandMap = ImageFrame.imageMapManager.getFromMapView(offhandView);
                if (offHandMap == null || !offHandMap.requiresAnimationService()) {
                    continue;
                }
                sendingTasks.computeIfAbsent(player4, k -> new ArrayList()).add(() -> offHandMap.send(player));
            }
        }
        if (ImageFrame.sendAnimatedMapsOnMainThread) {
            for (final Map.Entry<Player, List<Runnable>> entry3 : sendingTasks.entrySet()) {
                Scheduler.runTask((Plugin)ImageFrame.plugin, () -> entry.getValue().forEach(Runnable::run), (Entity)entry3.getKey());
            }
        }
        else {
            sendingTasks.values().forEach(l -> l.forEach(Runnable::run));
        }
    }
    
    private ItemStack getMapItem(final int mapId) {
        final ItemStack itemStack = new ItemStack(Material.FILLED_MAP);
        final MapMeta mapMeta = (MapMeta)itemStack.getItemMeta();
        mapMeta.setMapId(mapId);
        itemStack.setItemMeta((ItemMeta)mapMeta);
        return itemStack;
    }
    
    private void handleEntity(final Entity entity) {
        if (!(entity instanceof ItemFrame)) {
            return;
        }
        final ItemFrame itemFrame = (ItemFrame)entity;
        final UUID uuid = itemFrame.getUniqueId();
        if (this.itemFrames.containsKey(uuid)) {
            return;
        }
        final MapView mapView = MapUtils.getItemMapView(itemFrame.getItem());
        if (mapView == null) {
            this.itemFrames.put(uuid, new TrackedItemFrameData(itemFrame, AnimationData.EMPTY));
            return;
        }
        final ImageMap map = ImageFrame.imageMapManager.getFromMapView(mapView);
        if (map == null || !map.requiresAnimationService()) {
            this.itemFrames.put(uuid, new TrackedItemFrameData(itemFrame, AnimationData.EMPTY));
            return;
        }
        this.itemFrames.put(uuid, new TrackedItemFrameData(itemFrame, new AnimationData(map, mapView, map.getMapViews().indexOf(mapView))));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onChunkLoad(final ChunkLoadEvent event) {
        for (final Entity entity : event.getChunk().getEntities()) {
            this.handleEntity(entity);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onHangingPlace(final HangingPlaceEvent event) {
        this.handleEntity((Entity)event.getEntity());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerInteract(final PlayerInteractEntityEvent event) {
        this.handleEntity(event.getRightClicked());
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        Scheduler.runTaskLater((Plugin)ImageFrame.plugin, () -> {
            if (player.isOnline()) {
                this.knownMapIds.put(player, (Set<Integer>)ConcurrentHashMap.newKeySet());
                this.pendingKnownMapIds.put(player, (Set<Integer>)ConcurrentHashMap.newKeySet());
            }
        }, 20L);
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.knownMapIds.remove(player);
        this.pendingKnownMapIds.remove(player);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityTeleport(final EntityTeleportEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof ItemFrame) {
            final UUID uuid = entity.getUniqueId();
            Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
                final TrackedItemFrameData data = this.itemFrames.remove(uuid);
                if (data != null) {
                    this.itemFrames.put(uuid, data);
                }
            });
        }
    }
    
    @EventHandler
    public void onImageMapUpdate(final ImageMapUpdatedEvent event) {
        final ImageMap imageMap = event.getImageMap();
        if (!imageMap.requiresAnimationService()) {
            return;
        }
        Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
            final Set<Integer> ids = imageMap.getFakeMapIds();
            this.knownMapIds.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Set<Integer> knownIds = iterator.next();
                knownIds.removeAll(ids);
            }
            this.pendingKnownMapIds.values().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Set<Integer> pendingKnownIds = iterator2.next();
                pendingKnownIds.removeAll(ids);
            }
        });
    }
    
    public class ModernEvents implements Listener
    {
        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onEntityLoad(final EntitiesLoadEvent event) {
            for (final Entity entity : event.getEntities()) {
                AnimatedFakeMapManager.this.handleEntity(entity);
            }
        }
    }
    
    public static class TrackedItemFrameData
    {
        private final ItemFrame itemFrame;
        private AnimationData animationData;
        
        public TrackedItemFrameData(final ItemFrame itemFrame, final AnimationData animationData) {
            this.itemFrame = itemFrame;
            this.animationData = animationData;
        }
        
        public ItemFrame getItemFrame() {
            return this.itemFrame;
        }
        
        public AnimationData getAnimationData() {
            return this.animationData;
        }
        
        public void setAnimationData(final AnimationData animationData) {
            this.animationData = animationData;
        }
    }
    
    public static class AnimationData
    {
        public static final AnimationData EMPTY;
        private final ImageMap imageMap;
        private final MapView mapView;
        private final int index;
        
        public AnimationData(final ImageMap imageMap, final MapView mapView, final int index) {
            this.imageMap = imageMap;
            this.mapView = mapView;
            this.index = index;
        }
        
        public boolean isEmpty() {
            return this.imageMap == null;
        }
        
        public ImageMap getImageMap() {
            return this.imageMap;
        }
        
        public MapView getMapView() {
            return this.mapView;
        }
        
        public int getIndex() {
            return this.index;
        }
        
        static {
            EMPTY = new AnimationData(null, null, -1);
        }
    }
    
    public static class ItemFrameInfo
    {
        private final int entityId;
        private final Set<Player> trackedPlayers;
        private final ItemStack itemStack;
        
        public ItemFrameInfo(final int entityId, final Set<Player> trackedPlayers, final ItemStack itemStack) {
            this.entityId = entityId;
            this.trackedPlayers = trackedPlayers;
            this.itemStack = itemStack;
        }
        
        public int getEntityId() {
            return this.entityId;
        }
        
        public Set<Player> getTrackedPlayers() {
            return this.trackedPlayers;
        }
        
        public ItemStack getItemStack() {
            return this.itemStack;
        }
    }
}
