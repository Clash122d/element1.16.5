// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R2.entity.types;

import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyAllay;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_19_R2.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_19_R2.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.EnumItemSlot;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R2.entity.EntityMyPet;

@EntitySize(width = 0.4f, height = 0.8f)
public class EntityMyAllay extends EntityMyPet
{
    public EntityMyAllay(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.allay.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.allay.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        if (this.b(EnumItemSlot.a)) {
            return "entity.allay.ambient_with_item";
        }
        return "entity.allay.ambient_without_item";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && itemStack.c() != Items.a && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
                return EnumInteractionResult.b;
            }
            if (itemStack.c() != Items.qF && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand));
                if (itemInSlot != null && itemInSlot.c() != Items.a && itemInSlot != ItemStack.b && !entityhuman.fF().d) {
                    final EntityItem entityitem = new EntityItem(this.s, this.dk(), this.dm() + 1.0, this.dq(), itemInSlot);
                    entityitem.ap = 10;
                    entityitem.f(entityitem.di().b(0.0, (double)(this.R.i() * 0.05f), 0.0));
                    this.s.b((Entity)entityitem);
                }
                this.getMyPet().setEquipment(EquipmentSlot.MainHand, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fF().d) {
                    itemStack.h(1);
                    if (itemStack.K() <= 0) {
                        entityhuman.fE().a(entityhuman.fE().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.c() == Items.qF && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot2 != null && itemInSlot2.c() != Items.a) {
                        final EntityItem entityitem2 = new EntityItem(this.s, this.dk(), this.dm() + 1.0, this.dq(), itemInSlot2);
                        entityitem2.ap = 10;
                        entityitem2.f(entityitem2.di().b(0.0, (double)(this.R.i() * 0.05f), 0.0));
                        this.s.b((Entity)entityitem2);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment) {
                    this.a((SoundEffect)BuiltInRegistries.c.a(new MinecraftKey("entity.allay.item_thrown")));
                    if (itemStack != ItemStack.b && !entityhuman.fF().d) {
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
                }
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.e;
    }
    
    @Override
    public void updateVisuals() {
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)));
            }
        }, 5L);
    }
    
    @Override
    public MyAllay getMyPet() {
        return (MyAllay)this.myPet;
    }
    
    public void setPetEquipment(final ItemStack itemStack) {
        ((WorldServer)this.s).k().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.ah(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.a, (Object)itemStack))));
    }
    
    public ItemStack c(final EnumItemSlot vanillaSlot) {
        if (MyPetApi.getPlatformHelper().doStackWalking(EntityTrackerEntry.class, 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(vanillaSlot.c());
            if (this.getMyPet().getEquipment(slot) != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
            }
        }
        return super.c(vanillaSlot);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Allay.CAN_GLIDE && !this.y && this.di().b() < 0.0) {
            this.f(this.di().d(1.0, 0.6, 1.0));
        }
        this.updateVisuals();
    }
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.Allay.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    @Override
    protected boolean checkInteractCooldown() {
        final boolean val = super.checkInteractCooldown();
        this.interactCooldown = 5;
        return val;
    }
}
