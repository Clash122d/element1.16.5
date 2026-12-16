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
import java.util.Collection;
import org.bukkit.event.Event;
import com.loohp.imageframe.api.events.ImageMapUpdatedEvent;
import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import com.google.gson.JsonArray;
import org.bukkit.Bukkit;
import com.google.gson.JsonElement;
import java.util.HashMap;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Iterator;
import org.bukkit.World;
import com.loohp.imageframe.utils.FutureUtils;
import java.util.Collections;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import org.bukkit.plugin.Plugin;
import org.bukkit.map.MapRenderer;
import com.loohp.imageframe.ImageFrame;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.map.MapCursor;
import java.util.Map;
import org.bukkit.map.MapView;
import java.util.ArrayList;
import com.loohp.imageframe.utils.MapUtils;
import java.util.List;
import java.util.concurrent.Future;
import java.util.UUID;
import java.awt.image.BufferedImage;

public class NonUpdatableStaticImageMap extends ImageMap
{
    protected final FileLazyMappedBufferedImage[] cachedImages;
    protected byte[][] cachedColors;
    
    public static Future<? extends NonUpdatableStaticImageMap> create(final ImageMapManager manager, final String name, final BufferedImage[] images, final int width, final int height, final DitheringType ditheringType, final UUID creator) throws Exception {
        return create(manager, name, images, null, width, height, ditheringType, creator);
    }
    
    public static Future<? extends NonUpdatableStaticImageMap> create(final ImageMapManager manager, final String name, final BufferedImage[] images, List<Integer> mapIds, final int width, final int height, final DitheringType ditheringType, final UUID creator) throws Exception {
        final World world = MapUtils.getMainWorld();
        final int mapsCount = width * height;
        if (images.length != mapsCount) {
            throw new IllegalArgumentException("images length not the same as width * height");
        }
        final List<Future<MapView>> mapViewsFuture = new ArrayList<Future<MapView>>(mapsCount);
        final List<Map<String, MapCursor>> markers = new ArrayList<Map<String, MapCursor>>(mapsCount);
        int i;
        for (i = 0; i < mapsCount; ++i) {
            if (mapIds == null) {
                mapViewsFuture.add(MapUtils.createMap(world));
            }
            else {
                mapViewsFuture.add(MapUtils.getMapOrCreateMissing(world, mapIds.get(i)));
            }
            markers.add(new ConcurrentHashMap<String, MapCursor>());
        }
        final List<MapView> mapViews = new ArrayList<MapView>(mapsCount);
        mapIds = new ArrayList<Integer>(mapsCount);
        for (final Future<MapView> future : mapViewsFuture) {
            try {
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
            catch (final InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
        final NonUpdatableStaticImageMap map = new NonUpdatableStaticImageMap(manager, -1, name, Arrays.stream(images).map(i -> FileLazyMappedBufferedImage.fromImage(i)).toArray(FileLazyMappedBufferedImage[]::new), mapViews, mapIds, markers, width, height, ditheringType, creator, Collections.emptyMap(), System.currentTimeMillis());
        return FutureUtils.callAsyncMethod(() -> {
            FutureUtils.callSyncMethod(() -> {
                for (int j = 0; j < mapViews.size(); ++j) {
                    mapViews.get(j).addRenderer((MapRenderer)new NonUpdatableStaticImageMapRenderer(map, j));
                }
                return;
            }).get();
            map.update(false);
            return map;
        });
    }
    
    public static Future<? extends NonUpdatableStaticImageMap> load(final ImageMapManager manager, final File folder, final JsonObject json) throws Exception {
        if (!json.get("type").getAsString().equals(NonUpdatableStaticImageMap.class.getName())) {
            throw new IllegalArgumentException("invalid type");
        }
        final int imageIndex = json.get("index").getAsInt();
        final String name = json.has("name") ? json.get("name").getAsString() : "Unnamed";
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
        final FileLazyMappedBufferedImage[] cachedImages = new FileLazyMappedBufferedImage[mapDataJson.size()];
        final List<Map<String, MapCursor>> markers = new ArrayList<Map<String, MapCursor>>(mapDataJson.size());
        final World world = Bukkit.getWorlds().get(0);
        int i = 0;
        for (final JsonElement dataJson : mapDataJson) {
            final JsonObject jsonObject = dataJson.getAsJsonObject();
            final int mapId = jsonObject.get("mapid").getAsInt();
            mapIds.add(mapId);
            mapViewsFuture.add(MapUtils.getMapOrCreateMissing(world, mapId));
            cachedImages[i] = FileLazyMappedBufferedImage.fromFile(new File(folder, jsonObject.get("image").getAsString()));
            final Map<String, MapCursor> mapCursors = new ConcurrentHashMap<String, MapCursor>();
            if (jsonObject.has("markers")) {
                final JsonArray markerArray = jsonObject.get("markers").getAsJsonArray();
                for (final JsonElement element : markerArray) {
                    final JsonObject markerData = element.getAsJsonObject();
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
            ++i;
        }
        final List<MapView> mapViews = new ArrayList<MapView>(mapViewsFuture.size());
        for (final Future<MapView> future : mapViewsFuture) {
            mapViews.add(future.get());
        }
        final NonUpdatableStaticImageMap map = new NonUpdatableStaticImageMap(manager, imageIndex, name, cachedImages, mapViews, mapIds, markers, width, height, ditheringType, creator, hasAccess, creationTime);
        return FutureUtils.callSyncMethod(() -> {
            for (int u = 0; u < mapViews.size(); ++u) {
                final MapView mapView = mapViews.get(u);
                mapView.getRenderers().iterator();
                final Iterator iterator5;
                while (iterator5.hasNext()) {
                    final MapRenderer renderer = iterator5.next();
                    mapView.removeRenderer(renderer);
                }
                mapView.addRenderer((MapRenderer)new NonUpdatableStaticImageMapRenderer(map, u));
            }
            return map;
        });
    }
    
    protected NonUpdatableStaticImageMap(final ImageMapManager manager, final int imageIndex, final String name, final FileLazyMappedBufferedImage[] cachedImages, final List<MapView> mapViews, final List<Integer> mapIds, final List<Map<String, MapCursor>> mapMarkers, final int width, final int height, final DitheringType ditheringType, final UUID creator, final Map<UUID, ImageMapAccessPermissionType> hasAccess, final long creationTime) {
        super(manager, imageIndex, name, mapViews, mapIds, mapMarkers, width, height, ditheringType, creator, hasAccess, creationTime);
        this.cachedImages = cachedImages;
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
        final byte[][] cachedColors = new byte[this.cachedImages.length][];
        final BufferedImage combined = new BufferedImage(this.width * 128, this.height * 128, 2);
        final Graphics2D g = combined.createGraphics();
        int index = 0;
        for (final FileLazyMappedBufferedImage image : this.cachedImages) {
            g.drawImage(image.get(), index % this.width * 128, index / this.width * 128, null);
            ++index;
        }
        g.dispose();
        final byte[] combinedData = MapUtils.toMapPaletteBytes(combined, this.ditheringType);
        for (int i = 0; i < index; ++i) {
            final byte[] data = new byte[16384];
            for (int y = 0; y < 128; ++y) {
                final int offset = (i / this.width * 128 + y) * (this.width * 128) + i % this.width * 128;
                System.arraycopy(combinedData, offset, data, y * 128, 128);
            }
            cachedColors[i] = data;
        }
        this.cachedColors = cachedColors;
    }
    
    @Override
    public void clearCachedColors() {
        this.cachedColors = null;
    }
    
    @Override
    public ImageMap deepClone(final String name, final UUID creator) throws Exception {
        final BufferedImage[] images = new BufferedImage[this.cachedImages.length];
        for (int i = 0; i < images.length; ++i) {
            final BufferedImage image = this.cachedImages[i].get();
            final BufferedImage newImage = new BufferedImage(image.getWidth(), image.getHeight(), 2);
            final Graphics2D g = newImage.createGraphics();
            g.drawImage(image, 0, 0, null);
            g.dispose();
            images[i] = newImage;
        }
        final NonUpdatableStaticImageMap imageMap = (NonUpdatableStaticImageMap)create(this.manager, name, images, this.width, this.height, this.ditheringType, creator).get();
        final List<Map<String, MapCursor>> newList = imageMap.getMapMarkers();
        int j = 0;
        for (final Map<String, MapCursor> map : this.getMapMarkers()) {
            final Map<String, MapCursor> newMap = newList.get(j++);
            for (final Map.Entry<String, MapCursor> entry : map.entrySet()) {
                final MapCursor mapCursor = entry.getValue();
                newMap.put(entry.getKey(), new MapCursor(mapCursor.getX(), mapCursor.getY(), mapCursor.getDirection(), mapCursor.getType(), mapCursor.isVisible(), mapCursor.getCaption()));
            }
        }
        return imageMap;
    }
    
    @Override
    public void update(final boolean save) throws Exception {
        this.cacheColors();
        Bukkit.getPluginManager().callEvent((Event)new ImageMapUpdatedEvent(this));
        this.send(this.getViewers());
        if (save) {
            this.save();
        }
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
        json.addProperty("width", (Number)this.width);
        json.addProperty("height", (Number)this.height);
        if (this.ditheringType != null) {
            json.addProperty("ditheringType", this.ditheringType.getName());
        }
        json.addProperty("creator", this.creator.toString());
        final JsonObject accessJson = new JsonObject();
        for (final Map.Entry<UUID, ImageMapAccessPermissionType> entry : this.hasAccess.entrySet()) {
            accessJson.addProperty(entry.getKey().toString(), entry.getValue().name());
        }
        json.add("hasAccess", (JsonElement)accessJson);
        json.addProperty("creationTime", (Number)this.creationTime);
        final JsonArray mapDataJson = new JsonArray();
        for (int i = 0; i < this.mapViews.size(); ++i) {
            final JsonObject dataJson = new JsonObject();
            dataJson.addProperty("mapid", (Number)this.mapIds.get(i));
            dataJson.addProperty("image", i + ".png");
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
            pw.println(NonUpdatableStaticImageMap.GSON.toJson((JsonElement)json));
            pw.flush();
        }
        for (int i = 0; i < this.cachedImages.length; ++i) {
            this.cachedImages[i].setFile(new File(folder, i + ".png"));
        }
    }
    
    public static class NonUpdatableStaticImageMapRenderer extends ImageMapRenderer
    {
        private final NonUpdatableStaticImageMap parent;
        
        public NonUpdatableStaticImageMapRenderer(final NonUpdatableStaticImageMap parent, final int index) {
            super(parent.getManager(), parent, index);
            this.parent = parent;
        }
        
        @Override
        public MutablePair<byte[], Collection<MapCursor>> renderMap(final MapView mapView, final Player player) {
            byte[] colors;
            if (this.parent.cachedColors != null && this.parent.cachedColors[this.index] != null) {
                colors = this.parent.cachedColors[this.index];
            }
            else if (this.parent.cachedImages[this.index] != null) {
                colors = MapUtils.toMapPaletteBytes(this.parent.cachedImages[this.index].get(), this.parent.ditheringType);
            }
            else {
                colors = null;
            }
            final Collection<MapCursor> cursors = this.parent.getMapMarkers().get(this.index).values();
            return new MutablePair<byte[], Collection<MapCursor>>(colors, cursors);
        }
    }
}
