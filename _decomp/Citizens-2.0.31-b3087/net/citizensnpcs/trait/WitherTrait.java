// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.util.NMS;
import org.bukkit.entity.Wither;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("withertrait")
public class WitherTrait extends Trait
{
    @Persist("arrowshield")
    private Boolean arrowShield;
    @Persist("charged")
    private Boolean invulnerable;
    
    public WitherTrait() {
        super("withertrait");
    }
    
    public Boolean blocksArrows() {
        return this.arrowShield;
    }
    
    public boolean isInvulnerable() {
        return (this.invulnerable == null) ? this.npc.isProtected() : this.invulnerable;
    }
    
    @Override
    public void run() {
        if (!(this.npc.getEntity() instanceof Wither)) {
            return;
        }
        final Wither wither = (Wither)this.npc.getEntity();
        NMS.setWitherInvulnerable(wither, (this.invulnerable == null) ? this.npc.isProtected() : ((boolean)this.invulnerable));
        if (this.arrowShield != null) {
            this.npc.data().set("wither-arrow-shield", this.arrowShield);
        }
        else {
            this.npc.data().remove("wither-arrow-shield");
        }
    }
    
    public void setBlocksArrows(final boolean arrowShield) {
        this.arrowShield = arrowShield;
    }
    
    public void setInvulnerable(final boolean invulnerable) {
        this.invulnerable = invulnerable;
    }
}
