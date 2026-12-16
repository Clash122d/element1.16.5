// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

import de.Keyle.MyPet.api.entity.types.MyGiant;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import net.minecraft.world.entity.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.MyPetApi;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;

@EntitySize(width = 6.0f, height = 10.440001f)
public class EntityMyGiant extends EntityMyPet
{
    public EntityMyGiant(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.zombie.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.zombie.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.zombie.ambient";
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.zombie.step", 0.15f, 1.0f);
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        if (this.myPet.getDamage() > 0.0) {
            this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 8.0, 20));
        }
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.d() == Items.rg && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null && itemInSlot.d() != Items.a) {
                        final EntityItem entityitem = new EntityItem(this.dI(), this.dn(), this.dp() + 1.0, this.dt(), itemInSlot);
                        entityitem.h = 10;
                        entityitem.f(entityitem.dl().b(0.0, (double)(this.af.i() * 0.05f), 0.0));
                        this.dI().b((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && itemStack != ItemStack.b && !entityhuman.fO().d) {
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
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(EntityInsentient.h(itemStack).c());
                final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                if (itemInSlot2 != null && itemInSlot2.d() != Items.a && itemInSlot2 != ItemStack.b && !entityhuman.fO().d) {
                    final EntityItem entityitem2 = new EntityItem(this.dI(), this.dn(), this.dp() + 1.0, this.dt(), itemInSlot2);
                    entityitem2.h = 10;
                    entityitem2.f(entityitem2.dl().b(0.0, (double)(this.af.i() * 0.05f), 0.0));
                    this.dI().b((Entity)entityitem2);
                }
                this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    @Override
    public void updateVisuals() {
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                EquipmentSlot.values();
                final EquipmentSlot[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final EquipmentSlot slot = array[i];
                    this.setPetEquipment(slot, CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot)));
                }
            }
        }, 5L);
    }
    
    public void setPetEquipment(final EquipmentSlot slot, final ItemStack itemStack) {
        ((WorldServer)this.dI()).k().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.af(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.values()[slot.get19Slot()], (Object)itemStack))));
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
    public MyGiant getMyPet() {
        return (MyGiant)this.myPet;
    }
}
