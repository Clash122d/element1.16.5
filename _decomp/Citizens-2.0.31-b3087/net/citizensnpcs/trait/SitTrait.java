// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("sittrait")
public class SitTrait extends Trait
{
    private NPC chair;
    @Persist
    private Location sittingAt;
    
    public SitTrait() {
        super("sittrait");
    }
    
    public boolean isSitting() {
        return this.sittingAt != null;
    }
    
    @Override
    public void onDespawn() {
        if (this.chair != null) {
            if (this.chair.getEntity() != null) {
                this.chair.getEntity().eject();
            }
            this.chair.destroy();
            this.chair = null;
        }
    }
    
    @Override
    public void onRemove() {
        this.onDespawn();
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned() || !this.isSitting()) {
            return;
        }
        if (this.chair == null) {
            NPCRegistry registry = CitizensAPI.getNamedNPCRegistry("SitRegistry");
            if (registry == null) {
                registry = CitizensAPI.createNamedNPCRegistry("SitRegistry", new MemoryNPCDataStore());
            }
            this.chair = registry.createNPC(EntityType.ARMOR_STAND, "");
            this.chair.getOrAddTrait(ArmorStandTrait.class).setAsHelperEntity(this.npc);
            if (!this.chair.spawn(this.sittingAt.clone())) {
                this.chair = null;
                return;
            }
        }
        if (this.chair.isSpawned() && !NMS.getPassengers(this.chair.getEntity()).contains(this.npc.getEntity())) {
            NMS.mount(this.chair.getEntity(), this.npc.getEntity());
        }
        if (this.chair.getStoredLocation() != null && this.chair.getStoredLocation().distance(this.sittingAt) > 0.05) {
            this.chair.teleport(this.sittingAt.clone(), PlayerTeleportEvent.TeleportCause.PLUGIN);
        }
    }
    
    public void setSitting(final Location at) {
        this.sittingAt = ((at != null) ? at.clone() : null);
        if (!this.isSitting()) {
            this.onDespawn();
        }
    }
}
