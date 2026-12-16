// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Entity;
import net.citizensnpcs.util.PlayerUpdateTask;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.npc.EntityController;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import net.citizensnpcs.api.LocationLookup;
import java.util.function.BiConsumer;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.event.SpawnReason;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.util.EntityPacketTracker;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("packet")
public class PacketNPC extends Trait
{
    private EntityPacketTracker packetTracker;
    private boolean spawned;
    
    public PacketNPC() {
        super("packet");
        this.spawned = false;
    }
    
    public EntityPacketTracker getPacketTracker() {
        return this.packetTracker;
    }
    
    @Override
    public void onRemove() {
        this.npc.despawn(DespawnReason.PENDING_RESPAWN);
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> this.npc.spawn(this.npc.getStoredLocation(), SpawnReason.RESPAWN));
    }
    
    @Override
    public void onSpawn() {
        this.packetTracker = NMS.createPacketTracker(this.npc.getEntity());
        this.spawned = true;
    }
    
    @Override
    public void run() {
        if (!this.spawned) {
            return;
        }
        final LocationLookup.PerPlayerMetadata<Boolean> ppm = CitizensAPI.getLocationLookup().registerMetadata("packetnpc", (BiConsumer<LocationLookup.PerPlayerMetadata<Boolean>, PlayerJoinEvent>)null);
        for (final Player nearby : CitizensAPI.getLocationLookup().getNearbyPlayers(this.npc)) {
            if (!ppm.has(nearby.getUniqueId(), this.npc.getUniqueId().toString())) {
                this.packetTracker.link(nearby);
                ppm.set(nearby.getUniqueId(), this.npc.getUniqueId().toString(), true);
            }
        }
        this.packetTracker.run();
    }
    
    public EntityController wrap(final EntityController controller) {
        if (!(controller instanceof PacketController)) {
            return new PacketController(controller);
        }
        return controller;
    }
    
    private class PacketController implements EntityController
    {
        private final EntityController base;
        
        public PacketController(final EntityController controller) {
            this.base = controller;
        }
        
        @Override
        public void create(final Location at, final NPC npc) {
            this.base.create(at, npc);
        }
        
        @Override
        public void die() {
            this.base.die();
            if (!PacketNPC.this.spawned) {
                return;
            }
            PlayerUpdateTask.deregisterPlayer(this.getBukkitEntity());
            final LocationLookup.PerPlayerMetadata<Boolean> ppm = CitizensAPI.getLocationLookup().registerMetadata("packetnpc", (BiConsumer<LocationLookup.PerPlayerMetadata<Boolean>, PlayerJoinEvent>)null);
            PacketNPC.this.packetTracker.unlinkAll(player -> ppm.remove(player.getUniqueId(), PacketNPC.this.npc.getUniqueId().toString()));
            PacketNPC.this.spawned = false;
        }
        
        @Override
        public Entity getBukkitEntity() {
            return this.base.getBukkitEntity();
        }
        
        @Override
        public void remove() {
            if (!PacketNPC.this.spawned) {
                return;
            }
            PlayerUpdateTask.deregisterPlayer(this.getBukkitEntity());
            final LocationLookup.PerPlayerMetadata<Boolean> ppm = CitizensAPI.getLocationLookup().registerMetadata("packetnpc", (BiConsumer<LocationLookup.PerPlayerMetadata<Boolean>, PlayerJoinEvent>)null);
            PacketNPC.this.packetTracker.unlinkAll(player -> ppm.remove(player.getUniqueId(), PacketNPC.this.npc.getUniqueId().toString()));
            this.base.remove();
            PacketNPC.this.spawned = false;
        }
        
        @Override
        public boolean spawn(final Location at) {
            NMS.setLocationDirectly(this.base.getBukkitEntity(), at);
            PlayerUpdateTask.registerPlayer(this.getBukkitEntity());
            return true;
        }
    }
}
