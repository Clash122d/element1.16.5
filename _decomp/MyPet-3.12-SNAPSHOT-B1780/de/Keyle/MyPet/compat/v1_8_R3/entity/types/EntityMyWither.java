// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyWither;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 1.9f, height = 3.5f)
public class EntityMyWither extends EntityMyPet
{
    public EntityMyWither(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.wither.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.wither.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.wither.idle";
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(17, (Object)0);
        this.datawatcher.a(18, (Object)0);
        this.datawatcher.a(19, (Object)0);
        this.datawatcher.a(20, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.watch(20, (Object)(this.getMyPet().isBaby() ? 600 : 0));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Wither.CAN_GLIDE && !this.onGround && this.motY < 0.0) {
            this.motY *= 0.6;
        }
    }
    
    @Override
    public void e(final float f, final float f1) {
        if (!Configuration.MyPet.Wither.CAN_GLIDE) {
            super.e(f, f1);
        }
    }
    
    @Override
    public MyWither getMyPet() {
        return (MyWither)this.myPet;
    }
}
