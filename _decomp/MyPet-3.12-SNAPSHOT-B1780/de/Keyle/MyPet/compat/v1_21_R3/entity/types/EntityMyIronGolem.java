// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyIronGolem;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;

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
            this.dV().a((Entity)this, (byte)4);
            flag = super.attack(entity);
            if (Configuration.MyPet.IronGolem.CAN_TOSS_UP && flag) {
                entity.i(entity.dy().b(0.0, 0.4000000059604645, 0.0));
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
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyIronGolem.UNUSED_WATCHER, (Object)0);
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (itemStack.h() == Items.pk) {
            Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
                if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                    super.x(this.eD() + 1.0E-4f);
                }
                return;
            }, 5L);
            Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
                if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                    super.x(this.eD());
                }
                return;
            }, 10L);
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.h() == Blocks.ca.j() && !this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setFlower(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.M() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (itemStack.h() == Items.sS && this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.dV(), this.dA(), this.dC() + 1.0, this.dG(), CraftItemStack.asNMSCopy(this.getMyPet().getFlower()));
                entityitem.i = 10;
                entityitem.i(entityitem.dy().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                this.dV().b((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setFlower(null);
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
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
            this.dV().a((Entity)this, (byte)11);
            this.flowerCounter = 300;
        }
    }
    
    static {
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyIronGolem.class, DataWatcherRegistry.a);
    }
}
