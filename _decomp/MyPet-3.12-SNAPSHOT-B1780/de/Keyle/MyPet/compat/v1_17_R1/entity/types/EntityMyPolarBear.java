// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPolarBear;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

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
    protected String getMyPetDeathSound() {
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
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.PolarBear.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                itemStack.subtract(1);
                if (itemStack.getCount() <= 0) {
                    entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.b;
        }
        return EnumInteractionResult.d;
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
