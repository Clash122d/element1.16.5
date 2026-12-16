// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import lombok.Generated;
import java.util.Collections;
import java.util.HashSet;
import eu.decentsoftware.holograms.api.nms.NMS;
import eu.decentsoftware.holograms.event.HologramClickEvent;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import eu.decentsoftware.holograms.api.utils.event.EventFactory;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.utils.DExecutor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.Nullable;
import eu.decentsoftware.holograms.api.utils.exception.LocationParseException;
import java.util.Iterator;
import org.bukkit.Location;
import eu.decentsoftware.holograms.api.utils.Log;
import eu.decentsoftware.holograms.api.actions.Action;
import java.util.List;
import eu.decentsoftware.holograms.api.actions.ClickType;
import java.util.function.Function;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import eu.decentsoftware.holograms.api.Settings;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import org.jetbrains.annotations.Contract;
import java.util.concurrent.atomic.AtomicInteger;
import eu.decentsoftware.holograms.api.utils.collection.DList;
import java.util.Set;
import java.util.UUID;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import java.util.concurrent.locks.Lock;
import lombok.NonNull;
import java.util.Map;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.utils.tick.ITicked;
import eu.decentsoftware.holograms.api.holograms.objects.UpdatingHologramObject;

public class Hologram extends UpdatingHologramObject implements ITicked
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    @NonNull
    private static final Map<String, Hologram> CACHED_HOLOGRAMS;
    protected final Lock lock;
    protected final Object visibilityMutex;
    protected final String name;
    protected boolean saveToFile;
    protected final FileConfig config;
    protected final Map<UUID, Integer> viewerPages;
    protected final Set<UUID> hidePlayers;
    protected final Set<UUID> showPlayers;
    protected boolean defaultVisibleState;
    protected final DList<HologramPage> pages;
    protected boolean downOrigin;
    protected boolean alwaysFacePlayer;
    private final AtomicInteger tickCounter;
    
    public static Hologram getCachedHologram(@NonNull final String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        return Hologram.CACHED_HOLOGRAMS.get(name);
    }
    
    @NonNull
    @Contract(pure = true)
    public static Set<String> getCachedHologramNames() {
        return Hologram.CACHED_HOLOGRAMS.keySet();
    }
    
    @NonNull
    @Contract(pure = true)
    public static Collection<Hologram> getCachedHolograms() {
        return Hologram.CACHED_HOLOGRAMS.values();
    }
    
    @NonNull
    public static Hologram fromFile(@NotNull final String filePath) throws LocationParseException, IllegalArgumentException {
        final FileConfig config = new FileConfig(Hologram.DECENT_HOLOGRAMS.getPlugin(), "holograms/" + filePath);
        final String fileName = new File(filePath).getName();
        String name;
        if (fileName.toLowerCase().startsWith("hologram_") && fileName.length() > "hologram_".length()) {
            name = fileName.substring("hologram_".length(), fileName.length() - 4);
        }
        else {
            name = fileName.substring(0, fileName.length() - 4);
        }
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Hologram name cannot be null or empty.");
        }
        if (getCachedHologramNames().contains(name)) {
            throw new IllegalArgumentException("Hologram with name '" + name + "' already exists.");
        }
        final String locationString = config.getString("location");
        final Location location = LocationUtils.asLocationE(locationString);
        boolean enabled = true;
        if (config.isBoolean("enabled")) {
            enabled = config.getBoolean("enabled");
        }
        final Hologram hologram = new Hologram(name, location, config, enabled);
        if (config.isString("permission")) {
            hologram.setPermission(config.getString("permission"));
        }
        hologram.setDisplayRange(config.getInt("display-range", Settings.DEFAULT_DISPLAY_RANGE));
        hologram.setUpdateRange(config.getInt("update-range", Settings.DEFAULT_UPDATE_RANGE));
        hologram.setUpdateInterval(config.getInt("update-interval", Settings.DEFAULT_UPDATE_INTERVAL));
        hologram.addFlags((EnumFlag[])config.getStringList("flags").stream().map(EnumFlag::valueOf).toArray(EnumFlag[]::new));
        if (config.isBoolean("down-origin")) {
            hologram.setDownOrigin(config.getBoolean("down-origin", Settings.DEFAULT_DOWN_ORIGIN));
        }
        if (!config.contains("pages") && config.contains("lines")) {
            final HologramPage page = hologram.getPage(0);
            final Set<String> keysLines = config.getConfigurationSection("lines").getKeys(false);
            for (int j = 1; j <= keysLines.size(); ++j) {
                final String path = "lines." + j;
                final HologramLine line = HologramLine.fromFile(config.getConfigurationSection(path), page, page.getNextLineLocation());
                page.addLine(line);
            }
            config.set("lines", (Object)null);
            hologram.save();
            return hologram;
        }
        boolean firstPage = true;
        for (final Map<?, ?> map : config.getMapList("pages")) {
            HologramPage page2;
            if (firstPage) {
                page2 = hologram.getPage(0);
                firstPage = false;
            }
            else {
                page2 = hologram.addPage();
            }
            if (map.containsKey("actions")) {
                final Map<String, List<String>> actionsMap = (Map<String, List<String>>)map.get("actions");
                for (final ClickType clickType : ClickType.values()) {
                    if (actionsMap.containsKey(clickType.name())) {
                        final List<String> clickTypeActions = actionsMap.get(clickType.name());
                        for (final String clickTypeAction : clickTypeActions) {
                            try {
                                page2.addAction(clickType, new Action(clickTypeAction));
                            }
                            catch (final Exception e) {
                                Log.warn("Failed to parse action '%s' for hologram '%s' at page %s! Skipping...", e, clickTypeAction, hologram.getName(), page2.getIndex());
                            }
                        }
                    }
                }
            }
            if (map.containsKey("lines")) {
                for (final Map<?, ?> lineMap : (List)map.get("lines")) {
                    Map<String, Object> values = null;
                    try {
                        values = (Map<String, Object>)lineMap;
                    }
                    catch (final Exception ex) {}
                    if (values == null) {
                        continue;
                    }
                    final HologramLine line2 = HologramLine.fromMap(values, page2, page2.getNextLineLocation());
                    page2.addLine(line2);
                }
            }
        }
        hologram.setFacing((float)config.getDouble("facing", 0.0));
        return hologram;
    }
    
    public Hologram(@NonNull final String name, @NonNull final Location location) {
        this(name, location, true);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
    }
    
    public Hologram(@NonNull final String name, @NonNull final Location location, final boolean saveToFile) {
        this(name, location, saveToFile ? new FileConfig(Hologram.DECENT_HOLOGRAMS.getPlugin(), String.format("holograms/%s.yml", name)) : null);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
    }
    
    public Hologram(@NonNull final String name, @NonNull final Location location, @Nullable final FileConfig config) {
        this(name, location, config, true);
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
    }
    
    public Hologram(@NonNull final String name, @NonNull final Location location, @Nullable final FileConfig config, final boolean enabled) {
        super(location);
        this.lock = new ReentrantLock();
        this.visibilityMutex = new Object();
        this.viewerPages = new ConcurrentHashMap<UUID, Integer>();
        this.hidePlayers = (Set<UUID>)ConcurrentHashMap.newKeySet();
        this.showPlayers = (Set<UUID>)ConcurrentHashMap.newKeySet();
        this.defaultVisibleState = true;
        this.pages = new DList<HologramPage>();
        this.downOrigin = Settings.DEFAULT_DOWN_ORIGIN;
        this.alwaysFacePlayer = false;
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        this.name = name;
        this.config = config;
        this.enabled = enabled;
        this.saveToFile = (this.config != null);
        this.tickCounter = new AtomicInteger();
        this.addPage();
        this.register();
        Hologram.CACHED_HOLOGRAMS.put(this.name, this);
    }
    
    @Override
    public String getId() {
        return this.getName();
    }
    
    @Override
    public long getInterval() {
        return 1L;
    }
    
    @Override
    public void tick() {
        if (this.tickCounter.get() == this.getUpdateInterval()) {
            this.tickCounter.set(1);
            this.updateAll();
            return;
        }
        this.tickCounter.incrementAndGet();
        this.updateAnimationsAll();
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "{name=" + this.getName() + ", enabled=" + this.isEnabled() + "} " + super.toString();
    }
    
    @Override
    public void delete() {
        super.delete();
        if (this.config != null) {
            this.config.delete();
        }
    }
    
    @Override
    public void destroy() {
        this.disable(DisableCause.API);
        this.viewerPages.clear();
        Hologram.DECENT_HOLOGRAMS.getHologramManager().removeHologram(this.getName());
        Hologram.CACHED_HOLOGRAMS.remove(this.getName());
    }
    
    @Override
    public void enable() {
        synchronized (this.visibilityMutex) {
            super.enable();
            this.showAll();
            this.register();
        }
    }
    
    @Override
    public void disable(@NonNull final DisableCause cause) {
        if (cause == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        }
        synchronized (this.visibilityMutex) {
            this.unregister();
            this.hideAll();
            super.disable(cause);
        }
    }
    
    @Override
    public void setFacing(final float facing) {
        final float prev = this.facing;
        super.setFacing(facing);
        for (final HologramPage page : this.pages) {
            page.getLines().forEach(line -> {
                if (line.getFacing() == prev) {
                    line.setFacing(facing);
                }
                page.realignLines();
            });
        }
    }
    
    @Override
    public void setLocation(@NonNull final Location location) {
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        super.setLocation(location);
        this.teleportClickableEntitiesAll();
    }
    
    public int size() {
        return this.pages.size();
    }
    
    public void save() {
        if (!this.saveToFile) {
            return;
        }
        DExecutor.execute(() -> {
            try {
                this.lock.tryLock(250L, TimeUnit.MILLISECONDS);
                this.config.set("location", (Object)LocationUtils.asString(this.getLocation(), false));
                this.config.set("enabled", (Object)this.isEnabled());
                this.config.set("permission", (Object)((this.permission == null || this.permission.isEmpty()) ? null : this.permission));
                this.config.set("flags", (Object)(this.flags.isEmpty() ? null : this.flags.stream().map((Function<? super Object, ?>)Enum::name).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList())));
                this.config.set("display-range", (Object)this.displayRange);
                this.config.set("update-range", (Object)this.updateRange);
                this.config.set("update-interval", (Object)this.updateInterval);
                this.config.set("facing", (Object)this.facing);
                this.config.set("down-origin", (Object)this.downOrigin);
                this.config.set("pages", (Object)this.pages.stream().map((Function<? super Object, ?>)HologramPage::serializeToMap).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                this.config.saveData();
                this.config.reload();
            }
            catch (final InterruptedException ex) {}
            finally {
                this.lock.unlock();
            }
        });
    }
    
    public Hologram clone(@NonNull final String name, @NonNull final Location location, final boolean temp) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        final Hologram hologram = new Hologram(name, location.clone(), !temp);
        hologram.setDownOrigin(this.isDownOrigin());
        hologram.setPermission(this.getPermission());
        hologram.setFacing(this.getFacing());
        hologram.setDisplayRange(this.getDisplayRange());
        hologram.setUpdateRange(this.getUpdateRange());
        hologram.setUpdateInterval(this.getUpdateInterval());
        hologram.addFlags((EnumFlag[])this.getFlags().toArray(new EnumFlag[0]));
        hologram.setDefaultVisibleState(this.isDefaultVisibleState());
        hologram.showPlayers.addAll(this.showPlayers);
        hologram.hidePlayers.addAll(this.hidePlayers);
        for (int i = 0; i < this.size(); ++i) {
            final HologramPage page = this.getPage(i);
            final HologramPage clonePage = page.clone(hologram, i);
            if (hologram.pages.size() > i) {
                hologram.pages.set(i, clonePage);
            }
            else {
                hologram.pages.add(clonePage);
            }
        }
        return hologram;
    }
    
    public boolean onClick(@NonNull final Player player, final int entityId, @NonNull final ClickType clickType) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        }
        final HologramPage page = this.getPage(player);
        if (page == null || !page.hasEntity(entityId)) {
            return false;
        }
        final boolean eventNotCancelled = EventFactory.fireHologramClickEvent(player, this, page, clickType, entityId);
        if (eventNotCancelled) {
            if (!this.hasFlag(EnumFlag.DISABLE_ACTIONS)) {
                page.executeActions(player, clickType);
            }
            return true;
        }
        return false;
    }
    
    public void onQuit(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        this.hide(player);
        this.removeShowPlayer(player);
        this.removeHidePlayer(player);
        this.viewerPages.remove(player.getUniqueId());
    }
    
    public boolean isVisibleState() {
        return this.defaultVisibleState;
    }
    
    public void setHidePlayer(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        final UUID uniqueId = player.getUniqueId();
        if (!this.hidePlayers.contains(uniqueId)) {
            this.hidePlayers.add(player.getUniqueId());
        }
    }
    
    public void removeHidePlayer(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        final UUID uniqueId = player.getUniqueId();
        this.hidePlayers.remove(uniqueId);
    }
    
    public boolean isHideState(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.hidePlayers.contains(player.getUniqueId());
    }
    
    public void setShowPlayer(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        final UUID uniqueId = player.getUniqueId();
        if (!this.showPlayers.contains(uniqueId)) {
            this.showPlayers.add(player.getUniqueId());
        }
    }
    
    public void removeShowPlayer(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        final UUID uniqueId = player.getUniqueId();
        this.showPlayers.remove(uniqueId);
    }
    
    public boolean isShowState(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.showPlayers.contains(player.getUniqueId());
    }
    
    public boolean show(@NonNull final Player player, final int pageIndex) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        synchronized (this.visibilityMutex) {
            if (this.isDisabled() || this.isHideState(player) || (!this.isDefaultVisibleState() && !this.isShowState(player))) {
                return false;
            }
            final HologramPage page = this.getPage(pageIndex);
            if (page != null && page.size() > 0 && this.canShow(player) && this.isInDisplayRange(player)) {
                final HologramPage currentPage = this.getPage(player);
                if (currentPage != null) {
                    this.hidePageFrom(player, currentPage);
                }
                if (Version.after(8)) {
                    this.showPageTo(player, page, pageIndex);
                }
                else {
                    S.sync(() -> this.showPageTo(player, page, pageIndex), 0L);
                }
                return true;
            }
            return false;
        }
    }
    
    private void showPageTo(@NonNull final Player player, @NonNull final HologramPage page, final int pageIndex) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (page == null) {
            throw new NullPointerException("page is marked non-null but is null");
        }
        page.getLines().forEach(line -> line.show(player));
        this.viewerPages.put(player.getUniqueId(), pageIndex);
        this.viewers.add(player.getUniqueId());
        this.showClickableEntities(player);
    }
    
    public void showAll() {
        synchronized (this.visibilityMutex) {
            if (this.isEnabled()) {
                Bukkit.getOnlinePlayers().forEach(player -> this.show(player, this.getPlayerPage(player)));
            }
        }
    }
    
    public void update(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        this.update(false, player);
    }
    
    public void update(final boolean force, @NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        synchronized (this.visibilityMutex) {
            if (this.hasFlag(EnumFlag.DISABLE_UPDATING)) {
                return;
            }
            this.performUpdate(force, player);
        }
    }
    
    public void updateAll() {
        this.updateAll(false);
    }
    
    public void updateAll(final boolean force) {
        synchronized (this.visibilityMutex) {
            if (this.isEnabled() && !this.hasFlag(EnumFlag.DISABLE_UPDATING)) {
                this.getViewerPlayers().forEach(player -> this.performUpdate(force, player));
            }
        }
    }
    
    private void performUpdate(final boolean force, @NotNull final Player player) {
        if (!this.isVisible(player) || !this.isInUpdateRange(player) || this.isHideState(player)) {
            return;
        }
        final HologramPage page = this.getPage(player);
        if (page != null) {
            page.getLines().forEach(line -> line.update(force, player));
        }
    }
    
    public void updateAnimations(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        synchronized (this.visibilityMutex) {
            if (this.hasFlag(EnumFlag.DISABLE_ANIMATIONS)) {
                return;
            }
            this.performUpdateAnimations(player);
        }
    }
    
    public void updateAnimationsAll() {
        synchronized (this.visibilityMutex) {
            if (this.isEnabled() && !this.hasFlag(EnumFlag.DISABLE_ANIMATIONS)) {
                this.getViewerPlayers().forEach(this::performUpdateAnimations);
            }
        }
    }
    
    private void performUpdateAnimations(@NotNull final Player player) {
        if (!this.isVisible(player) || !this.isInUpdateRange(player) || this.isHideState(player)) {
            return;
        }
        final HologramPage page = this.getPage(player);
        if (page != null) {
            page.getLines().forEach(line -> line.updateAnimations(player));
        }
    }
    
    public void hide(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        synchronized (this.visibilityMutex) {
            if (this.isVisible(player)) {
                final HologramPage page = this.getPage(player);
                if (page != null) {
                    this.hidePageFrom(player, page);
                }
                this.viewers.remove(player.getUniqueId());
            }
        }
    }
    
    private void hidePageFrom(@NonNull final Player player, @NonNull final HologramPage page) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (page == null) {
            throw new NullPointerException("page is marked non-null but is null");
        }
        page.getLines().forEach(line -> line.hide(player));
        this.hideClickableEntities(player);
    }
    
    public void hideAll() {
        synchronized (this.visibilityMutex) {
            if (this.isEnabled()) {
                this.getViewerPlayers().forEach(this::hide);
            }
        }
    }
    
    public void showClickableEntities(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        final HologramPage page = this.getPage(player);
        if (page == null || (!page.isClickable() && !HologramClickEvent.isRegistered())) {
            return;
        }
        final NMS nms = NMS.getInstance();
        final int amount = (int)(page.getHeight() / 2.0) + 1;
        final Location location = this.getLocation().clone();
        location.setY((int)(location.getY() - (this.isDownOrigin() ? 0.0 : page.getHeight())) + 0.5);
        for (int i = 0; i < amount; ++i) {
            final int id = page.getClickableEntityId(i);
            nms.showFakeEntityArmorStand(player, location, id, true, false, true);
            location.add(0.0, 1.8, 0.0);
        }
    }
    
    public void showClickableEntitiesAll() {
        if (this.isEnabled()) {
            this.getViewerPlayers().forEach(this::showClickableEntities);
        }
    }
    
    public void hideClickableEntities(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        final HologramPage page = this.getPage(player);
        if (page == null) {
            return;
        }
        final NMS nms = NMS.getInstance();
        page.getClickableEntityIds().forEach(id -> nms.hideFakeEntities(player, id));
    }
    
    public void hideClickableEntitiesAll() {
        if (this.isEnabled()) {
            this.getViewerPlayers().forEach(this::hideClickableEntities);
        }
    }
    
    public void teleportClickableEntities(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        final HologramPage page = this.getPage(player);
        if (page == null || (!page.isClickable() && !HologramClickEvent.isRegistered())) {
            return;
        }
        final NMS nms = NMS.getInstance();
        final int amount = (int)(page.getHeight() / 2.0) + 1;
        final Location location = this.getLocation().clone();
        location.setY((int)(location.getY() - (this.isDownOrigin() ? 0.0 : page.getHeight())) + 0.5);
        for (int i = 0; i < amount; ++i) {
            final int id = page.getClickableEntityId(i);
            nms.teleportFakeEntity(player, location, id);
            location.add(0.0, 1.8, 0.0);
        }
    }
    
    public void teleportClickableEntitiesAll() {
        if (this.isEnabled()) {
            this.getViewerPlayers().forEach(this::teleportClickableEntities);
        }
    }
    
    public boolean isInDisplayRange(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.isInRange(player, this.displayRange);
    }
    
    public boolean isInUpdateRange(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.isInRange(player, this.updateRange);
    }
    
    private boolean isInRange(@NonNull final Player player, final double range) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        try {
            if (player.getWorld().equals((Object)this.location.getWorld())) {
                return player.getLocation().distanceSquared(this.location) <= range * range;
            }
        }
        catch (final Exception ex) {}
        return false;
    }
    
    public void setDownOrigin(final boolean downOrigin) {
        this.downOrigin = downOrigin;
        this.hideClickableEntitiesAll();
        this.showClickableEntitiesAll();
    }
    
    public int getPlayerPage(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.viewerPages.getOrDefault(player.getUniqueId(), 0);
    }
    
    public Set<Player> getViewerPlayers(final int pageIndex) {
        final Set<Player> players = new HashSet<Player>();
        this.viewerPages.forEach((uuid, integer) -> {
            if (integer == pageIndex) {
                players.add(Bukkit.getPlayer(uuid));
            }
            return;
        });
        return players;
    }
    
    public void realignLines() {
        for (final HologramPage page : this.pages) {
            page.realignLines();
        }
    }
    
    public HologramPage addPage() {
        final HologramPage page = new HologramPage(this, this.pages.size());
        this.pages.add(page);
        return page;
    }
    
    public HologramPage insertPage(final int index) {
        if (index < 0 || index > this.size()) {
            return null;
        }
        final HologramPage page = new HologramPage(this, index);
        this.pages.add(index, page);
        this.pages.stream().skip(index).forEach(p -> p.setIndex(p.getIndex() + 1));
        this.viewerPages.replaceAll((uuid, integer) -> {
            if (integer > index) {
                return Integer.valueOf(integer + 1);
            }
            else {
                return integer;
            }
        });
        return page;
    }
    
    public HologramPage getPage(final int index) {
        if (index < 0 || index >= this.size()) {
            return null;
        }
        return this.pages.get(index);
    }
    
    public HologramPage getPage(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (this.isVisible(player)) {
            return this.getPage(this.getPlayerPage(player));
        }
        return null;
    }
    
    public HologramPage removePage(final int index) {
        if (index < 0 || index >= this.size()) {
            return null;
        }
        final HologramPage page = this.pages.remove(index);
        page.getLines().forEach(rec$ -> ((HologramLine)rec$).hide(new Player[0]));
        for (int i = 0; i < this.pages.size(); ++i) {
            this.pages.get(i).setIndex(i);
        }
        if (this.pages.isNotEmpty()) {
            for (final Map.Entry<UUID, Integer> entry : this.viewerPages.entrySet()) {
                final UUID uuid = entry.getKey();
                final int currentPage = this.viewerPages.get(uuid);
                if (currentPage == index) {
                    this.show(Bukkit.getPlayer(uuid), 0);
                }
                else {
                    if (currentPage <= index) {
                        continue;
                    }
                    this.viewerPages.put(uuid, currentPage - 1);
                }
            }
        }
        return page;
    }
    
    public boolean swapPages(final int index1, final int index2) {
        if (index1 == index2 || index1 < 0 || index1 >= this.size() || index2 < 0 || index2 >= this.size()) {
            return false;
        }
        Collections.swap(this.pages, index1, index2);
        final HologramPage page1 = this.getPage(index1);
        final HologramPage page2 = this.getPage(index2);
        final int i = page1.getIndex();
        page1.setIndex(page2.getIndex());
        page2.setIndex(i);
        final Set<Player> viewers1 = this.getViewerPlayers(index1);
        final Set<Player> viewers2 = this.getViewerPlayers(index2);
        viewers1.forEach(player -> this.show(player, index2));
        viewers2.forEach(player -> this.show(player, index1));
        return true;
    }
    
    @Generated
    public Lock getLock() {
        return this.lock;
    }
    
    @Generated
    public Object getVisibilityMutex() {
        return this.visibilityMutex;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public boolean isSaveToFile() {
        return this.saveToFile;
    }
    
    @Generated
    public FileConfig getConfig() {
        return this.config;
    }
    
    @Generated
    public Map<UUID, Integer> getViewerPages() {
        return this.viewerPages;
    }
    
    @Generated
    public Set<UUID> getHidePlayers() {
        return this.hidePlayers;
    }
    
    @Generated
    public Set<UUID> getShowPlayers() {
        return this.showPlayers;
    }
    
    @Generated
    public boolean isDefaultVisibleState() {
        return this.defaultVisibleState;
    }
    
    @Generated
    public DList<HologramPage> getPages() {
        return this.pages;
    }
    
    @Generated
    public boolean isDownOrigin() {
        return this.downOrigin;
    }
    
    @Generated
    public boolean isAlwaysFacePlayer() {
        return this.alwaysFacePlayer;
    }
    
    @Generated
    public AtomicInteger getTickCounter() {
        return this.tickCounter;
    }
    
    @Generated
    public void setSaveToFile(final boolean saveToFile) {
        this.saveToFile = saveToFile;
    }
    
    @Generated
    public void setDefaultVisibleState(final boolean defaultVisibleState) {
        this.defaultVisibleState = defaultVisibleState;
    }
    
    @Generated
    public void setAlwaysFacePlayer(final boolean alwaysFacePlayer) {
        this.alwaysFacePlayer = alwaysFacePlayer;
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
        CACHED_HOLOGRAMS = new ConcurrentHashMap<String, Hologram>();
    }
}
