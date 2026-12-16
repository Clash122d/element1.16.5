// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPolarBear;
import net.minecraft.server.v1_16_R3.Entity;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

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
        return "entity.polar_bear.ambient" + (this.getMyPet().isBaby() ? "_baby" : "");
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.PolarBear.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                itemStack.subtract(1);
                if (itemStack.getCount() <= 0) {
                    entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.CONSUME;
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyPolarBear.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPolarBear.REAR_WATCHER, (Object)false);
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            flag = super.attack(entity);
            if (flag) {
                this.getDataWatcher().set((DataWatcherObject)EntityMyPolarBear.REAR_WATCHER, (Object)true);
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
            this.getDataWatcher().set((DataWatcherObject)EntityMyPolarBear.REAR_WATCHER, (Object)false);
            this.rearCounter = -1;
        }
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyPolarBear.AGE_WATCHER, (Object)this.getMyPet().isBaby());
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMyPolarBear.class, DataWatcherRegistry.i);
        REAR_WATCHER = DataWatcher.a((Class)EntityMyPolarBear.class, DataWatcherRegistry.i);
    }
}
