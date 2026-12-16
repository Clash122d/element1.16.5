// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc;

import org.bukkit.event.entity.CreatureSpawnEvent;
import net.citizensnpcs.util.Util;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Entity;

public abstract class AbstractEntityController implements EntityController
{
    private Entity bukkitEntity;
    
    public AbstractEntityController() {
    }
    
    public AbstractEntityController(final Class<?> clazz) {
        NMS.registerEntityClass(clazz);
    }
    
    @Override
    public void create(final Location at, final NPC npc) {
        this.bukkitEntity = this.createEntity(at, npc);
    }
    
    protected abstract Entity createEntity(final Location p0, final NPC p1);
    
    @Override
    public void die() {
        this.bukkitEntity = null;
    }
    
    @Override
    public Entity getBukkitEntity() {
        return this.bukkitEntity;
    }
    
    @Override
    public void remove() {
        if (this.bukkitEntity == null) {
            return;
        }
        if (this.bukkitEntity instanceof Player) {
            NMS.removeFromWorld(this.bukkitEntity);
            NMS.remove(this.bukkitEntity);
            this.bukkitEntity = null;
        }
        else {
            this.bukkitEntity.remove();
            this.bukkitEntity = null;
        }
    }
    
    @Override
    public boolean spawn(final Location at) {
        return Util.isLoaded(at) && NMS.addEntityToWorld(this.bukkitEntity, CreatureSpawnEvent.SpawnReason.CUSTOM);
    }
}
