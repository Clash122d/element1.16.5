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
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import de.Keyle.MyPet.api.entity.types.MyVillager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_21_R2.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;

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
    protected String getMyPetDeathSound() {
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
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (Configuration.MyPet.Villager.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby()) {
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                this.getMyPet().setBaby(false);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (itemStack.h() != Items.sJ && this.canEquip()) {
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
            if (itemStack.h() == Items.sJ && this.canEquip()) {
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
        builder.a((DataWatcherObject)EntityMyVillager.AGE_WATCHER, (Object)false);
        if (MyPetApi.getCompatUtil().isCompatible("1.14.1")) {
            builder.a((DataWatcherObject)EntityMyVillager.UNUSED_WATCHER, (Object)0);
        }
        builder.a((DataWatcherObject)EntityMyVillager.PROFESSION_WATCHER, (Object)new VillagerData(VillagerType.c, VillagerProfession.b, 1));
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyVillager.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final String professionKey = MyVillager.Profession.values()[this.getMyPet().getProfession()].getKey();
        final VillagerProfession profession = (VillagerProfession)BuiltInRegistries.x.c(MinecraftKey.c(professionKey)).get().a();
        final VillagerType type = (VillagerType)BuiltInRegistries.w.c(MinecraftKey.c(this.getMyPet().getType().getKey())).get().a();
        this.au().a((DataWatcherObject)EntityMyVillager.PROFESSION_WATCHER, (Object)new VillagerData(type, profession, this.getMyPet().getVillagerLevel()));
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)));
            }
        }, 5L);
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
    public MyVillager getMyPet() {
        return (MyVillager)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyVillager.class, DataWatcherRegistry.k);
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyVillager.class, DataWatcherRegistry.b);
        PROFESSION_WATCHER = DataWatcher.a((Class)EntityMyVillager.class, DataWatcherRegistry.u);
    }
}
