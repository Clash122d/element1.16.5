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

@EntitySize(width = 0.7f, height = 0.45f)
public class EntityMyCaveSpider extends EntityMyPet
{
    private static final DataWatcherObject<Byte> UNUSED_WATCHER;
    
    public EntityMyCaveSpider(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.spider.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.spider.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.spider.ambient";
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyCaveSpider.UNUSED_WATCHER, (Object)0);
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.spider.step", 0.15f, 1.0f);
    }
    
    static {
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyCaveSpider.class, DataWatcherRegistry.a);
    }
}
