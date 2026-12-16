// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyBlaze;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.7f)
public class EntityMyBlaze extends EntityMyPet
{
    public EntityMyBlaze(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.blaze.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.blaze.hit";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.blaze.breathe";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (this.getMyPet().isOnFire() && itemStack.getItem() == Items.GLASS_BOTTLE && itemStack.getData() == 0 && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setOnFire(false);
                this.makeSound("random.fizz", 1.0f, 1.0f);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    final ItemStack itemStack2 = itemStack;
                    if (--itemStack2.count <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, new ItemStack(Items.GLASS_BOTTLE));
                    }
                    else if (!entityhuman.inventory.pickup(new ItemStack(Items.GLASS_BOTTLE))) {
                        entityhuman.drop(new ItemStack(Items.GLASS_BOTTLE), true);
                    }
                }
                return true;
            }
            if (!this.getMyPet().isOnFire() && itemStack.getItem() == Items.FLINT_AND_STEEL && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setOnFire(true);
                this.makeSound("fire.ignite", 1.0f, 1.0f);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().a(16, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.watch(16, (Object)(byte)(this.getMyPet().isOnFire() ? 1 : 0));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Blaze.CAN_GLIDE && !this.onGround && this.motY < 0.0) {
            this.motY *= 0.6;
        }
    }
    
    @Override
    public MyBlaze getMyPet() {
        return (MyBlaze)this.myPet;
    }
    
    @Override
    public void e(final float f, final float f1) {
        if (!Configuration.MyPet.Blaze.CAN_GLIDE) {
            super.e(f, f1);
        }
    }
}
