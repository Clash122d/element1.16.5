// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity.types;

import de.Keyle.MyPet.api.entity.types.MyRabbit;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.ItemStack;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_8_R3.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.7f)
public class EntityMyRabbit extends EntityMyPet
{
    int jumpDelay;
    
    public EntityMyRabbit(final World world, final MyPet myPet) {
        super(world, myPet);
        this.jumpDelay = this.random.nextInt(20) + 10;
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.rabbit.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.rabbit.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "mob.rabbit.idle";
    }
    
    @Override
    public void playStepSound() {
        this.makeSound("mob.rabbit.hop", 1.0f, 1.0f);
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman) {
        if (super.handlePlayerInteraction(entityhuman)) {
            return true;
        }
        final ItemStack itemStack = entityhuman.inventory.getItemInHand();
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Rabbit.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
    
    public void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.a(12, (Object)0);
        this.datawatcher.a(18, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        if (this.getMyPet().isBaby()) {
            this.datawatcher.watch(12, (Object)(-128));
        }
        else {
            this.datawatcher.watch(12, (Object)0);
        }
        this.datawatcher.watch(18, (Object)this.getMyPet().getVariant().getId());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.onGround && this.getNavigation().j() != null && this.jumpDelay-- <= 0) {
            this.getControllerJump().a();
            this.jumpDelay = this.random.nextInt(10) + 10;
            if (this.getMyPetTarget() != null) {
                this.jumpDelay /= 3;
            }
            this.world.broadcastEntityEffect((Entity)this, (byte)1);
        }
    }
    
    @Override
    public MyRabbit getMyPet() {
        return (MyRabbit)this.myPet;
    }
}
