// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTurtle;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.core.BlockPosition;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyAquaticPet;

@EntitySize(width = 1.2f, height = 0.4f)
public class EntityMyTurtle extends EntityMyAquaticPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<BlockPosition> HOME_WATCHER;
    private static final DataWatcherObject<Boolean> HAS_EGG_WATCHER;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER_1;
    private static final DataWatcherObject<BlockPosition> TRAVEL_POS_WATCHER;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER_2;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER_3;
    
    public EntityMyTurtle(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.turtle.death" + (this.h_() ? "_baby" : "");
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.turtle.hurt" + (this.h_() ? "_baby" : "");
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.turtle.ambient_land";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Turtle.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                itemStack.h(1);
                if (itemStack.L() <= 0) {
                    entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.b;
        }
        return EnumInteractionResult.d;
    }
    
    protected void a_() {
        super.a_();
        this.aj().a((DataWatcherObject)EntityMyTurtle.AGE_WATCHER, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyTurtle.HOME_WATCHER, (Object)BlockPosition.b);
        this.aj().a((DataWatcherObject)EntityMyTurtle.HAS_EGG_WATCHER, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyTurtle.TRAVEL_POS_WATCHER, (Object)BlockPosition.b);
        this.aj().a((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_2, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_3, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_1, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.aj().b((DataWatcherObject)EntityMyTurtle.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public MyTurtle getMyPet() {
        return (MyTurtle)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        HOME_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.n);
        HAS_EGG_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        TRAVEL_POS_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.n);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        UNUSED_WATCHER_3 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
    }
}
