// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTropicalFish;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.5f, height = 0.4f)
public class EntityMyTropicalFish extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> FROM_BUCKET_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    
    public EntityMyTropicalFish(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.tropical_fish.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.tropical_fish.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.tropical_fish.ambient";
    }
    
    @Override
    public MyTropicalFish getMyPet() {
        return (MyTropicalFish)this.myPet;
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyTropicalFish.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyTropicalFish.FROM_BUCKET_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTropicalFish.VARIANT_WATCHER, (Object)0);
    }
    
    static {
        FROM_BUCKET_WATCHER = DataWatcher.a((Class)EntityMyTropicalFish.class, DataWatcherRegistry.i);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyTropicalFish.class, DataWatcherRegistry.b);
    }
}
