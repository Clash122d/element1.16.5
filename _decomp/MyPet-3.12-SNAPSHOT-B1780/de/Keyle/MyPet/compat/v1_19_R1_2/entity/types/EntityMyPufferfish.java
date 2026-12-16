// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPufferfish;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyAquaticPet;

@EntitySize(width = 0.5f, height = 0.5f)
public class EntityMyPufferfish extends EntityMyAquaticPet
{
    private static final DataWatcherObject<Boolean> FROM_BUCKET_WATCHER;
    private static final DataWatcherObject<Integer> PUFF_WATCHER;
    
    public EntityMyPufferfish(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.puffer_fish.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.puffer_fish.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.puffer_fish.ambient";
    }
    
    @Override
    public MyPufferfish getMyPet() {
        return (MyPufferfish)this.myPet;
    }
    
    @Override
    public void updateVisuals() {
        this.ai().b((DataWatcherObject)EntityMyPufferfish.PUFF_WATCHER, (Object)this.getMyPet().getPuffState().ordinal());
    }
    
    protected void a_() {
        super.a_();
        this.ai().a((DataWatcherObject)EntityMyPufferfish.FROM_BUCKET_WATCHER, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyPufferfish.PUFF_WATCHER, (Object)0);
    }
    
    static {
        FROM_BUCKET_WATCHER = DataWatcher.a((Class)EntityMyPufferfish.class, DataWatcherRegistry.i);
        PUFF_WATCHER = DataWatcher.a((Class)EntityMyPufferfish.class, DataWatcherRegistry.b);
    }
}
