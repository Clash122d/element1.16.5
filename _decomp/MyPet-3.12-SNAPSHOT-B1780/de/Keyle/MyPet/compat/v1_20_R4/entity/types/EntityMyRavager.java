// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyRavager;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyPet;

@EntitySize(width = 1.95f, height = 2.2f)
public class EntityMyRavager extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> RAID_WATCHER;
    
    public EntityMyRavager(final World world, final MyPet myPet) {
        super(world, myPet);
        this.indirectRiding = true;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.ravager.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.ravager.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.ravager.ambient";
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyRavager.RAID_WATCHER, (Object)false);
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.ravager.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyRavager getMyPet() {
        return (MyRavager)this.myPet;
    }
    
    static {
        RAID_WATCHER = DataWatcher.a((Class)EntityMyRavager.class, DataWatcherRegistry.k);
    }
}
