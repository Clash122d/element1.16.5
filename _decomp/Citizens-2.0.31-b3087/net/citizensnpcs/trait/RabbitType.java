// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.entity.Rabbit;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("rabbittype")
public class RabbitType extends Trait
{
    private Rabbit rabbit;
    @Persist
    private Rabbit.Type type;
    
    public RabbitType() {
        super("rabbittype");
        this.type = Rabbit.Type.BROWN;
    }
    
    public Rabbit.Type getRabbitType() {
        return this.type;
    }
    
    @Override
    public void onSpawn() {
        this.rabbit = ((this.npc.getEntity() instanceof Rabbit) ? this.npc.getEntity() : null);
        this.setType(this.type);
    }
    
    public void setType(final Rabbit.Type type) {
        this.type = type;
        if (this.rabbit != null && this.rabbit.isValid()) {
            this.rabbit.setRabbitType(type);
        }
    }
}
