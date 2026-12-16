// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.types.MyParrot;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.5f, height = 0.9f)
public class EntityMyParrot extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SIT_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    
    public EntityMyParrot(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    public MyParrot getMyPet() {
        return (MyParrot)this.myPet;
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.parrot.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.parrot.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.parrot.ambient";
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyParrot.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyParrot.SIT_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyParrot.OWNER_WATCHER, (Object)Optional.absent());
        this.datawatcher.register((DataWatcherObject)EntityMyParrot.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyParrot.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Parrot.CAN_GLIDE && !this.onGround && this.motY < 0.0) {
            this.motY *= 0.6;
        }
    }
    
    @Override
    public void e(final float f, final float f1) {
        if (!Configuration.MyPet.Parrot.CAN_GLIDE) {
            super.e(f, f1);
        }
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.h);
        SIT_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.m);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.b);
    }
}
