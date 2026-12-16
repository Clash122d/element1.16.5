// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyEnderman;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import net.minecraft.server.v1_8_R3.EntityItem;
import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_8_R3.Item;
import net.minecraft.server.v1_8_R3.EntityLiving;
import org.bukkit.inventory.ItemStack;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 2.55f)
public class EntityMyEnderman extends EntityMyPet
{
    public EntityMyEnderman(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public int getBlockData() {
        return (this.getMyPet().getBlock() != null) ? this.getMyPet().getBlock().getData().getData() : 0;
    }
    
    public int getBlockID() {
        return (this.getMyPet().getBlock() != null) ? this.getMyPet().getBlock().getTypeId() : 0;
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.endermen.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.endermen.hit";
    }
    
    @Override
    protected String getLivingSound() {
        return this.getMyPet().isScreaming() ? "mob.endermen.scream" : "mob.endermen.idle";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final net.minecraft.server.v1_8_R3.ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SHEARS && this.getMyPet().hasBlock() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem a;
                final EntityItem entityitem = a = this.a(CraftItemStack.asNMSCopy(this.getMyPet().getBlock()), 1.0f);
                a.motY += this.random.nextFloat() * 0.05f;
                final EntityItem entityItem = entityitem;
                entityItem.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                final EntityItem entityItem2 = entityitem;
                entityItem2.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                this.makeSound("mob.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setBlock(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (this.getMyPet().getBlock() == null && Util.isBetween(1, 255, Item.getId(itemStack.getItem())) && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setBlock(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final net.minecraft.server.v1_8_R3.ItemStack itemStack2 = itemStack;
                    if (--itemStack2.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (net.minecraft.server.v1_8_R3.ItemStack)null);
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(16, (Object)0);
        this.datawatcher.a(17, (Object)0);
        this.datawatcher.a(18, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.watch(16, (Object)(short)(this.getBlockID() & 0xFF));
        this.datawatcher.watch(17, (Object)(byte)(this.getBlockData() & 0xFF));
        this.datawatcher.watch(18, (Object)(byte)(this.getMyPet().isScreaming() ? 1 : 0));
    }
    
    @Override
    protected void doMyPetTick() {
        super.doMyPetTick();
        final BehaviorImpl skill = this.getMyPet().getSkills().get(BehaviorImpl.class);
        final Behavior.BehaviorMode behavior = skill.getBehavior();
        if (behavior == Behavior.BehaviorMode.Aggressive) {
            if (!this.getMyPet().isScreaming()) {
                this.getMyPet().setScreaming(true);
            }
        }
        else if (this.getMyPet().isScreaming()) {
            this.getMyPet().setScreaming(false);
        }
    }
    
    @Override
    public MyEnderman getMyPet() {
        return (MyEnderman)this.myPet;
    }
}
