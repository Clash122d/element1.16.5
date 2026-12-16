// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyTurtle;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 1.2f, height = 0.4f)
public class EntityMyTurtle extends EntityMyPet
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
    protected String getDeathSound() {
        return "entity.turtle.death" + (this.isBaby() ? "_baby" : "");
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.turtle.hurt" + (this.isBaby() ? "_baby" : "");
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.turtle.ambient_land";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Turtle.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                itemStack.subtract(1);
                if (itemStack.getCount() <= 0) {
                    entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.CONSUME;
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyTurtle.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTurtle.HOME_WATCHER, (Object)BlockPosition.ZERO);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTurtle.HAS_EGG_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTurtle.TRAVEL_POS_WATCHER, (Object)BlockPosition.ZERO);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_2, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_3, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyTurtle.UNUSED_WATCHER_1, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyTurtle.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public MyTurtle getMyPet() {
        return (MyTurtle)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.i);
        HOME_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.l);
        HAS_EGG_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.i);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.i);
        TRAVEL_POS_WATCHER = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.l);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.i);
        UNUSED_WATCHER_3 = DataWatcher.a((Class)EntityMyTurtle.class, DataWatcherRegistry.i);
    }
}
