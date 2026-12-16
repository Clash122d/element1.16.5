// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.types.MyBee;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyFlyingPet;

@EntitySize(width = 0.6f, height = 0.6f)
public class EntityMyBee extends EntityMyFlyingPet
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
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyBee.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyBee.ANGER_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyBee.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyBee.ANGER_WATCHER, (Object)(int)((this.getMyPet().isAngry() || this.isAngry) ? 1 : 0));
        this.setBeeStatus(8, this.getMyPet().hasNectar());
        this.setBeeStatus(4, this.getMyPet().hasStung());
    }
    
    private void setBeeStatus(final int status, final boolean flag) {
        if (flag) {
            this.al.a((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER, (Object)(byte)((byte)this.al.a((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER) | status));
        }
        else {
            this.al.a((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER, (Object)(byte)((byte)this.al.a((DataWatcherObject)EntityMyBee.BEE_STATUS_WATCHER) & ~status));
        }
    }
    
    @Override
    public MyBee getMyPet() {
        return (MyBee)this.myPet;
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Bee.CAN_GLIDE && !this.aD && this.dz().b() < 0.0) {
            this.h(this.dz().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Bee.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                itemStack.h(1);
                if (itemStack.L() <= 0) {
                    entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                }
            }
            this.getMyPet().setBaby(false);
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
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
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyBee.class, DataWatcherRegistry.k);
        BEE_STATUS_WATCHER = DataWatcher.a((Class)EntityMyBee.class, DataWatcherRegistry.a);
        ANGER_WATCHER = DataWatcher.a((Class)EntityMyBee.class, DataWatcherRegistry.b);
    }
}
