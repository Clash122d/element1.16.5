// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 0.5f, height = 0.45f)
public class EntityMyBat extends EntityMyPet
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
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyBat.HANGING_WATCHER, (Object)(-2));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Bat.CAN_GLIDE && !this.z && this.getMot().getY() < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.Bat.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    static {
        HANGING_WATCHER = DataWatcher.a((Class)EntityMyBat.class, DataWatcherRegistry.a);
    }
}
