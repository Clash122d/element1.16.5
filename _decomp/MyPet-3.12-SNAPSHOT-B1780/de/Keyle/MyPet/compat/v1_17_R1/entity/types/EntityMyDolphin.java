// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import org.bukkit.Location;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.core.BlockPosition;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyAquaticPet;

@EntitySize(width = 0.9f, height = 0.6f)
public class EntityMyDolphin extends EntityMyAquaticPet
{
    public boolean canDolphinjump;
    private static final DataWatcherObject<BlockPosition> TREASURE_POS_WATCHER;
    private static final DataWatcherObject<Boolean> GOT_FISH_WATCHER;
    private static final DataWatcherObject<Integer> MOISTNESS_WATCHER;
    
    public EntityMyDolphin(final World world, final MyPet myPet) {
        super(world, myPet);
        this.canDolphinjump = false;
    }
    
    @Override
    protected String getMyPetDeathSound() {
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
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!this.isInWater() && this.Q.nextBoolean()) {
            MyPetApi.getPlatformHelper().playParticleEffect(this.myPet.getLocation().get().add(0.0, 0.7, 0.0), ParticleCompat.WATER_SPLASH.get(), 0.2f, 0.2f, 0.2f, 0.5f, 10, 20);
        }
        if (!this.canDolphinjump && this.t.getType(new BlockPosition(this.cW(), this.cY() + 3, this.dc())).getMaterial().isLiquid()) {
            this.canDolphinjump = true;
        }
        if (this.canDolphinjump && this.z && !this.aO()) {
            this.canDolphinjump = false;
        }
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyDolphin.TREASURE_POS_WATCHER, (Object)BlockPosition.b);
        this.getDataWatcher().register((DataWatcherObject)EntityMyDolphin.GOT_FISH_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyDolphin.MOISTNESS_WATCHER, (Object)2400);
    }
    
    static {
        TREASURE_POS_WATCHER = DataWatcher.a((Class)EntityMyDolphin.class, DataWatcherRegistry.l);
        GOT_FISH_WATCHER = DataWatcher.a((Class)EntityMyDolphin.class, DataWatcherRegistry.i);
        MOISTNESS_WATCHER = DataWatcher.a((Class)EntityMyDolphin.class, DataWatcherRegistry.b);
    }
}
