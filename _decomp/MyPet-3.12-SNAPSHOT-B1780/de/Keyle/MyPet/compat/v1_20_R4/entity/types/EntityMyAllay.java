// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import de.Keyle.MyPet.api.entity.types.MyAllay;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R4.inventory.CraftItemStack;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.EnumItemSlot;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyFlyingPet;

@EntitySize(width = 0.4f, height = 0.8f)
public class EntityMyAllay extends EntityMyFlyingPet
{
    public EntityMyAllay(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.allay.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.allay.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        if (this.c(EnumItemSlot.a)) {
            return "entity.allay.ambient_with_item";
        }
        return "entity.allay.ambient_without_item";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && itemStack.g() != Items.a && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
                return EnumInteractionResult.c;
            }
            if (itemStack.g() != Items.rV && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                final ItemStack itemInSlot = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand));
                if (itemInSlot != null && itemInSlot.g() != Items.a && itemInSlot != ItemStack.l && !entityhuman.gd().d) {
                    final EntityItem entityitem = new EntityItem(this.dP(), this.du(), this.dw() + 1.0, this.dA(), itemInSlot);
                    entityitem.j = 10;
                    entityitem.h(entityitem.ds().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                    this.dP().b((Entity)entityitem);
                }
                this.getMyPet().setEquipment(EquipmentSlot.MainHand, CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                    itemStack.h(1);
                    if (itemStack.I() <= 0) {
                        entityhuman.gc().a(entityhuman.gc().k, ItemStack.l);
                    }
                }
                return EnumInteractionResult.c;
            }
            if (itemStack.g() == Items.rV && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                boolean hadEquipment = false;
                for (final EquipmentSlot slot : EquipmentSlot.values()) {
                    final ItemStack itemInSlot2 = CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(slot));
                    if (itemInSlot2 != null && itemInSlot2.g() != Items.a) {
                        final EntityItem entityitem2 = new EntityItem(this.dP(), this.du(), this.dw() + 1.0, this.dA(), itemInSlot2);
                        entityitem2.j = 10;
                        entityitem2.h(entityitem2.ds().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                        this.dP().b((Entity)entityitem2);
                        this.getMyPet().setEquipment(slot, null);
                        hadEquipment = true;
                    }
                }
                if (hadEquipment) {
                    this.a((SoundEffect)BuiltInRegistries.b.a(new MinecraftKey("entity.allay.item_thrown")));
                    if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                        try {
                            itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                        }
                        catch (final Error error) {}
                    }
                }
                return EnumInteractionResult.c;
            }
        }
        return EnumInteractionResult.f;
    }
    
    @Override
    public void updateVisuals() {
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(CraftItemStack.asNMSCopy(this.getMyPet().getEquipment(EquipmentSlot.MainHand)));
            }
        }, 5L);
    }
    
    @Override
    public MyAllay getMyPet() {
        return (MyAllay)this.myPet;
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
        if (Configuration.MyPet.Allay.CAN_GLIDE && !this.aI && this.ds().b() < 0.0) {
            this.h(this.ds().d(1.0, 0.6, 1.0));
        }
        this.updateVisuals();
    }
    
    @Override
    protected boolean checkInteractCooldown() {
        final boolean val = super.checkInteractCooldown();
        this.interactCooldown = 5;
        return val;
    }
}
