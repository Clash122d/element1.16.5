// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.UUID;
import java.util.Map;

public class FlightHandler
{
    private final Map<UUID, Flight> INSTANCES;
    private final PriorityQueue<FlightAbility> CLEANUP;
    
    public FlightHandler() {
        this.INSTANCES = new HashMap<UUID, Flight>();
        this.CLEANUP = new PriorityQueue<FlightAbility>(100, (f1, f2) -> (int)(f1.getDuration() - f2.getDuration()));
        this.startCleanup();
    }
    
    public void createInstance(final Player player, final String identifier) {
        this.createInstance(player, -1L, identifier);
    }
    
    public void createInstance(final Player player, final Player source, final String identifier) {
        this.createInstance(player, source, -1L, identifier);
    }
    
    public void createInstance(final Player player, final long duration, final String identifier) {
        this.createInstance(player, null, duration, identifier);
    }
    
    public void createInstance(final Player player, final Player source, final long duration, final String identifier) {
        this.createInstance(player, source, duration, identifier, false);
    }
    
    public void createInstance(final Player player, final Player source, final long duration, final String identifier, final boolean disableFly) {
        final Flight flight = this.INSTANCES.get(player.getUniqueId());
        if (flight != null) {
            final FlightAbility ability = new FlightAbility(player, identifier, duration);
            if (duration != -1L) {
                this.CLEANUP.add(ability);
            }
            flight.getAbilities().put(identifier, ability);
            return;
        }
        final Flight newFlight = new Flight(player, source, disableFly);
        final FlightAbility ability2 = new FlightAbility(player, identifier, duration);
        if (duration != -1L) {
            this.CLEANUP.add(ability2);
        }
        newFlight.getAbilities().put(identifier, ability2);
        this.INSTANCES.put(player.getUniqueId(), newFlight);
    }
    
    public void removeInstance(final Player player, final String identifier) {
        final Flight flight = this.INSTANCES.get(player.getUniqueId());
        if (flight != null) {
            final Map<String, FlightAbility> abilities = flight.getAbilities();
            abilities.remove(identifier);
            if (abilities.isEmpty()) {
                this.wipeInstance(player);
            }
        }
    }
    
    private void wipeInstance(final Player player) {
        final Flight flight = this.INSTANCES.get(player.getUniqueId());
        player.setAllowFlight(flight.isCouldFly());
        player.setFlying(flight.isWasFlying());
        final Collection<FlightAbility> values = flight.getAbilities().values();
        final PriorityQueue<FlightAbility> cleanup = this.CLEANUP;
        Objects.requireNonNull(cleanup);
        values.forEach(cleanup::remove);
        this.INSTANCES.remove(player.getUniqueId());
    }
    
    public Flight getInstance(final Player player) {
        return this.INSTANCES.get(player.getUniqueId());
    }
    
    public void startCleanup() {
        new BukkitRunnable() {
            public void run() {
                final long currentTime = System.currentTimeMillis();
                while (!FlightHandler.this.CLEANUP.isEmpty()) {
                    final FlightAbility ability = FlightHandler.this.CLEANUP.peek();
                    if (currentTime < ability.getStartTime() + ability.getDuration()) {
                        break;
                    }
                    FlightHandler.this.CLEANUP.poll();
                    FlightHandler.this.removeInstance(ability.getPlayer(), ability.getIdentifier());
                }
            }
        }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
    }
    
    public static class Flight
    {
        public static final int PERMANENT = -1;
        private final Player player;
        private final Player source;
        private final boolean couldFly;
        private final boolean wasFlying;
        private final Map<String, FlightAbility> abilities;
        
        public Flight(final Player player, final Player source) {
            this(player, source, false);
        }
        
        public Flight(final Player player, final Player source, final boolean disableFly) {
            this.player = player;
            this.source = source;
            if (disableFly) {
                this.couldFly = false;
                this.wasFlying = false;
            }
            else {
                this.couldFly = player.getAllowFlight();
                this.wasFlying = player.isFlying();
            }
            this.abilities = new HashMap<String, FlightAbility>();
        }
        
        public Player getPlayer() {
            return this.player;
        }
        
        public Player getSource() {
            return this.source;
        }
        
        public boolean isCouldFly() {
            return this.couldFly;
        }
        
        public boolean isWasFlying() {
            return this.wasFlying;
        }
        
        public Map<String, FlightAbility> getAbilities() {
            return this.abilities;
        }
        
        @Override
        public String toString() {
            return "Flight{player=" + this.player.getName() + ",source=" + ((this.source != null) ? this.source.getName() : "null") + ",couldFly=" + this.couldFly + ",wasFlying=" + this.wasFlying + ",abilities=" + String.valueOf(this.abilities);
        }
    }
    
    public static class FlightAbility
    {
        private final Player player;
        private final String identifier;
        private final long duration;
        private final long startTime;
        
        public FlightAbility(final Player player, final String identifier, final long duration) {
            this.player = player;
            this.identifier = identifier;
            this.duration = duration;
            this.startTime = System.currentTimeMillis();
        }
        
        public Player getPlayer() {
            return this.player;
        }
        
        public String getIdentifier() {
            return this.identifier;
        }
        
        public long getDuration() {
            return this.duration;
        }
        
        public long getStartTime() {
            return this.startTime;
        }
        
        @Override
        public String toString() {
            return "FlightAbility{player=" + this.player.getName() + ",identifier=" + this.identifier + ",duration=" + this.duration + ",startTime=" + this.startTime;
        }
    }
}
