// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 0.4f)
public class EntityMySalmon extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> FROM_BUCKET_WATCHER;
    
    public EntityMySalmon(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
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
