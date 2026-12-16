// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import net.minecraft.world.entity.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyZombieVillager;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import de.Keyle.MyPet.api.entity.types.MyVillager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.MyPetApi;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R3.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R3.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.9f)
public class EntityMyZombieVillager extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> BABY_WATCHER;
    private static final DataWatcherObject<Integer> TYPE_WATCHER;
    private static final DataWatcherObject<Boolean> DROWN_CONVERTING;
    private static final DataWatcherObject<Boolean> SHIVER_WATCHER;
    private static final DataWatcherObject<VillagerData> PROFESSION_WATCHER;
    
    public EntityMyZombieVillager(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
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
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null) {
            if (itemStack.d() == Items.rS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot != null && itemInSlot.d() != Items.a) {
                        final EntityItem entityitem = new EntityItem(this.dM(), this.dr(), this.dt() + 1.0, this.dx(), itemInSlot);
                        entityitem.h = 10;
                        entityitem.g(entityitem.dp().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                        this.dM().b((Entity)entityitem);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment && itemStack != ItemStack.f && !entityhuman.fT().d) {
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
            if (MyPetApi.getPlatformHelper().isEquipment(CraftItemStack.asBukkitCopy(itemStack)) && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final EquipmentSlot slot2 = EquipmentSlot.getSlotById(EntityInsentient.h(itemStack).d());
                final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot2));
                if (itemInSlot2 != null && itemInSlot2.d() != Items.a && itemInSlot2 != ItemStack.f && !entityhuman.fT().d) {
                    final EntityItem entityitem2 = new EntityItem(this.dM(), this.dr(), this.dt() + 1.0, this.dx(), itemInSlot2);
                    entityitem2.h = 10;
                    entityitem2.g(entityitem2.dp().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                    this.dM().b((Entity)entityitem2);
                }
                this.getMyPet().setEquipment(slot2, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (Configuration.MyPet.ZombieVillager.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void c_() {
        super.c_();
        this.an().a((DataWatcherObject)EntityMyZombieVillager.BABY_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyZombieVillager.TYPE_WATCHER, (Object)0);
        this.an().a((DataWatcherObject)EntityMyZombieVillager.DROWN_CONVERTING, (Object)false);
        this.an().a((DataWatcherObject)EntityMyZombieVillager.SHIVER_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyZombieVillager.PROFESSION_WATCHER, (Object)new VillagerData(VillagerType.c, VillagerProfession.b, 1));
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyZombieVillager.BABY_WATCHER, (Object)this.getMyPet().isBaby());
        final String professionKey = MyVillager.Profession.values()[this.getMyPet().getProfession()].getKey();
        final VillagerProfession profession = (VillagerProfession)BuiltInRegistries.z.a(new MinecraftKey(professionKey));
        final VillagerType type = (VillagerType)BuiltInRegistries.y.a(new MinecraftKey(this.getMyPet().getType().getKey()));
        this.an().b((DataWatcherObject)EntityMyZombieVillager.PROFESSION_WATCHER, (Object)new VillagerData(type, profession, this.getMyPet().getTradingLevel()));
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
        ((WorldServer)this.dM()).l().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.aj(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.values()[slot.get19Slot()], (Object)itemStack))));
    }
    
    public ItemStack c(final EnumItemSlot vanillaSlot) {
        if (MyPetApi.getPlatformHelper().doStackWalking(EntityTrackerEntry.class, 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(vanillaSlot.d());
            if (this.getMyPet().getEquipment(slot) != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
            }
        }
        return super.c(vanillaSlot);
    }
    
    static {
        BABY_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.k);
        TYPE_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.b);
        DROWN_CONVERTING = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.k);
        SHIVER_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.k);
        PROFESSION_WATCHER = DataWatcher.a((Class)EntityMyZombieVillager.class, DataWatcherRegistry.t);
    }
}
