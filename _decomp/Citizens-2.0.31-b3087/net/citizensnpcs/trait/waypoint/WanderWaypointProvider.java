// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint;

import com.google.common.collect.ForwardingList;
import net.citizensnpcs.api.ai.GoalController;
import net.citizensnpcs.api.ai.Goal;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import net.citizensnpcs.util.Util;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import java.util.Collection;
import com.google.common.collect.Lists;
import java.util.List;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.ai.goals.WanderGoal;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import java.util.function.Function;
import clib.phtree.PhTreeSolid;
import com.google.common.base.Supplier;

public class WanderWaypointProvider implements WaypointProvider, Supplier<PhTreeSolid<Boolean>>, Function<NPC, Location>
{
    private WanderGoal currentGoal;
    @Persist
    public int delay;
    private NPC npc;
    @Persist
    public boolean pathfind;
    private boolean paused;
    @Persist
    private final List<Location> regionCentres;
    private PhTreeSolid<Boolean> tree;
    @Persist
    private String worldguardRegion;
    private Object worldguardRegionCache;
    @Persist
    public int xrange;
    @Persist
    public int yrange;
    private static final int DEFAULT_XRANGE = 25;
    private static final int DEFAULT_YRANGE = 3;
    
    public WanderWaypointProvider() {
        this.delay = -1;
        this.pathfind = true;
        this.regionCentres = Lists.newArrayList();
        this.tree = (PhTreeSolid<Boolean>)PhTreeSolid.create(3);
        this.xrange = 25;
        this.yrange = 3;
    }
    
    public void addRegionCentre(final Location centre) {
        this.regionCentres.add(centre);
        this.recalculateTree();
    }
    
    public void addRegionCentres(final Collection<Location> centre) {
        this.regionCentres.addAll(centre);
        this.recalculateTree();
    }
    
    public Location apply(final NPC npc) {
        return MinecraftBlockExaminer.findValidLocation(npc.getStoredLocation(), this.xrange, this.yrange, this.currentGoal.blockFilter());
    }
    
    @Override
    public WaypointEditor createEditor(final CommandSender sender, final CommandContext args) {
        return new WaypointEditor() {
            boolean editingRegions = false;
            EntityMarkers<Location> markers = new EntityMarkers<Location>();
            
            @Override
            public void begin() {
                Messaging.sendTr(sender, "citizens.editors.waypoints.wander.begin", WanderWaypointProvider.this.pathfind ? "<green>" : "<red>");
                WanderWaypointProvider.this.setPaused(true);
            }
            
            @Override
            public void end() {
                Messaging.sendTr(sender, "citizens.editors.waypoints.wander.end", new Object[0]);
                this.editingRegions = false;
                WanderWaypointProvider.this.setPaused(false);
                this.markers.destroyMarkers();
            }
            
            private String formatLoc(final Location location) {
                return String.format("[[%d]], [[%d]], [[%d]]", location.getBlockX(), location.getBlockY(), location.getBlockZ());
            }
            
            @EventHandler(ignoreCancelled = true)
            public void onPlayerChat(final AsyncPlayerChatEvent event) {
                if (!event.getPlayer().equals(sender)) {
                    return;
                }
                final String message = event.getMessage().toLowerCase();
                if (message.startsWith("xrange") || message.startsWith("yrange")) {
                    event.setCancelled(true);
                    int range = 0;
                    try {
                        range = Integer.parseInt(message.split(" ", 2)[1]);
                        if (range <= 0) {
                            range = 0;
                        }
                        if (message.startsWith("xrange")) {
                            WanderWaypointProvider.this.xrange = range;
                        }
                        else {
                            WanderWaypointProvider.this.yrange = range;
                        }
                        if (WanderWaypointProvider.this.currentGoal != null) {
                            WanderWaypointProvider.this.currentGoal.setXYRange(WanderWaypointProvider.this.xrange, WanderWaypointProvider.this.yrange);
                        }
                        WanderWaypointProvider.this.recalculateTree();
                    }
                    catch (final Exception ex) {}
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                        final Object val$sender = sender;
                        Messaging.sendTr(sender, "citizens.editors.waypoints.wander.range-set", WanderWaypointProvider.this.xrange, WanderWaypointProvider.this.yrange);
                    });
                }
                else if (message.startsWith("regions")) {
                    event.setCancelled(true);
                    this.editingRegions = !this.editingRegions;
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                        final Object val$sender2 = sender;
                        if (this.editingRegions) {
                            WanderWaypointProvider.this.regionCentres.iterator();
                            final Iterator iterator;
                            while (iterator.hasNext()) {
                                final Location regionCentre = iterator.next();
                                final Entity entity = this.markers.createMarker(regionCentre, regionCentre);
                                entity.setMetadata("wandermarker", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)regionCentre));
                            }
                            Messaging.sendTr(sender, "citizens.editors.waypoints.wander.editing-regions", new Object[0]);
                        }
                        else {
                            this.markers.destroyMarkers();
                            Messaging.sendTr(sender, "citizens.editors.waypoints.wander.editing-regions-stop", new Object[0]);
                        }
                    });
                }
                else if (message.startsWith("delay")) {
                    event.setCancelled(true);
                    WanderWaypointProvider.this.delay = Util.parseTicks(message.split(" ")[1]);
                    if (WanderWaypointProvider.this.currentGoal != null) {
                        WanderWaypointProvider.this.currentGoal.setDelay(WanderWaypointProvider.this.delay);
                    }
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                        final Object val$sender3 = sender;
                        Messaging.sendTr(sender, "citizens.editors.waypoints.wander.delay-set", WanderWaypointProvider.this.delay);
                    });
                }
                else if (message.startsWith("worldguardregion")) {
                    event.setCancelled(true);
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                        final Object val$sender4 = sender;
                        Object region = null;
                        final String regionId = message.replace("worldguardregion ", "");
                        try {
                            final RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(WanderWaypointProvider.this.npc.getStoredLocation().getWorld()));
                            region = manager.getRegion(regionId);
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                        if (region == null) {
                            Messaging.sendErrorTr(sender, "citizens.editors.waypoints.wander.worldguard-region-not-found", new Object[0]);
                        }
                        else {
                            WanderWaypointProvider.this.worldguardRegion = regionId;
                            if (WanderWaypointProvider.this.currentGoal != null) {
                                WanderWaypointProvider.this.currentGoal.setWorldGuardRegion(region);
                            }
                            Messaging.sendErrorTr(sender, "citizens.editors.waypoints.wander.worldguard-region-set", regionId);
                        }
                    });
                }
                else if (message.startsWith("pathfind")) {
                    event.setCancelled(true);
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                        WanderWaypointProvider.this.pathfind = !WanderWaypointProvider.this.pathfind;
                        if (WanderWaypointProvider.this.currentGoal != null) {
                            WanderWaypointProvider.this.currentGoal.setPathfind(WanderWaypointProvider.this.pathfind);
                        }
                        this.begin();
                    });
                }
            }
            
            @EventHandler(ignoreCancelled = true)
            public void onPlayerInteract(final PlayerInteractEvent event) {
                if (!event.getPlayer().equals(sender) || event.getAction() == Action.PHYSICAL || !WanderWaypointProvider.this.npc.isSpawned() || !this.editingRegions || event.getPlayer().getWorld() != WanderWaypointProvider.this.npc.getEntity().getWorld() || Util.isOffHand(event)) {
                    return;
                }
                if (event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.LEFT_CLICK_AIR) {
                    if (event.getClickedBlock() == null) {
                        return;
                    }
                    event.setCancelled(true);
                    final Location at = event.getClickedBlock().getLocation().add(0.0, 1.0, 0.0);
                    if (!WanderWaypointProvider.this.regionCentres.contains(at)) {
                        WanderWaypointProvider.this.regionCentres.add(at);
                        final Entity entity = this.markers.createMarker(at, at);
                        entity.setMetadata("wandermarker", (MetadataValue)new FixedMetadataValue(CitizensAPI.getPlugin(), (Object)at));
                        Messaging.sendTr(sender, "citizens.editors.waypoints.wander.added-region", this.formatLoc(at), WanderWaypointProvider.this.regionCentres.size());
                        WanderWaypointProvider.this.recalculateTree();
                    }
                }
            }
            
            @EventHandler(ignoreCancelled = true)
            public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
                if (!sender.equals(event.getPlayer()) || !this.editingRegions || Util.isOffHand(event)) {
                    return;
                }
                if (!event.getRightClicked().hasMetadata("wandermarker")) {
                    return;
                }
                WanderWaypointProvider.this.regionCentres.remove(event.getRightClicked().getMetadata("wandermarker").get(0).value());
                this.markers.removeMarker((Location)event.getRightClicked().getMetadata("wandermarker").get(0).value());
                Messaging.sendTr(sender, "citizens.editors.waypoints.wander.removed-region", this.formatLoc((Location)event.getRightClicked().getMetadata("wandermarker").get(0).value()), WanderWaypointProvider.this.regionCentres.size());
                WanderWaypointProvider.this.recalculateTree();
            }
        };
    }
    
    public PhTreeSolid<Boolean> get() {
        return this.regionCentres.isEmpty() ? null : this.tree;
    }
    
    public List<Location> getRegionCentres() {
        return (List<Location>)new RecalculateList();
    }
    
    public Object getWorldGuardRegion() {
        if (this.worldguardRegion == null) {
            return null;
        }
        if (this.worldguardRegionCache != null) {
            return this.worldguardRegionCache;
        }
        try {
            final RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(this.npc.getStoredLocation().getWorld()));
            return this.worldguardRegionCache = manager.getRegion(this.worldguardRegion);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean isPaused() {
        return this.paused;
    }
    
    public void load(final DataKey key) {
        this.recalculateTree();
    }
    
    @Override
    public void onRemove() {
        this.npc.getDefaultGoalController().removeGoal(this.currentGoal);
    }
    
    @Override
    public void onSpawn(final NPC npc) {
        this.npc = npc;
        if (this.currentGoal == null) {
            this.currentGoal = WanderGoal.builder(npc).xrange(this.xrange).yrange(this.yrange).fallback(this).tree((Supplier<PhTreeSolid<Boolean>>)this).delay(this.delay).worldguardRegion(this.getWorldGuardRegion()).build();
            if (this.paused) {
                this.currentGoal.pause();
            }
        }
        final Iterator<GoalController.GoalEntry> itr = npc.getDefaultGoalController().iterator();
        while (itr.hasNext()) {
            if (itr.next() instanceof WanderGoal) {
                itr.remove();
            }
        }
        npc.getDefaultGoalController().addGoal(this.currentGoal, 1);
    }
    
    private void recalculateTree() {
        this.tree.clear();
        this.tree = (PhTreeSolid<Boolean>)PhTreeSolid.create(3);
        for (final Location loc : this.regionCentres) {
            final long[] lower = { loc.getBlockX() - this.xrange, loc.getBlockY() - this.yrange, loc.getBlockZ() - this.xrange };
            final long[] upper = { loc.getBlockX() + this.xrange, loc.getBlockY() + this.yrange, loc.getBlockZ() + this.xrange };
            this.tree.put(lower, upper, (Object)true);
        }
    }
    
    public void removeRegionCentre(final Location centre) {
        this.regionCentres.remove(centre);
        this.recalculateTree();
    }
    
    public void removeRegionCentres(final Collection<Location> centre) {
        this.regionCentres.removeAll(centre);
        this.recalculateTree();
    }
    
    public void save(final DataKey key) {
    }
    
    @Override
    public void setPaused(final boolean paused) {
        this.paused = paused;
        if (this.currentGoal != null) {
            if (paused) {
                this.currentGoal.pause();
            }
            else {
                this.currentGoal.unpause();
            }
        }
    }
    
    public void setXYRange(final int xrange, final int yrange) {
        this.xrange = xrange;
        this.yrange = yrange;
        if (this.currentGoal != null) {
            this.currentGoal.setXYRange(xrange, yrange);
        }
    }
    
    private class RecalculateList extends ForwardingList<Location>
    {
        public void add(final int idx, final Location loc) {
            super.add(idx, (Object)loc);
            WanderWaypointProvider.this.recalculateTree();
        }
        
        public boolean add(final Location loc) {
            final boolean val = super.add((Object)loc);
            WanderWaypointProvider.this.recalculateTree();
            return val;
        }
        
        protected List<Location> delegate() {
            return WanderWaypointProvider.this.regionCentres;
        }
        
        public Location remove(final int idx) {
            final Location val = (Location)super.remove(idx);
            WanderWaypointProvider.this.recalculateTree();
            return val;
        }
        
        public Location set(final int idx, final Location idx2) {
            final Location val = (Location)super.set(idx, (Object)idx2);
            WanderWaypointProvider.this.recalculateTree();
            return val;
        }
    }
}
