// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyCreeper;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyCreeper extends EntityMyPet
{
    public EntityMyCreeper(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.creeper.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.creeper.say";
    }
    
    @Override
    protected String getLivingSound() {
        return null;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(16, (Object)(-1));
        this.datawatcher.a(17, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.watch(17, (Object)(byte)(this.getMyPet().isPowered() ? 1 : 0));
    }
    
    @Override
    public MyCreeper getMyPet() {
        return (MyCreeper)this.myPet;
    }
}
