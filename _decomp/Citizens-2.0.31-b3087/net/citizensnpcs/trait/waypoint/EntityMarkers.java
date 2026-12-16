// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint;

import net.citizensnpcs.api.event.SpawnReason;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.World;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import com.google.common.collect.Maps;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.entity.Entity;
import java.util.Map;

public class EntityMarkers<T>
{
    private final Map<T, Entity> markers;
    private final NPCRegistry registry;
    private EntityType type;
    private static EntityType DEFAULT_ENTITY_TYPE;
    
    public EntityMarkers() {
        this(EntityMarkers.DEFAULT_ENTITY_TYPE);
    }
    
    public EntityMarkers(final EntityType type) {
        this.markers = Maps.newHashMap();
        this.registry = CitizensAPI.createCitizensBackedNPCRegistry(new MemoryNPCDataStore());
        this.type = type;
    }
    
    public Entity createMarker(final T marker, final Location at) {
        final Entity entity = this.spawnMarker(at.getWorld(), at);
        if (entity == null) {
            return null;
        }
        this.markers.put(marker, entity);
        return entity;
    }
    
    public void destroyMarkers() {
        this.registry.deregisterAll();
        this.markers.clear();
    }
    
    public void removeMarker(final T marker) {
        final Entity entity = this.markers.remove(marker);
        if (entity != null) {
            ((NPCHolder)entity).getNPC().destroy();
        }
    }
    
    public Entity spawnMarker(final World world, final Location at) {
        final NPC npc = this.registry.createNPC(this.type, "");
        npc.data().set(NPC.Metadata.NAMEPLATE_VISIBLE, false);
        npc.spawn(at.clone().add(0.5, 0.0, 0.5), SpawnReason.CREATE);
        return npc.getEntity();
    }
    
    static {
        EntityMarkers.DEFAULT_ENTITY_TYPE = EntityType.ENDER_SIGNAL;
        try {
            EntityMarkers.DEFAULT_ENTITY_TYPE = EntityType.valueOf("SHULKER_BULLET");
        }
        catch (final IllegalArgumentException ex) {}
    }
}
