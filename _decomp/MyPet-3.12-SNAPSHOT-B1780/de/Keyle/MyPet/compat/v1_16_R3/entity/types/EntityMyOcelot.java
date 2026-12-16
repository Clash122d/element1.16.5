// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyOcelot;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.8f)
public class EntityMyOcelot extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Boolean> TRUSTING_WATCHER;
    
    public EntityMyOcelot(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.ocelot.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.ocelot.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.ocelot.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking() && Configuration.MyPet.Ocelot.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.getDataWatcher().register((DataWatcherObject)EntityMyOcelot.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyOcelot.TRUSTING_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyOcelot.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public MyOcelot getMyPet() {
        return (MyOcelot)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.i);
        TRUSTING_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.i);
    }
}
