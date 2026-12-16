// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyIllusioner;
import org.bukkit.plugin.Plugin;
import net.minecraft.world.entity.EnumItemSlot;
import org.bukkit.Bukkit;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.world.item.ItemBanner;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_21_R1.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.95f)
public class EntityMyIllusioner extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> RAID_WATCHER;
    protected static final DataWatcherObject<Byte> SPELL_WATCHER;
    
    public EntityMyIllusioner(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.illusioner.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.illusioner.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.illusioner.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.g() == Items.rV && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null && itemInSlot.g() != Items.a) {
                        final EntityItem entityitem = new EntityItem(this.dO(), this.dt(), this.dv() + 1.0, this.dz(), itemInSlot);
                        entityitem.j = 10;
                        entityitem.i(entityitem.dr().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                        this.dO().b((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return EnumInteractionResult.c;
            }
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(this.h(itemStack).d());
                if (slot2 == EquipmentSlot.MainHand) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                    if (itemInSlot2 != null && itemInSlot2.g() != Items.a && itemInSlot2 != ItemStack.l && !entityhuman.fZ().d) {
                        final EntityItem entityitem2 = new EntityItem(this.dO(), this.dt(), this.dv() + 1.0, this.dz(), itemInSlot2);
                        entityitem2.j = 10;
                        entityitem2.i(entityitem2.dr().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                        this.dO().b((Entity)entityitem2);
                    }
                    this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                    if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                        itemStack.h(1);
                        if (itemStack.H() <= 0) {
                            entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                        }
                    }
                    return EnumInteractionResult.c;
                }
            }
            else if (itemStack.g() instanceof ItemBanner && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final ItemStack itemInSlot3 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.Helmet));
                if (itemInSlot3 != null && itemInSlot3.g() != Items.a && itemInSlot3 != ItemStack.l && !entityhuman.fZ().d) {
                    final EntityItem entityitem3 = new EntityItem(this.dO(), this.dt(), this.dv() + 1.0, this.dz(), itemInSlot3);
                    entityitem3.j = 10;
                    entityitem3.i(entityitem3.dr().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                    this.dO().b((Entity)entityitem3);
                }
                this.getMyPet().setEquipment(EquipmentSlot.Helmet, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    itemStack.h(1);
                    if (itemStack.H() <= 0) {
                        entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                    }
                }
                return EnumInteractionResult.c;
            }
        }
        return EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyIllusioner.RAID_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyIllusioner.SPELL_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.ar().a((DataWatcherObject)EntityMyIllusioner.SPELL_WATCHER, (Object)(byte)((this.getMyPet().getEquipment(EquipmentSlot.MainHand) != null) ? 1 : 0));
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)), EnumItemSlot.a);
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.Helmet)), EnumItemSlot.f);
            }
        }, 5L);
    }
    
    @Override
    public MyIllusioner getMyPet() {
        return (MyIllusioner)this.myPet;
    }
    
    public void setPetEquipment(final ItemStack itemStack, final EnumItemSlot slot) {
        ((WorldServer)this.dO()).l().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.an(), (List)Arrays.asList(new Pair((Object)slot, (Object)itemStack))));
    }
    
    public ItemStack a(final EnumItemSlot vanillaSlot) {
        if (MyPetApi.getPlatformHelper().doStackWalking(EntityTrackerEntry.class, 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(vanillaSlot.d());
            if (this.getMyPet().getEquipment(slot) != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
            }
        }
        return super.a(vanillaSlot);
    }
    
    static {
        RAID_WATCHER = DataWatcher.a((Class)EntityMyIllusioner.class, DataWatcherRegistry.k);
        SPELL_WATCHER = DataWatcher.a((Class)EntityMyIllusioner.class, DataWatcherRegistry.a);
    }
}
