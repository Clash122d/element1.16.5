// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPolarBear;
import net.minecraft.server.v1_12_R1.Entity;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 1.3f, height = 1.4f)
public class EntityMyPolarBear extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Boolean> REAR_WATCHER;
    int rearCounter;
    
    public EntityMyPolarBear(final World world, final MyPet myPet) {
        super(world, myPet);
        this.rearCounter = -1;
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.polar_bear.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.polar_bear.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        if (this.getMyPet().isBaby()) {
            return "entity.polar_bear.baby_ambient";
        }
        return "entity.polar_bear.ambient";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.PolarBear.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (!entityhuman.abilities.canInstantlyBuild) {
                itemStack.subtract(1);
                if (itemStack.getCount() <= 0) {
                    entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                }
            }
            this.getMyPet().setBaby(false);
            return true;
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyPolarBear.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyPolarBear.REAR_WATCHER, (Object)false);
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            flag = super.attack(entity);
            if (flag) {
                this.datawatcher.set((DataWatcherObject)EntityMyPolarBear.REAR_WATCHER, (Object)true);
                this.rearCounter = 10;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.rearCounter > -1 && this.rearCounter-- == 0) {
            this.datawatcher.set((DataWatcherObject)EntityMyPolarBear.REAR_WATCHER, (Object)false);
            this.rearCounter = -1;
        }
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyPolarBear.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.polar_bear.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyPolarBear getMyPet() {
        return (MyPolarBear)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyPolarBear.class, DataWatcherRegistry.h);
        REAR_WATCHER = DataWatcher.a((Class)EntityMyPolarBear.class, DataWatcherRegistry.h);
    }
}
