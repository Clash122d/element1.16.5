// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyPig;
import net.minecraft.server.v1_8_R3.EntityItem;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 0.9f)
public class EntityMyPig extends EntityMyPet
{
    public EntityMyPig(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.pig.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.pig.say";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.pig.say";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SADDLE && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack2 = itemStack;
                    if (--itemStack2.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem a;
                final EntityItem entityitem = a = this.a(CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()), 1.0f);
                a.motY += this.random.nextFloat() * 0.05f;
                final EntityItem entityItem = entityitem;
                entityItem.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                final EntityItem entityItem2 = entityitem;
                entityItem2.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                this.makeSound("mob.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setSaddle(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Pig.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.datawatcher.a(16, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        if (this.getMyPet().isBaby()) {
            this.datawatcher.watch(12, (Object)(-128));
        }
        else {
            this.datawatcher.watch(12, (Object)0);
        }
        if (this.getMyPet().hasSaddle()) {
            this.datawatcher.watch(16, (Object)1);
        }
        else {
            this.datawatcher.watch(16, (Object)0);
        }
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.pig.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyPig getMyPet() {
        return (MyPig)this.myPet;
    }
}
