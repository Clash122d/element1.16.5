// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.5f, height = 0.45f)
public class EntityMyBat extends EntityMyPet
{
    public EntityMyBat(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.bat.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.bat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.bat.idle";
    }
    
    @Override
    public float getSoundSpeed() {
        return super.getSoundSpeed() * 0.95f;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(16, (Object)0);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Bat.CAN_GLIDE && !this.onGround && this.motY < 0.0) {
            this.motY *= 0.6;
        }
    }
    
    @Override
    public void e(final float f, final float f1) {
        if (!Configuration.MyPet.Bat.CAN_GLIDE) {
            super.e(f, f1);
        }
    }
}
