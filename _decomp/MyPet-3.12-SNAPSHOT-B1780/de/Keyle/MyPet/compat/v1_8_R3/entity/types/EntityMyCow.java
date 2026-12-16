// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyCow;
import net.minecraft.server.v1_8_R3.ItemStack;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyCow extends EntityMyPet
{
    public EntityMyCow(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.cow.hurt";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.cow.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.cow.say";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.BUCKET && Configuration.MyPet.Cow.CAN_GIVE_MILK) {
                final ItemStack milkBucket = new ItemStack(Items.MILK_BUCKET, 1, 0);
                final ItemStack itemStack2 = itemStack;
                --itemStack2.count;
                if (itemStack.count <= 0) {
                    entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, milkBucket);
                }
                else if (!entityhuman.inventory.pickup(milkBucket)) {
                    entityhuman.drop(milkBucket, true);
                }
                return true;
            }
            if (Configuration.MyPet.Cow.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack3 = itemStack;
                    if (--itemStack3.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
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
    public void playStepSound() {
        this.makeSound("mob.cow.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyCow getMyPet() {
        return (MyCow)this.myPet;
    }
}
