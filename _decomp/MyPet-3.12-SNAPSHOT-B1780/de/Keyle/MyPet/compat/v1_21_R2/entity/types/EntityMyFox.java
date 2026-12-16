// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyFox;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import net.minecraft.world.entity.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.8f)
public class EntityMyFox extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> FOX_TYPE_WATCHER;
    private static final DataWatcherObject<Byte> ACTIONS_WATCHER;
    private static final DataWatcherObject<Optional<UUID>> FRIEND_A_WATCHER;
    private static final DataWatcherObject<Optional<UUID>> FRIEND_B_WATCHER;
    
    public EntityMyFox(final World world, final MyPet myPet) {
        super(world, myPet);
        this.H().a((Entity)this, 60.0f, 30.0f);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.fox.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.fox.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.fox.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && itemStack.h() != Items.a && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack.h() != Items.sJ && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand));
                if (itemInSlot != null && itemInSlot.h() != Items.a && itemInSlot != ItemStack.j && !entityhuman.gj().d) {
                    final EntityItem entityitem = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), itemInSlot);
                    entityitem.i = 10;
                    entityitem.h(entityitem.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                    this.dW().b((Entity)entityitem);
                }
                this.getMyPet().setEquipment(EquipmentSlot.MainHand, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Fox.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                this.getMyPet().setBaby(false);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (itemStack.h() == Items.sJ && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot2 != null && itemInSlot2.h() != Items.a) {
                        final EntityItem entityitem2 = new EntityItem(this.dW(), this.dB(), this.dD() + 1.0, this.dH(), itemInSlot2);
                        entityitem2.i = 10;
                        entityitem2.h(entityitem2.dz().b(0.0, (double)(this.ae.i() * 0.05f), 0.0));
                        this.dW().b((Entity)entityitem2);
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
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyFox.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyFox.FRIEND_A_WATCHER, (Object)Optional.empty());
        builder.a((DataWatcherObject)EntityMyFox.FRIEND_B_WATCHER, (Object)Optional.empty());
        builder.a((DataWatcherObject)EntityMyFox.FOX_TYPE_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyFox.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyFox.FOX_TYPE_WATCHER, (Object)this.getMyPet().getFoxType().ordinal());
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)));
            }
        }, 5L);
    }
    
    public void updateActionsWatcher(final int i, final boolean flag) {
        if (flag) {
            this.al.a((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER, (Object)(byte)((byte)this.al.a((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER) | i));
        }
        else {
            this.al.a((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER, (Object)(byte)((byte)this.al.a((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER) & ~i));
        }
    }
    
    @Override
    public void d_() {
        super.d_();
        this.w(0.0f);
    }
    
    public void setPetEquipment(final ItemStack itemStack) {
        ((WorldServer)this.dW()).m().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.ar(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.a, (Object)itemStack))));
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
    
    @Override
    public MyFox getMyPet() {
        return (MyFox)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.k);
        FOX_TYPE_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.b);
        ACTIONS_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.a);
        FRIEND_A_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.r);
        FRIEND_B_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.r);
    }
}
