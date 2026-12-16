// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.Creeper;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("powered")
public class Powered extends Trait implements Toggleable
{
    @Persist("")
    private boolean powered;
    
    public Powered() {
        super("powered");
    }
    
    @Override
    public void onSpawn() {
        if (this.npc.getEntity() instanceof Creeper) {
            ((Creeper)this.npc.getEntity()).setPowered(this.powered);
        }
    }
    
    public boolean isPowered() {
        return this.powered;
    }
    
    @Override
    public boolean toggle() {
        this.powered = !this.powered;
        if (this.npc.getEntity() instanceof Creeper) {
            ((Creeper)this.npc.getEntity()).setPowered(this.powered);
        }
        return this.powered;
    }
    
    @Override
    public String toString() {
        return "Powered{" + this.powered + "}";
    }
}
