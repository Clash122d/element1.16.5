// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyEvoker;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.95f)
public class EntityMyEvoker extends EntityMyPet
{
    protected static final DataWatcherObject<Byte> SPELL_WATCHER;
    
    public EntityMyEvoker(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.evocation_illager.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.evocation_illager.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.evocation_illager.ambient";
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyEvoker.SPELL_WATCHER, (Object)0);
    }
    
    @Override
    public MyEvoker getMyPet() {
        return (MyEvoker)this.myPet;
    }
    
    static {
        SPELL_WATCHER = DataWatcher.a((Class)EntityMyEvoker.class, DataWatcherRegistry.a);
    }
}
