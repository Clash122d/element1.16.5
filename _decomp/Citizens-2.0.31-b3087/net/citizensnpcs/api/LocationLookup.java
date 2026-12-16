// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api;

import java.util.Collection;
import com.google.common.collect.Collections2;
import java.util.Set;
import org.bukkit.World;
import com.google.common.collect.Sets;
import java.util.function.BiConsumer;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerJoinEvent;
import net.citizensnpcs.api.npc.NPC;
import java.util.Collections;
import org.bukkit.Location;
import com.google.common.collect.Maps;
import org.bukkit.entity.Player;
import clib.phtree.PhTreeF;
import java.util.UUID;
import java.util.Map;
import org.bukkit.scheduler.BukkitRunnable;

public class LocationLookup extends BukkitRunnable
{
    private final Map<String, PerPlayerMetadata<?>> metadata;
    private final Map<UUID, PhTreeF<Player>> worlds;
    
    public LocationLookup() {
        this.metadata = Maps.newHashMap();
        this.worlds = Maps.newHashMap();
    }
    
    public PerPlayerMetadata<?> getMetadata(final String key) {
        return this.metadata.get(key);
    }
    
    public Iterable<Player> getNearbyPlayers(final Location base, final double dist) {
        final PhTreeF<Player> tree = this.worlds.get(base.getWorld().getUID());
        if (tree == null) {
            return (Iterable<Player>)Collections.emptyList();
        }
        return () -> tree.rangeQuery(dist, new double[] { base.getX(), base.getY(), base.getZ() });
    }
    
    public Iterable<Player> getNearbyPlayers(final NPC npc) {
        return this.getNearbyPlayers(npc.getStoredLocation(), npc.data().get(NPC.Metadata.TRACKING_RANGE, 64));
    }
    
    public void onJoin(final PlayerJoinEvent event) {
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
            this.updateWorld(event.getPlayer().getWorld());
            this.metadata.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final PerPlayerMetadata meta = iterator.next();
                if (meta.onJoin != null) {
                    meta.onJoin.accept(meta, event);
                }
            }
        });
    }
    
    public void onQuit(final PlayerQuitEvent event) {
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
            this.updateWorld(event.getPlayer().getWorld());
            this.metadata.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final PerPlayerMetadata<?> meta = iterator.next();
                ((PerPlayerMetadata<Object>)meta).sent.remove(event.getPlayer().getUniqueId());
            }
        });
    }
    
    public void onWorldUnload(final WorldUnloadEvent event) {
        final PhTreeF<Player> cache = this.worlds.remove(event.getWorld().getUID());
        if (cache != null) {
            cache.clear();
        }
    }
    
    public <T> PerPlayerMetadata<T> registerMetadata(final String key, final BiConsumer<PerPlayerMetadata<T>, PlayerJoinEvent> onJoin) {
        return (PerPlayerMetadata)this.metadata.computeIfAbsent(key, s -> new PerPlayerMetadata(onJoin));
    }
    
    public void run() {
        final Set<UUID> seen = Sets.newHashSet();
        for (final World world : Bukkit.getServer().getWorlds()) {
            seen.add(world.getUID());
            this.updateWorld(world);
        }
        this.worlds.keySet().removeIf(k -> !seen.contains(k));
    }
    
    private void updateWorld(final World world) {
        final Collection<Player> players = Collections2.filter((Collection)world.getPlayers(), p -> !p.hasMetadata("NPC"));
        if (players.isEmpty()) {
            this.worlds.remove(world.getUID());
            return;
        }
        final PhTreeF<Player> tree = this.worlds.computeIfAbsent(world.getUID(), uid -> PhTreeF.create(3));
        tree.clear();
        final Location loc = new Location((World)null, 0.0, 0.0, 0.0);
        for (final Player player : players) {
            player.getLocation(loc);
            tree.put(new double[] { loc.getX(), loc.getY(), loc.getZ() }, (Object)player);
        }
    }
    
    public static class PerPlayerMetadata<T>
    {
        private final BiConsumer<PerPlayerMetadata<T>, PlayerJoinEvent> onJoin;
        private final Map<UUID, Map<String, T>> sent;
        
        public PerPlayerMetadata(final BiConsumer<PerPlayerMetadata<T>, PlayerJoinEvent> onJoin) {
            this.sent = Maps.newHashMap();
            this.onJoin = onJoin;
        }
        
        public T getMarker(final UUID key, final String value) {
            return this.sent.getOrDefault(key, Collections.emptyMap()).get(value);
        }
        
        public boolean has(final UUID key, final String value) {
            return this.sent.getOrDefault(key, Collections.emptyMap()).containsKey(value);
        }
        
        public boolean remove(final UUID key, final String value) {
            return this.sent.getOrDefault(key, Collections.emptyMap()).remove(value) != null;
        }
        
        public void removeAllValues(final String value) {
            for (final Map<String, T> map : this.sent.values()) {
                map.remove(value);
            }
        }
        
        public void set(final UUID key, final String value, final T marker) {
            if (marker instanceof Location || marker instanceof World) {
                throw new IllegalArgumentException("Invalid marker");
            }
            this.sent.computeIfAbsent(key, k -> Maps.newHashMap()).put(value, marker);
        }
    }
}
