// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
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
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.MyPetApi;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_17_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 0.4f, height = 0.8f)
public class EntityMyVex extends EntityMyPet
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
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.getItem() == Items.pq && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null && itemInSlot.getItem() != Items.a) {
                        final EntityItem entityitem = new EntityItem(this.t, this.locX(), this.locY() + 1.0, this.locZ(), itemInSlot);
                        entityitem.ap = 10;
                        entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.Q.nextFloat() * 0.05f), 0.0));
                        this.t.addEntity((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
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
                return EnumInteractionResult.b;
            }
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(EntityInsentient.getEquipmentSlotForItem(itemStack).getSlotFlag());
                if (slot2 == EquipmentSlot.MainHand) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                    if (itemInSlot2 != null && itemInSlot2.getItem() != Items.a && itemInSlot2 != ItemStack.b && !entityhuman.getAbilities().d) {
                        final EntityItem entityitem2 = new EntityItem(this.t, this.locX(), this.locY() + 1.0, this.locZ(), itemInSlot2);
                        entityitem2.ap = 10;
                        entityitem2.setMot(entityitem2.getMot().add(0.0, (double)(this.Q.nextFloat() * 0.05f), 0.0));
                        this.t.addEntity((Entity)entityitem2);
                    }
                    this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                    if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                        itemStack.subtract(1);
                        if (itemStack.getCount() <= 0) {
                            entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                        }
                    }
                    return EnumInteractionResult.b;
                }
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyVex.CHARGING_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyVex.CHARGING_WATCHER, (Object)(byte)((this.getMyPet().isGlowing() || this.isAggressive) ? 1 : 0));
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
        ((WorldServer)this.t).getChunkProvider().broadcastIncludingSelf((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.getId(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.a, (Object)itemStack))));
    }
    
    public ItemStack getEquipment(final EnumItemSlot vanillaSlot) {
        if (MyPetApi.getPlatformHelper().doStackWalking(EntityTrackerEntry.class, 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(vanillaSlot.getSlotFlag());
            if (this.getMyPet().getEquipment(slot) != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
            }
        }
        return super.getEquipment(vanillaSlot);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Vex.CAN_GLIDE && !this.z && this.getMot().getY() < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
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
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.Vex.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    static {
        CHARGING_WATCHER = DataWatcher.a((Class)EntityMyVex.class, DataWatcherRegistry.a);
    }
}
