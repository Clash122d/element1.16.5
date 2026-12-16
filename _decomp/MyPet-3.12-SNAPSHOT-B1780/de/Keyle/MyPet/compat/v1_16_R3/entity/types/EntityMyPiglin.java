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
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.v1_16_R3.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyPiglin;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.Configuration;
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

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyPiglin extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> NO_SHAKE_WATCHER;
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    
    public EntityMyPiglin(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.piglin.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.piglin.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.piglin.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack) == EnumInteractionResult.CONSUME) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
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
            if (Configuration.MyPet.Piglin.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.getDataWatcher().register((DataWatcherObject)EntityMyPiglin.NO_SHAKE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPiglin.AGE_WATCHER, (Object)false);
    }
    
    @Override
    public float getSoundSpeed() {
        return super.getSoundSpeed() + 0.4f;
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyPiglin.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.getDataWatcher().set((DataWatcherObject)EntityMyPiglin.NO_SHAKE_WATCHER, (Object)this.getMyPet().isShakeImmune());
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
    
    @Override
    public MyPiglin getMyPet() {
        return (MyPiglin)this.myPet;
    }
    
    public void setPetEquipment(final EquipmentSlot slot, final ItemStack itemStack) {
        ((WorldServer)this.world).getChunkProvider().broadcastIncludingSelf((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.getId(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.values()[slot.get19Slot()], (Object)itemStack))));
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
    
    @Override
    protected boolean checkInteractCooldown() {
        final boolean val = super.checkInteractCooldown();
        this.interactCooldown = 5;
        return val;
    }
    
    static {
        NO_SHAKE_WATCHER = DataWatcher.a((Class)EntityMyPiglin.class, DataWatcherRegistry.i);
        AGE_WATCHER = DataWatcher.a((Class)EntityMyPiglin.class, DataWatcherRegistry.i);
    }
}
