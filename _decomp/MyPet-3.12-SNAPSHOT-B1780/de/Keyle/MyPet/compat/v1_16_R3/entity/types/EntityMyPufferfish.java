// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPufferfish;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.5f, height = 0.5f)
public class EntityMyPufferfish extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> FROM_BUCKET_WATCHER;
    private static final DataWatcherObject<Integer> PUFF_WATCHER;
    
    public EntityMyPufferfish(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.puffer_fish.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.puffer_fish.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.puffer_fish.ambient";
    }
    
    @Override
    public MyPufferfish getMyPet() {
        return (MyPufferfish)this.myPet;
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyPufferfish.PUFF_WATCHER, (Object)this.getMyPet().getPuffState().ordinal());
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyPufferfish.FROM_BUCKET_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPufferfish.PUFF_WATCHER, (Object)0);
    }
    
    static {
        FROM_BUCKET_WATCHER = DataWatcher.a((Class)EntityMyPufferfish.class, DataWatcherRegistry.i);
        PUFF_WATCHER = DataWatcher.a((Class)EntityMyPufferfish.class, DataWatcherRegistry.b);
    }
}
