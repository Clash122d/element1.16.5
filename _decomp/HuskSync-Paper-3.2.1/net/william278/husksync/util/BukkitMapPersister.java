// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import java.util.ArrayList;
import org.bukkit.map.MapFont;
import java.awt.Image;
import org.bukkit.map.MapCursorCollection;
import net.william278.husksync.libraries.nbtapi.iface.ReadWriteItemNBT;
import net.william278.husksync.libraries.nbtapi.iface.ReadableItemNBT;
import net.william278.husksync.libraries.annotations.ApiStatus;
import net.william278.husksync.HuskSync;
import java.util.Map;
import java.util.Locale;
import org.bukkit.map.MapCursor;
import net.william278.husksync.libraries.mapdataapi.MapBanner;
import org.bukkit.World;
import net.william278.husksync.libraries.nbtparser.nbt.tag.Tag;
import net.william278.husksync.libraries.nbtparser.nbt.io.NBTUtil;
import net.william278.husksync.libraries.nbtparser.nbt.tag.CompoundTag;
import java.util.List;
import java.util.function.Consumer;
import java.io.File;
import net.william278.husksync.libraries.nbtapi.iface.ReadableNBT;
import java.util.logging.Level;
import net.william278.husksync.libraries.mapdataapi.MapData;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Bukkit;
import java.util.Optional;
import net.william278.husksync.libraries.nbtapi.iface.ReadWriteNBT;
import java.util.Iterator;
import org.bukkit.map.MapView;
import net.william278.husksync.libraries.nbtapi.NBT;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import java.util.Objects;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.Material;
import java.util.function.Function;
import org.bukkit.entity.Player;
import net.william278.husksync.libraries.annotations.NotNull;
import org.bukkit.inventory.ItemStack;

public interface BukkitMapPersister
{
    public static final String MAP_DATA_KEY = "husksync:persisted_locked_map";
    public static final String MAP_PIXEL_DATA_KEY = "canvas_data";
    public static final String MAP_VIEW_ID_MAPPINGS_KEY = "id_mappings";
    
    @NotNull
    default ItemStack[] persistLockedMaps(@NotNull final ItemStack[] items, @NotNull final Player delegateRenderer) {
        if (!this.getPlugin().getSettings().doPersistLockedMaps()) {
            return items;
        }
        return this.forEachMap(items, map -> this.persistMapView(map, delegateRenderer));
    }
    
    @NotNull
    default ItemStack[] setMapViews(@NotNull final ItemStack[] items) {
        if (!this.getPlugin().getSettings().doPersistLockedMaps()) {
            return items;
        }
        return this.forEachMap(items, this::applyMapView);
    }
    
    @NotNull
    default ItemStack[] forEachMap(@NotNull final ItemStack[] items, @NotNull final Function<ItemStack, ItemStack> function) {
        for (int i = 0; i < items.length; ++i) {
            final ItemStack item = items[i];
            if (item != null) {
                if (item.getType() == Material.FILLED_MAP && item.hasItemMeta()) {
                    items[i] = function.apply(item);
                }
            }
        }
        return items;
    }
    
    @NotNull
    default ItemStack persistMapView(@NotNull final ItemStack map, @NotNull final Player delegateRenderer) {
        final MapMeta meta = Objects.requireNonNull((MapMeta)map.getItemMeta());
        if (!meta.hasMapView()) {
            return map;
        }
        final MapView view = meta.getMapView();
        if (view == null || view.getWorld() == null || !view.isLocked() || view.isVirtual()) {
            return map;
        }
        NBT.modify(map, nbt -> {
            if (nbt.hasTag("husksync:persisted_locked_map")) {
                return;
            }
            else {
                final PersistentMapCanvas canvas = new PersistentMapCanvas(view);
                view.getRenderers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final MapRenderer renderer = iterator.next();
                    renderer.render(view, (MapCanvas)canvas, delegateRenderer);
                    this.getPlugin().debug(String.format("Rendered locked map canvas to view (#%s)", view.getId()), new Throwable[0]);
                }
                final ReadWriteNBT mapData = nbt.getOrCreateCompound("husksync:persisted_locked_map");
                final String worldUid = view.getWorld().getUID().toString();
                mapData.setByteArray("canvas_data", canvas.extractMapData().toBytes());
                nbt.getOrCreateCompound("id_mappings").setInteger(worldUid, view.getId());
                this.getPlugin().debug(String.format("Saved data for locked map (#%s, UID: %s)", view.getId(), worldUid), new Throwable[0]);
                return;
            }
        });
        return map;
    }
    
    @NotNull
    default ItemStack applyMapView(@NotNull final ItemStack map) {
        final MapMeta meta = Objects.requireNonNull((MapMeta)map.getItemMeta());
        NBT.get(map, nbt -> {
            if (!nbt.hasTag("husksync:persisted_locked_map")) {
                return;
            }
            else {
                final ReadableNBT mapData = nbt.getCompound("husksync:persisted_locked_map");
                final ReadableNBT mapIds = nbt.getCompound("id_mappings");
                if (mapData == null || mapIds == null) {
                    return;
                }
                else {
                    Optional<Object> world = Optional.empty();
                    mapIds.getKeys().iterator();
                    final Iterator iterator;
                    String worldUid = null;
                    while (iterator.hasNext()) {
                        worldUid = iterator.next();
                        world = Bukkit.getWorlds().stream().map(w -> w.getUID().toString()).filter(u -> u.equals(worldUid)).findFirst();
                        if (world.isPresent()) {
                            break;
                        }
                    }
                    MapView view = null;
                    if (world.isPresent()) {
                        final String uid = world.get();
                        final Optional<MapView> existingView = this.getMapView(mapIds.getInteger(uid));
                        if (existingView.isPresent()) {
                            view = existingView.get();
                            view.setLocked(true);
                            meta.setMapView(view);
                            map.setItemMeta((ItemMeta)meta);
                            this.getPlugin().debug(String.format("View exists (#%s); updated map (UID: %s)", view.getId(), uid), new Throwable[0]);
                            return;
                        }
                    }
                    MapData canvasData;
                    try {
                        this.getPlugin().debug("Deserializing map data from NBT and generating view...", new Throwable[0]);
                        canvasData = MapData.fromByteArray(Objects.requireNonNull(mapData.getByteArray("canvas_data"), "Map pixel data is null"));
                    }
                    catch (final Throwable e) {
                        this.getPlugin().log(Level.WARNING, "Failed to deserialize map data from NBT", e);
                        return;
                    }
                    final MapView view2 = this.generateRenderedMap(canvasData);
                    final String worldUid2 = getDefaultMapWorld().getUID().toString();
                    meta.setMapView(view2);
                    map.setItemMeta((ItemMeta)meta);
                    this.saveMapToFile(canvasData, view2.getId());
                    NBT.modify(map, editable -> Objects.requireNonNull(editable.getCompound("id_mappings"), "Map view ID mappings compound is null").setInteger(worldUid, view.getId()));
                    this.getPlugin().debug(String.format("Generated view (#%s) and updated map (UID: %s)", view2.getId(), worldUid2), new Throwable[0]);
                    return;
                }
            }
        });
        return map;
    }
    
    default void renderMapFromFile(@NotNull final MapView view) {
        final File mapFile = new File(this.getMapCacheFolder(), view.getId() + ".dat");
        if (!mapFile.exists()) {
            return;
        }
        MapData canvasData;
        try {
            canvasData = MapData.fromNbt(mapFile);
        }
        catch (final Throwable e) {
            this.getPlugin().log(Level.WARNING, "Failed to deserialize map data from file", e);
            return;
        }
        final List renderers = view.getRenderers();
        Objects.requireNonNull(view);
        renderers.forEach(view::removeRenderer);
        view.addRenderer((MapRenderer)new PersistentMapRenderer(canvasData));
        view.setLocked(true);
        view.setScale(MapView.Scale.NORMAL);
        view.setTrackingPosition(false);
        view.setUnlimitedTracking(false);
        this.setMapView(view);
    }
    
    default void saveMapToFile(@NotNull final MapData data, final int id) {
        this.getPlugin().runAsync(() -> {
            final File mapFile = new File(this.getMapCacheFolder(), id + ".dat");
            if (!mapFile.exists()) {
                try {
                    final CompoundTag rootTag = new CompoundTag();
                    rootTag.put("data", data.toNBT().getTag());
                    NBTUtil.write(rootTag, mapFile);
                }
                catch (final Throwable e) {
                    this.getPlugin().log(Level.WARNING, "Failed to serialize map data to file", e);
                }
            }
        });
    }
    
    @NotNull
    default File getMapCacheFolder() {
        final File mapCache = new File(this.getPlugin().getDataFolder(), "maps");
        if (!mapCache.exists() && !mapCache.mkdirs()) {
            this.getPlugin().log(Level.WARNING, "Failed to create maps folder", new Throwable[0]);
        }
        return mapCache;
    }
    
    @NotNull
    default MapView generateRenderedMap(@NotNull final MapData canvasData) {
        final MapView view = Bukkit.createMap(getDefaultMapWorld());
        view.getRenderers().clear();
        view.addRenderer((MapRenderer)new PersistentMapRenderer(canvasData));
        view.setLocked(true);
        view.setScale(MapView.Scale.NORMAL);
        view.setTrackingPosition(false);
        view.setUnlimitedTracking(false);
        this.setMapView(view);
        return view;
    }
    
    @NotNull
    default World getDefaultMapWorld() {
        final World world = Bukkit.getWorlds().get(0);
        if (world == null) {
            throw new IllegalStateException("No worlds are loaded on the server!");
        }
        return world;
    }
    
    default Optional<MapView> getMapView(final int id) {
        return this.getMapViews().containsKey(id) ? Optional.of(this.getMapViews().get(id)) : Optional.empty();
    }
    
    default void setMapView(@NotNull final MapView view) {
        this.getMapViews().put(view.getId(), view);
    }
    
    @NotNull
    default MapCursor createBannerCursor(@NotNull final MapBanner banner) {
        final byte b = (byte)banner.getPosition().getX();
        final byte b2 = (byte)banner.getPosition().getZ();
        final byte b3 = 8;
        final String lowerCase = banner.getColor().toLowerCase(Locale.ENGLISH);
        return new MapCursor(b, b2, b3, switch (lowerCase) {
            case "white" -> MapCursor.Type.BANNER_WHITE;
            case "orange" -> MapCursor.Type.BANNER_ORANGE;
            case "magenta" -> MapCursor.Type.BANNER_MAGENTA;
            case "light_blue" -> MapCursor.Type.BANNER_LIGHT_BLUE;
            case "yellow" -> MapCursor.Type.BANNER_YELLOW;
            case "lime" -> MapCursor.Type.BANNER_LIME;
            case "pink" -> MapCursor.Type.BANNER_PINK;
            case "gray" -> MapCursor.Type.BANNER_GRAY;
            case "light_gray" -> MapCursor.Type.BANNER_LIGHT_GRAY;
            case "cyan" -> MapCursor.Type.BANNER_CYAN;
            case "purple" -> MapCursor.Type.BANNER_PURPLE;
            case "blue" -> MapCursor.Type.BANNER_BLUE;
            case "brown" -> MapCursor.Type.BANNER_BROWN;
            case "green" -> MapCursor.Type.BANNER_GREEN;
            case "red" -> MapCursor.Type.BANNER_RED;
            default -> MapCursor.Type.BANNER_BLACK;
        }, true, banner.getText().isEmpty() ? null : banner.getText());
    }
    
    @NotNull
    Map<Integer, MapView> getMapViews();
    
    @ApiStatus.Internal
    @NotNull
    HuskSync getPlugin();
    
    public static class PersistentMapRenderer extends MapRenderer
    {
        private final MapData canvasData;
        
        private PersistentMapRenderer(@NotNull final MapData canvasData) {
            super(false);
            this.canvasData = canvasData;
        }
        
        public void render(@NotNull final MapView map, @NotNull final MapCanvas canvas, @NotNull final Player player) {
            for (int i = 0; i < 128; ++i) {
                for (int j = 0; j < 128; ++j) {
                    canvas.setPixel(j, i, (byte)this.canvasData.getColorAt(i, j));
                }
            }
            final MapCursorCollection cursors = canvas.getCursors();
            while (cursors.size() > 0) {
                cursors.removeCursor(cursors.getCursor(0));
            }
            this.canvasData.getBanners().forEach(banner -> cursors.addCursor(BukkitMapPersister.createBannerCursor(banner)));
            canvas.setCursors(cursors);
        }
    }
    
    public static class PersistentMapCanvas implements MapCanvas
    {
        private final MapView mapView;
        private final int[][] pixels;
        private MapCursorCollection cursors;
        
        private PersistentMapCanvas(@NotNull final MapView mapView) {
            this.pixels = new int[128][128];
            this.mapView = mapView;
        }
        
        @NotNull
        public MapView getMapView() {
            return this.mapView;
        }
        
        @NotNull
        public MapCursorCollection getCursors() {
            return (this.cursors == null) ? (this.cursors = new MapCursorCollection()) : this.cursors;
        }
        
        public void setCursors(@NotNull final MapCursorCollection cursors) {
            this.cursors = cursors;
        }
        
        public void setPixel(final int x, final int y, final byte color) {
            this.pixels[x][y] = color;
        }
        
        public byte getPixel(final int x, final int y) {
            return (byte)this.pixels[x][y];
        }
        
        public byte getBasePixel(final int x, final int y) {
            return this.getPixel(x, y);
        }
        
        public void drawImage(final int x, final int y, @NotNull final Image image) {
        }
        
        public void drawText(final int x, final int y, @NotNull final MapFont font, @NotNull final String text) {
        }
        
        @NotNull
        private String getDimension() {
            String s = null;
            if (this.mapView.getWorld() != null) {
                s = switch (this.mapView.getWorld().getEnvironment()) {
                    case NETHER -> "minecraft:the_nether";
                    case THE_END -> "minecraft:the_end";
                    default -> "minecraft:overworld";
                };
            }
            else {
                s = "minecraft:overworld";
            }
            return s;
        }
        
        @NotNull
        private MapData extractMapData() {
            final List<MapBanner> banners = new ArrayList<MapBanner>();
            final String BANNER_PREFIX = "banner_";
            for (int i = 0; i < this.getCursors().size(); ++i) {
                final MapCursor cursor = this.getCursors().getCursor(i);
                final String type = cursor.getType().name().toLowerCase(Locale.ENGLISH);
                if (type.startsWith("banner_")) {
                    banners.add(new MapBanner(type.replaceAll("banner_", ""), (cursor.getCaption() == null) ? "" : cursor.getCaption(), cursor.getX(), (this.mapView.getWorld() != null) ? this.mapView.getWorld().getSeaLevel() : 128, cursor.getY()));
                }
            }
            return MapData.fromPixels(this.pixels, this.getDimension(), (byte)2, banners, List.of());
        }
    }
}
