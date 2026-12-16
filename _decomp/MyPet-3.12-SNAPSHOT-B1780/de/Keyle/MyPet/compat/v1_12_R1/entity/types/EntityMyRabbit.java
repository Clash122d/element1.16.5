// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyRabbit;
import net.minecraft.server.v1_12_R1.Entity;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.7f)
public class EntityMyRabbit extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    int jumpDelay;
    
    public EntityMyRabbit(final World world, final MyPet myPet) {
        super(world, myPet);
        this.jumpDelay = this.random.nextInt(20) + 10;
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.rabbit.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.rabbit.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.rabbit.ambient";
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.rabbit.jump", 1.0f, 1.0f);
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Rabbit.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (!entityhuman.abilities.canInstantlyBuild) {
                itemStack.subtract(1);
                if (itemStack.getCount() <= 0) {
                    entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                }
            }
            this.getMyPet().setBaby(false);
            return true;
        }
        return false;
    }
    
    public void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyRabbit.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyRabbit.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyRabbit.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.datawatcher.set((DataWatcherObject)EntityMyRabbit.VARIANT_WATCHER, (Object)(int)this.getMyPet().getVariant().getId());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.onGround && this.getNavigation().l() != null && this.jumpDelay-- <= 0) {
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
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyRabbit.class, DataWatcherRegistry.h);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyRabbit.class, DataWatcherRegistry.b);
    }
}
