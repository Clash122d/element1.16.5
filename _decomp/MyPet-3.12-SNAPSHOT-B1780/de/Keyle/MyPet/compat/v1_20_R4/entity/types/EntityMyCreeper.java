// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyCreeper;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyCreeper extends EntityMyPet
{
    private static final DataWatcherObject<Integer> FUSE_WATCHER;
    private static final DataWatcherObject<Boolean> POWERED_WATCHER;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER;
    
    public EntityMyCreeper(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.creeper.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.creeper.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return null;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyCreeper.FUSE_WATCHER, (Object)(-1));
        builder.a((DataWatcherObject)EntityMyCreeper.POWERED_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyCreeper.UNUSED_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.ap().a((DataWatcherObject)EntityMyCreeper.POWERED_WATCHER, (Object)this.getMyPet().isPowered());
    }
    
    @Override
    public MyCreeper getMyPet() {
        return (MyCreeper)this.myPet;
    }
    
    static {
        FUSE_WATCHER = DataWatcher.a((Class)EntityMyCreeper.class, DataWatcherRegistry.b);
        POWERED_WATCHER = DataWatcher.a((Class)EntityMyCreeper.class, DataWatcherRegistry.k);
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyCreeper.class, DataWatcherRegistry.k);
    }
}
