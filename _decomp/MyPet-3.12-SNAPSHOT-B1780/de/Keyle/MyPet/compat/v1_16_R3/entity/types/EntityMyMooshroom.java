// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyMooshroom;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_16_R3.IMaterial;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_16_R3.Items;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyMooshroom extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<String> COLOR_WATCHER;
    
    public EntityMyMooshroom(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.cow.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.cow.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.cow.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (itemStack != null) {
            if (itemStack.getItem().equals(Items.BOWL)) {
                if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.CAN_GIVE_SOUP) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, new ItemStack((IMaterial)Items.MUSHROOM_STEW));
                    }
                    else if (!entityhuman.inventory.pickup(new ItemStack((IMaterial)Items.MUSHROOM_STEW))) {
                        entityhuman.drop(new ItemStack((IMaterial)Items.MUSHROOM_STEW), true);
                    }
                    return EnumInteractionResult.CONSUME;
                }
                final int itemInHandIndex = entityhuman.inventory.itemInHandIndex;
                final ItemStack is = new ItemStack((IMaterial)Items.MUSHROOM_STEW);
                final ItemStack oldIs = entityhuman.inventory.getItem(itemInHandIndex);
                entityhuman.inventory.setItem(itemInHandIndex, is);
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)MyPetApi.getPlugin(), () -> entityhuman.inventory.setItem(itemInHandIndex, oldIs), 2L);
            }
            if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.CONSUME;
            }
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyMooshroom.COLOR_WATCHER, (Object)"red");
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.getDataWatcher().set((DataWatcherObject)EntityMyMooshroom.COLOR_WATCHER, (Object)this.getMyPet().getType().getType());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.cow.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyMooshroom getMyPet() {
        return (MyMooshroom)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyMooshroom.class, DataWatcherRegistry.i);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMyMooshroom.class, DataWatcherRegistry.d);
    }
}
