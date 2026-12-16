// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.9f, height = 0.6f)
public class EntityMyDolphin extends EntityMyPet
{
    private static final DataWatcherObject<BlockPosition> TREASURE_POS_WATCHER;
    private static final DataWatcherObject<Boolean> GOT_FISH_WATCHER;
    private static final DataWatcherObject<Integer> MOISTNESS_WATCHER;
    
    public EntityMyDolphin(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.dolphin.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.dolphin.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.dolphin.ambient";
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyDolphin.TREASURE_POS_WATCHER, (Object)BlockPosition.ZERO);
        this.getDataWatcher().register((DataWatcherObject)EntityMyDolphin.GOT_FISH_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyDolphin.MOISTNESS_WATCHER, (Object)2400);
    }
    
    static {
        TREASURE_POS_WATCHER = DataWatcher.a((Class)EntityMyDolphin.class, DataWatcherRegistry.l);
        GOT_FISH_WATCHER = DataWatcher.a((Class)EntityMyDolphin.class, DataWatcherRegistry.i);
        MOISTNESS_WATCHER = DataWatcher.a((Class)EntityMyDolphin.class, DataWatcherRegistry.b);
    }
}
