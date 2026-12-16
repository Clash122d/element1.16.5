// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import org.bukkit.map.MapCanvas;
import com.google.gson.GsonBuilder;
import java.util.stream.Stream;
import org.bukkit.Bukkit;
import java.util.HashSet;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import org.bukkit.Rotation;
import org.bukkit.entity.ItemFrame;
import java.util.HashMap;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;
import java.util.ArrayList;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Date;
import com.loohp.imageframe.ImageFrame;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.Material;
import java.util.function.Function;
import org.bukkit.inventory.ItemStack;
import com.loohp.imageframe.utils.MapUtils;
import java.util.Set;
import org.bukkit.entity.Player;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.map.MapRenderer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import com.google.gson.JsonObject;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.concurrent.Future;
import java.io.File;
import org.bukkit.map.MapCursor;
import java.util.Map;
import org.bukkit.map.MapView;
import java.util.List;
import com.google.gson.Gson;
import java.util.UUID;

public abstract class ImageMap
{
    public static final UUID CONSOLE_CREATOR;
    public static final String CONSOLE_CREATOR_NAME = "Console";
    public static final String UNKNOWN_CREATOR_NAME = "???";
    public static final Gson GSON;
    protected final ImageMapManager manager;
    protected int imageIndex;
    protected String name;
    protected final List<MapView> mapViews;
    protected final List<Integer> mapIds;
    protected final List<Map<String, MapCursor>> mapMarkers;
    protected final int width;
    protected final int height;
    protected DitheringType ditheringType;
    protected UUID creator;
    protected Map<UUID, ImageMapAccessPermissionType> hasAccess;
    protected final long creationTime;
    private boolean isValid;
    
    public static Future<? extends ImageMap> load(final ImageMapManager manager, final File folder) throws Exception {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(Files.newInputStream(new File(folder, "data.json").toPath(), new OpenOption[0]), StandardCharsets.UTF_8))) {
            final JsonObject json = (JsonObject)ImageMap.GSON.fromJson((Reader)reader, (Class)JsonObject.class);
            final String type = json.get("type").getAsString();
            return (Future)Class.forName(type).getMethod("load", ImageMapManager.class, File.class, JsonObject.class).invoke(null, manager, folder, json);
        }
    }
    
    public ImageMap(final ImageMapManager manager, final int imageIndex, final String name, final List<MapView> mapViews, final List<Integer> mapIds, final List<Map<String, MapCursor>> mapMarkers, final int width, final int height, final DitheringType ditheringType, final UUID creator, final Map<UUID, ImageMapAccessPermissionType> hasAccess, final long creationTime) {
        if (mapViews.size() != width * height) {
            throw new IllegalArgumentException("mapViews size does not equal width * height");
        }
        if (mapViews.size() != mapMarkers.size()) {
            throw new IllegalArgumentException("mapViews size does not equal mapMarkers size");
        }
        if (mapViews.size() != mapIds.size()) {
            throw new IllegalArgumentException("mapViews size does not equal mapIds size");
        }
        this.manager = manager;
        this.imageIndex = imageIndex;
        this.name = name;
        this.mapViews = Collections.unmodifiableList((List<? extends MapView>)mapViews);
        this.mapIds = Collections.unmodifiableList((List<? extends Integer>)mapIds);
        this.mapMarkers = Collections.unmodifiableList((List<? extends Map<String, MapCursor>>)mapMarkers);
        this.width = width;
        this.height = height;
        this.ditheringType = ditheringType;
        this.creator = creator;
        this.hasAccess = new ConcurrentHashMap<UUID, ImageMapAccessPermissionType>(hasAccess);
        this.creationTime = creationTime;
        this.isValid = true;
        this.hasAccess.remove(creator);
    }
    
    public ImageMapManager getManager() {
        return this.manager;
    }
    
    public abstract void cacheColors();
    
    public abstract void clearCachedColors();
    
    public int getImageIndex() {
        return this.imageIndex;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void rename(final String name) throws Exception {
        this.name = name;
        this.save();
    }
    
    public List<Integer> getMapIds() {
        return this.mapIds;
    }
    
    protected void markInvalid() {
        this.isValid = false;
    }
    
    public boolean isValid() {
        return this.isValid;
    }
    
    public void stop() {
        for (final MapView mapView : this.mapViews) {
            for (final MapRenderer mapRenderer : mapView.getRenderers()) {
                mapView.removeRenderer(mapRenderer);
            }
        }
    }
    
    public boolean requiresAnimationService() {
        return false;
    }
    
    public int getCurrentPositionInSequence() {
        return 0;
    }
    
    public boolean isAnimationPaused() {
        throw new UnsupportedOperationException("this map does not require animation");
    }
    
    public void setAnimationPause(final boolean pause) throws Exception {
        throw new UnsupportedOperationException("this map does not require animation");
    }
    
    public void setCurrentPositionInSequence(final int position) {
    }
    
    public void setAnimationPlaybackTime(final double seconds) throws Exception {
    }
    
    public int getSequenceLength() {
        return 1;
    }
    
    public byte[] getRawAnimationColors(final int currentTick, final int index) {
        throw new UnsupportedOperationException("this map does not require animation");
    }
    
    public int getAnimationFakeMapId(final int currentTick, final int index, final boolean lookbehind) {
        throw new UnsupportedOperationException("this map does not require animation");
    }
    
    public void sendAnimationFakeMaps(final Collection<? extends Player> players, final MapPacketSentCallback completionCallback) {
        throw new UnsupportedOperationException("this map does not require animation");
    }
    
    public Set<Integer> getFakeMapIds() {
        throw new UnsupportedOperationException("this map does not require animation");
    }
    
    public boolean trackDeletedMaps() {
        return true;
    }
    
    public DitheringType getDitheringType() {
        return (this.ditheringType == null) ? DitheringType.NEAREST_COLOR : this.ditheringType;
    }
    
    public void setDitheringType(final DitheringType ditheringType) throws Exception {
        this.ditheringType = ditheringType;
        this.save();
    }
    
    public abstract ImageMap deepClone(final String p0, final UUID p1) throws Exception;
    
    public abstract void update(final boolean p0) throws Exception;
    
    public void update() throws Exception {
        this.update(true);
    }
    
    public void send(final Player player) {
        this.send(Collections.singleton(player));
    }
    
    public void send(final Collection<? extends Player> players) {
        for (final MapView mapView : this.mapViews) {
            MapUtils.sendImageMap(mapView, players);
        }
    }
    
    public abstract void save() throws Exception;
    
    public ItemStack getMap(final int x, final int y, final String mapNameFormat) {
        return this.getMap(x, y, mapNameFormat, itemStack -> itemStack);
    }
    
    public ItemStack getMap(final int x, final int y, final String mapNameFormat, final Function<ItemStack, ItemStack> postCreationFunction) {
        if (x >= this.width || y >= this.height) {
            throw new IndexOutOfBoundsException("x, y position out of image map size");
        }
        final MapView mapView = this.mapViews.get(y * this.width + x);
        final ItemStack itemStack = new ItemStack(Material.FILLED_MAP);
        final MapMeta mapMeta = (MapMeta)itemStack.getItemMeta();
        mapMeta.setMapView(mapView);
        mapMeta.setLore((List)Collections.singletonList(mapNameFormat.replace("{ImageID}", this.getImageIndex() + "").replace("{X}", x + "").replace("{Y}", y + "").replace("{Name}", this.getName()).replace("{Width}", this.getWidth() + "").replace("{Height}", this.getHeight() + "").replace("{DitheringType}", this.getDitheringType().getName()).replace("{CreatorName}", this.getCreatorName()).replace("{CreatorUUID}", this.getCreator().toString()).replace("{TimeCreated}", ImageFrame.dateFormat.format(new Date(this.getCreationTime())))));
        itemStack.setItemMeta((ItemMeta)mapMeta);
        return postCreationFunction.apply(itemStack);
    }
    
    public List<ItemStack> getMaps(final String mapNameFormat) {
        return this.getMaps(mapNameFormat, itemStack -> itemStack);
    }
    
    public List<ItemStack> getMaps(final String mapNameFormat, final Function<ItemStack, ItemStack> postCreationFunction) {
        final List<ItemStack> maps = new ArrayList<ItemStack>(this.mapViews.size());
        int i = 0;
        for (final MapView mapView : this.mapViews) {
            final ItemStack itemStack = new ItemStack(Material.FILLED_MAP);
            final MapMeta mapMeta = (MapMeta)itemStack.getItemMeta();
            mapMeta.setMapView(mapView);
            mapMeta.setLore((List)Collections.singletonList(mapNameFormat.replace("{ImageID}", this.getImageIndex() + "").replace("{X}", i % this.width + "").replace("{Y}", i / this.width + "").replace("{Name}", this.getName()).replace("{Width}", this.getWidth() + "").replace("{Height}", this.getHeight() + "").replace("{DitheringType}", this.getDitheringType().getName()).replace("{CreatorName}", this.getCreatorName()).replace("{CreatorUUID}", this.getCreator().toString()).replace("{TimeCreated}", ImageFrame.dateFormat.format(new Date(this.getCreationTime())))));
            itemStack.setItemMeta((ItemMeta)mapMeta);
            maps.add(postCreationFunction.apply(itemStack));
            ++i;
        }
        return maps;
    }
    
    public void giveMap(final Player player, final int x, final int y, final String mapNameFormat) {
        this.giveMap((Collection<? extends Player>)Collections.singleton(player), x, y, mapNameFormat, itemStack -> itemStack);
    }
    
    public void giveMap(final Player player, final int x, final int y, final String mapNameFormat, final Function<ItemStack, ItemStack> postCreationFunction) {
        this.giveMap(Collections.singleton(player), x, y, mapNameFormat, postCreationFunction);
    }
    
    public void giveMap(final Collection<? extends Player> players, final int x, final int y, final String mapNameFormat) {
        this.giveMap(players, x, y, mapNameFormat, itemStack -> itemStack);
    }
    
    public void giveMap(final Collection<? extends Player> players, final int x, final int y, final String mapNameFormat, final Function<ItemStack, ItemStack> postCreationFunction) {
        final ItemStack map = this.getMap(x, y, mapNameFormat, postCreationFunction);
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
    
    public void giveMaps(final Player player, final String mapNameFormat) {
        this.giveMaps((Collection<? extends Player>)Collections.singleton(player), mapNameFormat, itemStack -> itemStack);
    }
    
    public void giveMaps(final Player player, final String mapNameFormat, final Function<ItemStack, ItemStack> postCreationFunction) {
        this.giveMaps(Collections.singleton(player), mapNameFormat, postCreationFunction);
    }
    
    public void giveMaps(final Collection<? extends Player> players, final String mapNameFormat) {
        this.giveMaps(players, mapNameFormat, itemStack -> itemStack);
    }
    
    public void giveMaps(final Collection<? extends Player> players, final String mapNameFormat, final Function<ItemStack, ItemStack> postCreationFunction) {
        final List<ItemStack> maps = this.getMaps(mapNameFormat, postCreationFunction);
        for (final ItemStack map : maps) {
            players.forEach(p -> Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
                final HashMap<Integer, ItemStack> result = p.getInventory().addItem(new ItemStack[] { map.clone() });
                result.values().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final ItemStack stack = iterator2.next();
                    p.getWorld().dropItem(p.getEyeLocation(), stack).setVelocity(new Vector(0, 0, 0));
                }
            }, (Entity)p));
        }
    }
    
    public void fillItemFrames(final List<ItemFrame> itemFrames, final Rotation rotation, final BiPredicate<ItemFrame, ItemStack> prePlaceCheck, final BiConsumer<ItemFrame, ItemStack> unableToPlaceAction, final String mapNameFormat) {
        this.fillItemFrames(itemFrames, rotation, prePlaceCheck, unableToPlaceAction, mapNameFormat, itemStack -> itemStack);
    }
    
    public void fillItemFrames(final List<ItemFrame> itemFrames, final Rotation rotation, final BiPredicate<ItemFrame, ItemStack> prePlaceCheck, final BiConsumer<ItemFrame, ItemStack> unableToPlaceAction, final String mapNameFormat, final Function<ItemStack, ItemStack> postCreationFunction) {
        if (itemFrames.size() != this.mapViews.size()) {
            throw new IllegalArgumentException("itemFrames size does not equal to mapView size");
        }
        final List<ItemStack> items = this.getMaps(mapNameFormat, postCreationFunction);
        final Iterator<ItemFrame> itr0 = itemFrames.iterator();
        final Iterator<ItemStack> itr2 = items.iterator();
        while (itr0.hasNext() && itr2.hasNext()) {
            final ItemFrame frame = itr0.next();
            final ItemStack item = itr2.next();
            Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
                if (frame.isValid() && prePlaceCheck.test(frame, item)) {
                    frame.setItem(item, false);
                    frame.setRotation(rotation);
                }
                else {
                    unableToPlaceAction.accept(frame, item);
                }
            }, (Entity)frame);
        }
    }
    
    public Set<Player> getViewers() {
        final Set<Player> players = new HashSet<Player>();
        for (final MapView mapView : this.mapViews) {
            final Set<Player> set = MapUtils.getViewers(mapView);
            if (set != null) {
                players.addAll(set);
            }
        }
        return players;
    }
    
    public UUID getCreator() {
        return this.creator;
    }
    
    public void changeCreator(final UUID creator) throws Exception {
        this.creator = creator;
        this.hasAccess.remove(creator);
        this.save();
    }
    
    public ImageMapAccessPermissionType getPermission(final UUID player) {
        if (player.equals(this.creator)) {
            return ImageMapAccessPermissionType.ALL;
        }
        return this.hasAccess.get(player);
    }
    
    public Map<UUID, ImageMapAccessPermissionType> getPermissions() {
        return Collections.unmodifiableMap((Map<? extends UUID, ? extends ImageMapAccessPermissionType>)this.hasAccess);
    }
    
    public boolean hasPermission(final UUID player, final ImageMapAccessPermissionType permissionType) {
        if (permissionType == null) {
            return true;
        }
        if (player.equals(this.creator)) {
            return true;
        }
        final ImageMapAccessPermissionType type = this.hasAccess.get(player);
        return type != null && type.containsPermission(permissionType);
    }
    
    public void setPermission(final UUID player, final ImageMapAccessPermissionType permissionType) throws Exception {
        if (player.equals(this.creator)) {
            return;
        }
        if (permissionType == null) {
            this.hasAccess.remove(player);
        }
        else {
            this.hasAccess.put(player, permissionType);
        }
        this.save();
    }
    
    public String getCreatorName() {
        if (this.creator.equals(ImageMap.CONSOLE_CREATOR)) {
            return "Console";
        }
        final String name = Bukkit.getOfflinePlayer(this.creator).getName();
        return (name == null) ? "???" : name;
    }
    
    public long getCreationTime() {
        return this.creationTime;
    }
    
    public List<MapView> getMapViews() {
        return this.mapViews;
    }
    
    public MapView getMapViewFromMapId(final int mapId) {
        return this.mapViews.get(this.mapIds.indexOf(mapId));
    }
    
    public List<Map<String, MapCursor>> getMapMarkers() {
        return this.mapMarkers;
    }
    
    public Map<String, MapCursor> getMapMarkers(final MapView mapView) {
        return this.mapMarkers.get(this.mapViews.indexOf(mapView));
    }
    
    public MapCursor getMapMarker(final String name) {
        return this.mapMarkers.stream().flatMap(each -> each.entrySet().stream()).filter(each -> each.getKey().equalsIgnoreCase(name)).findFirst().map(each -> each.getValue()).orElse(null);
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    static {
        CONSOLE_CREATOR = new UUID(0L, 0L);
        GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
    }
    
    public abstract static class ImageMapRenderer extends MapRenderer
    {
        protected final ImageMapManager manager;
        protected final ImageMap imageMap;
        protected final int index;
        
        public ImageMapRenderer(final ImageMapManager manager, final ImageMap imageMap, final int index) {
            super(ImageFrame.mapRenderersContextual);
            this.manager = manager;
            this.imageMap = imageMap;
            this.index = index;
        }
        
        public void render(final MapView mapView, final MapCanvas canvas, final Player player) {
            final MutablePair<byte[], Collection<MapCursor>> renderData = this.renderMap(mapView, player);
            this.manager.callRenderEventListener(this.manager, this.imageMap, mapView, player, renderData);
            final byte[] colors = renderData.getFirst();
            if (colors != null) {
                for (int i = 0; i < colors.length; ++i) {
                    canvas.setPixel(i % 128, i / 128, colors[i]);
                }
            }
            canvas.setCursors(MapUtils.toMapCursorCollection(renderData.getSecond()));
        }
        
        public MutablePair<byte[], Collection<MapCursor>> renderPacketData(final MapView mapView, final int currentTick, final Player player) {
            final MutablePair<byte[], Collection<MapCursor>> renderData = this.renderMap(mapView, currentTick, player);
            this.manager.callRenderEventListener(this.manager, this.imageMap, mapView, player, renderData);
            return renderData;
        }
        
        public MutablePair<byte[], Collection<MapCursor>> renderPacketData(final MapView mapView, final Player player) {
            final MutablePair<byte[], Collection<MapCursor>> renderData = this.renderMap(mapView, player);
            this.manager.callRenderEventListener(this.manager, this.imageMap, mapView, player, renderData);
            return renderData;
        }
        
        public MutablePair<byte[], Collection<MapCursor>> renderMap(final MapView mapView, final int currentTick, final Player player) {
            return this.renderMap(mapView, player);
        }
        
        public abstract MutablePair<byte[], Collection<MapCursor>> renderMap(final MapView p0, final Player p1);
    }
}
