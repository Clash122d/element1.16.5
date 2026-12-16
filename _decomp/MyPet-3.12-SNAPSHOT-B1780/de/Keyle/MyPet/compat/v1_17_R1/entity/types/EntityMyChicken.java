// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyChicken;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.Items;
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

@EntitySize(width = 0.4f, height = 0.7f)
public class EntityMyChicken extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private int nextEggTimer;
    
    public EntityMyChicken(final World world, final MyPet myPet) {
        super(world, myPet);
        this.nextEggTimer = this.Q.nextInt(6000) + 6000;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.chicken.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.chicken.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.chicken.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && Configuration.MyPet.Chicken.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.getDataWatcher().register((DataWatcherObject)EntityMyChicken.AGE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyChicken.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Chicken.CAN_GLIDE && !this.z && this.getMot().getY() < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
        }
        if (Configuration.MyPet.Chicken.CAN_LAY_EGGS && this.canUseItem() && --this.nextEggTimer <= 0) {
            this.makeSound("entity.chicken.egg", 1.0f, (this.Q.nextFloat() - this.Q.nextFloat()) * 0.2f + 1.0f);
            this.a((IMaterial)Items.oo, 1);
            this.nextEggTimer = this.Q.nextInt(6000) + 6000;
        }
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.chicken.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyChicken getMyPet() {
        return (MyChicken)this.myPet;
    }
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.Chicken.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyChicken.class, DataWatcherRegistry.i);
    }
}
