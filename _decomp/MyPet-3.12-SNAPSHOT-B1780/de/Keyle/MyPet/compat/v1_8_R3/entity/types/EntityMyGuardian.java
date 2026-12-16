// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyGuardian;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 0.85f)
public class EntityMyGuardian extends EntityMyPet
{
    public EntityMyGuardian(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        if (this.getMyPet().isElder()) {
            return "mob.guardian.elder.death";
        }
        return "mob.guardian.death";
    }
    
    @Override
    protected String getHurtSound() {
        if (this.getMyPet().isElder()) {
            return "mob.guardian.elder.hit";
        }
        return "mob.guardian.hit";
    }
    
    @Override
    protected String getLivingSound() {
        if (this.getMyPet().isElder()) {
            return "mob.guardian.elder.idle";
        }
        return "mob.guardian.idle";
    }
    
    public void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(16, (Object)0);
        this.datawatcher.a(17, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        final int old = this.datawatcher.getInt(16);
        if (this.getMyPet().isElder()) {
            this.datawatcher.watch(16, (Object)(old | 0x4));
        }
        else {
            this.datawatcher.watch(16, (Object)(old & 0xFFFFFFFB));
        }
    }
    
    @Override
    public MyGuardian getMyPet() {
        return (MyGuardian)this.myPet;
    }
}
