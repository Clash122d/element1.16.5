// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyIronGolem;
import net.minecraft.server.v1_8_R3.EntityItem;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.Item;
import net.minecraft.server.v1_8_R3.Blocks;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 2.9f)
public class EntityMyIronGolem extends EntityMyPet
{
    int flowerCounter;
    boolean flower;
    
    public EntityMyIronGolem(final World world, final MyPet myPet) {
        super(world, myPet);
        this.flowerCounter = 0;
        this.flower = false;
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            this.world.broadcastEntityEffect((Entity)this, (byte)4);
            flag = super.attack(entity);
            if (Configuration.MyPet.IronGolem.CAN_TOSS_UP && flag) {
                entity.motY += 0.4000000059604645;
                this.world.makeSound((Entity)this, "mob.irongolem.throw", 1.0f, 1.0f);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.irongolem.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.irongolem.hit";
    }
    
    @Override
    protected String getLivingSound() {
        return null;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(16, (Object)0);
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Item.getItemOf((Block)Blocks.RED_FLOWER) && !this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setFlower(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack2 = itemStack;
                    if (--itemStack2.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem a;
                final EntityItem entityitem = a = this.a(CraftItemStack.asNMSCopy(this.getMyPet().getFlower()), 1.0f);
                a.motY += this.random.nextFloat() * 0.05f;
                final EntityItem entityItem = entityitem;
                entityItem.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                final EntityItem entityItem2 = entityitem;
                entityItem2.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                this.makeSound("mob.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setFlower(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void updateVisuals() {
        this.flower = this.getMyPet().hasFlower();
        this.flowerCounter = 0;
    }
    
    @Override
    public MyIronGolem getMyPet() {
        return (MyIronGolem)this.myPet;
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.irongolem.walk", 1.0f, 1.0f);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.flower && this.flowerCounter-- <= 0) {
            this.world.broadcastEntityEffect((Entity)this, (byte)11);
            this.flowerCounter = 300;
        }
    }
}
