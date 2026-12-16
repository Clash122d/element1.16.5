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

@EntitySize(width = 0.5f, height = 0.3f)
public class EntityMyCod extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> FROM_BUCKET_WATCHER;
    
    public EntityMyCod(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.cod.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.cod.flop";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.cod.ambient";
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyCod.FROM_BUCKET_WATCHER, (Object)false);
    }
    
    static {
        FROM_BUCKET_WATCHER = DataWatcher.a((Class)EntityMyCod.class, DataWatcherRegistry.i);
    }
}
