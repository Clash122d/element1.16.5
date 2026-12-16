// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import de.Keyle.MyPet.api.entity.types.MyTadpole;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyAquaticPet;

@EntitySize(width = 0.7f, height = 0.4f)
public class EntityMyTadpole extends EntityMyAquaticPet
{
    public EntityMyTadpole(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.tadpole.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.tadpole.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.frog.tongue";
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
    }
    
    @Override
    public MyTadpole getMyPet() {
        return (MyTadpole)this.myPet;
    }
}
