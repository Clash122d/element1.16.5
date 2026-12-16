// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.Blocks;
import java.util.HashMap;
import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_16_R3.entity.ai.movement.EatGrass;
import de.Keyle.MyPet.api.entity.types.MySheep;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_16_R3.CompatManager;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.EntityItem;
import net.minecraft.server.v1_16_R3.IMaterial;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_16_R3.Items;
import org.bukkit.DyeColor;
import net.minecraft.server.v1_16_R3.ItemDye;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.Block;
import net.minecraft.server.v1_16_R3.EnumColor;
import java.util.Map;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.2349999f)
public class EntityMySheep extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Byte> COLOR_WATCHER;
    private static final Map<EnumColor, Block> colorMap;
    
    public EntityMySheep(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.sheep.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.sheep.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.sheep.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() instanceof ItemDye && ((ItemDye)itemStack.getItem()).d().ordinal() != this.getMyPet().getColor().ordinal() && !this.getMyPet().isSheared()) {
                this.getMyPet().setColor(DyeColor.values()[((ItemDye)itemStack.getItem()).d().ordinal()]);
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                return EnumInteractionResult.CONSUME;
            }
            if (itemStack.getItem() == Items.SHEARS && Configuration.MyPet.Sheep.CAN_BE_SHEARED && !this.getMyPet().isSheared()) {
                this.getMyPet().setSheared(true);
                for (int woolDropCount = 1 + this.random.nextInt(3), j = 0; j < woolDropCount; ++j) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX(), this.locY() + 1.0, this.locZ(), new ItemStack((IMaterial)EntityMySheep.colorMap.get(EnumColor.values()[this.getMyPet().getColor().ordinal()])));
                    entityitem.pickupDelay = 10;
                    entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.random.nextFloat() * 0.05f), 0.0));
                    this.world.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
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
            if (Configuration.MyPet.Sheep.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.getDataWatcher().register((DataWatcherObject)EntityMySheep.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMySheep.COLOR_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMySheep.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final byte data = (byte)(this.getMyPet().isSheared() ? 16 : 0);
        this.getDataWatcher().set((DataWatcherObject)EntityMySheep.COLOR_WATCHER, (Object)(byte)((data & 0xF0) | (this.getMyPet().getColor().ordinal() & 0xF)));
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.sheep.step", 0.15f, 1.0f);
    }
    
    @Override
    public MySheep getMyPet() {
        return (MySheep)this.myPet;
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.addGoal("EatGrass", new EatGrass(this));
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMySheep.class, DataWatcherRegistry.i);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMySheep.class, DataWatcherRegistry.a);
        (colorMap = new HashMap<EnumColor, Block>()).put(EnumColor.WHITE, Blocks.WHITE_WOOL);
        EntityMySheep.colorMap.put(EnumColor.ORANGE, Blocks.ORANGE_WOOL);
        EntityMySheep.colorMap.put(EnumColor.MAGENTA, Blocks.MAGENTA_WOOL);
        EntityMySheep.colorMap.put(EnumColor.LIGHT_BLUE, Blocks.LIGHT_BLUE_WOOL);
        EntityMySheep.colorMap.put(EnumColor.YELLOW, Blocks.YELLOW_WOOL);
        EntityMySheep.colorMap.put(EnumColor.LIME, Blocks.LIME_WOOL);
        EntityMySheep.colorMap.put(EnumColor.PINK, Blocks.PINK_WOOL);
        EntityMySheep.colorMap.put(EnumColor.GRAY, Blocks.GRAY_WOOL);
        EntityMySheep.colorMap.put(EnumColor.LIGHT_GRAY, Blocks.LIGHT_GRAY_WOOL);
        EntityMySheep.colorMap.put(EnumColor.CYAN, Blocks.CYAN_WOOL);
        EntityMySheep.colorMap.put(EnumColor.PURPLE, Blocks.PURPLE_WOOL);
        EntityMySheep.colorMap.put(EnumColor.BLUE, Blocks.BLUE_WOOL);
        EntityMySheep.colorMap.put(EnumColor.BROWN, Blocks.BROWN_WOOL);
        EntityMySheep.colorMap.put(EnumColor.GREEN, Blocks.GREEN_WOOL);
        EntityMySheep.colorMap.put(EnumColor.RED, Blocks.RED_WOOL);
        EntityMySheep.colorMap.put(EnumColor.BLACK, Blocks.BLACK_WOOL);
    }
}
