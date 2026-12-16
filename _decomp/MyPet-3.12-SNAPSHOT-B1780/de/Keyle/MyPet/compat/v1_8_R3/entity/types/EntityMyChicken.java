// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyChicken;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.ItemStack;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.4f, height = 0.7f)
public class EntityMyChicken extends EntityMyPet
{
    private int nextEggTimer;
    
    public EntityMyChicken(final World world, final MyPet myPet) {
        super(world, myPet);
        this.nextEggTimer = this.random.nextInt(6000) + 6000;
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.chicken.hurt";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.chicken.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.chicken.say";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && Configuration.MyPet.Chicken.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (!entityhuman.abilities.canInstantlyBuild) {
                final ItemStack itemStack2 = itemStack;
                if (--itemStack2.count <= 0) {
                    entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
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
        this.datawatcher.a(12, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        if (this.getMyPet().isBaby()) {
            this.datawatcher.watch(12, (Object)(-128));
        }
        else {
            this.datawatcher.watch(12, (Object)0);
        }
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Chicken.CAN_GLIDE && !this.onGround && this.motY < 0.0) {
            this.motY *= 0.6;
        }
        if (Configuration.MyPet.Chicken.CAN_LAY_EGGS && this.canUseItem() && --this.nextEggTimer <= 0) {
            this.world.makeSound((Entity)this, "mob.chicken.plop", 1.0f, (this.random.nextFloat() - this.random.nextFloat()) * 0.2f + 1.0f);
            this.a(Items.EGG, 1);
            this.nextEggTimer = this.random.nextInt(6000) + 6000;
        }
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.chicken.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyChicken getMyPet() {
        return (MyChicken)this.myPet;
    }
    
    @Override
    public void e(final float f, final float f1) {
        if (!Configuration.MyPet.Chicken.CAN_GLIDE) {
            super.e(f, f1);
        }
    }
}
