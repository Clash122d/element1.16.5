// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyMooshroom;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyMooshroom extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    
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
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (itemStack != null) {
            if (itemStack.getItem().equals(Items.BOWL)) {
                if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.CAN_GIVE_SOUP) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, new ItemStack(Items.MUSHROOM_STEW));
                    }
                    else if (!entityhuman.inventory.pickup(new ItemStack(Items.MUSHROOM_STEW))) {
                        entityhuman.drop(new ItemStack(Items.MUSHROOM_STEW), true);
                    }
                    return true;
                }
                final int itemInHandIndex = entityhuman.inventory.itemInHandIndex;
                final ItemStack is = new ItemStack(Items.MUSHROOM_STEW);
                final ItemStack oldIs = entityhuman.inventory.getItem(itemInHandIndex);
                entityhuman.inventory.setItem(itemInHandIndex, is);
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)MyPetApi.getPlugin(), () -> entityhuman.inventory.setItem(itemInHandIndex, oldIs), 2L);
            }
            if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)this.getMyPet().isBaby());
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMyMooshroom.class, DataWatcherRegistry.h);
    }
}
