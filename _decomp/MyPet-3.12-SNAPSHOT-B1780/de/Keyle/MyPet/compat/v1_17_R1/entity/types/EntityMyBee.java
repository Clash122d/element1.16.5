// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.types.MyBee;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.6f)
public class EntityMyBee extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Byte> BEE_STATUS_WATCHER;
    private static final DataWatcherObject<Integer> ANGER_WATCHER;
    protected boolean isAngry;
    
    public EntityMyBee(final World world, final MyPet myPet) {
        super(world, myPet);
        this.isAngry = false;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.bee.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.bee.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.bee.pollinate";
    }
    
    @Override
    public float getSoundSpeed() {
        return super.getSoundSpeed() * 0.95f;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyBee.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyBee.ANGER_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyBee.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.getDataWatcher().set((DataWatcherObject)EntityMyBee.ANGER_WATCHER, (Object)(int)((this.getMyPet().isAngry() || this.isAngry) ? 1 : 0));
        this.setBeeStatus(8, this.getMyPet().hasNectar());
        this.setBeeStatus(4, this.getMyPet().hasStung());
    }
    
    private void setBeeStatus(final int status, final boolean flag) {
        if (flag) {
            this.Y.set((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER, (Object)(byte)((byte)this.Y.get((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER) | status));
        }
        else {
            this.Y.set((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER, (Object)(byte)((byte)this.Y.get((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER) & ~status));
        }
    }
    
    @Override
    public MyBee getMyPet() {
        return (MyBee)this.myPet;
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Bee.CAN_GLIDE && !this.z && this.getMot().getY() < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Bee.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
    
    @Override
    protected void doMyPetTick() {
        super.doMyPetTick();
        final BehaviorImpl skill = this.getMyPet().getSkills().get(BehaviorImpl.class);
        final Behavior.BehaviorMode behavior = skill.getBehavior();
        if (behavior == Behavior.BehaviorMode.Aggressive) {
            if (!this.isAngry) {
                this.isAngry = true;
                this.updateVisuals();
            }
        }
        else if (this.isAngry) {
            this.isAngry = false;
            this.updateVisuals();
        }
    }
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.Bee.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyBee.class, DataWatcherRegistry.i);
        BEE_STATUS_WATCHER = DataWatcher.a((Class)EntityMyBee.class, DataWatcherRegistry.a);
        ANGER_WATCHER = DataWatcher.a((Class)EntityMyBee.class, DataWatcherRegistry.b);
    }
}
