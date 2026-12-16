// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.62f)
public class EntityMyWitch extends EntityMyPet
{
    public EntityMyWitch(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.witch.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.witch.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.witch.ambient";
    }
}
