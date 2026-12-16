// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.skill.skills.Behavior;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import net.minecraft.world.entity.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyVex;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyFlyingPet;

@EntitySize(width = 0.4f, height = 0.8f)
public class EntityMyVex extends EntityMyFlyingPet
{
    protected static final DataWatcherObject<Byte> CHARGING_WATCHER;
    protected boolean isAggressive;
    
    public EntityMyVex(final World world, final MyPet myPet) {
        super(world, myPet);
        this.isAggressive = false;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.vex.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.vex.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.vex.ambient";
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
                        final EntityItem entityitem = new EntityItem(this.dP(), this.du(), this.dw() + 1.0, this.dA(), itemInSlot);
                        entityitem.j = 10;
                        entityitem.h(entityitem.ds().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                        this.dP().b((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && itemStack != ItemStack.l && !entityhuman.gd().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return EnumInteractionResult.c;
            }
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(EntityInsentient.h(itemStack).d());
                if (slot2 == EquipmentSlot.MainHand) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                    if (itemInSlot2 != null && itemInSlot2.g() != Items.a && itemInSlot2 != ItemStack.l && !entityhuman.gd().d) {
                        final EntityItem entityitem2 = new EntityItem(this.dP(), this.du(), this.dw() + 1.0, this.dA(), itemInSlot2);
                        entityitem2.j = 10;
                        entityitem2.h(entityitem2.ds().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                        this.dP().b((Entity)entityitem2);
                    }
                    this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                    if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                        itemStack.h(1);
                        if (itemStack.I() <= 0) {
                            entityhuman.gc().a(entityhuman.gc().k, ItemStack.l);
                        }
                    }
                    return EnumInteractionResult.c;
                }
            }
        }
        return EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyVex.CHARGING_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.ap().a((DataWatcherObject)EntityMyVex.CHARGING_WATCHER, (Object)(byte)((this.getMyPet().isGlowing() || this.isAggressive) ? 1 : 0));
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)));
            }
        }, 5L);
    }
    
    @Override
    public MyVex getMyPet() {
        return (MyVex)this.myPet;
    }
    
    public void setPetEquipment(final ItemStack itemStack) {
        ((WorldServer)this.dP()).l().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.al(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.a, (Object)itemStack))));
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
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Vex.CAN_GLIDE && !this.aI && this.ds().b() < 0.0) {
            this.h(this.ds().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    protected void doMyPetTick() {
        super.doMyPetTick();
        final BehaviorImpl skill = this.getMyPet().getSkills().get(BehaviorImpl.class);
        final Behavior.BehaviorMode behavior = skill.getBehavior();
        if (behavior == Behavior.BehaviorMode.Aggressive) {
            if (!this.isAggressive) {
                this.isAggressive = true;
                this.updateVisuals();
            }
        }
        else if (this.isAggressive) {
            this.isAggressive = false;
            this.updateVisuals();
        }
    }
    
    static {
        CHARGING_WATCHER = DataWatcher.a((Class)EntityMyVex.class, DataWatcherRegistry.a);
    }
}
