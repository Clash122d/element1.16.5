// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import com.google.gson.JsonArray;
import com.loohp.imageframe.utils.MapUtils;
import org.bukkit.Bukkit;
import org.bukkit.World;
import com.google.gson.JsonElement;
import java.util.HashMap;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Iterator;
import com.loohp.imageframe.utils.FutureUtils;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapCursor;
import java.util.Map;
import java.util.ArrayList;
import java.util.concurrent.Future;
import java.util.UUID;
import org.bukkit.map.MapView;
import java.util.List;

public class MinecraftURLOverlayImageMap extends URLStaticImageMap
{
    public static Future<? extends MinecraftURLOverlayImageMap> create(final ImageMapManager manager, final String name, final String url, final List<MapView> mapViews, final int width, final int height, final DitheringType ditheringType, final UUID creator) throws Exception {
        final int mapsCount = width * height;
        final List<Integer> mapIds = new ArrayList<Integer>(mapsCount);
        final List<Map<String, MapCursor>> markers = new ArrayList<Map<String, MapCursor>>(mapsCount);
        for (int i = 0; i < mapsCount; ++i) {
            final MapView mapView = mapViews.get(i);
            mapIds.add(mapView.getId());
            for (final MapRenderer mapRenderer : mapView.getRenderers()) {
                if (mapRenderer.getClass().getName().equals(MinecraftURLOverlayImageMapRenderer.class.getName())) {
                    mapView.removeRenderer(mapRenderer);
                }
            }
            markers.add(new ConcurrentHashMap<String, MapCursor>());
        }
        final MinecraftURLOverlayImageMap map = new MinecraftURLOverlayImageMap(manager, -1, name, url, new FileLazyMappedBufferedImage[mapsCount], mapViews, mapIds, markers, width, height, ditheringType, creator, Collections.emptyMap(), System.currentTimeMillis());
        return FutureUtils.callAsyncMethod(() -> {
            FutureUtils.callSyncMethod(() -> {
                for (int j = 0; j < mapViews.size(); ++j) {
                    mapViews.get(j).addRenderer((MapRenderer)new MinecraftURLOverlayImageMapRenderer(map, j));
                }
                return;
            }).get();
            map.update(false);
            return map;
        });
    }
    
    public static Future<? extends MinecraftURLOverlayImageMap> load(final ImageMapManager manager, final File folder, final JsonObject json) throws Exception {
        if (!json.get("type").getAsString().equals(MinecraftURLOverlayImageMap.class.getName())) {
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
        final MinecraftURLOverlayImageMap map = new MinecraftURLOverlayImageMap(manager, imageIndex, name, url, cachedImages, mapViews, mapIds, markers, width, height, ditheringType, creator, hasAccess, creationTime);
        return FutureUtils.callSyncMethod(() -> {
            for (int u = 0; u < mapViews.size(); ++u) {
                final MapView mapView = mapViews.get(u);
                mapView.getRenderers().iterator();
                final Iterator iterator5;
                while (iterator5.hasNext()) {
                    final MapRenderer mapRenderer = iterator5.next();
                    if (mapRenderer.getClass().getName().equals(MinecraftURLOverlayImageMapRenderer.class.getName())) {
                        mapView.removeRenderer(mapRenderer);
                    }
                }
                mapView.addRenderer((MapRenderer)new MinecraftURLOverlayImageMapRenderer(map, u));
            }
            return map;
        });
    }
    
    protected MinecraftURLOverlayImageMap(final ImageMapManager manager, final int imageIndex, final String name, final String url, final FileLazyMappedBufferedImage[] cachedImages, final List<MapView> mapViews, final List<Integer> mapIds, final List<Map<String, MapCursor>> mapMarkers, final int width, final int height, final DitheringType ditheringType, final UUID creator, final Map<UUID, ImageMapAccessPermissionType> hasAccess, final long creationTime) {
        super(manager, imageIndex, name, url, cachedImages, mapViews, mapIds, mapMarkers, width, height, ditheringType, creator, hasAccess, creationTime);
    }
    
    @Override
    public ImageMap deepClone(final String name, final UUID creator) throws Exception {
        final MinecraftURLOverlayImageMap imageMap = (MinecraftURLOverlayImageMap)create(this.manager, name, this.url, this.mapViews, this.width, this.height, this.ditheringType, creator).get();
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
    public boolean trackDeletedMaps() {
        return false;
    }
    
    @Override
    public void stop() {
        for (final MapView mapView : this.mapViews) {
            for (final MapRenderer mapRenderer : mapView.getRenderers()) {
                if (mapRenderer.getClass().getName().equals(MinecraftURLOverlayImageMapRenderer.class.getName())) {
                    mapView.removeRenderer(mapRenderer);
                }
            }
        }
    }
    
    public static class MinecraftURLOverlayImageMapRenderer extends URLStaticImageMapRenderer
    {
        private final MinecraftURLOverlayImageMap parent;
        
        public MinecraftURLOverlayImageMapRenderer(final MinecraftURLOverlayImageMap parent, final int index) {
            super(parent, index);
            this.parent = parent;
        }
        
        @Override
        public void render(final MapView mapView, final MapCanvas canvas, final Player player) {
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
            final MutablePair<byte[], Collection<MapCursor>> renderData = new MutablePair<byte[], Collection<MapCursor>>(colors, this.parent.getMapMarkers().get(this.index).values());
            this.manager.callRenderEventListener(this.manager, this.imageMap, mapView, player, renderData);
            colors = renderData.getFirst();
            if (colors != null) {
                for (int i = 0; i < colors.length; ++i) {
                    final byte color = colors[i];
                    if (color != 0) {
                        canvas.setPixel(i % 128, i / 128, color);
                    }
                }
            }
            canvas.setCursors(MapUtils.toMapCursorCollection(renderData.getSecond()));
        }
        
        @Override
        public MutablePair<byte[], Collection<MapCursor>> renderMap(final MapView mapView, final Player player) {
            return (MutablePair<byte[], Collection<MapCursor>>)MapUtils.bukkitRenderMap(mapView, player);
        }
    }
}
