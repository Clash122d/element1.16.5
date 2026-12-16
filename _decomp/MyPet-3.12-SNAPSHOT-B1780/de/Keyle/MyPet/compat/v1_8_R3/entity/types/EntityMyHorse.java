// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.MathHelper;
import org.bukkit.Material;
import net.minecraft.server.v1_8_R3.EntityItem;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.Item;
import net.minecraft.server.v1_8_R3.Blocks;
import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.types.MyHorse;
import net.minecraft.server.v1_8_R3.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 1.6f)
public class EntityMyHorse extends EntityMyPet
{
    int soundCounter;
    int rearCounter;
    
    public EntityMyHorse(final World world, final MyPet myPet) {
        super(world, myPet);
        this.soundCounter = 0;
        this.rearCounter = -1;
    }
    
    private void applyVisual(final int value, final boolean flag) {
        final int i = this.datawatcher.getInt(16);
        if (flag) {
            this.datawatcher.watch(16, (Object)(i | value));
        }
        else {
            this.datawatcher.watch(16, (Object)(i & ~value));
        }
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            flag = super.attack(entity);
            if (flag) {
                this.applyVisual(64, true);
                this.rearCounter = 10;
                if (this.getMyPet().getHorseType() == 0) {
                    this.world.makeSound((Entity)this, "mob.horse.angry", 1.0f, 1.0f);
                }
                else if (this.getMyPet().getHorseType() == 2 || this.getMyPet().getHorseType() == 1) {
                    this.world.makeSound((Entity)this, "mob.horse.donkey.angry", 1.0f, 1.0f);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    protected String getDeathSound() {
        final int horseType = this.getMyPet().getHorseType();
        if (horseType == 3) {
            return "mob.horse.zombie.death";
        }
        if (horseType == 4) {
            return "mob.horse.skeleton.death";
        }
        if (horseType == 1 || horseType == 2) {
            return "mob.horse.donkey.death";
        }
        return "mob.horse.death";
    }
    
    @Override
    protected String getHurtSound() {
        final int horseType = ((MyHorse)this.myPet).getHorseType();
        if (horseType == 3) {
            return "mob.horse.zombie.hit";
        }
        if (horseType == 4) {
            return "mob.horse.skeleton.hit";
        }
        if (horseType == 1 || horseType == 2) {
            return "mob.horse.donkey.hit";
        }
        return "mob.horse.hit";
    }
    
    @Override
    protected String getLivingSound() {
        if (!this.playIdleSound()) {
            return null;
        }
        final int horseType = ((MyHorse)this.myPet).getHorseType();
        if (horseType == 3) {
            return "mob.horse.zombie.idle";
        }
        if (horseType == 4) {
            return "mob.horse.skeleton.idle";
        }
        if (horseType == 1 || horseType == 2) {
            return "mob.horse.donkey.idle";
        }
        return "mob.horse.idle";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SADDLE && !this.getMyPet().hasSaddle() && !this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack2 = itemStack;
                    if (--itemStack2.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Item.getItemOf((Block)Blocks.CHEST) && this.getOwner().getPlayer().isSneaking() && !this.getMyPet().hasChest() && !this.getMyPet().isBaby() && this.canEquip()) {
                this.getMyPet().setChest(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack3 = itemStack;
                    if (--itemStack3.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                return true;
            }
            if (this.getHorseArmorId(CraftItemStack.asBukkitCopy(itemStack)) > 0 && !this.getMyPet().hasArmor() && this.getMyPet().getHorseType() == 0 && !this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setArmor(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack4 = itemStack;
                    if (--itemStack4.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasArmor()) {
                    final EntityItem a;
                    final EntityItem entityitem = a = this.a(CraftItemStack.asNMSCopy(this.getMyPet().getArmor()), 1.0f);
                    a.motY += this.random.nextFloat() * 0.05f;
                    final EntityItem entityItem = entityitem;
                    entityItem.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                    final EntityItem entityItem2 = entityitem;
                    entityItem2.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                }
                if (this.getMyPet().hasChest()) {
                    final EntityItem a2;
                    final EntityItem entityitem = a2 = this.a(CraftItemStack.asNMSCopy(this.getMyPet().getChest()), 1.0f);
                    a2.motY += this.random.nextFloat() * 0.05f;
                    final EntityItem entityItem3 = entityitem;
                    entityItem3.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                    final EntityItem entityItem4 = entityitem;
                    entityItem4.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                }
                if (this.getMyPet().hasSaddle()) {
                    final EntityItem a3;
                    final EntityItem entityitem = a3 = this.a(CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()), 1.0f);
                    a3.motY += this.random.nextFloat() * 0.05f;
                    final EntityItem entityItem5 = entityitem;
                    entityItem5.motX += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                    final EntityItem entityItem6 = entityitem;
                    entityItem6.motZ += (this.random.nextFloat() - this.random.nextFloat()) * 0.1f;
                }
                this.makeSound("mob.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setSaddle(null);
                this.getMyPet().setArmor(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Horse.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack5 = itemStack;
                    if (--itemStack5.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
        }
        return false;
    }
    
    private int getHorseArmorId(final org.bukkit.inventory.ItemStack itemstack) {
        if (itemstack == null) {
            return 0;
        }
        final Material item = itemstack.getType();
        return (item == Material.DIAMOND_BARDING) ? 3 : ((item == Material.GOLD_BARDING) ? 2 : ((item == Material.IRON_BARDING) ? 1 : 0));
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(12, (Object)0);
        this.datawatcher.a(16, (Object)0);
        this.datawatcher.a(19, (Object)0);
        this.datawatcher.a(20, (Object)0);
        this.datawatcher.a(21, (Object)String.valueOf(""));
        this.datawatcher.a(22, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        if (this.getMyPet().isBaby()) {
            this.datawatcher.watch(12, (Object)(byte)MathHelper.clamp(-24000, -1, 1));
        }
        else {
            this.datawatcher.watch(12, (Object)0);
        }
        this.datawatcher.watch(22, (Object)this.getHorseArmorId(this.getMyPet().getArmor()));
        this.datawatcher.watch(19, (Object)this.getMyPet().getHorseType());
        this.datawatcher.watch(20, (Object)this.getMyPet().getVariant());
        this.applyVisual(8, this.getMyPet().hasChest());
        this.applyVisual(4, this.getMyPet().hasSaddle());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!this.hasRider && this.rearCounter > -1 && this.rearCounter-- == 0) {
            this.applyVisual(64, false);
            this.rearCounter = -1;
        }
    }
    
    @Override
    public void playStepSound(final BlockPosition pos, final Block block) {
        Block.StepSound localStepSound = block.stepSound;
        if (this.world.getType(pos) == Blocks.SNOW) {
            localStepSound = Blocks.SNOW.stepSound;
        }
        if (!block.getMaterial().isLiquid()) {
            final int horseType = this.getMyPet().getHorseType();
            if (this.passenger != null && horseType != 1 && horseType != 2) {
                ++this.soundCounter;
                if (this.soundCounter > 5 && this.soundCounter % 3 == 0) {
                    this.makeSound("mob.horse.gallop", localStepSound.getVolume1() * 0.15f, localStepSound.getVolume2());
                    if (horseType == 0 && this.random.nextInt(10) == 0) {
                        this.makeSound("mob.horse.breathe", localStepSound.getVolume1() * 0.6f, localStepSound.getVolume2());
                    }
                }
                else if (this.soundCounter <= 5) {
                    this.makeSound("mob.horse.wood", localStepSound.getVolume1() * 0.15f, localStepSound.getVolume2());
                }
            }
            else if (localStepSound == Block.f) {
                this.makeSound("mob.horse.wood", localStepSound.getVolume1() * 0.15f, localStepSound.getVolume2());
            }
            else {
                this.makeSound("mob.horse.soft", localStepSound.getVolume1() * 0.15f, localStepSound.getVolume2());
            }
        }
    }
    
    @Override
    public MyHorse getMyPet() {
        return (MyHorse)this.myPet;
    }
}
