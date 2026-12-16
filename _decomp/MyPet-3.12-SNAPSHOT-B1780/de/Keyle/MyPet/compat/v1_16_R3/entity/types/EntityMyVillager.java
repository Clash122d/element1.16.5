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
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.v1_16_R3.WorldServer;
import org.bukkit.plugin.Plugin;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.IRegistry;
import de.Keyle.MyPet.api.entity.types.MyVillager;
import net.minecraft.server.v1_16_R3.VillagerProfession;
import net.minecraft.server.v1_16_R3.VillagerType;
import de.Keyle.MyPet.MyPetApi;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_16_R3.CompatManager;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.EntityItem;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.server.v1_16_R3.Items;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.VillagerData;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyVillager extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> UNUSED_WATCHER;
    private static final DataWatcherObject<VillagerData> PROFESSION_WATCHER;
    
    public EntityMyVillager(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.villager.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.villager.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.villager.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (Configuration.MyPet.Villager.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby()) {
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.CONSUME;
            }
            if (itemStack.getItem() != Items.SHEARS && this.canEquip()) {
                final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand));
                if (itemInSlot != null && itemInSlot.getItem() != Items.AIR && itemInSlot != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), itemInSlot);
                    entityitem.pickupDelay = 10;
                    entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                    this.world.addEntity((Entity)entityitem);
                }
                this.getMyPet().setEquipment(EquipmentSlot.MainHand, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                return EnumInteractionResult.CONSUME;
            }
            if (itemStack.getItem() == Items.SHEARS && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot2 != null && itemInSlot2.getItem() != Items.AIR) {
                        final EntityItem entityitem2 = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), itemInSlot2);
                        entityitem2.pickupDelay = 10;
                        entityitem2.setMot(entityitem2.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                        this.world.addEntity((Entity)entityitem2);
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
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyVillager.AGE_WATCHER, (Object)false);
        if (MyPetApi.getCompatUtil().isCompatible("1.14.1")) {
            this.getDataWatcher().register((DataWatcherObject)EntityMyVillager.UNUSED_WATCHER, (Object)0);
        }
        this.getDataWatcher().register((DataWatcherObject)EntityMyVillager.PROFESSION_WATCHER, (Object)new VillagerData(VillagerType.PLAINS, VillagerProfession.NONE, 1));
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyVillager.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final String professionKey = MyVillager.Profession.values()[this.getMyPet().getProfession()].getKey();
        final VillagerProfession profession = (VillagerProfession)IRegistry.VILLAGER_PROFESSION.get(new MinecraftKey(professionKey));
        final VillagerType type = (VillagerType)IRegistry.VILLAGER_TYPE.get(new MinecraftKey(this.getMyPet().getType().getKey()));
        this.getDataWatcher().set((DataWatcherObject)EntityMyVillager.PROFESSION_WATCHER, (Object)new VillagerData(type, profession, this.getMyPet().getVillagerLevel()));
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)), EnumItemSlot.MAINHAND);
            }
        }, 5L);
    }
    
    public void setPetEquipment(final ItemStack itemStack, final EnumItemSlot slot) {
        ((WorldServer)this.world).getChunkProvider().broadcastIncludingSelf((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.getId(), (List)Arrays.asList(new Pair((Object)slot, (Object)itemStack))));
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
    public MyVillager getMyPet() {
        return (MyVillager)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyVillager.class, DataWatcherRegistry.i);
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyVillager.class, DataWatcherRegistry.b);
        PROFESSION_WATCHER = DataWatcher.a((Class)EntityMyVillager.class, DataWatcherRegistry.q);
    }
}
