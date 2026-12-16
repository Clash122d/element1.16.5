// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_12_R1.Packet;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_12_R1.EnumItemSlot;
import net.minecraft.server.v1_12_R1.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyZombieVillager;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityItem;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyZombieVillager extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> TYPE_WATCHER;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER;
    private static final DataWatcherObject<Boolean> SHIVER_WATCHER;
    private static final DataWatcherObject<Integer> PROFESSION_WATCHER;
    
    public EntityMyZombieVillager(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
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
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.getItem() == Items.SHEARS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null) {
                        final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, itemInSlot);
                        entityitem.pickupDelay = 10;
                        final EntityItem entityItem = entityitem;
                        entityItem.motY += this.random.nextFloat() * 0.05f;
                        this.world.addEntity((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(d(itemStack).c());
                final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                if (itemInSlot2 != null && !entityhuman.abilities.canInstantlyBuild) {
                    final EntityItem entityitem2 = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, itemInSlot2);
                    entityitem2.pickupDelay = 10;
                    final EntityItem entityItem2 = entityitem2;
                    entityItem2.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem2);
                }
                this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (Configuration.MyPet.ZombieVillager.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.getDataWatcher().register((DataWatcherObject)EntityMyZombieVillager.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyZombieVillager.TYPE_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyZombieVillager.UNUSED_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyZombieVillager.SHIVER_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyZombieVillager.PROFESSION_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyZombieVillager.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.datawatcher.set((DataWatcherObject)EntityMyZombieVillager.PROFESSION_WATCHER, (Object)this.getMyPet().getProfession());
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
    public void playPetStepSound() {
        this.makeSound("entity.zombie.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyZombieVillager getMyPet() {
        return (MyZombieVillager)this.myPet;
    }
    
    public void setPetEquipment(final EquipmentSlot slot, final ItemStack itemStack) {
        ((WorldServer)this.world).getTracker().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.getId(), EnumItemSlot.values()[slot.get19Slot()], itemStack));
    }
    
    public ItemStack getEquipment(final EnumItemSlot vanillaSlot) {
        if (Util.findClassInStackTrace(Thread.currentThread().getStackTrace(), "net.minecraft.server." + MyPetApi.getCompatUtil().getInternalVersion() + ".EntityTrackerEntry", 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(vanillaSlot.c());
            if (this.getMyPet().getEquipment(slot) != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
            }
        }
        return super.getEquipment(vanillaSlot);
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.h);
        TYPE_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.b);
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.h);
        SHIVER_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.h);
        PROFESSION_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.b);
    }
}
