// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms;

import java.util.Collection;
import java.util.List;
import eu.decentsoftware.holograms.api.utils.exception.LocationParseException;
import java.util.HashSet;
import eu.decentsoftware.holograms.api.utils.Log;
import eu.decentsoftware.holograms.api.utils.file.FileUtils;
import java.io.File;
import eu.decentsoftware.holograms.api.Settings;
import eu.decentsoftware.holograms.api.actions.ClickType;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import lombok.NonNull;
import java.util.Iterator;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.UUID;
import java.util.Map;
import eu.decentsoftware.holograms.api.DecentHolograms;
import eu.decentsoftware.holograms.api.utils.tick.Ticked;

public class HologramManager extends Ticked
{
    private final DecentHolograms decentHolograms;
    private final Map<String, Hologram> hologramMap;
    private final Map<UUID, Long> clickCooldowns;
    private final Set<HologramLine> temporaryLines;
    private final Map<String, Set<String>> toLoad;
    
    public HologramManager(final DecentHolograms decentHolograms) {
        super(20L);
        this.hologramMap = new ConcurrentHashMap<String, Hologram>();
        this.clickCooldowns = new ConcurrentHashMap<UUID, Long>();
        this.temporaryLines = (Set<HologramLine>)ConcurrentHashMap.newKeySet();
        this.toLoad = new ConcurrentHashMap<String, Set<String>>();
        this.decentHolograms = decentHolograms;
        this.register();
        S.async(this::reload);
    }
    
    @Override
    public synchronized void tick() {
        this.updateVisibility();
    }
    
    private void updateVisibility() {
        for (final Hologram hologram : Hologram.getCachedHolograms()) {
            this.updateVisibility(hologram);
        }
    }
    
    public void updateVisibility(@NonNull final Hologram hologram) {
        if (hologram == null) {
            throw new NullPointerException("hologram is marked non-null but is null");
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.updateVisibility(player, hologram);
        }
    }
    
    public void updateVisibility(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        for (final Hologram hologram : Hologram.getCachedHolograms()) {
            this.updateVisibility(player, hologram);
        }
    }
    
    public void updateVisibility(@NonNull final Player player, @NonNull final Hologram hologram) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (hologram == null) {
            throw new NullPointerException("hologram is marked non-null but is null");
        }
        if (hologram.isDisabled()) {
            return;
        }
        if (hologram.isHideState(player) || (!hologram.isDefaultVisibleState() && !hologram.isShowState(player))) {
            if (hologram.isVisible(player)) {
                hologram.hide(player);
            }
            return;
        }
        if (!hologram.isVisible(player) && hologram.canShow(player) && hologram.isInDisplayRange(player)) {
            hologram.show(player, hologram.getPlayerPage(player));
        }
        else if (hologram.isVisible(player) && (!hologram.canShow(player) || !hologram.isInDisplayRange(player))) {
            hologram.hide(player);
        }
    }
    
    public HologramLine spawnTemporaryHologramLine(@NonNull final Location location, final String content, final long duration) {
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        final HologramLine line = new HologramLine(null, location, content);
        this.temporaryLines.add(line);
        line.show(new Player[0]);
        S.async(() -> {
            line.destroy();
            this.temporaryLines.remove(line);
            return;
        }, duration);
        return line;
    }
    
    public boolean onClick(@NonNull final Player player, final int entityId, @NonNull final ClickType clickType) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        }
        final UUID uid = player.getUniqueId();
        if (this.clickCooldowns.containsKey(uid) && System.currentTimeMillis() - this.clickCooldowns.get(uid) < Settings.CLICK_COOLDOWN * 50L) {
            return false;
        }
        for (final Hologram hologram : Hologram.getCachedHolograms()) {
            if (!hologram.isVisible(player)) {
                continue;
            }
            if (!hologram.getLocation().getWorld().equals((Object)player.getLocation().getWorld())) {
                continue;
            }
            final double dx = hologram.getLocation().getX() - player.getLocation().getX();
            final double dz = hologram.getLocation().getZ() - player.getLocation().getZ();
            if (dx > 5.0 || dx < -5.0 || dz > 5.0) {
                continue;
            }
            if (dz < -5.0) {
                continue;
            }
            if (hologram.onClick(player, entityId, clickType)) {
                this.clickCooldowns.put(uid, System.currentTimeMillis());
                return true;
            }
        }
        return false;
    }
    
    public void onQuit(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        Hologram.getCachedHolograms().forEach(hologram -> hologram.onQuit(player));
        this.clickCooldowns.remove(player.getUniqueId());
    }
    
    public synchronized void reload() {
        this.destroy();
        this.loadHolograms();
        S.async(this::updateVisibility);
    }
    
    private void loadHolograms() {
        this.hologramMap.clear();
        this.toLoad.clear();
        final File folder = new File(this.decentHolograms.getDataFolder(), "holograms");
        final List<File> files = FileUtils.getFilesFromTree(folder, "[a-zA-Z0-9_-]+\\.yml", true);
        if (files.isEmpty()) {
            return;
        }
        int counter = 0;
        Log.info("Loading holograms... ");
        for (final File file : files) {
            final String filePath = FileUtils.getRelativePath(file, folder);
            try {
                this.registerHologram(Hologram.fromFile(filePath));
                ++counter;
            }
            catch (final LocationParseException e) {
                final String worldName = e.getWorldName();
                if (!this.toLoad.containsKey(worldName)) {
                    this.toLoad.put(worldName, new HashSet<String>());
                }
                this.toLoad.get(worldName).add(filePath);
                ++counter;
            }
            catch (final Exception e2) {
                Log.warn("Failed to load hologram from file '%s'!", e2, filePath);
            }
        }
        Log.info("Loaded %d holograms!", counter);
    }
    
    public synchronized void destroy() {
        for (final Hologram hologram : this.getHolograms()) {
            hologram.destroy();
        }
        this.hologramMap.clear();
        for (final HologramLine line : this.temporaryLines) {
            line.destroy();
        }
        this.temporaryLines.clear();
        this.clickCooldowns.clear();
    }
    
    public void showAll(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        for (final Hologram hologram : this.getHolograms()) {
            hologram.show(player, hologram.getPlayerPage(player));
        }
        for (final HologramLine line : this.temporaryLines) {
            line.show(player);
        }
    }
    
    public void hideAll(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        for (final Hologram hologram : this.getHolograms()) {
            hologram.hide(player);
        }
        for (final HologramLine line : this.temporaryLines) {
            line.hide(player);
        }
    }
    
    public boolean containsHologram(@NonNull final String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        return this.hologramMap.containsKey(name);
    }
    
    public void registerHologram(@NonNull final Hologram hologram) {
        if (hologram == null) {
            throw new NullPointerException("hologram is marked non-null but is null");
        }
        this.hologramMap.put(hologram.getName(), hologram);
    }
    
    public Hologram getHologram(@NonNull final String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        return this.hologramMap.get(name);
    }
    
    public Hologram removeHologram(@NonNull final String name) {
        if (name == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        return this.hologramMap.remove(name);
    }
    
    public Set<String> getHologramNames() {
        return this.hologramMap.keySet();
    }
    
    @NonNull
    public Collection<Hologram> getHolograms() {
        return this.hologramMap.values();
    }
    
    @NonNull
    public Map<String, Set<String>> getToLoad() {
        return this.toLoad;
    }
}
