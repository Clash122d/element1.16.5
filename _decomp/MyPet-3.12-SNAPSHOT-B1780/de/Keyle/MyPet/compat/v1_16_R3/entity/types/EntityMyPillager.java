// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_16_R3.Packet;
import java.util.List;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.v1_16_R3.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyPillager;
import org.bukkit.plugin.Plugin;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_16_R3.ItemBanner;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import de.Keyle.MyPet.MyPetApi;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_16_R3.CompatManager;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.EntityItem;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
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

@EntitySize(width = 0.6f, height = 1.95f)
public class EntityMyPillager extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> RAID_WATCHER;
    private static final DataWatcherObject<Boolean> CROSSBOW_WATCHER;
    
    public EntityMyPillager(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.pillager.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.pillager.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.pillager.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.getItem() == Items.SHEARS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null && itemInSlot.getItem() != Items.AIR) {
                        final EntityItem entityitem = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), itemInSlot);
                        entityitem.pickupDelay = 10;
                        entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                        this.world.addEntity((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    try {
                        itemStack.damage(1, (EntityLiving)entityhuman, entityhuman1 -> entityhuman1.broadcastItemBreak(enumhand));
                    }
                    catch (final Error e) {
                        itemStack.damage(1, (EntityLiving)entityhuman, entityhuman1 -> {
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
                return EnumInteractionResult.CONSUME;
            }
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(EntityInsentient.j(itemStack).getSlotFlag());
                if (slot2 == EquipmentSlot.MainHand) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                    if (itemInSlot2 != null && itemInSlot2.getItem() != Items.AIR && itemInSlot2 != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                        final EntityItem entityitem2 = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), itemInSlot2);
                        entityitem2.pickupDelay = 10;
                        entityitem2.setMot(entityitem2.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                        this.world.addEntity((Entity)entityitem2);
                    }
                    this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                    if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                        itemStack.subtract(1);
                        if (itemStack.getCount() <= 0) {
                            entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                        }
                    }
                    return EnumInteractionResult.CONSUME;
                }
            }
            else if (itemStack.getItem() instanceof ItemBanner && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final ItemStack itemInSlot3 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.Helmet));
                if (itemInSlot3 != null && itemInSlot3.getItem() != Items.AIR && itemInSlot3 != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    final EntityItem entityitem3 = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), itemInSlot3);
                    entityitem3.pickupDelay = 10;
                    entityitem3.setMot(entityitem3.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                    this.world.addEntity((Entity)entityitem3);
                }
                this.getMyPet().setEquipment(EquipmentSlot.Helmet, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                return EnumInteractionResult.CONSUME;
            }
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyPillager.RAID_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPillager.CROSSBOW_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)), EnumItemSlot.MAINHAND);
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.Helmet)), EnumItemSlot.HEAD);
            }
        }, 5L);
    }
    
    @Override
    public MyPillager getMyPet() {
        return (MyPillager)this.myPet;
    }
    
    public void setPetEquipment(final ItemStack itemStack, final EnumItemSlot slot) {
        ((WorldServer)this.world).getChunkProvider().broadcastIncludingSelf((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.getId(), (List)Arrays.asList(new Pair((Object)slot, (Object)itemStack))));
        if (slot == EnumItemSlot.MAINHAND) {
            this.getDataWatcher().set((DataWatcherObject)EntityMyPillager.CROSSBOW_WATCHER, (Object)(itemStack.getItem() == Items.CROSSBOW));
        }
    }
    
    public ItemStack getEquipment(final EnumItemSlot vanillaSlot) {
        if (Util.findClassInStackTrace(Thread.currentThread().getStackTrace(), "net.minecraft.server." + MyPetApi.getCompatUtil().getInternalVersion() + ".EntityTrackerEntry", 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(vanillaSlot.getSlotFlag());
            if (this.getMyPet().getEquipment(slot) != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
            }
        }
        return super.getEquipment(vanillaSlot);
    }
    
    static {
        RAID_WATCHER = DataWatcher.a((Class)EntityMyPillager.class, DataWatcherRegistry.i);
        CROSSBOW_WATCHER = DataWatcher.a((Class)EntityMyPillager.class, DataWatcherRegistry.i);
    }
}
