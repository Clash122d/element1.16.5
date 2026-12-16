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
import de.Keyle.MyPet.api.entity.types.MyIllusioner;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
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

@EntitySize(width = 0.6f, height = 1.95f)
public class EntityMyIllusioner extends EntityMyPet
{
    protected static final DataWatcherObject<Byte> TARGET_WATCHER;
    protected static final DataWatcherObject<Byte> SPELL_COOLDOWN_WATCHER;
    
    public EntityMyIllusioner(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.illusion_illager.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.illusion_illager.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.illusion_illager.ambient";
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
                if (slot2 == EquipmentSlot.MainHand) {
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
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyIllusioner.TARGET_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyIllusioner.SPELL_COOLDOWN_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyIllusioner.TARGET_WATCHER, (Object)(byte)((this.getMyPet().getEquipment(EquipmentSlot.MainHand) != null) ? 1 : 0));
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)));
            }
        }, 5L);
    }
    
    @Override
    public MyIllusioner getMyPet() {
        return (MyIllusioner)this.myPet;
    }
    
    public void setPetEquipment(final ItemStack itemStack) {
        ((WorldServer)this.world).getTracker().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.getId(), EnumItemSlot.MAINHAND, itemStack));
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
        TARGET_WATCHER = DataWatcher.a((Class)EntityMyIllusioner.class, DataWatcherRegistry.a);
        SPELL_COOLDOWN_WATCHER = DataWatcher.a((Class)EntityMyIllusioner.class, DataWatcherRegistry.a);
    }
}
