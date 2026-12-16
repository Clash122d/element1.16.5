// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyMooshroom;
import net.minecraft.network.syncher.DataWatcher;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.world.level.IMaterial;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyMooshroom extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<String> COLOR_WATCHER;
    
    public EntityMyMooshroom(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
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
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (itemStack != null) {
            if (itemStack.h().equals(Items.oY)) {
                if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.CAN_GIVE_SOUP) {
                    itemStack.h(1);
                    if (itemStack.M() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, new ItemStack((IMaterial)Items.pW));
                    }
                    else if (!entityhuman.gi().f(new ItemStack((IMaterial)Items.pW))) {
                        entityhuman.a(new ItemStack((IMaterial)Items.pW), true);
                    }
                    return (EnumInteractionResult)EnumInteractionResult.c;
                }
                final int itemInHandIndex = entityhuman.gi().j;
                final ItemStack is = new ItemStack((IMaterial)Items.pW);
                final ItemStack oldIs = entityhuman.gi().a(itemInHandIndex);
                entityhuman.gi().a(itemInHandIndex, is);
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)MyPetApi.getPlugin(), () -> entityhuman.gi().a(itemInHandIndex, oldIs), 2L);
            }
            if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.M() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                this.getMyPet().setBaby(false);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyMooshroom.COLOR_WATCHER, (Object)"red");
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyMooshroom.COLOR_WATCHER, (Object)this.getMyPet().getType().getType());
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMyMooshroom.class, DataWatcherRegistry.k);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMyMooshroom.class, DataWatcherRegistry.e);
    }
}
