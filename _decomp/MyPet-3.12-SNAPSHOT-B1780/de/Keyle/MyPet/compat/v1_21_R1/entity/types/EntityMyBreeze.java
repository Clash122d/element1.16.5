// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.types;

import de.Keyle.MyPet.api.entity.types.MyBreeze;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.7f)
public class EntityMyBreeze extends EntityMyPet
{
    public EntityMyBreeze(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.blaze.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.blaze.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.blaze.ambient";
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Breeze.CAN_GLIDE && !this.aG && this.dr().b() < 0.0) {
            this.i(this.dr().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    public MyBreeze getMyPet() {
        return (MyBreeze)this.myPet;
    }
    
    @Override
    public int e(final float f, final float f1) {
        if (!Configuration.MyPet.Blaze.CAN_GLIDE) {
            super.e(f, f1);
        }
        return 0;
    }
    
    @Override
    protected boolean checkInteractCooldown() {
        final boolean val = super.checkInteractCooldown();
        this.interactCooldown = 5;
        return val;
    }
}
