// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;
import de.Keyle.MyPet.compat.v1_21_R2.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyFlyingPet;

@EntitySize(width = 4.0f, height = 4.0f)
public class EntityMyGhast extends EntityMyFlyingPet
{
    public EntityMyGhast(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.ghast.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.ghast.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.ghast.ambient";
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 5.5, 20));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Ghast.CAN_GLIDE && !this.aD && this.dz().b() < 0.0) {
            this.h(this.dz().d(1.0, 0.6, 1.0));
        }
    }
}
