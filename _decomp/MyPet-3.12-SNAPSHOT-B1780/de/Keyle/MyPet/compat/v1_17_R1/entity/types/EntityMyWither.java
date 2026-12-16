// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWither;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 1.9f, height = 3.5f)
public class EntityMyWither extends EntityMyPet
{
    private static final DataWatcherObject<Integer> TARGET_WATCHER;
    private static final DataWatcherObject<Integer> UNUSED_WATCHER_1;
    private static final DataWatcherObject<Integer> UNUSED_WATCHER_2;
    private static final DataWatcherObject<Integer> INVULNERABILITY_WATCHER;
    
    public EntityMyWither(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.wither.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.wither.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.wither.ambient";
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyWither.TARGET_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyWither.UNUSED_WATCHER_1, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyWither.UNUSED_WATCHER_2, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyWither.INVULNERABILITY_WATCHER, (Object)0);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Wither.CAN_GLIDE && !this.z && this.getMot().getY() < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyWither.INVULNERABILITY_WATCHER, (Object)(this.getMyPet().isBaby() ? 600 : 0));
    }
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.Wither.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    @Override
    public MyWither getMyPet() {
        return (MyWither)this.myPet;
    }
    
    static {
        TARGET_WATCHER = DataWatcher.a((Class)EntityMyWither.class, DataWatcherRegistry.b);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyWither.class, DataWatcherRegistry.b);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyWither.class, DataWatcherRegistry.b);
        INVULNERABILITY_WATCHER = DataWatcher.a((Class)EntityMyWither.class, DataWatcherRegistry.b);
    }
}
