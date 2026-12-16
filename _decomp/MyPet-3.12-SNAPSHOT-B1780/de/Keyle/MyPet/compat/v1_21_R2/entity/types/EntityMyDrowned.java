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
import net.minecraft.world.entity.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyDrowned;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.MyPetApi;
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
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyAquaticPet;

@EntitySize(width = 0.6f, height = 1.95f)
public class EntityMyDrowned extends EntityMyAquaticPet
{
    private static final DataWatcherObject<Boolean> BABY_WATCHER;
    private static final DataWatcherObject<Integer> UNUSED_WATCHER_1;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER_2;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER_3;
    
    public EntityMyDrowned(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.drowned.death" + (this.bj() ? "_water" : "");
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.drowned.hurt" + (this.bj() ? "_water" : "");
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.drowned.ambient" + (this.bj() ? "_water" : "");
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
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(this.f(itemStack).d());
                final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                if (itemInSlot2 != null && itemInSlot2.h() != Items.a && itemInSlot2 != ItemStack.j && !entityhuman.gj().d) {
                    final EntityItem entityitem2 = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), itemInSlot2);
                    entityitem2.i = 10;
                    entityitem2.h(entityitem2.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                    this.dW().b((Entity)entityitem2);
                }
                this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Drowned.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                this.getMyPet().setBaby(false);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyDrowned.BABY_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyDrowned.UNUSED_WATCHER_1, (Object)0);
        builder.a((DataWatcherObject)EntityMyDrowned.UNUSED_WATCHER_2, (Object)false);
        builder.a((DataWatcherObject)EntityMyDrowned.UNUSED_WATCHER_3, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyDrowned.BABY_WATCHER, (Object)this.getMyPet().isBaby());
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
        this.makeSound("entity.drowned.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyDrowned getMyPet() {
        return (MyDrowned)this.myPet;
    }
    
    public void setPetEquipment(final EquipmentSlot slot, final ItemStack itemStack) {
        ((WorldServer)this.dW()).m().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.ar(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.values()[slot.get19Slot()], (Object)itemStack))));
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
        BABY_WATCHER = DataWatcher.a((Class)EntityMyDrowned.class, DataWatcherRegistry.k);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyDrowned.class, DataWatcherRegistry.b);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyDrowned.class, DataWatcherRegistry.k);
        UNUSED_WATCHER_3 = DataWatcher.a((Class)EntityMyDrowned.class, DataWatcherRegistry.k);
    }
}
