// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWither;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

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
    protected String getDeathSound() {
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
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyWither.TARGET_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyWither.UNUSED_WATCHER_1, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyWither.UNUSED_WATCHER_2, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyWither.INVULNERABILITY_WATCHER, (Object)0);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Wither.CAN_GLIDE && !this.onGround && this.motY < 0.0) {
            this.motY *= 0.6;
        }
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyWither.INVULNERABILITY_WATCHER, (Object)(this.getMyPet().isBaby() ? 600 : 0));
    }
    
    @Override
    public void e(final float f, final float f1) {
        if (!Configuration.MyPet.Wither.CAN_GLIDE) {
            super.e(f, f1);
        }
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
