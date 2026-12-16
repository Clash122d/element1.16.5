// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MySkeletonHorse;
import net.minecraft.server.v1_16_R3.SoundEffectType;
import net.minecraft.server.v1_16_R3.SoundEffects;
import net.minecraft.server.v1_16_R3.Blocks;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.BlockPosition;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_16_R3.CompatManager;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.EntityItem;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_16_R3.Items;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 1.6f)
public class EntityMySkeletonHorse extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    int soundCounter;
    int rearCounter;
    
    public EntityMySkeletonHorse(final World world, final MyPet myPet) {
        super(world, myPet);
        this.soundCounter = 0;
        this.rearCounter = -1;
        this.indirectRiding = true;
    }
    
    protected void applyVisual(final int value, final boolean flag) {
        final int i = (byte)this.getDataWatcher().get((DataWatcherObject)EntityMySkeletonHorse.SADDLE_CHEST_WATCHER);
        if (flag) {
            this.getDataWatcher().set((DataWatcherObject)EntityMySkeletonHorse.SADDLE_CHEST_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.getDataWatcher().set((DataWatcherObject)EntityMySkeletonHorse.SADDLE_CHEST_WATCHER, (Object)(byte)(i & ~value));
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
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.skeleton_horse.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.skeleton_horse.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.skeleton_horse.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.SADDLE && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                return EnumInteractionResult.CONSUME;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getOwner().getPlayer().isSneaking() && this.canEquip()) {
                if (this.getMyPet().hasSaddle()) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                    entityitem.pickupDelay = 10;
                    entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                    this.world.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setSaddle(null);
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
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
            if (Configuration.MyPet.SkeletonHorse.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.CONSUME;
            }
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMySkeletonHorse.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMySkeletonHorse.SADDLE_CHEST_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMySkeletonHorse.OWNER_WATCHER, (Object)Optional.empty());
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMySkeletonHorse.AGE_WATCHER, (Object)this.getMyPet().isBaby());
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
    public void playStepSound(final BlockPosition blockposition, final IBlockData blockdata) {
        if (!blockdata.getMaterial().isLiquid()) {
            final IBlockData blockdataUp = this.world.getType(blockposition.up());
            SoundEffectType soundeffecttype = blockdata.getStepSound();
            if (blockdataUp.getBlock() == Blocks.SNOW) {
                soundeffecttype = blockdata.getStepSound();
            }
            if (this.isVehicle()) {
                ++this.soundCounter;
                if (this.soundCounter > 5 && this.soundCounter % 3 == 0) {
                    this.playSound(SoundEffects.ENTITY_HORSE_GALLOP, soundeffecttype.getVolume() * 0.15f, soundeffecttype.getPitch());
                }
                else if (this.soundCounter <= 5) {
                    this.playSound(SoundEffects.ENTITY_HORSE_STEP_WOOD, soundeffecttype.getVolume() * 0.15f, soundeffecttype.getPitch());
                }
            }
            else if (!blockdata.getMaterial().isLiquid()) {
                ++this.soundCounter;
                this.playSound(SoundEffects.ENTITY_HORSE_STEP_WOOD, soundeffecttype.getVolume() * 0.15f, soundeffecttype.getPitch());
            }
            else {
                this.playSound(SoundEffects.ENTITY_HORSE_STEP, soundeffecttype.getVolume() * 0.15f, soundeffecttype.getPitch());
            }
        }
    }
    
    @Override
    public MySkeletonHorse getMyPet() {
        return (MySkeletonHorse)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMySkeletonHorse.class, DataWatcherRegistry.i);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMySkeletonHorse.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMySkeletonHorse.class, DataWatcherRegistry.o);
    }
}
