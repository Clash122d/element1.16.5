// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import net.minecraft.server.v1_8_R3.Entity;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPetPart;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 8.0f, height = 8.0f)
public class EntityMyEnderDragon extends EntityMyPet
{
    public EntityMyPetPart[] children;
    
    public EntityMyEnderDragon(final World world, final MyPet myPet) {
        super(world, myPet);
        this.children = new EntityMyPetPart[8];
        for (int i = 0; i < 8; ++i) {
            this.children[i] = new EntityMyPetPart(this);
        }
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.enderdragon.growl";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.enderdragon.growl";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.enderdragon.hit";
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 8.5, 20));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.EnderDragon.CAN_GLIDE && !this.onGround && this.motY < 0.0) {
            this.motY *= 0.6;
        }
    }
    
    @Override
    public void e(final float f, final float f1) {
        if (!Configuration.MyPet.EnderDragon.CAN_GLIDE) {
            super.e(f, f1);
        }
    }
    
    public Entity[] aB() {
        return this.children;
    }
}
