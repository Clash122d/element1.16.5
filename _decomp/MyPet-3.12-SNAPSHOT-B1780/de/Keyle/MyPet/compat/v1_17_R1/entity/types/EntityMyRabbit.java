// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyRabbit;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.7f)
public class EntityMyRabbit extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    int jumpDelay;
    
    public EntityMyRabbit(final World world, final MyPet myPet) {
        super(world, myPet);
        this.jumpDelay = this.Q.nextInt(20) + 10;
    }
    
    @Override
    protected String getMyPetDeathSound() {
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
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Rabbit.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                itemStack.subtract(1);
                if (itemStack.getCount() <= 0) {
                    entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.b;
        }
        return EnumInteractionResult.d;
    }
    
    public void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyRabbit.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyRabbit.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyRabbit.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.getDataWatcher().set((DataWatcherObject)EntityMyRabbit.VARIANT_WATCHER, (Object)(int)this.getMyPet().getVariant().getId());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.z && !this.getNavigation().m() && this.jumpDelay-- <= 0) {
            this.getControllerJump().jump();
            this.jumpDelay = this.Q.nextInt(10) + 10;
            if (this.getGoalTarget() != null) {
                this.jumpDelay /= 3;
            }
            this.t.broadcastEntityEffect((Entity)this, (byte)1);
        }
    }
    
    @Override
    public MyRabbit getMyPet() {
        return (MyRabbit)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyRabbit.class, DataWatcherRegistry.i);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyRabbit.class, DataWatcherRegistry.b);
    }
}
