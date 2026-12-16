// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyHorse;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.network.protocol.Packet;
import java.util.List;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import java.util.Arrays;
import net.minecraft.world.entity.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.block.SoundEffectType;
import net.minecraft.sounds.SoundEffects;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.core.BlockPosition;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.api.entity.EquipmentSlot;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R2.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.Items;
import org.bukkit.craftbukkit.v1_20_R2.inventory.CraftItemStack;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R2.entity.EntityMyPet;

@EntitySize(width = 1.3965f, height = 1.6f)
public class EntityMyHorse extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    int soundCounter;
    int rearCounter;
    
    public EntityMyHorse(final World world, final MyPet myPet) {
        super(world, myPet);
        this.soundCounter = 0;
        this.rearCounter = -1;
        this.indirectRiding = true;
    }
    
    protected void applyVisual(final int value, final boolean flag) {
        final int i = (byte)this.al().b((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER);
        if (flag) {
            this.al().b((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.al().b((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER, (Object)(byte)(i & ~value));
        }
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            flag = super.attack(entity);
            if (flag) {
                this.applyVisual(64, true);
                this.rearCounter = 10;
                this.makeSound("entity.horse.angry", 1.0f, 1.0f);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.horse.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.horse.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.horse.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (itemStack != null && this.canUseItem()) {
            final org.bukkit.inventory.ItemStack is = CraftItemStack.asBukkitCopy(itemStack);
            if (itemStack.d() == Items.mZ && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setSaddle(is);
                if (itemStack != ItemStack.b && !entityhuman.fS().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fR().a(entityhuman.fR().l, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (!this.getMyPet().hasArmor() && this.getOwner().getPlayer().isSneaking() && this.canEquip() && this.isArmor(is)) {
                this.getMyPet().setArmor(is);
                if (itemStack != ItemStack.b && !entityhuman.fS().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fR().a(entityhuman.fR().l, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.d() == Items.rg && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasArmor()) {
                    final EntityItem entityitem = new EntityItem(this.dL(), this.dq(), this.ds() + 1.0, this.dw(), CraftItemStack.asNMSCopy(this.getMyPet().getArmor()));
                    entityitem.h = 10;
                    entityitem.f(entityitem.do().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                    this.dL().b((Entity)entityitem);
                }
                if (this.getMyPet().hasChest()) {
                    final EntityItem entityitem = new EntityItem(this.dL(), this.dq(), this.ds() + 1.0, this.dw(), CraftItemStack.asNMSCopy(this.getMyPet().getChest()));
                    entityitem.h = 10;
                    entityitem.f(entityitem.do().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                    this.dL().b((Entity)entityitem);
                }
                if (this.getMyPet().hasSaddle()) {
                    final EntityItem entityitem = new EntityItem(this.dL(), this.dq(), this.ds() + 1.0, this.dw(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                    entityitem.h = 10;
                    entityitem.f(entityitem.do().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                    this.dL().b((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setSaddle(null);
                this.getMyPet().setArmor(null);
                if (itemStack != ItemStack.b && !entityhuman.fS().d) {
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
            if (Configuration.MyPet.Horse.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.fS().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fR().a(entityhuman.fR().l, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected boolean isArmor(final org.bukkit.inventory.ItemStack item) {
        if (item != null) {
            switch (item.getType()) {
                case LEATHER_HORSE_ARMOR:
                case IRON_HORSE_ARMOR:
                case GOLDEN_HORSE_ARMOR:
                case DIAMOND_HORSE_ARMOR: {
                    return true;
                }
            }
        }
        return false;
    }
    
    protected void a_() {
        super.a_();
        this.al().a((DataWatcherObject)EntityMyHorse.AGE_WATCHER, (Object)false);
        this.al().a((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER, (Object)0);
        this.al().a((DataWatcherObject)EntityMyHorse.VARIANT_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.al().b((DataWatcherObject)EntityMyHorse.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.al().b((DataWatcherObject)EntityMyHorse.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
        this.applyVisual(4, this.getMyPet().hasSaddle());
        Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> {
            if (this.getMyPet().getStatus() == MyPet.PetState.Here) {
                this.setPetEquipment(EquipmentSlot.Chestplate, CraftItemStack.asNMSCopy(this.getMyPet().getArmor()));
            }
        }, 5L);
    }
    
    @Override
    public void onLivingUpdate() {
        final boolean oldRiding = this.hasRider;
        super.onLivingUpdate();
        if (!this.hasRider && this.rearCounter > -1 && this.rearCounter-- == 0) {
            this.applyVisual(64, false);
            this.rearCounter = -1;
        }
        if (oldRiding != this.hasRider) {
            if (this.hasRider) {
                this.applyVisual(4, true);
            }
            else {
                this.applyVisual(4, this.getMyPet().hasSaddle());
            }
        }
    }
    
    public void b(final BlockPosition blockposition, final IBlockData blockdata) {
        if (!blockdata.k()) {
            final IBlockData blockdataUp = this.dL().a_(blockposition.c());
            SoundEffectType soundeffecttype = blockdata.w();
            if (blockdataUp.b() == Blocks.dN) {
                soundeffecttype = blockdata.w();
            }
            if (this.bO()) {
                ++this.soundCounter;
                if (this.soundCounter > 5 && this.soundCounter % 3 == 0) {
                    this.a(SoundEffects.lk, soundeffecttype.a() * 0.15f, soundeffecttype.b());
                }
                else if (this.soundCounter <= 5) {
                    this.a(SoundEffects.lq, soundeffecttype.a() * 0.15f, soundeffecttype.b());
                }
            }
            else if (!blockdata.k()) {
                ++this.soundCounter;
                this.a(SoundEffects.lq, soundeffecttype.a() * 0.15f, soundeffecttype.b());
            }
            else {
                this.a(SoundEffects.lp, soundeffecttype.a() * 0.15f, soundeffecttype.b());
            }
        }
    }
    
    public void setPetEquipment(final EquipmentSlot slot, final ItemStack itemStack) {
        ((WorldServer)this.dL()).k().a((Entity)this, (Packet)new PacketPlayOutEntityEquipment(this.ah(), (List)Arrays.asList(new Pair((Object)EnumItemSlot.values()[slot.get19Slot()], (Object)itemStack))));
    }
    
    public ItemStack c(final EnumItemSlot vanillaSlot) {
        if (MyPetApi.getPlatformHelper().doStackWalking(EntityTrackerEntry.class, 2)) {
            final EquipmentSlot slot = EquipmentSlot.getSlotById(vanillaSlot.d());
            if (slot == EquipmentSlot.Chestplate && this.getMyPet().getArmor() != null) {
                return CraftItemStack.asNMSCopy(this.getMyPet().getArmor());
            }
        }
        return super.c(vanillaSlot);
    }
    
    @Override
    public MyHorse getMyPet() {
        return (MyHorse)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.k);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.a);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.b);
    }
}
