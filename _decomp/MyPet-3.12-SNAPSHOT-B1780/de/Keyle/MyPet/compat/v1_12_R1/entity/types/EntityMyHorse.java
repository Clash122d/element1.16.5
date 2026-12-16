// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyHorse;
import net.minecraft.server.v1_12_R1.SoundEffectType;
import net.minecraft.server.v1_12_R1.SoundEffects;
import net.minecraft.server.v1_12_R1.Blocks;
import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.EntityHorseAbstract;
import org.bukkit.Material;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EntityItem;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.minecraft.server.v1_12_R1.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 1.6f)
public class EntityMyHorse extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    private static final DataWatcherObject<Integer> ARMOR_WATCHER;
    int soundCounter;
    int rearCounter;
    
    public EntityMyHorse(final World world, final MyPet myPet) {
        super(world, myPet);
        this.soundCounter = 0;
        this.rearCounter = -1;
        this.indirectRiding = true;
    }
    
    protected void applyVisual(final int value, final boolean flag) {
        final int i = (byte)this.datawatcher.get((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER);
        if (flag) {
            this.datawatcher.set((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER, (Object)(byte)(i & ~value));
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
    protected String getDeathSound() {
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
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SADDLE && !this.getMyPet().hasSaddle() && !this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (this.getHorseArmorId(CraftItemStack.asBukkitCopy(itemStack)) > 0 && !this.getMyPet().hasArmor() && !this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setArmor(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasArmor()) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getArmor()));
                    entityitem.pickupDelay = 10;
                    final EntityItem entityItem = entityitem;
                    entityItem.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem);
                }
                if (this.getMyPet().hasChest()) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getChest()));
                    entityitem.pickupDelay = 10;
                    final EntityItem entityItem2 = entityitem;
                    entityItem2.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem);
                }
                if (this.getMyPet().hasSaddle()) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                    entityitem.pickupDelay = 10;
                    final EntityItem entityItem3 = entityitem;
                    entityItem3.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setChest(null);
                this.getMyPet().setSaddle(null);
                this.getMyPet().setArmor(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Horse.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
        }
        return false;
    }
    
    private int getHorseArmorId(final org.bukkit.inventory.ItemStack itemstack) {
        if (itemstack == null) {
            return 0;
        }
        final Material item = itemstack.getType();
        return (item == Material.DIAMOND_BARDING) ? 3 : ((item == Material.GOLD_BARDING) ? 2 : ((item == Material.IRON_BARDING) ? 1 : 0));
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyHorse.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyHorse.SADDLE_CHEST_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyHorse.OWNER_WATCHER, (Object)Optional.absent());
        this.datawatcher.register((DataWatcherObject)EntityMyHorse.VARIANT_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyHorse.ARMOR_WATCHER, (Object)0);
    }
    
    protected void initAttributes() {
        super.initAttributes();
        this.getAttributeMap().b(EntityHorseAbstract.attributeJumpStrength);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyHorse.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.datawatcher.set((DataWatcherObject)EntityMyHorse.ARMOR_WATCHER, (Object)this.getHorseArmorId(this.getMyPet().getArmor()));
        this.datawatcher.set((DataWatcherObject)EntityMyHorse.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
        this.applyVisual(4, this.getMyPet().hasSaddle());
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
    
    @Override
    public void playStepSound(final BlockPosition pos, final Block block) {
        if (!block.getBlockData().getMaterial().isLiquid()) {
            SoundEffectType soundeffecttype = block.getStepSound();
            if (this.world.getType(pos.up()).getBlock() == Blocks.SNOW_LAYER) {
                soundeffecttype = Blocks.SNOW_LAYER.getStepSound();
            }
            if (this.isVehicle()) {
                ++this.soundCounter;
                if (this.soundCounter > 5 && this.soundCounter % 3 == 0) {
                    this.a(SoundEffects.cL, soundeffecttype.a() * 0.15f, soundeffecttype.b());
                }
                else if (this.soundCounter <= 5) {
                    this.a(SoundEffects.cR, soundeffecttype.a() * 0.15f, soundeffecttype.b());
                }
            }
            else if (!block.getBlockData().getMaterial().isLiquid()) {
                ++this.soundCounter;
                this.a(SoundEffects.cR, soundeffecttype.a() * 0.15f, soundeffecttype.b());
            }
            else {
                this.a(SoundEffects.cQ, soundeffecttype.a() * 0.15f, soundeffecttype.b());
            }
        }
    }
    
    @Override
    public MyHorse getMyPet() {
        return (MyHorse)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.h);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.m);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.b);
        ARMOR_WATCHER = DataWatcher.a((Class)EntityMyHorse.class, DataWatcherRegistry.b);
    }
}
