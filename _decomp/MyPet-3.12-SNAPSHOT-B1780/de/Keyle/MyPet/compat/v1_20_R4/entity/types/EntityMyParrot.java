// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.types.MyParrot;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyFlyingPet;

@EntitySize(width = 0.5f, height = 0.9f)
public class EntityMyParrot extends EntityMyFlyingPet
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
    protected String getMyPetDeathSound() {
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
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyParrot.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyParrot.SIT_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyParrot.OWNER_WATCHER, (Object)Optional.empty());
        builder.a((DataWatcherObject)EntityMyParrot.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.ap().a((DataWatcherObject)EntityMyParrot.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Parrot.CAN_GLIDE && !this.aI && this.ds().b() < 0.0) {
            this.h(this.ds().d(1.0, 0.6, 1.0));
        }
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.k);
        SIT_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.r);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyParrot.class, DataWatcherRegistry.b);
    }
}
