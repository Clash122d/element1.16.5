// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_8_R3.entity.ai.movement.EatGrass;
import de.Keyle.MyPet.api.entity.types.MySheep;
import net.minecraft.server.v1_8_R3.EntityItem;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.Blocks;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.DyeColor;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.2349999f)
public class EntityMySheep extends EntityMyPet
{
    public EntityMySheep(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.sheep.say";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.sheep.say";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.sheep.say";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.DYE && itemStack.getData() <= 15 && itemStack.getData() != this.getMyPet().getColor().getDyeData() && !this.getMyPet().isSheared()) {
                this.getMyPet().setColor(DyeColor.getByDyeData((byte)itemStack.getData()));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack2 = itemStack;
                    if (--itemStack2.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && Configuration.MyPet.Sheep.CAN_BE_SHEARED && !this.getMyPet().isSheared()) {
                this.getMyPet().setSheared(true);
                for (int woolDropCount = 1 + this.random.nextInt(3), j = 0; j < woolDropCount; ++j) {
                    final EntityItem a;
                    final EntityItem entityitem = a = this.a(new ItemStack(Blocks.WOOL, 1, this.getMyPet().getColor().ordinal()), 1.0f);
                    a.motY += this.random.nextFloat() * 0.05000000074505806;
                    final EntityItem entityItem = entityitem;
                    entityItem.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                    final EntityItem entityItem2 = entityitem;
                    entityItem2.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                }
                this.makeSound("mob.sheep.shear", 1.0f, 1.0f);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Sheep.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        final byte data = (byte)(this.getMyPet().isSheared() ? 16 : 0);
        this.datawatcher.watch(16, (Object)(byte)((data & 0xF0) | (this.getMyPet().getColor().ordinal() & 0xF)));
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.sheep.step", 0.15f, 1.0f);
    }
    
    @Override
    public MySheep getMyPet() {
        return (MySheep)this.myPet;
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.addGoal("EatGrass", new EatGrass(this));
    }
}
