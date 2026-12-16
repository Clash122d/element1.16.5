// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyEvoker;
import org.bukkit.plugin.Plugin;
import net.minecraft.world.entity.EnumItemSlot;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.world.item.ItemBanner;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.95f)
public class EntityMyEvoker extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> RAID_WATCHER;
    protected static final DataWatcherObject<Byte> SPELL_WATCHER;
    
    public EntityMyEvoker(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.evoker.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.evoker.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.evoker.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.h() == Items.sJ && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null && itemInSlot.h() != Items.a) {
                        final EntityItem entityitem = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), itemInSlot);
                        entityitem.i = 10;
                        entityitem.h(entityitem.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                        this.dW().b((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && itemStack != ItemStack.j && !entityhuman.gj().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (itemStack.h() instanceof ItemBanner && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.Helmet));
                if (itemInSlot2 != null && itemInSlot2.h() != Items.a && itemInSlot2 != ItemStack.j && !entityhuman.gj().d) {
                    final EntityItem entityitem2 = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), itemInSlot2);
                    entityitem2.i = 10;
                    entityitem2.h(entityitem2.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                    this.dW().b((Entity)entityitem2);
                }
                this.getMyPet().setEquipment(EquipmentSlot.Helmet, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyEvoker.RAID_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyEvoker.SPELL_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.Helmet)), EnumItemSlot.f);
            }
        }, 5L);
    }
    
    @Override
    public MyEvoker getMyPet() {
        return (MyEvoker)this.myPet;
    }
    
    public void setPetEquipment(final ItemStack itemStack, final EnumItemSlot slot) {
        ((WorldServer)this.dW()).m().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.ar(), (List)Arrays.asList(new Pair((Object)slot, (Object)itemStack))));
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
        RAID_WATCHER = DataWatcher.a((Class)EntityMyEvoker.class, DataWatcherRegistry.k);
        SPELL_WATCHER = DataWatcher.a((Class)EntityMyEvoker.class, DataWatcherRegistry.a);
    }
}
