// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyWolf;
import net.minecraft.server.v1_8_R3.EnumParticle;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.Entity;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.DyeColor;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.64f)
public class EntityMyWolf extends EntityMyPet
{
    protected boolean shaking;
    protected boolean isWet;
    protected float shakeCounter;
    
    public EntityMyWolf(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final int i = this.datawatcher.getByte(16);
        if (sitting) {
            this.datawatcher.watch(16, (Object)(byte)(i | 0x1));
        }
        else {
            this.datawatcher.watch(16, (Object)(byte)(i & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.wolf.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.wolf.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return (this.random.nextInt(5) == 0) ? ((this.getHealth() * 100.0f / this.getMaxHealth() <= 25.0f) ? "mob.wolf.whine" : "mob.wolf.panting") : "mob.wolf.bark";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.DYE && itemStack.getData() != this.getMyPet().getCollarColor().getWoolData()) {
                if (itemStack.getData() <= 15) {
                    if (this.getOwner().getPlayer().isSneaking()) {
                        this.getMyPet().setCollarColor(DyeColor.getByWoolData((byte)itemStack.getData()));
                        if (!entityhuman.abilities.canInstantlyBuild) {
                            final ItemStack itemStack2 = itemStack;
                            if (--itemStack2.count <= 0) {
                                entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, (ItemStack)null);
                            }
                        }
                        return true;
                    }
                    this.datawatcher.watch(20, (Object)0);
                    this.updateVisuals();
                    return false;
                }
            }
            else if (Configuration.MyPet.Wolf.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.datawatcher.a(17, (Object)"");
        this.datawatcher.a(18, (Object)30.0f);
        this.datawatcher.a(19, (Object)0);
        this.datawatcher.a(20, (Object)14);
    }
    
    @Override
    public void updateVisuals() {
        if (this.getMyPet().isBaby()) {
            this.datawatcher.watch(12, (Object)(-128));
        }
        else {
            this.datawatcher.watch(12, (Object)0);
        }
        final int i = this.datawatcher.getByte(16);
        if (this.getMyPet().isTamed()) {
            this.datawatcher.watch(16, (Object)(byte)(i | 0x4));
        }
        else {
            this.datawatcher.watch(16, (Object)(byte)(i & 0xFFFFFFFB));
        }
        final byte b0 = this.datawatcher.getByte(16);
        if (this.getMyPet().isAngry()) {
            this.datawatcher.watch(16, (Object)(byte)(b0 | 0x2));
        }
        else {
            this.datawatcher.watch(16, (Object)(byte)(b0 & 0xFFFFFFFD));
        }
        this.datawatcher.watch(20, (Object)this.getMyPet().getCollarColor().getWoolData());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isWet && !this.shaking && this.onGround) {
            this.shaking = true;
            this.shakeCounter = 0.0f;
            this.world.broadcastEntityEffect((Entity)this, (byte)8);
        }
        if (this.U()) {
            this.isWet = true;
            this.shaking = false;
            this.shakeCounter = 0.0f;
        }
        else if ((this.isWet || this.shaking) && this.shaking) {
            if (this.shakeCounter == 0.0f) {
                this.makeSound("mob.wolf.shake", 1.0f, (this.random.nextFloat() - this.random.nextFloat()) * 0.2f + 1.0f);
            }
            this.shakeCounter += 0.05f;
            if (this.shakeCounter - 0.05f >= 2.0f) {
                this.isWet = false;
                this.shaking = false;
                this.shakeCounter = 0.0f;
            }
            if (this.shakeCounter > 0.4f) {
                final float locY = (float)this.getBoundingBox().b;
                for (int i = (int)(MathHelper.sin((this.shakeCounter - 0.4f) * 3.141593f) * 7.0f); i >= 0; --i) {
                    final float offsetX = (this.random.nextFloat() * 2.0f - 1.0f) * this.width * 0.5f;
                    final float offsetZ = (this.random.nextFloat() * 2.0f - 1.0f) * this.width * 0.5f;
                    this.world.addParticle(EnumParticle.WATER_SPLASH, this.locX + offsetX, (double)(locY + 0.8f), this.locZ + offsetZ, this.motX, this.motY, this.motZ, new int[0]);
                }
            }
        }
        final float tailHeight = 30.0f * this.getHealth() / this.getMaxHealth();
        if (this.datawatcher.getFloat(18) != tailHeight) {
            this.datawatcher.watch(18, (Object)tailHeight);
        }
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.wolf.step", 0.15f, 1.0f);
    }
    
    @Override
    public void setHealth(final float i) {
        super.setHealth(i);
        final float tailHeight = 30.0f * this.getHealth() / this.getMaxHealth();
        this.datawatcher.watch(18, (Object)tailHeight);
    }
    
    @Override
    public MyWolf getMyPet() {
        return (MyWolf)this.myPet;
    }
}
