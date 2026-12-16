// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyMooshroom;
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
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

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
            return EnumInteractionResult.b;
        }
        if (itemStack != null) {
            if (itemStack.d().equals(Items.pn)) {
                if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.CAN_GIVE_SOUP) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, new ItemStack((IMaterial)Items.po));
                    }
                    else if (!entityhuman.fS().e(new ItemStack((IMaterial)Items.po))) {
                        entityhuman.a(new ItemStack((IMaterial)Items.po), true);
                    }
                    return EnumInteractionResult.b;
                }
                final int itemInHandIndex = entityhuman.fS().l;
                final ItemStack is = new ItemStack((IMaterial)Items.po);
                final ItemStack oldIs = entityhuman.fS().a(itemInHandIndex);
                entityhuman.fS().a(itemInHandIndex, is);
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)MyPetApi.getPlugin(), () -> entityhuman.fS().a(itemInHandIndex, oldIs), 2L);
            }
            if (this.getOwner().equals(entityhuman) && this.canUseItem() && Configuration.MyPet.Mooshroom.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void c_() {
        super.c_();
        this.an().a((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyMooshroom.COLOR_WATCHER, (Object)"red");
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyMooshroom.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.an().b((DataWatcherObject)EntityMyMooshroom.COLOR_WATCHER, (Object)this.getMyPet().getType().getType());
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
