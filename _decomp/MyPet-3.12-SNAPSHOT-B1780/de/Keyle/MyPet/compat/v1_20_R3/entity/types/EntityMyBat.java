// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyFlyingPet;

@EntitySize(width = 0.5f, height = 0.45f)
public class EntityMyBat extends EntityMyFlyingPet
{
    private static final DataWatcherObject<Byte> HANGING_WATCHER;
    
    public EntityMyBat(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.bat.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.bat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.bat.ambient";
    }
    
    @Override
    public float getSoundSpeed() {
        return super.getSoundSpeed() * 0.95f;
    }
    
    protected void c_() {
        super.c_();
        this.an().a((DataWatcherObject)EntityMyBat.HANGING_WATCHER, (Object)(-2));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Bat.CAN_GLIDE && !this.aJ && this.dp().b() < 0.0) {
            this.g(this.dp().d(1.0, 0.6, 1.0));
        }
    }
    
    static {
        HANGING_WATCHER = DataWatcher.a((Class)EntityMyBat.class, DataWatcherRegistry.a);
    }
}
