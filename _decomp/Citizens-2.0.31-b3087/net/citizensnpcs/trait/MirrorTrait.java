// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.event.SpawnReason;
import net.citizensnpcs.api.event.DespawnReason;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("mirrortrait")
public class MirrorTrait extends Trait
{
    @Persist
    private boolean enabled;
    @Persist
    private boolean mirrorName;
    
    public MirrorTrait() {
        super("mirrortrait");
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public boolean isMirroring(final Player player) {
        return this.enabled;
    }
    
    public boolean mirrorName() {
        return this.mirrorName;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
        if (this.npc.isSpawned()) {
            this.npc.despawn(DespawnReason.PENDING_RESPAWN);
            this.npc.spawn(this.npc.getStoredLocation(), SpawnReason.RESPAWN);
        }
    }
    
    public void setMirrorName(final boolean mirror) {
        this.mirrorName = mirror;
    }
}
