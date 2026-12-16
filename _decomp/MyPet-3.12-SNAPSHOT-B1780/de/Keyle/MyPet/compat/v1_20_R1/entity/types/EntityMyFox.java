// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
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
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R1.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;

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
        this.E().a((Entity)this, 60.0f, 30.0f);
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
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && itemStack.d() != Items.a && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack.d() != Items.rg && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand));
                if (itemInSlot != null && itemInSlot.d() != Items.a && itemInSlot != ItemStack.b && !entityhuman.fO().d) {
                    final EntityItem entityitem = new EntityItem(this.dI(), this.dn(), this.dp() + 1.0, this.dt(), itemInSlot);
                    entityitem.h = 10;
                    entityitem.f(entityitem.dl().b(0.0, (double)(this.af.i() * 0.05f), 0.0));
                    this.dI().b((Entity)entityitem);
                }
                this.getMyPet().setEquipment(EquipmentSlot.MainHand, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (Configuration.MyPet.Fox.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
            if (itemStack.d() == Items.rg && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot2 != null && itemInSlot2.d() != Items.a) {
                        final EntityItem entityitem2 = new EntityItem(this.dI(), this.dn(), this.dp() + 1.0, this.dt(), itemInSlot2);
                        entityitem2.h = 10;
                        entityitem2.f(entityitem2.dl().b(0.0, (double)(this.af.i() * 0.05f), 0.0));
                        this.dI().b((Entity)entityitem2);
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
        }
        return EnumInteractionResult.d;
    }
    
    protected void a_() {
        super.a_();
        this.aj().a((DataWatcherObject)EntityMyFox.AGE_WATCHER, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyFox.FRIEND_A_WATCHER, (Object)Optional.empty());
        this.aj().a((DataWatcherObject)EntityMyFox.FRIEND_B_WATCHER, (Object)Optional.empty());
        this.aj().a((DataWatcherObject)EntityMyFox.FOX_TYPE_WATCHER, (Object)0);
        this.aj().a((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.aj().b((DataWatcherObject)EntityMyFox.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.aj().b((DataWatcherObject)EntityMyFox.FOX_TYPE_WATCHER, (Object)this.getMyPet().getFoxType().ordinal());
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)));
            }
        }, 5L);
    }
    
    public void updateActionsWatcher(final int i, final boolean flag) {
        if (flag) {
            this.am.b((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER, (Object)(byte)((byte)this.am.b((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER) | i));
        }
        else {
            this.am.b((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER, (Object)(byte)((byte)this.am.b((DataWatcherObject)EntityMyFox.ACTIONS_WATCHER) & ~i));
        }
    }
    
    @Override
    public void b_() {
        super.b_();
        this.b_(0.0f);
    }
    
    public void setPetEquipment(final ItemStack itemStack) {
        ((WorldServer)this.dI()).k().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.af(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.a, (Object)itemStack))));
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
    public MyFox getMyPet() {
        return (MyFox)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.k);
        FOX_TYPE_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.b);
        ACTIONS_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.a);
        FRIEND_A_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.q);
        FRIEND_B_WATCHER = DataWatcher.a((Class)EntityMyFox.class, DataWatcherRegistry.q);
    }
}
