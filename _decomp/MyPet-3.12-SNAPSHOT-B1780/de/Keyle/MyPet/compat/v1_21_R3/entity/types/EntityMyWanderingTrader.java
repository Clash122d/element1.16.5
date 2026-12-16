// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWanderingTrader;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyWanderingTrader extends EntityMyPet
{
    private static final DataWatcherObject<Integer> UNUSED_WATCHER;
    
    public EntityMyWanderingTrader(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.villager.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.villager.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.villager.ambient";
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        if (MyPetApi.getCompatUtil().isCompatible("1.14.1")) {
            builder.a((DataWatcherObject)EntityMyWanderingTrader.UNUSED_WATCHER, (Object)0);
        }
    }
    
    @Override
    public MyWanderingTrader getMyPet() {
        return (MyWanderingTrader)this.myPet;
    }
    
    static {
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyWanderingTrader.class, DataWatcherRegistry.b);
    }
}
