// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import com.loohp.imageframe.api.events.ImageMapUpdatedEvent;
import java.util.Collection;
import com.loohp.imageframe.utils.HTTPRequestUtils;
import com.loohp.imageframe.utils.GifReader;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.util.Arrays;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.HashSet;
import com.google.gson.JsonArray;
import org.bukkit.Bukkit;
import com.google.gson.JsonElement;
import java.util.HashMap;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import org.bukkit.World;
import com.loohp.imageframe.utils.FutureUtils;
import java.util.Collections;
import org.bukkit.plugin.Plugin;
import org.bukkit.map.MapRenderer;
import com.loohp.imageframe.ImageFrame;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.map.MapCursor;
import java.util.Map;
import org.bukkit.map.MapView;
import java.util.ArrayList;
import com.loohp.imageframe.utils.MapUtils;
import java.util.concurrent.Future;
import java.util.UUID;
import java.util.Set;

public class URLAnimatedImageMap extends URLImageMap
{
    protected final FileLazyMappedBufferedImage[][] cachedImages;
    protected byte[][][] cachedColors;
    protected int[][] fakeMapIds;
    protected Set<Integer> fakeMapIdsSet;
    protected int pausedAt;
    protected int tickOffset;
    
    public static Future<? extends URLAnimatedImageMap> create(final ImageMapManager manager, final String name, final String url, final int width, final int height, final DitheringType ditheringType, final UUID creator) throws Exception {
        final World world = MapUtils.getMainWorld();
        final int mapsCount = width * height;
        final List<Future<MapView>> mapViewsFuture = new ArrayList<Future<MapView>>(mapsCount);
        final List<Map<String, MapCursor>> markers = new ArrayList<Map<String, MapCursor>>(mapsCount);
        for (int i = 0; i < mapsCount; ++i) {
            mapViewsFuture.add(MapUtils.createMap(world));
            markers.add(new ConcurrentHashMap<String, MapCursor>());
        }
        final List<MapView> mapViews = new ArrayList<MapView>(mapsCount);
        final List<Integer> mapIds = new ArrayList<Integer>(mapsCount);
        for (final Future<MapView> future : mapViewsFuture) {
            final MapView mapView = future.get();
            Scheduler.runTask((Plugin)ImageFrame.plugin, () -> {
                mapView.getRenderers().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final MapRenderer renderer = iterator2.next();
                    mapView.removeRenderer(renderer);
                }
                return;
            });
            mapViews.add(mapView);
            mapIds.add(mapView.getId());
        }
        final URLAnimatedImageMap map = new URLAnimatedImageMap(manager, -1, name, url, new FileLazyMappedBufferedImage[mapsCount][], mapViews, mapIds, markers, width, height, ditheringType, creator, Collections.emptyMap(), System.currentTimeMillis(), -1, 0);
        return FutureUtils.callAsyncMethod(() -> {
            FutureUtils.callSyncMethod(() -> {
                for (int j = 0; j < mapViews.size(); ++j) {
                    mapViews.get(j).addRenderer((MapRenderer)new URLAnimatedImageMapRenderer(map, j));
                }
                return;
            }).get();
            map.update(false);
            return map;
        });
    }
    
    public static Future<? extends URLAnimatedImageMap> load(final ImageMapManager manager, final File folder, final JsonObject json) throws Exception {
        if (!json.get("type").getAsString().equals(URLAnimatedImageMap.class.getName())) {
            throw new IllegalArgumentException("invalid type");
        }
        final int imageIndex = json.get("index").getAsInt();
        final String name = json.has("name") ? json.get("name").getAsString() : "Unnamed";
        final String url = json.get("url").getAsString();
        final int width = json.get("width").getAsInt();
        final int height = json.get("height").getAsInt();
        final DitheringType ditheringType = DitheringType.fromName(json.has("ditheringType") ? json.get("ditheringType").getAsString() : null);
        final long creationTime = json.get("creationTime").getAsLong();
        final UUID creator = UUID.fromString(json.get("creator").getAsString());
        Map<UUID, ImageMapAccessPermissionType> hasAccess;
        if (json.has("hasAccess")) {
            final JsonObject accessJson = json.get("hasAccess").getAsJsonObject();
            hasAccess = new HashMap<UUID, ImageMapAccessPermissionType>(accessJson.size());
            for (final Map.Entry<String, JsonElement> entry : accessJson.entrySet()) {
                hasAccess.put(UUID.fromString(entry.getKey()), ImageMapAccessPermissionType.valueOf(entry.getValue().getAsString().toUpperCase()));
            }
        }
        else {
            hasAccess = Collections.emptyMap();
        }
        final JsonArray mapDataJson = json.get("mapdata").getAsJsonArray();
        final List<Future<MapView>> mapViewsFuture = new ArrayList<Future<MapView>>(mapDataJson.size());
        final List<Integer> mapIds = new ArrayList<Integer>(mapDataJson.size());
        final FileLazyMappedBufferedImage[][] cachedImages = new FileLazyMappedBufferedImage[mapDataJson.size()][];
        final List<Map<String, MapCursor>> markers = new ArrayList<Map<String, MapCursor>>(mapDataJson.size());
        final World world = Bukkit.getWorlds().get(0);
        int i = 0;
        for (final JsonElement dataJson : mapDataJson) {
            final JsonObject jsonObject = dataJson.getAsJsonObject();
            final int mapId = jsonObject.get("mapid").getAsInt();
            mapIds.add(mapId);
            mapViewsFuture.add(MapUtils.getMapOrCreateMissing(world, mapId));
            final JsonArray framesArray = jsonObject.get("images").getAsJsonArray();
            final FileLazyMappedBufferedImage[] images = new FileLazyMappedBufferedImage[framesArray.size()];
            int u = 0;
            for (final JsonElement element : framesArray) {
                images[u++] = FileLazyMappedBufferedImage.fromFile(new File(folder, element.getAsString()));
            }
            final Map<String, MapCursor> mapCursors = new ConcurrentHashMap<String, MapCursor>();
            if (jsonObject.has("markers")) {
                final JsonArray markerArray = jsonObject.get("markers").getAsJsonArray();
                for (final JsonElement element2 : markerArray) {
                    final JsonObject markerData = element2.getAsJsonObject();
                    final String markerName = markerData.get("name").getAsString();
                    final byte x = markerData.get("x").getAsByte();
                    final byte y = markerData.get("y").getAsByte();
                    final MapCursor.Type type = MapCursor.Type.valueOf(markerData.get("type").getAsString().toUpperCase());
                    final byte direction = markerData.get("direction").getAsByte();
                    final boolean visible = markerData.get("visible").getAsBoolean();
                    final JsonElement caption = markerData.get("caption");
                    mapCursors.put(markerName, new MapCursor(x, y, direction, type, visible, caption.isJsonNull() ? null : caption.getAsString()));
                }
            }
            markers.add(mapCursors);
            cachedImages[i++] = images;
        }
        final List<MapView> mapViews = new ArrayList<MapView>(mapViewsFuture.size());
        for (final Future<MapView> future : mapViewsFuture) {
            mapViews.add(future.get());
        }
        final int pausedAt = json.has("pausedAt") ? json.get("pausedAt").getAsInt() : -1;
        final int tickOffset = json.has("tickOffset") ? json.get("tickOffset").getAsInt() : 0;
        final URLAnimatedImageMap map = new URLAnimatedImageMap(manager, imageIndex, name, url, cachedImages, mapViews, mapIds, markers, width, height, ditheringType, creator, hasAccess, creationTime, pausedAt, tickOffset);
        return FutureUtils.callSyncMethod(() -> {
            for (int u2 = 0; u2 < mapViews.size(); ++u2) {
                final MapView mapView = mapViews.get(u2);
                mapView.getRenderers().iterator();
                final Iterator iterator6;
                while (iterator6.hasNext()) {
                    final MapRenderer renderer = iterator6.next();
                    mapView.removeRenderer(renderer);
                }
                mapView.addRenderer((MapRenderer)new URLAnimatedImageMapRenderer(map, u2));
            }
            return map;
        });
    }
    
    protected URLAnimatedImageMap(final ImageMapManager manager, final int imageIndex, final String name, final String url, final FileLazyMappedBufferedImage[][] cachedImages, final List<MapView> mapViews, final List<Integer> mapIds, final List<Map<String, MapCursor>> mapMarkers, final int width, final int height, final DitheringType ditheringType, final UUID creator, final Map<UUID, ImageMapAccessPermissionType> hasAccess, final long creationTime, final int pausedAt, final int tickOffset) {
        super(manager, imageIndex, name, url, mapViews, mapIds, mapMarkers, width, height, ditheringType, creator, hasAccess, creationTime);
        this.cachedImages = cachedImages;
        this.pausedAt = pausedAt;
        this.tickOffset = tickOffset;
        this.cacheColors();
    }
    
    @Override
    public void cacheColors() {
        if (this.cachedImages == null) {
            return;
        }
        if (this.cachedImages[0] == null) {
            return;
        }
        final byte[][][] cachedColors = new byte[this.cachedImages.length][][];
        final int[][] fakeMapIds = new int[cachedColors.length][];
        final Set<Integer> fakeMapIdsSet = new HashSet<Integer>();
        BufferedImage[] combined;
        int i;
        for (combined = new BufferedImage[this.cachedImages[0].length], i = 0; i < combined.length; ++i) {
            combined[i] = new BufferedImage(this.width * 128, this.height * 128, 2);
        }
        final Graphics2D[] g = Arrays.stream(combined).map(i -> i.createGraphics()).toArray(Graphics2D[]::new);
        int index = 0;
        for (final FileLazyMappedBufferedImage[] images : this.cachedImages) {
            int f = 0;
            for (final FileLazyMappedBufferedImage image : images) {
                g[f++].drawImage(image.get(), index % this.width * 128, index / this.width * 128, null);
            }
            ++index;
        }
        for (final Graphics2D g2 : g) {
            g2.dispose();
        }
        final byte[][] combinedData = new byte[combined.length][];
        for (int j = 0; j < combined.length; ++j) {
            combinedData[j] = MapUtils.toMapPaletteBytes(combined[j], this.ditheringType);
        }
        int j = 0;
        for (final FileLazyMappedBufferedImage[] images2 : this.cachedImages) {
            final byte[][] data = new byte[images2.length][];
            final int[] mapIds = new int[data.length];
            Arrays.fill(mapIds, -1);
            byte[] lastDistinctFrame = null;
            for (int u = 0; u < images2.length; ++u) {
                final byte[] b = new byte[16384];
                for (int y = 0; y < 128; ++y) {
                    final int offset = (j / this.width * 128 + y) * (this.width * 128) + j % this.width * 128;
                    System.arraycopy(combinedData[u], offset, b, y * 128, 128);
                }
                if (u == 0 || !Arrays.equals(b, lastDistinctFrame)) {
                    data[u] = b;
                    final int mapId = ImageMapManager.getNextFakeMapId();
                    mapIds[u] = mapId;
                    fakeMapIdsSet.add(mapId);
                    lastDistinctFrame = b;
                }
            }
            cachedColors[j] = data;
            fakeMapIds[j] = mapIds;
            ++j;
        }
        this.cachedColors = cachedColors;
        this.fakeMapIds = fakeMapIds;
        this.fakeMapIdsSet = fakeMapIdsSet;
    }
    
    @Override
    public void clearCachedColors() {
        this.cachedColors = null;
    }
    
    @Override
    public void update(final boolean save) throws Exception {
        List<GifReader.ImageFrame> frames;
        try {
            frames = GifReader.readGif(HTTPRequestUtils.getInputStream(this.url)).get();
        }
        catch (final Exception e) {
            throw new RuntimeException("Unable to read or download animated gif, does this url directly links to the gif? (" + this.url + ")", e);
        }
        final List<BufferedImage> images = new ArrayList<BufferedImage>();
        int currentTime = 0;
        while (true) {
            final int index = GifReader.getFrameAt(frames, currentTime);
            if (index < 0) {
                break;
            }
            images.add(frames.get(index).getImage());
            currentTime += 50;
        }
        for (int i = 0; i < this.cachedImages.length; ++i) {
            this.cachedImages[i] = new FileLazyMappedBufferedImage[images.size()];
        }
        int index2 = 0;
        final Map<IntPosition, FileLazyMappedBufferedImage> previousImages = new HashMap<IntPosition, FileLazyMappedBufferedImage>();
        for (BufferedImage image : images) {
            image = MapUtils.resize(image, this.width, this.height);
            int j = 0;
            for (int y = 0; y < this.height; ++y) {
                for (int x = 0; x < this.width; ++x) {
                    final IntPosition intPosition = new IntPosition(x, y);
                    final BufferedImage subImage = MapUtils.getSubImage(image, x, y);
                    final FileLazyMappedBufferedImage previousFile = previousImages.get(intPosition);
                    FileLazyMappedBufferedImage file;
                    if (previousFile == null || !MapUtils.areImagesEqual(subImage, previousFile.getIfLoaded())) {
                        file = FileLazyMappedBufferedImage.fromImage(subImage);
                    }
                    else {
                        file = previousFile;
                    }
                    previousImages.put(intPosition, this.cachedImages[j++][index2] = file);
                }
            }
            ++index2;
        }
        this.cacheColors();
        Bukkit.getPluginManager().callEvent((Event)new ImageMapUpdatedEvent(this));
        if (save) {
            this.save();
        }
    }
    
    @Override
    public boolean requiresAnimationService() {
        return true;
    }
    
    @Override
    public int getCurrentPositionInSequence() {
        if (this.isAnimationPaused()) {
            return this.pausedAt;
        }
        final int sequenceLength = this.getSequenceLength();
        int currentPosition = this.manager.getCurrentAnimationTick() % sequenceLength - this.tickOffset;
        if (currentPosition < 0) {
            currentPosition += sequenceLength;
        }
        return currentPosition;
    }
    
    @Override
    public boolean isAnimationPaused() {
        return this.pausedAt >= 0;
    }
    
    @Override
    public synchronized void setAnimationPause(final boolean pause) throws Exception {
        if (this.pausedAt < 0 && pause) {
            this.pausedAt = this.getCurrentPositionInSequence();
            this.save();
        }
        else if (this.pausedAt >= 0 && !pause) {
            this.setCurrentPositionInSequence(this.pausedAt);
            this.pausedAt = -1;
            this.save();
        }
    }
    
    @Override
    public void setCurrentPositionInSequence(final int position) {
        final int sequenceLength = this.getSequenceLength();
        this.tickOffset = this.manager.getCurrentAnimationTick() % sequenceLength - position % sequenceLength;
    }
    
    @Override
    public synchronized void setAnimationPlaybackTime(final double seconds) throws Exception {
        final int totalTicks = this.getSequenceLength();
        int ticks;
        if (seconds < 0.0) {
            ticks = totalTicks + (int)Math.ceil((seconds + 1.0) * 20.0);
        }
        else {
            ticks = (int)Math.floor(seconds * 20.0);
        }
        ticks = Math.min(Math.max(0, ticks), totalTicks - 1);
        if (this.isAnimationPaused()) {
            this.pausedAt = ticks;
            this.save();
        }
        else {
            this.setCurrentPositionInSequence(ticks);
            this.save();
        }
    }
    
    @Override
    public byte[] getRawAnimationColors(final int currentTick, final int index) {
        if (this.cachedColors == null) {
            return null;
        }
        final byte[][] colors = this.cachedColors[index];
        if (colors == null) {
            return null;
        }
        return colors[currentTick % colors.length];
    }
    
    @Override
    public int getAnimationFakeMapId(final int currentTick, final int index, final boolean lookbehind) {
        if (this.fakeMapIds == null) {
            return -1;
        }
        final int[] mapIds = this.fakeMapIds[index];
        if (mapIds == null) {
            return -1;
        }
        int mapIdIndex = currentTick % mapIds.length;
        int mapId = mapIds[mapIdIndex];
        if (mapId >= 0 || !lookbehind) {
            return mapId;
        }
        while (mapIdIndex >= 0) {
            mapId = mapIds[mapIdIndex];
            if (mapId >= 0) {
                return mapId;
            }
            --mapIdIndex;
        }
        return mapId;
    }
    
    @Override
    public void sendAnimationFakeMaps(final Collection<? extends Player> players, final MapPacketSentCallback completionCallback) {
        for (int length = this.getSequenceLength(), currentTick = 0; currentTick < length; ++currentTick) {
            for (int index = 0; index < this.fakeMapIds.length; ++index) {
                final int[] mapIds = this.fakeMapIds[index];
                if (mapIds != null && currentTick < mapIds.length) {
                    final int mapId = mapIds[currentTick];
                    if (mapId >= 0) {
                        MapUtils.sendImageMap(mapId, this.mapViews.get(index), currentTick, players, completionCallback);
                    }
                }
            }
        }
    }
    
    @Override
    public Set<Integer> getFakeMapIds() {
        return this.fakeMapIdsSet;
    }
    
    @Override
    public int getSequenceLength() {
        return this.cachedImages[0].length;
    }
    
    @Override
    public ImageMap deepClone(final String name, final UUID creator) throws Exception {
        final URLAnimatedImageMap imageMap = (URLAnimatedImageMap)create(this.manager, name, this.url, this.width, this.height, this.ditheringType, creator).get();
        final List<Map<String, MapCursor>> newList = imageMap.getMapMarkers();
        int i = 0;
        for (final Map<String, MapCursor> map : this.getMapMarkers()) {
            final Map<String, MapCursor> newMap = newList.get(i++);
            for (final Map.Entry<String, MapCursor> entry : map.entrySet()) {
                final MapCursor mapCursor = entry.getValue();
                newMap.put(entry.getKey(), new MapCursor(mapCursor.getX(), mapCursor.getY(), mapCursor.getDirection(), mapCursor.getType(), mapCursor.isVisible(), mapCursor.getCaption()));
            }
        }
        return imageMap;
    }
    
    @Override
    public void save() throws Exception {
        if (this.imageIndex < 0) {
            throw new IllegalStateException("ImageMap with index < 0 cannot be saved");
        }
        final File folder = new File(this.manager.getDataFolder(), String.valueOf(this.imageIndex));
        folder.mkdirs();
        final JsonObject json = new JsonObject();
        json.addProperty("type", this.getClass().getName());
        json.addProperty("index", (Number)this.imageIndex);
        json.addProperty("name", this.name);
        json.addProperty("url", this.url);
        json.addProperty("width", (Number)this.width);
        json.addProperty("height", (Number)this.height);
        if (this.ditheringType != null) {
            json.addProperty("ditheringType", this.ditheringType.getName());
        }
        json.addProperty("creator", this.creator.toString());
        json.addProperty("pausedAt", (Number)this.pausedAt);
        json.addProperty("tickOffset", (Number)this.tickOffset);
        final JsonObject accessJson = new JsonObject();
        for (final Map.Entry<UUID, ImageMapAccessPermissionType> entry : this.hasAccess.entrySet()) {
            accessJson.addProperty(entry.getKey().toString(), entry.getValue().name());
        }
        json.add("hasAccess", (JsonElement)accessJson);
        json.addProperty("creationTime", (Number)this.creationTime);
        final JsonArray mapDataJson = new JsonArray();
        int u = 0;
        for (int i = 0; i < this.mapViews.size(); ++i) {
            final JsonObject dataJson = new JsonObject();
            dataJson.addProperty("mapid", (Number)this.mapIds.get(i));
            final JsonArray framesArray = new JsonArray();
            for (final FileLazyMappedBufferedImage image : this.cachedImages[i]) {
                final int index = u++;
                final File file = new File(folder, index + ".png");
                if (image.canSetFile(file)) {
                    image.setFile(file);
                    framesArray.add(index + ".png");
                }
                else {
                    framesArray.add(image.getFile().getName());
                }
            }
            dataJson.add("images", (JsonElement)framesArray);
            final JsonArray markerArray = new JsonArray();
            for (final Map.Entry<String, MapCursor> entry2 : this.mapMarkers.get(i).entrySet()) {
                final MapCursor marker = entry2.getValue();
                final JsonObject markerData = new JsonObject();
                markerData.addProperty("name", (String)entry2.getKey());
                markerData.addProperty("x", (Number)marker.getX());
                markerData.addProperty("y", (Number)marker.getY());
                markerData.addProperty("type", marker.getType().name());
                markerData.addProperty("direction", (Number)marker.getDirection());
                markerData.addProperty("visible", Boolean.valueOf(marker.isVisible()));
                markerData.addProperty("caption", marker.getCaption());
                markerArray.add((JsonElement)markerData);
            }
            dataJson.add("markers", (JsonElement)markerArray);
            mapDataJson.add((JsonElement)dataJson);
        }
        json.add("mapdata", (JsonElement)mapDataJson);
        try (final PrintWriter pw = new PrintWriter(new OutputStreamWriter(Files.newOutputStream(new File(folder, "data.json").toPath(), new OpenOption[0]), StandardCharsets.UTF_8))) {
            pw.println(URLAnimatedImageMap.GSON.toJson((JsonElement)json));
            pw.flush();
        }
    }
    
    public static class URLAnimatedImageMapRenderer extends ImageMapRenderer
    {
        private final URLAnimatedImageMap parent;
        
        public URLAnimatedImageMapRenderer(final URLAnimatedImageMap parent, final int index) {
            super(parent.getManager(), parent, index);
            this.parent = parent;
        }
        
        @Override
        public MutablePair<byte[], Collection<MapCursor>> renderMap(final MapView mapView, final int currentTick, final Player player) {
            final byte[] colors = this.parent.getRawAnimationColors(currentTick, this.index);
            final Collection<MapCursor> cursors = this.parent.getMapMarkers().get(this.index).values();
            return new MutablePair<byte[], Collection<MapCursor>>(colors, cursors);
        }
        
        @Override
        public MutablePair<byte[], Collection<MapCursor>> renderMap(final MapView mapView, final Player player) {
            return this.renderMap(mapView, this.parent.getCurrentPositionInSequence(), player);
        }
    }
}
