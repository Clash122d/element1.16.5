// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import com.loohp.imageframe.utils.MapUtils;
import org.bukkit.map.MapCanvas;
import com.google.gson.GsonBuilder;
import java.io.DataOutputStream;
import com.google.gson.JsonArray;
import java.nio.file.CopyOption;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.io.EOFException;
import java.io.DataInputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import net.md_5.bungee.api.ChatColor;
import java.util.concurrent.Future;
import java.util.LinkedList;
import java.util.Arrays;
import org.bukkit.map.MapRenderer;
import com.loohp.imageframe.utils.FileUtils;
import java.util.Comparator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.UUID;
import org.bukkit.Bukkit;
import java.util.Collections;
import java.util.Iterator;
import org.bukkit.map.MapCursor;
import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.ImageFrame;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.List;
import java.io.File;
import org.bukkit.map.MapView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import com.google.gson.Gson;

public class ImageMapManager implements AutoCloseable
{
    public static final Gson GSON;
    public static final int FAKE_MAP_ID_START_RANGE = 1610612733;
    private static final AtomicInteger FAKE_MAP_ID_COUNTER;
    private final Map<Integer, ImageMap> maps;
    private final Map<MapView, ImageMap> mapsByView;
    private final AtomicInteger mapIndexCounter;
    private final File dataFolder;
    private final AtomicInteger tickCounter;
    private final Scheduler.ScheduledTask task;
    private final List<ImageMapRenderEventListener> renderEventListeners;
    private final Set<Integer> deletedMapIds;
    
    public static int getNextFakeMapId() {
        return ImageMapManager.FAKE_MAP_ID_COUNTER.getAndUpdate(i -> (i < 1610612733) ? 1610612733 : (i + 1));
    }
    
    public ImageMapManager(final File dataFolder) {
        this.maps = new ConcurrentHashMap<Integer, ImageMap>();
        this.mapsByView = new ConcurrentHashMap<MapView, ImageMap>();
        this.mapIndexCounter = new AtomicInteger(0);
        this.dataFolder = dataFolder;
        this.tickCounter = new AtomicInteger(0);
        this.renderEventListeners = new CopyOnWriteArrayList<ImageMapRenderEventListener>();
        this.deletedMapIds = (Set<Integer>)ConcurrentHashMap.newKeySet();
        this.task = Scheduler.runTaskTimerAsynchronously((Plugin)ImageFrame.plugin, () -> this.tickCounter.incrementAndGet(), 0L, 1L);
    }
    
    public File getDataFolder() {
        return this.dataFolder;
    }
    
    protected int getCurrentAnimationTick() {
        return this.tickCounter.get();
    }
    
    @Override
    public void close() {
        this.saveDeletedMaps();
        this.task.cancel();
    }
    
    public void appendRenderEventListener(final ImageMapRenderEventListener listener) {
        this.renderEventListeners.add(listener);
    }
    
    public void prependRenderEventListener(final ImageMapRenderEventListener listener) {
        this.renderEventListeners.add(0, listener);
    }
    
    public void removeRenderEventListener(final ImageMapRenderEventListener listener) {
        this.renderEventListeners.remove(listener);
    }
    
    protected void callRenderEventListener(final ImageMapManager manager, final ImageMap imageMap, final MapView map, final Player player, final MutablePair<byte[], Collection<MapCursor>> renderData) {
        this.renderEventListeners.forEach(each -> each.accept(manager, imageMap, map, player, renderData));
    }
    
    public synchronized void addMap(final ImageMap map) throws Exception {
        if (map.getManager() != this) {
            throw new IllegalArgumentException("ImageMap's manager is not set to this");
        }
        if (this.getFromCreator(map.getCreator(), map.getName()) != null) {
            throw new IllegalArgumentException("Duplicated map name for this creator");
        }
        final int originalImageIndex = map.getImageIndex();
        if (originalImageIndex < 0) {
            map.imageIndex = this.mapIndexCounter.getAndIncrement();
        }
        else {
            this.mapIndexCounter.updateAndGet(i -> Math.max(originalImageIndex + 1, i));
        }
        this.maps.put(map.getImageIndex(), map);
        for (final MapView mapView : map.getMapViews()) {
            this.mapsByView.put(mapView, map);
        }
        try {
            map.save();
        }
        catch (final Throwable e) {
            this.maps.remove(originalImageIndex);
            for (final MapView mapView2 : map.getMapViews()) {
                this.mapsByView.remove(mapView2);
            }
            throw e;
        }
    }
    
    public boolean hasMap(final int imageIndex) {
        return this.maps.containsKey(imageIndex);
    }
    
    public Collection<ImageMap> getMaps() {
        return Collections.unmodifiableCollection((Collection<? extends ImageMap>)this.maps.values());
    }
    
    public ImageMap getFromMapId(final int id) {
        return this.getFromMapView(Bukkit.getMap(id));
    }
    
    public ImageMap getFromImageId(final int imageId) {
        return this.maps.get(imageId);
    }
    
    public ImageMap getFromMapView(final MapView mapView) {
        return this.mapsByView.get(mapView);
    }
    
    public Set<ImageMap> getFromCreator(final UUID uuid) {
        return this.maps.values().stream().filter(each -> each.getCreator().equals(uuid)).collect((Collector<? super ImageMap, ?, Set<ImageMap>>)Collectors.toSet());
    }
    
    public List<ImageMap> getFromCreator(final UUID uuid, final Comparator<ImageMap> order) {
        return this.maps.values().stream().filter(each -> each.getCreator().equals(uuid)).sorted(order).collect((Collector<? super ImageMap, ?, List<ImageMap>>)Collectors.toList());
    }
    
    public ImageMap getFromCreator(final UUID uuid, final String name) {
        return this.maps.values().stream().filter(each -> each.getCreator().equals(uuid) && each.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
    
    public Set<UUID> getCreators() {
        return this.maps.values().stream().map(each -> each.getCreator()).collect((Collector<? super Object, ?, Set<UUID>>)Collectors.toSet());
    }
    
    public boolean deleteMap(final int imageIndex) {
        final ImageMap imageMap = this.maps.remove(imageIndex);
        if (imageMap == null) {
            return false;
        }
        final List<MapView> mapViews = imageMap.getMapViews();
        for (final MapView mapView : mapViews) {
            this.mapsByView.remove(mapView);
        }
        if (imageMap.trackDeletedMaps()) {
            mapViews.forEach(each -> this.deletedMapIds.add(each.getId()));
        }
        imageMap.markInvalid();
        this.dataFolder.mkdirs();
        final File folder = new File(this.dataFolder, String.valueOf(imageIndex));
        if (folder.exists() && folder.isDirectory()) {
            FileUtils.removeFolderRecursively(folder);
        }
        imageMap.stop();
        this.saveDeletedMaps();
        Scheduler.runTask((Plugin)ImageFrame.plugin, () -> mapViews.forEach(each -> {
            if (each.getRenderers().isEmpty()) {
                each.addRenderer((MapRenderer)DeletedMapRenderer.INSTANCE);
            }
        }));
        return true;
    }
    
    public boolean isMapDeleted(final int mapId) {
        return this.deletedMapIds.contains(mapId);
    }
    
    public boolean isMapDeleted(final MapView mapView) {
        return this.isMapDeleted(mapView.getId());
    }
    
    public synchronized void loadMaps() {
        this.maps.clear();
        this.mapsByView.clear();
        this.dataFolder.mkdirs();
        final File[] files = this.dataFolder.listFiles();
        Arrays.sort(files, FileUtils.BY_NUMBER_THAN_STRING);
        final List<MutablePair<File, Future<? extends ImageMap>>> futures = new LinkedList<MutablePair<File, Future<? extends ImageMap>>>();
        for (final File file : files) {
            if (file.isDirectory()) {
                try {
                    futures.add(new MutablePair<File, Future<? extends ImageMap>>(file, ImageMap.load(this, file)));
                }
                catch (final Throwable e) {
                    Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to load ImageMap data in " + file.getAbsolutePath());
                    e.printStackTrace();
                }
            }
            else if (file.getName().equalsIgnoreCase("deletedMaps.bin")) {
                try (final DataInputStream dataInputStream = new DataInputStream(Files.newInputStream(file.toPath(), new OpenOption[0]))) {
                    try {
                        this.deletedMapIds.add(dataInputStream.readInt());
                    }
                    catch (final EOFException ex) {}
                }
                catch (final IOException e2) {
                    Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to load ImageMapManager data in " + file.getAbsolutePath());
                    e2.printStackTrace();
                }
            }
            else if (file.getName().equalsIgnoreCase("deletedMaps.json")) {
                try (final BufferedReader reader = new BufferedReader(new InputStreamReader(Files.newInputStream(file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8))) {
                    final JsonObject json = (JsonObject)ImageMapManager.GSON.fromJson((Reader)reader, (Class)JsonObject.class);
                    final JsonArray deletedMapIdsArray = json.get("mapids").getAsJsonArray();
                    for (final JsonElement element : deletedMapIdsArray) {
                        this.deletedMapIds.add(element.getAsInt());
                    }
                }
                catch (final IOException e2) {
                    Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to load ImageMapManager data in " + file.getAbsolutePath());
                    e2.printStackTrace();
                }
                this.saveDeletedMaps();
                try {
                    Files.move(file.toPath(), new File(this.dataFolder, "deletedMaps.json.bak").toPath(), new CopyOption[0]);
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        Scheduler.runTaskAsynchronously((Plugin)ImageFrame.plugin, () -> {
            int count = 0;
            futures.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final MutablePair<File, Future<? extends ImageMap>> pair = iterator2.next();
                try {
                    this.addMap(pair.getSecond().get());
                    ++count;
                }
                catch (final Throwable e3) {
                    Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to load ImageMap data in " + pair.getFirst().getAbsolutePath());
                    e3.printStackTrace();
                }
            }
            Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[ImageFrame] Data loading completed! Loaded " + count + " ImageMaps!");
        });
    }
    
    public synchronized void saveDeletedMaps() {
        final File file = new File(this.dataFolder, "deletedMaps.bin");
        try (final DataOutputStream dataOutputStream = new DataOutputStream(Files.newOutputStream(file.toPath(), new OpenOption[0]))) {
            for (final int deletedMapId : this.deletedMapIds) {
                dataOutputStream.writeInt(deletedMapId);
            }
            dataOutputStream.flush();
        }
        catch (final IOException e) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Unable to save ImageMapManager data in " + file.getAbsolutePath());
            e.printStackTrace();
        }
    }
    
    public void sendAllMaps(final Collection<? extends Player> players) {
        this.maps.values().forEach(m -> this.sendAllMaps(players));
    }
    
    static {
        GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
        FAKE_MAP_ID_COUNTER = new AtomicInteger(1610612733);
    }
    
    public static class DeletedMapRenderer extends MapRenderer
    {
        public static final DeletedMapRenderer INSTANCE;
        
        private DeletedMapRenderer() {
        }
        
        public void render(final MapView map, final MapCanvas canvas, final Player player) {
            final List<MapRenderer> mapRenderers = map.getRenderers();
            if (mapRenderers.size() != 1 || mapRenderers.get(0) != this) {
                Scheduler.runTaskLater((Plugin)ImageFrame.plugin, () -> map.removeRenderer((MapRenderer)this), 1L);
                return;
            }
            for (int y = 0; y < 128; ++y) {
                for (int x = 0; x < 128; ++x) {
                    canvas.setPixel(x, y, MapUtils.PALETTE_WHITE);
                }
            }
        }
        
        static {
            INSTANCE = new DeletedMapRenderer();
        }
    }
}
