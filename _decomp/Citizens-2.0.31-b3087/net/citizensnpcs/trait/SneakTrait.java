// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("sneak")
public class SneakTrait extends Trait
{
    @Persist
    private boolean sneaking;
    
    public SneakTrait() {
        super("sneak");
        this.sneaking = false;
    }
    
    private void apply() {
        if (this.npc.isSpawned()) {
            NMS.setSneaking(this.npc.getEntity(), this.sneaking);
        }
    }
    
    @Override
    public void onSpawn() {
        this.apply();
    }
    
    @Override
    public void run() {
        if (this.npc.data().has(NPC.Metadata.SNEAKING)) {
            this.setSneaking(this.npc.data().get(NPC.Metadata.SNEAKING));
            this.npc.data().remove(NPC.Metadata.SNEAKING);
        }
    }
    
    public void setSneaking(final boolean sneak) {
        this.sneaking = sneak;
        this.apply();
    }
}
