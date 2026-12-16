// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.ai.movement;

import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyAquaticPet;
import de.Keyle.MyPet.compat.v1_21_R3.entity.types.EntityMyFox;
import de.Keyle.MyPet.compat.v1_21_R3.entity.types.EntityMyPanda;
import de.Keyle.MyPet.compat.v1_21_R3.entity.types.EntityMyCamel;
import de.Keyle.MyPet.compat.v1_21_R3.entity.types.EntityMyCat;
import de.Keyle.MyPet.compat.v1_21_R3.entity.types.EntityMyWolf;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_21_R3")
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
        return (this.entityMyPet instanceof EntityMyWolf || this.entityMyPet instanceof EntityMyCat || this.entityMyPet instanceof EntityMyCamel || this.entityMyPet instanceof EntityMyPanda || this.entityMyPet instanceof EntityMyFox) && (!this.entityMyPet.bj() || this.entityMyPet instanceof EntityMyAquaticPet) && this.entityMyPet.aJ() && this.sitting;
    }
    
    @Override
    public void start() {
        this.entityMyPet.getPetNavigation().stop();
        if (this.entityMyPet instanceof final EntityMyWolf entityMyWolf) {
            entityMyWolf.applySitting(true);
        }
        else if (this.entityMyPet instanceof final EntityMyCat entityMyCat) {
            entityMyCat.applySitting(true);
        }
        else if (this.entityMyPet instanceof final EntityMyCamel entityMyCamel) {
            entityMyCamel.applySitting(true);
        }
        else if (this.entityMyPet instanceof final EntityMyFox entityMyFox) {
            entityMyFox.updateActionsWatcher(1, true);
        }
        else if (this.entityMyPet instanceof final EntityMyPanda entityMyPanda) {
            entityMyPanda.updateActionsWatcher(8, true);
        }
        this.entityMyPet.h((EntityLiving)null);
    }
    
    @Override
    public void finish() {
        if (this.entityMyPet instanceof final EntityMyWolf entityMyWolf) {
            entityMyWolf.applySitting(false);
        }
        else if (this.entityMyPet instanceof final EntityMyCat entityMyCat) {
            entityMyCat.applySitting(false);
        }
        else if (this.entityMyPet instanceof final EntityMyCamel entityMyCamel) {
            entityMyCamel.applySitting(false);
        }
        else if (this.entityMyPet instanceof final EntityMyFox entityMyFox) {
            entityMyFox.updateActionsWatcher(1, false);
        }
        else if (this.entityMyPet instanceof final EntityMyPanda entityMyPanda) {
            entityMyPanda.updateActionsWatcher(8, false);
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
