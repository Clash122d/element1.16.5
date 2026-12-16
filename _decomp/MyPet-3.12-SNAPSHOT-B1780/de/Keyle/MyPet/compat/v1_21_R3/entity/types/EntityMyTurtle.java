// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTurtle;
import net.minecraft.network.syncher.DataWatcher;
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
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyAquaticPet;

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
        return "entity.turtle.death" + (this.e_() ? "_baby" : "");
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.turtle.hurt" + (this.e_() ? "_baby" : "");
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.turtle.ambient_land";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Turtle.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                itemStack.h(1);
                if (itemStack.M() <= 0) {
                    entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                }
            }
            this.getMyPet().setBaby(false);
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyTurtle.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyTurtle.HOME_WATCHER, (Object)BlockPosition.c);
        builder.a((DataWatcherObject)EntityMyTurtle.HAS_EGG_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyTurtle.TRAVEL_POS_WATCHER, (Object)BlockPosition.c);
        builder.a((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_2, (Object)false);
        builder.a((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_3, (Object)false);
        builder.a((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_1, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyTurtle.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public MyTurtle getMyPet() {
        return (MyTurtle)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        HOME_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.o);
        HAS_EGG_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        TRAVEL_POS_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.o);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
        UNUSED_WATCHER_3 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.k);
    }
}
