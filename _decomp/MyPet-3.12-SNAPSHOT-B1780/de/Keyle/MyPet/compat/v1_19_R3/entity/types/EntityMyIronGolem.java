// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyIronGolem;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_19_R3.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_19_R3.inventory.CraftItemStack;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R3.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 2.7f)
public class EntityMyIronGolem extends EntityMyPet
{
    protected static final DataWatcherObject<Byte> UNUSED_WATCHER;
    int flowerCounter;
    boolean flower;
    
    public EntityMyIronGolem(final World world, final MyPet myPet) {
        super(world, myPet);
        this.flowerCounter = 0;
        this.flower = false;
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            this.H.a((Entity)this, (byte)4);
            flag = super.attack(entity);
            if (Configuration.MyPet.IronGolem.CAN_TOSS_UP && flag) {
                entity.f(entity.dj().b(0.0, 0.4000000059604645, 0.0));
                this.makeSound("entity.iron_golem.attack", 1.0f, 1.0f);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.iron_golem.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.iron_golem.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return null;
    }
    
    protected void a_() {
        super.a_();
        this.aj().a((DataWatcherObject)EntityMyIronGolem.UNUSED_WATCHER, (Object)0);
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (itemStack.c() == Items.nM) {
            Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
                if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                    super.c(this.eo() + 1.0E-4f);
                }
                return;
            }, 5L);
            Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
                if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                    super.c(this.eo());
                }
                return;
            }, 10L);
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.c() == Blocks.bS.k() && !this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setFlower(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fK().d) {
                    itemStack.h(1);
                    if (itemStack.K() <= 0) {
                        entityhuman.fJ().a(entityhuman.fJ().l, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.c() == Items.rc && this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.H, this.dl(), this.dn() + 1.0, this.dr(), CraftItemStack.asNMSCopy(this.getMyPet().getFlower()));
                entityitem.h = 10;
                entityitem.f(entityitem.dj().b(0.0, (double)(this.af.i() * 0.05f), 0.0));
                this.H.b((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setFlower(null);
                if (itemStack != ItemStack.b && !entityhuman.fK().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, entityhuman1 -> entityhuman1.d(enumhand));
                    }
                    catch (final Error e) {
                        itemStack.a(1, (EntityLiving)entityhuman, entityhuman1 -> {
                            try {
                                CompatManager.ENTITY_LIVING_broadcastItemBreak.invoke(entityhuman1, enumhand);
                            }
                            catch (final IllegalAccessException | InvocationTargetException ex) {
                                ex.printStackTrace();
                            }
                            return;
                        });
                    }
                }
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    @Override
    public void updateVisuals() {
        this.flower = this.getMyPet().hasFlower();
        this.flowerCounter = 0;
    }
    
    @Override
    public MyIronGolem getMyPet() {
        return (MyIronGolem)this.myPet;
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.iron_golem.step", 1.0f, 1.0f);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.flower && this.flowerCounter-- <= 0) {
            this.H.a((Entity)this, (byte)11);
            this.flowerCounter = 300;
        }
    }
    
    static {
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyIronGolem.class, DataWatcherRegistry.a);
    }
}
