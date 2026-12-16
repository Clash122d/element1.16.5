// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint;

import clib.phtree.PhFilter;
import clib.phtree.PhDistance;
import clib.phtree.PhDistanceL;
import clib.phtree.PhFilterDistance;
import net.citizensnpcs.api.astar.Plan;
import net.citizensnpcs.api.astar.AStarNode;
import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.astar.AStarGoal;
import net.citizensnpcs.api.astar.Agent;
import net.citizensnpcs.api.ai.GoalSelector;
import com.google.common.collect.Iterables;
import net.citizensnpcs.api.ai.Goal;
import net.citizensnpcs.api.persistence.PersistenceLoader;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.Location;
import net.citizensnpcs.util.Util;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventHandler;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.entity.Entity;
import net.citizensnpcs.npc.ai.NPCHolder;
import java.util.Iterator;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.command.CommandSender;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.astar.AStarMachine;
import clib.phtree.PhTree;
import net.citizensnpcs.api.npc.NPC;
import java.util.List;

public class GuidedWaypointProvider implements WaypointProvider.EnumerableWaypointProvider
{
    private GuidedAIGoal currentGoal;
    private final List<Waypoint> destinations;
    private float distance;
    private final List<Waypoint> guides;
    private NPC npc;
    private boolean paused;
    private final PhTree<Waypoint> tree;
    private final PhTree<Waypoint> treePlusDestinations;
    private static final AStarMachine<GuidedNode, GuidedPlan> ASTAR;
    
    public GuidedWaypointProvider() {
        this.destinations = Lists.newArrayList();
        this.distance = -1.0f;
        this.guides = Lists.newArrayList();
        this.tree = (PhTree<Waypoint>)PhTree.create(3);
        this.treePlusDestinations = (PhTree<Waypoint>)PhTree.create(3);
    }
    
    public void addDestination(final Waypoint waypoint) {
        this.destinations.add(waypoint);
        this.rebuildTree();
    }
    
    public void addDestinations(final Collection<Waypoint> waypoint) {
        this.destinations.addAll(waypoint);
        this.rebuildTree();
    }
    
    public void addGuide(final Waypoint helper) {
        this.guides.add(helper);
        this.rebuildTree();
    }
    
    public void addGuides(final Collection<Waypoint> helper) {
        this.guides.addAll(helper);
        this.rebuildTree();
    }
    
    @Override
    public WaypointEditor createEditor(final CommandSender sender, final CommandContext args) {
        if (!(sender instanceof Player)) {
            Messaging.sendErrorTr(sender, "citizens.commands.requirements.must-be-ingame", new Object[0]);
            return null;
        }
        final Player player = (Player)sender;
        return new WaypointEditor() {
            private final EntityMarkers<Waypoint> markers = new EntityMarkers<Waypoint>();
            private boolean showPath = true;
            
            @Override
            public void begin() {
                if (this.showPath) {
                    this.createWaypointMarkers();
                }
                Messaging.sendTr((CommandSender)player, "citizens.editors.waypoints.guided.begin", new Object[0]);
            }
            
            private void createWaypointMarkers() {
                for (final Waypoint waypoint : GuidedWaypointProvider.this.waypoints()) {
                    this.createWaypointMarkerWithData(waypoint);
                }
            }
            
            private void createWaypointMarkerWithData(final Waypoint element) {
                final Entity entity = this.markers.createMarker(element, element.getLocation().clone().add(0.0, 1.0, 0.0));
                if (entity == null) {
                    return;
                }
                ((NPCHolder)entity).getNPC().data().setPersistent("waypointhashcode", element.hashCode());
            }
            
            @Override
            public void end() {
                Messaging.sendTr((CommandSender)player, "citizens.editors.waypoints.guided.end", new Object[0]);
                this.markers.destroyMarkers();
            }
            
            @EventHandler(ignoreCancelled = true)
            public void onPlayerChat(final AsyncPlayerChatEvent event) {
                if (!event.getPlayer().equals(sender)) {
                    return;
                }
                if (event.getMessage().equalsIgnoreCase("toggle path")) {
                    event.setCancelled(true);
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> this.togglePath());
                }
                else if (event.getMessage().equalsIgnoreCase("clear")) {
                    event.setCancelled(true);
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                        GuidedWaypointProvider.this.destinations.clear();
                        GuidedWaypointProvider.this.guides.clear();
                        if (this.showPath) {
                            this.markers.destroyMarkers();
                        }
                    });
                }
                else if (event.getMessage().startsWith("distance ")) {
                    event.setCancelled(true);
                    final double d = Double.parseDouble(event.getMessage().replace("distance ", "").trim());
                    if (d <= 0.0) {
                        return;
                    }
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                        final Object val$sender = sender;
                        GuidedWaypointProvider.this.distance = (float)d;
                        Messaging.sendTr(sender, "citizens.editors.waypoints.guided.distance-set", d);
                    });
                }
            }
            
            @EventHandler(ignoreCancelled = true)
            public void onPlayerInteract(final PlayerInteractEvent event) {
                if (!event.getPlayer().equals(player) || event.getAction() == Action.PHYSICAL || event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK || event.getClickedBlock() == null || Util.isOffHand(event)) {
                    return;
                }
                if (event.getPlayer().getWorld() != GuidedWaypointProvider.this.npc.getEntity().getWorld()) {
                    return;
                }
                event.setCancelled(true);
                final Location at = event.getClickedBlock().getLocation();
                for (final Waypoint waypoint : GuidedWaypointProvider.this.waypoints()) {
                    if (waypoint.getLocation().equals((Object)at)) {
                        Messaging.sendTr((CommandSender)player, "citizens.editors.waypoints.guided.already-taken", new Object[0]);
                        return;
                    }
                }
                final Waypoint element = new Waypoint(at);
                if (player.isSneaking()) {
                    GuidedWaypointProvider.this.destinations.add(element);
                    Messaging.sendTr((CommandSender)player, "citizens.editors.waypoints.guided.added-available", new Object[0]);
                }
                else {
                    GuidedWaypointProvider.this.guides.add(element);
                    Messaging.sendTr((CommandSender)player, "citizens.editors.waypoints.guided.added-guide", new Object[0]);
                }
                if (this.showPath) {
                    this.createWaypointMarkerWithData(element);
                }
                GuidedWaypointProvider.this.rebuildTree();
            }
            
            @EventHandler(ignoreCancelled = true)
            public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
                final NPC clicked = CitizensAPI.getNPCRegistry().getNPC(event.getRightClicked());
                if (clicked == null || Util.isOffHand(event)) {
                    return;
                }
                final Integer hashcode = clicked.data().get("waypointhashcode");
                if (hashcode == null) {
                    return;
                }
                final Iterator<Waypoint> itr = GuidedWaypointProvider.this.waypoints().iterator();
                while (itr.hasNext()) {
                    final Waypoint point = itr.next();
                    if (point.hashCode() == hashcode) {
                        this.markers.removeMarker(point);
                        itr.remove();
                        break;
                    }
                }
            }
            
            private void togglePath() {
                this.showPath = !this.showPath;
                if (this.showPath) {
                    this.createWaypointMarkers();
                    Messaging.sendTr((CommandSender)player, "citizens.editors.waypoints.linear.showing-markers", new Object[0]);
                }
                else {
                    this.markers.destroyMarkers();
                    Messaging.sendTr((CommandSender)player, "citizens.editors.waypoints.linear.not-showing-markers", new Object[0]);
                }
            }
        };
    }
    
    @Override
    public boolean isPaused() {
        return this.paused;
    }
    
    @Override
    public void load(final DataKey key) {
        final DataKey dd = key.keyExists("availablewaypoints") ? key.getRelative("availablewaypoints") : key.getRelative("destinations");
        for (final DataKey root : dd.getIntegerSubKeys()) {
            final Waypoint waypoint = PersistenceLoader.load((Class<? extends Waypoint>)Waypoint.class, root);
            if (waypoint == null) {
                continue;
            }
            this.destinations.add(waypoint);
        }
        final DataKey gd = key.keyExists("helperwaypoints") ? key.getRelative("helperwaypoints") : key.getRelative("guides");
        for (final DataKey root2 : gd.getIntegerSubKeys()) {
            final Waypoint waypoint2 = PersistenceLoader.load((Class<? extends Waypoint>)Waypoint.class, root2);
            if (waypoint2 == null) {
                continue;
            }
            this.guides.add(waypoint2);
        }
        if (key.keyExists("distance")) {
            this.distance = (float)key.getDouble("distance");
        }
        this.rebuildTree();
    }
    
    @Override
    public void onRemove() {
        this.npc.getDefaultGoalController().removeGoal(this.currentGoal);
    }
    
    @Override
    public void onSpawn(final NPC npc) {
        this.npc = npc;
        if (this.currentGoal == null) {
            this.currentGoal = new GuidedAIGoal();
            npc.getDefaultGoalController().addGoal(this.currentGoal, 1);
        }
    }
    
    private void rebuildTree() {
        this.tree.clear();
        this.treePlusDestinations.clear();
        for (final Waypoint waypoint : this.guides) {
            this.tree.put(new long[] { waypoint.getLocation().getBlockX(), waypoint.getLocation().getBlockY(), waypoint.getLocation().getBlockZ() }, (Object)waypoint);
            this.treePlusDestinations.put(new long[] { waypoint.getLocation().getBlockX(), waypoint.getLocation().getBlockY(), waypoint.getLocation().getBlockZ() }, (Object)waypoint);
        }
        for (final Waypoint waypoint : this.destinations) {
            this.treePlusDestinations.put(new long[] { waypoint.getLocation().getBlockX(), waypoint.getLocation().getBlockY(), waypoint.getLocation().getBlockZ() }, (Object)waypoint);
        }
        if (this.currentGoal != null) {
            this.currentGoal.onProviderChanged();
        }
    }
    
    @Override
    public void save(final DataKey key) {
        key.removeKey("availablewaypoints");
        DataKey root = key.getRelative("destinations");
        for (int i = 0; i < this.destinations.size(); ++i) {
            PersistenceLoader.save(this.destinations.get(i), root.getRelative(i));
        }
        key.removeKey("helperwaypoints");
        root = key.getRelative("guides");
        for (int i = 0; i < this.guides.size(); ++i) {
            PersistenceLoader.save(this.guides.get(i), root.getRelative(i));
        }
        if (this.distance != -1.0f) {
            key.setDouble("distance", this.distance);
        }
    }
    
    @Override
    public void setPaused(final boolean paused) {
        this.paused = paused;
        if (this.currentGoal != null) {
            this.currentGoal.onProviderChanged();
        }
    }
    
    @Override
    public Iterable<Waypoint> waypoints() {
        return Iterables.concat((Iterable)this.destinations, (Iterable)this.guides);
    }
    
    static {
        ASTAR = AStarMachine.createWithDefaultStorage();
    }
    
    private class GuidedAIGoal implements Goal
    {
        private GuidedPlan plan;
        
        public void onProviderChanged() {
            if (this.plan == null) {
                return;
            }
            this.reset();
            if (GuidedWaypointProvider.this.npc.getNavigator().isNavigating()) {
                GuidedWaypointProvider.this.npc.getNavigator().cancelNavigation();
            }
        }
        
        @Override
        public void reset() {
            this.plan = null;
        }
        
        @Override
        public void run(final GoalSelector selector) {
            if (this.plan == null || this.plan.isComplete()) {
                selector.finish();
                return;
            }
            if (GuidedWaypointProvider.this.npc.getNavigator().isNavigating()) {
                return;
            }
            final Waypoint current = this.plan.getCurrentWaypoint();
            GuidedWaypointProvider.this.npc.getNavigator().setTarget(current.getLocation());
            GuidedWaypointProvider.this.npc.getNavigator().getLocalParameters().addSingleUseCallback(cancelReason -> {
                if (this.plan != null) {
                    this.plan.update(GuidedWaypointProvider.this.npc);
                }
            });
        }
        
        @Override
        public boolean shouldExecute(final GoalSelector selector) {
            if (GuidedWaypointProvider.this.paused || GuidedWaypointProvider.this.destinations.size() == 0 || !GuidedWaypointProvider.this.npc.isSpawned() || GuidedWaypointProvider.this.npc.getNavigator().isNavigating()) {
                return false;
            }
            final Waypoint target = GuidedWaypointProvider.this.destinations.get(Util.getFastRandom().nextInt(GuidedWaypointProvider.this.destinations.size()));
            this.plan = GuidedWaypointProvider.ASTAR.runFully(new GuidedGoal(target), new GuidedNode(null, new Waypoint(GuidedWaypointProvider.this.npc.getStoredLocation())));
            return this.plan != null;
        }
    }
    
    private static class GuidedGoal implements AStarGoal<GuidedNode>
    {
        private final Waypoint dest;
        
        public GuidedGoal(final Waypoint dest) {
            this.dest = dest;
        }
        
        @Override
        public float g(final GuidedNode from, final GuidedNode to) {
            return (float)from.distance(to.waypoint);
        }
        
        @Override
        public float getInitialCost(final GuidedNode node) {
            return this.h(node);
        }
        
        @Override
        public float h(final GuidedNode from) {
            return (float)from.distance(this.dest);
        }
        
        @Override
        public boolean isFinished(final GuidedNode node) {
            return node.waypoint.equals(this.dest);
        }
    }
    
    private class GuidedNode extends AStarNode
    {
        private final Waypoint waypoint;
        
        public GuidedNode(final GuidedNode parent, final Waypoint waypoint) {
            super(parent);
            this.waypoint = waypoint;
        }
        
        @Override
        public Plan buildPlan() {
            return new GuidedPlan(this.getParents());
        }
        
        public double distance(final Waypoint dest) {
            return this.waypoint.distance(dest);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final GuidedNode other = (GuidedNode)obj;
            if (this.waypoint == null) {
                if (other.waypoint != null) {
                    return false;
                }
            }
            else if (!this.waypoint.equals(other.waypoint)) {
                return false;
            }
            return true;
        }
        
        @Override
        public Iterable<AStarNode> getNeighbours() {
            final PhFilterDistance filter = new PhFilterDistance();
            filter.set(new long[] { this.waypoint.getLocation().getBlockX(), this.waypoint.getLocation().getBlockY(), this.waypoint.getLocation().getBlockZ() }, (PhDistance)PhDistanceL.THIS, (GuidedWaypointProvider.this.distance == -1.0f) ? ((double)GuidedWaypointProvider.this.npc.getNavigator().getDefaultParameters().range()) : ((double)GuidedWaypointProvider.this.distance));
            final PhTree<Waypoint> source = (this.getParent() == null) ? GuidedWaypointProvider.this.tree : GuidedWaypointProvider.this.treePlusDestinations;
            final PhTree.PhKnnQuery<Waypoint> res = (PhTree.PhKnnQuery<Waypoint>)source.nearestNeighbour(100, (PhDistance)PhDistanceL.THIS, (PhFilter)filter, new long[] { this.waypoint.getLocation().getBlockX(), this.waypoint.getLocation().getBlockY(), this.waypoint.getLocation().getBlockZ() });
            final List<AStarNode> neighbours = Lists.newArrayList();
            res.forEachRemaining(n -> neighbours.add(new GuidedNode(this, n)));
            return neighbours;
        }
        
        @Override
        public int hashCode() {
            return 31 + ((this.waypoint == null) ? 0 : this.waypoint.hashCode());
        }
    }
    
    private static class GuidedPlan implements Plan
    {
        private int index;
        private final Waypoint[] path;
        
        public GuidedPlan(final Iterable<GuidedNode> path) {
            this.index = 0;
            this.path = (Waypoint[])Iterables.toArray(Iterables.transform((Iterable)path, to -> to.waypoint), (Class)Waypoint.class);
        }
        
        public Waypoint getCurrentWaypoint() {
            return this.path[this.index];
        }
        
        @Override
        public boolean isComplete() {
            return this.index >= this.path.length;
        }
        
        @Override
        public void update(final Agent agent) {
            ++this.index;
        }
    }
}
