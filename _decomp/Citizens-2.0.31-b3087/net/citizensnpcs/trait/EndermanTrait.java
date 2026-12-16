// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Enderman;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("endermantrait")
public class EndermanTrait extends Trait
{
    @Persist("angry")
    private boolean angry;
    
    public EndermanTrait() {
        super("endermantrait");
    }
    
    public boolean isAngry() {
        return this.angry;
    }
    
    @Override
    public void run() {
        if (this.npc.getEntity() instanceof Enderman) {
            final Enderman enderman = (Enderman)this.npc.getEntity();
            NMS.setEndermanAngry(enderman, this.angry);
        }
    }
    
    public boolean toggleAngry() {
        return this.angry = !this.angry;
    }
}
