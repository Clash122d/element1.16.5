// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 0.9f)
public class EntityMySpider extends EntityMyPet
{
    public EntityMySpider(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.spider.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.spider.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.spider.ambient";
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.spider.step", 0.15f, 1.0f);
    }
}
