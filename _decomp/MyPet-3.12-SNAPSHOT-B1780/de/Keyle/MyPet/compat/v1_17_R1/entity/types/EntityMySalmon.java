// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyAquaticPet;

@EntitySize(width = 0.7f, height = 0.4f)
public class EntityMySalmon extends EntityMyAquaticPet
{
    private static final DataWatcherObject<Boolean> FROM_BUCKET_WATCHER;
    
    public EntityMySalmon(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.salmon.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.salmon.flop";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.salmon.ambient";
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMySalmon.FROM_BUCKET_WATCHER, (Object)false);
    }
    
    static {
        FROM_BUCKET_WATCHER = DataWatcher.a((Class)EntityMySalmon.class, DataWatcherRegistry.i);
    }
}
