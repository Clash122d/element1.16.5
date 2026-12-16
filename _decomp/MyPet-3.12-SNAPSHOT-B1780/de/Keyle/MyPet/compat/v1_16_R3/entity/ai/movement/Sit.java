// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.ai.movement;

import net.minecraft.server.v1_16_R3.EntityLiving;
import de.Keyle.MyPet.compat.v1_16_R3.entity.types.EntityMyFox;
import de.Keyle.MyPet.compat.v1_16_R3.entity.types.EntityMyPanda;
import de.Keyle.MyPet.compat.v1_16_R3.entity.types.EntityMyCat;
import de.Keyle.MyPet.compat.v1_16_R3.entity.types.EntityMyWolf;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_16_R3")
public class Sit implements AIGoal
{
    private final EntityMyPet entityMyPet;
    private boolean sitting;
    
    public Sit(final EntityMyPet entityMyPet) {
        this.sitting = false;
        this.entityMyPet = entityMyPet;
    }
    
    @Override
    public boolean shouldStart() {
        return (this.entityMyPet instanceof EntityMyWolf || this.entityMyPet instanceof EntityMyCat || this.entityMyPet instanceof EntityMyPanda || this.entityMyPet instanceof EntityMyFox) && !this.entityMyPet.isInWater() && this.entityMyPet.isOnGround() && this.sitting;
    }
    
    @Override
    public void start() {
        this.entityMyPet.getPetNavigation().stop();
        if (this.entityMyPet instanceof EntityMyWolf) {
            ((EntityMyWolf)this.entityMyPet).applySitting(true);
        }
        else if (this.entityMyPet instanceof EntityMyCat) {
            ((EntityMyCat)this.entityMyPet).applySitting(true);
        }
        else if (this.entityMyPet instanceof EntityMyFox) {
            ((EntityMyFox)this.entityMyPet).updateActionsWatcher(1, true);
        }
        else if (this.entityMyPet instanceof EntityMyPanda) {
            ((EntityMyPanda)this.entityMyPet).updateActionsWatcher(8, true);
        }
        this.entityMyPet.setGoalTarget((EntityLiving)null);
    }
    
    @Override
    public void finish() {
        if (this.entityMyPet instanceof EntityMyWolf) {
            ((EntityMyWolf)this.entityMyPet).applySitting(false);
        }
        else if (this.entityMyPet instanceof EntityMyCat) {
            ((EntityMyCat)this.entityMyPet).applySitting(false);
        }
        else if (this.entityMyPet instanceof EntityMyFox) {
            ((EntityMyFox)this.entityMyPet).updateActionsWatcher(1, false);
        }
        else if (this.entityMyPet instanceof EntityMyPanda) {
            ((EntityMyPanda)this.entityMyPet).updateActionsWatcher(8, false);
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
