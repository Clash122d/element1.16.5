// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Wolf;
import org.bukkit.DyeColor;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("wolfmodifiers")
public class WolfModifiers extends Trait
{
    @Persist("angry")
    private boolean angry;
    @Persist("collarColor")
    private DyeColor collarColor;
    @Persist("sitting")
    private boolean sitting;
    @Persist("tamed")
    private boolean tamed;
    
    public WolfModifiers() {
        super("wolfmodifiers");
        this.collarColor = DyeColor.RED;
    }
    
    public DyeColor getCollarColor() {
        return this.collarColor;
    }
    
    public boolean isAngry() {
        return this.angry;
    }
    
    public boolean isSitting() {
        return this.sitting;
    }
    
    public boolean isTamed() {
        return this.tamed;
    }
    
    @Override
    public void onSpawn() {
        this.updateModifiers();
    }
    
    public void setAngry(final boolean angry) {
        this.angry = angry;
        this.updateModifiers();
    }
    
    public void setCollarColor(final DyeColor color) {
        this.collarColor = color;
        this.updateModifiers();
    }
    
    public void setSitting(final boolean sitting) {
        this.sitting = sitting;
        this.updateModifiers();
    }
    
    public void setTamed(final boolean tamed) {
        this.tamed = tamed;
        this.updateModifiers();
    }
    
    private void updateModifiers() {
        if (this.npc.getEntity() instanceof Wolf) {
            final Wolf wolf = (Wolf)this.npc.getEntity();
            wolf.setCollarColor(this.collarColor);
            wolf.setSitting(this.sitting);
            wolf.setAngry(this.angry);
            if (this.angry) {
                wolf.setTarget((LivingEntity)wolf);
            }
            wolf.setTamed(this.tamed);
        }
    }
}
