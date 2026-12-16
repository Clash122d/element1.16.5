// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.world.level.block.Blocks;
import java.util.HashMap;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement.EatGrass;
import de.Keyle.MyPet.api.entity.types.MySheep;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_17_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.level.IMaterial;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.item.Items;
import org.bukkit.DyeColor;
import net.minecraft.world.item.ItemDye;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.EnumColor;
import java.util.Map;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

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
    protected String getMyPetDeathSound() {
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
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() instanceof ItemDye && ((ItemDye)itemStack.getItem()).d().ordinal() != this.getMyPet().getColor().ordinal() && !this.getMyPet().isSheared()) {
                this.getMyPet().setColor(DyeColor.values()[((ItemDye)itemStack.getItem()).d().ordinal()]);
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.getItem() == Items.pq && Configuration.MyPet.Sheep.CAN_BE_SHEARED && !this.getMyPet().isSheared()) {
                this.getMyPet().setSheared(true);
                for (int woolDropCount = 1 + this.Q.nextInt(3), j = 0; j < woolDropCount; ++j) {
                    final EntityItem entityitem = new EntityItem(this.t, this.locX(), this.locY() + 1.0, this.locZ(), new ItemStack((IMaterial)EntityMySheep.colorMap.get(EnumColor.values()[this.getMyPet().getColor().ordinal()])));
                    entityitem.ap = 10;
                    entityitem.setMot(entityitem.getMot().add(0.0, (double)(this.Q.nextFloat() * 0.05f), 0.0));
                    this.t.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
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
            if (Configuration.MyPet.Sheep.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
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
        (colorMap = new HashMap<EnumColor, Block>()).put(EnumColor.a, Blocks.be);
        EntityMySheep.colorMap.put(EnumColor.b, Blocks.bf);
        EntityMySheep.colorMap.put(EnumColor.c, Blocks.bg);
        EntityMySheep.colorMap.put(EnumColor.d, Blocks.bh);
        EntityMySheep.colorMap.put(EnumColor.e, Blocks.bi);
        EntityMySheep.colorMap.put(EnumColor.f, Blocks.bj);
        EntityMySheep.colorMap.put(EnumColor.g, Blocks.bk);
        EntityMySheep.colorMap.put(EnumColor.h, Blocks.bl);
        EntityMySheep.colorMap.put(EnumColor.i, Blocks.bm);
        EntityMySheep.colorMap.put(EnumColor.j, Blocks.bn);
        EntityMySheep.colorMap.put(EnumColor.k, Blocks.bo);
        EntityMySheep.colorMap.put(EnumColor.l, Blocks.bp);
        EntityMySheep.colorMap.put(EnumColor.m, Blocks.bq);
        EntityMySheep.colorMap.put(EnumColor.n, Blocks.br);
        EntityMySheep.colorMap.put(EnumColor.o, Blocks.bs);
        EntityMySheep.colorMap.put(EnumColor.p, Blocks.bt);
    }
}
