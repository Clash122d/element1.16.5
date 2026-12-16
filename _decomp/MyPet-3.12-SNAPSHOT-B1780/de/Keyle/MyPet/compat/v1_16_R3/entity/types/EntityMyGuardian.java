// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyGuardian;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 0.85f)
public class EntityMyGuardian extends EntityMyPet
{
    public EntityMyGuardian(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.guardian.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.guardian.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.guardian.ambient";
    }
    
    @Override
    public MyGuardian getMyPet() {
        return (MyGuardian)this.myPet;
    }
}
