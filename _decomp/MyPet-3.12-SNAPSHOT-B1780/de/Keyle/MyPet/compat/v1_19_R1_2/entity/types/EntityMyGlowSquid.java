// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyAquaticPet;

@EntitySize(width = 0.7f, height = 0.475f)
public class EntityMyGlowSquid extends EntityMyAquaticPet
{
    public EntityMyGlowSquid(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.glow_squid.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.glow_squid.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.glow_squid.ambient";
    }
}
