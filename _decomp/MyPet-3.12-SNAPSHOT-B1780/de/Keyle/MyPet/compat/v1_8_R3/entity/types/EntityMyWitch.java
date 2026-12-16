// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.62f)
public class EntityMyWitch extends EntityMyPet
{
    public EntityMyWitch(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.witch.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.witch.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.witch.idle";
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().a(21, (Object)0);
    }
}
