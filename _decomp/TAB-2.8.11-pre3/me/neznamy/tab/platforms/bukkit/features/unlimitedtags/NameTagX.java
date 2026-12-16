// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features.unlimitedtags;

import me.neznamy.tab.shared.cpu.TabFeature;
import com.google.common.collect.Lists;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.shared.Property;
import me.neznamy.tab.api.ArmorStand;
import me.neznamy.tab.api.ArmorStandManager;
import java.util.HashSet;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.event.HandlerList;
import java.util.Iterator;
import org.bukkit.entity.EntityType;
import me.neznamy.tab.shared.cpu.UsageType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.neznamy.tab.shared.features.interfaces.Feature;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;
import java.util.Set;
import me.neznamy.tab.api.TabPlayer;
import java.util.Map;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import me.neznamy.tab.shared.features.interfaces.RespawnEventListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;
import me.neznamy.tab.shared.features.NameTag;

public class NameTagX extends NameTag implements Loadable, JoinEventListener, QuitEventListener, WorldChangeListener, RespawnEventListener
{
    private final int ENTITY_TRACKING_RANGE = 48;
    private JavaPlugin plugin;
    public boolean markerFor18x;
    public boolean disableOnBoats;
    private float spaceBetweenLines;
    public List<String> dynamicLines;
    public Map<String, Object> staticLines;
    private int idCounter;
    public Map<Integer, TabPlayer> entityIdMap;
    public Map<Integer, Set<Integer>> vehicles;
    private EventListener eventListener;
    
    public NameTagX(final JavaPlugin plugin, final NMSStorage nms, final TAB tab) {
        super(tab);
        this.dynamicLines = Arrays.asList("belowname", "nametag", "abovename");
        this.staticLines = new ConcurrentHashMap<String, Object>();
        this.idCounter = 2000000000;
        this.entityIdMap = new ConcurrentHashMap<Integer, TabPlayer>();
        this.vehicles = new ConcurrentHashMap<Integer, Set<Integer>>();
        this.plugin = plugin;
        this.markerFor18x = tab.getConfiguration().config.getBoolean("unlimited-nametag-prefix-suffix-mode.use-marker-tag-for-1-8-x-clients", false);
        this.disableOnBoats = tab.getConfiguration().config.getBoolean("unlimited-nametag-prefix-suffix-mode.disable-on-boats", true);
        this.spaceBetweenLines = Float.parseFloat(tab.getConfiguration().getSecretOption("ntx-space", 0.22).toString());
        if (tab.getConfiguration().premiumconfig != null) {
            final List<String> realList = tab.getConfiguration().premiumconfig.getStringList("unlimited-nametag-mode-dynamic-lines", Arrays.asList("abovename", "nametag", "belowname", "another"));
            (this.dynamicLines = new ArrayList<String>()).addAll(realList);
            Collections.reverse(this.dynamicLines);
            this.staticLines = tab.getConfiguration().premiumconfig.getConfigurationSection("unlimited-nametag-mode-static-lines");
        }
        this.refreshUsedPlaceholders();
        this.eventListener = new EventListener(this);
        tab.getFeatureManager().registerFeature("nametagx-packet", new PacketListener(this, nms, tab));
    }
    
    @Override
    public void load() {
        Bukkit.getPluginManager().registerEvents((Listener)this.eventListener, (Plugin)this.plugin);
        for (final TabPlayer all : this.tab.getPlayers()) {
            this.entityIdMap.put(((Player)all.getPlayer()).getEntityId(), all);
            all.setTeamName(this.sorting.getTeamName(all));
            this.updateProperties(all);
            this.loadArmorStands(all);
            if (this.isDisabledWorld(all.getWorldName())) {
                continue;
            }
            all.registerTeam();
            this.loadPassengers(all);
            for (final TabPlayer worldPlayer : this.tab.getPlayers()) {
                if (all != worldPlayer && ((Player)worldPlayer.getPlayer()).getWorld() == ((Player)all.getPlayer()).getWorld() && this.getDistance(worldPlayer, all) <= 48.0) {
                    all.getArmorStandManager().spawn(worldPlayer);
                }
            }
        }
        this.startRefreshingTasks();
        this.tab.getCPUManager().startRepeatingMeasuredTask(500, "refreshing nametag visibility", this.getFeatureType(), UsageType.REFRESHING_NAMETAG_VISIBILITY, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer p : NameTagX.this.tab.getPlayers()) {
                    if (p.isLoaded()) {
                        if (NameTagX.this.isDisabledWorld(p.getWorldName())) {
                            continue;
                        }
                        p.getArmorStandManager().updateVisibility();
                        if (!NameTagX.this.disableOnBoats) {
                            continue;
                        }
                        final boolean onBoat = ((Player)p.getPlayer()).getVehicle() != null && ((Player)p.getPlayer()).getVehicle().getType() == EntityType.BOAT;
                        if (p.isOnBoat() == onBoat) {
                            continue;
                        }
                        p.setOnBoat(onBoat);
                        p.updateTeamData();
                    }
                }
            }
        });
    }
    
    @Override
    public void unload() {
        HandlerList.unregisterAll((Listener)this.eventListener);
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (!this.isDisabledWorld(p.getWorldName())) {
                p.unregisterTeam();
            }
            p.getArmorStandManager().destroy();
        }
        this.entityIdMap.clear();
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        this.entityIdMap.put(((Player)connectedPlayer.getPlayer()).getEntityId(), connectedPlayer);
        connectedPlayer.setTeamName(this.sorting.getTeamName(connectedPlayer));
        this.updateProperties(connectedPlayer);
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (!all.isLoaded()) {
                continue;
            }
            if (all == connectedPlayer) {
                continue;
            }
            if (this.isDisabledWorld(all.getWorldName())) {
                continue;
            }
            all.registerTeam(connectedPlayer);
        }
        this.loadArmorStands(connectedPlayer);
        if (this.isDisabledWorld(connectedPlayer.getWorldName())) {
            return;
        }
        connectedPlayer.registerTeam();
        this.loadPassengers(connectedPlayer);
        for (final TabPlayer viewer : this.tab.getPlayers()) {
            if (connectedPlayer == viewer) {
                continue;
            }
            if (((Player)viewer.getPlayer()).getWorld() != ((Player)connectedPlayer.getPlayer()).getWorld()) {
                continue;
            }
            if (this.getDistance(viewer, connectedPlayer) > 48.0) {
                continue;
            }
            connectedPlayer.getArmorStandManager().spawn(viewer);
            viewer.getArmorStandManager().spawn(connectedPlayer);
        }
    }
    
    private double getDistance(final TabPlayer player1, final TabPlayer player2) {
        final Location loc1 = ((Player)player1.getPlayer()).getLocation();
        final Location loc2 = ((Player)player2.getPlayer()).getLocation();
        return Math.sqrt(Math.pow(loc1.getX() - loc2.getX(), 2.0) + Math.pow(loc1.getZ() - loc2.getZ(), 2.0));
    }
    
    private void loadPassengers(final TabPlayer p) {
        if (((Entity)p.getPlayer()).getVehicle() == null) {
            return;
        }
        final Entity vehicle = ((Entity)p.getPlayer()).getVehicle();
        final Set<Integer> list = new HashSet<Integer>();
        for (final Entity e : this.getPassengers(vehicle)) {
            list.add(e.getEntityId());
        }
        this.vehicles.put(vehicle.getEntityId(), list);
    }
    
    @Override
    public void onQuit(final TabPlayer disconnectedPlayer) {
        if (!this.isDisabledWorld(disconnectedPlayer.getWorldName())) {
            disconnectedPlayer.unregisterTeam();
        }
        this.invisiblePlayers.remove(disconnectedPlayer.getName());
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all.getArmorStandManager() != null) {
                all.getArmorStandManager().unregisterPlayer(disconnectedPlayer);
            }
        }
        disconnectedPlayer.getArmorStandManager().destroy();
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all == disconnectedPlayer) {
                continue;
            }
            all.showNametag(disconnectedPlayer.getUniqueId());
        }
        this.entityIdMap.remove(((Player)disconnectedPlayer.getPlayer()).getEntityId());
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        if (!p.isLoaded()) {
            return;
        }
        this.updateProperties(p);
        if (this.isDisabledWorld(p.getWorldName()) && !this.isDisabledWorld(this.disabledWorlds, from)) {
            p.unregisterTeam();
        }
        else if (!this.isDisabledWorld(p.getWorldName()) && this.isDisabledWorld(this.disabledWorlds, from)) {
            p.registerTeam();
        }
        else {
            p.updateTeam();
            p.getArmorStandManager().refresh();
            this.fixArmorStandHeights(p);
        }
    }
    
    public void loadArmorStands(final TabPlayer pl) {
        pl.setArmorStandManager(new ArmorStandManager());
        pl.setProperty("nametag", pl.getProperty("tagprefix").getCurrentRawValue() + pl.getProperty("customtagname").getCurrentRawValue() + pl.getProperty("tagsuffix").getCurrentRawValue());
        double height = -this.spaceBetweenLines;
        for (final String line : this.dynamicLines) {
            final Property p = pl.getProperty(line);
            if (p.getCurrentRawValue().length() == 0) {
                continue;
            }
            pl.getArmorStandManager().addArmorStand(line, new BukkitArmorStand(this.idCounter++, pl, p, height += this.spaceBetweenLines, false));
        }
        for (final Map.Entry<String, Object> line2 : this.staticLines.entrySet()) {
            final Property p = pl.getProperty(line2.getKey());
            if (p.getCurrentRawValue().length() == 0) {
                continue;
            }
            pl.getArmorStandManager().addArmorStand(line2.getKey(), new BukkitArmorStand(this.idCounter++, pl, p, Double.parseDouble(line2.getValue() + ""), true));
        }
        this.fixArmorStandHeights(pl);
    }
    
    public void fixArmorStandHeights(final TabPlayer p) {
        p.getArmorStandManager().refresh();
        double currentY = -this.spaceBetweenLines;
        for (final ArmorStand as : p.getArmorStandManager().getArmorStands()) {
            if (as.hasStaticOffset()) {
                continue;
            }
            if (as.getProperty().get().length() == 0) {
                continue;
            }
            currentY += this.spaceBetweenLines;
            as.setOffset(currentY);
        }
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (this.isDisabledWorld(refreshed.getWorldName())) {
            return;
        }
        boolean refresh;
        if (force) {
            this.updateProperties(refreshed);
            refresh = true;
        }
        else {
            final boolean prefix = refreshed.getProperty("tagprefix").update();
            final boolean suffix = refreshed.getProperty("tagsuffix").update();
            refresh = (prefix || suffix);
        }
        if (refresh) {
            refreshed.updateTeam();
        }
        if (force) {
            refreshed.getArmorStandManager().destroy();
            this.loadArmorStands(refreshed);
            if (((Entity)refreshed.getPlayer()).getVehicle() != null) {
                final Entity vehicle = ((Entity)refreshed.getPlayer()).getVehicle();
                final Set<Integer> list = new HashSet<Integer>();
                for (final Entity e : this.getPassengers(vehicle)) {
                    list.add(e.getEntityId());
                }
                this.vehicles.put(vehicle.getEntityId(), list);
            }
            for (final TabPlayer viewer : this.tab.getPlayers()) {
                if (viewer == refreshed) {
                    continue;
                }
                if (!viewer.getWorldName().equals(refreshed.getWorldName())) {
                    continue;
                }
                refreshed.getArmorStandManager().spawn(viewer);
            }
        }
        else {
            boolean fix = false;
            for (final ArmorStand as : refreshed.getArmorStandManager().getArmorStands()) {
                if (as.getProperty().update()) {
                    as.refresh();
                    fix = true;
                }
            }
            if (fix) {
                this.fixArmorStandHeights(refreshed);
            }
        }
    }
    
    private void updateProperties(final TabPlayer p) {
        p.loadPropertyFromConfig("tagprefix");
        p.loadPropertyFromConfig("customtagname", p.getName());
        p.loadPropertyFromConfig("tagsuffix");
        p.setProperty("nametag", p.getProperty("tagprefix").getCurrentRawValue() + p.getProperty("customtagname").getCurrentRawValue() + p.getProperty("tagsuffix").getCurrentRawValue());
        for (final String property : this.dynamicLines) {
            if (!property.equals("nametag")) {
                p.loadPropertyFromConfig(property);
            }
        }
        for (final String property : this.staticLines.keySet()) {
            if (!property.equals("nametag")) {
                p.loadPropertyFromConfig(property);
            }
        }
    }
    
    public List<Entity> getPassengers(final Entity vehicle) {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 11) {
            return vehicle.getPassengers();
        }
        if (vehicle.getPassenger() != null) {
            return Lists.newArrayList((Object[])new Entity[] { vehicle.getPassenger() });
        }
        return new ArrayList<Entity>();
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = this.tab.getConfiguration().config.getUsedPlaceholderIdentifiersRecursive("tagprefix", "customtagname", "tagsuffix");
        for (final String line : this.dynamicLines) {
            this.usedPlaceholders.addAll(this.tab.getConfiguration().config.getUsedPlaceholderIdentifiersRecursive(line));
        }
        for (final String line : this.staticLines.keySet()) {
            this.usedPlaceholders.addAll(this.tab.getConfiguration().config.getUsedPlaceholderIdentifiersRecursive(line));
        }
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.NAMETAGX;
    }
    
    @Override
    public void onRespawn(final TabPlayer respawned) {
        if (this.isDisabledWorld(respawned.getWorldName())) {
            return;
        }
        respawned.getArmorStandManager().teleport();
    }
}
