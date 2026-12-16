// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement;

import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyWolf;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyOcelot;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_12_R1")
public class Sit implements AIGoal
{
    private EntityMyPet entityMyPet;
    private boolean sitting;
    
    public Sit(final EntityMyPet entityMyPet) {
        this.sitting = false;
        this.entityMyPet = entityMyPet;
    }
    
    @Override
    public boolean shouldStart() {
        return (this.entityMyPet instanceof EntityMyOcelot || this.entityMyPet instanceof EntityMyWolf) && !this.entityMyPet.isInWater() && this.entityMyPet.onGround && this.sitting;
    }
    
    @Override
    public void start() {
        this.entityMyPet.getPetNavigation().stop();
        if (this.entityMyPet instanceof EntityMyOcelot) {
            ((EntityMyOcelot)this.entityMyPet).applySitting(true);
        }
        else if (this.entityMyPet instanceof EntityMyWolf) {
            ((EntityMyWolf)this.entityMyPet).applySitting(true);
        }
        this.entityMyPet.setGoalTarget((EntityLiving)null);
    }
    
    @Override
    public void finish() {
        if (this.entityMyPet instanceof EntityMyOcelot) {
            ((EntityMyOcelot)this.entityMyPet).applySitting(false);
        }
        else if (this.entityMyPet instanceof EntityMyWolf) {
            ((EntityMyWolf)this.entityMyPet).applySitting(false);
        }
    }
    
    public void setSitting(final boolean sitting) {
        this.sitting = sitting;
    }
    
    public boolean isSitting() {
        return this.sitting;
    }
    
    public void toggleSitting() {
        this.sitting = !this.sitting;
    }
}
