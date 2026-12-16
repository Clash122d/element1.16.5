// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.types;

import net.minecraft.world.level.block.Blocks;
import java.util.HashMap;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.movement.EatGrass;
import de.Keyle.MyPet.api.entity.types.MySheep;
import net.minecraft.network.syncher.DataWatcher;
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
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;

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
            return EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.g() instanceof ItemDye && ((ItemDye)itemStack.g()).c().ordinal() != this.getMyPet().getColor().ordinal() && !this.getMyPet().isSheared()) {
                this.getMyPet().setColor(DyeColor.values()[((ItemDye)itemStack.g()).c().ordinal()]);
                if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    itemStack.h(1);
                    if (itemStack.H() <= 0) {
                        entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                    }
                }
                return EnumInteractionResult.c;
            }
            if (itemStack.g() == Items.rV && Configuration.MyPet.Sheep.CAN_BE_SHEARED && !this.getMyPet().isSheared()) {
                this.getMyPet().setSheared(true);
                for (int woolDropCount = 1 + this.ah.a(3), j = 0; j < woolDropCount; ++j) {
                    final EntityItem entityitem = new EntityItem(this.dO(), this.dt(), this.dv() + 1.0, this.dz(), new ItemStack((IMaterial)EntityMySheep.colorMap.get(EnumColor.values()[this.getMyPet().getColor().ordinal()])));
                    entityitem.j = 10;
                    entityitem.i(entityitem.dr().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                    this.dO().b((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Sheep.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    itemStack.h(1);
                    if (itemStack.H() <= 0) {
                        entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.c;
            }
        }
        return EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMySheep.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMySheep.COLOR_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.ar().a((DataWatcherObject)EntityMySheep.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final byte data = (byte)(this.getMyPet().isSheared() ? 16 : 0);
        this.ar().a((DataWatcherObject)EntityMySheep.COLOR_WATCHER, (Object)(byte)((data & 0xF0) | (this.getMyPet().getColor().ordinal() & 0xF)));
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMySheep.class, DataWatcherRegistry.k);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMySheep.class, DataWatcherRegistry.a);
        (colorMap = new HashMap<EnumColor, Block>()).put(EnumColor.a, Blocks.bA);
        EntityMySheep.colorMap.put(EnumColor.b, Blocks.bB);
        EntityMySheep.colorMap.put(EnumColor.c, Blocks.bC);
        EntityMySheep.colorMap.put(EnumColor.d, Blocks.bD);
        EntityMySheep.colorMap.put(EnumColor.e, Blocks.bE);
        EntityMySheep.colorMap.put(EnumColor.f, Blocks.bF);
        EntityMySheep.colorMap.put(EnumColor.g, Blocks.bG);
        EntityMySheep.colorMap.put(EnumColor.h, Blocks.bH);
        EntityMySheep.colorMap.put(EnumColor.i, Blocks.bI);
        EntityMySheep.colorMap.put(EnumColor.j, Blocks.bJ);
        EntityMySheep.colorMap.put(EnumColor.k, Blocks.bK);
        EntityMySheep.colorMap.put(EnumColor.l, Blocks.bL);
        EntityMySheep.colorMap.put(EnumColor.m, Blocks.bM);
        EntityMySheep.colorMap.put(EnumColor.n, Blocks.bN);
        EntityMySheep.colorMap.put(EnumColor.o, Blocks.bO);
        EntityMySheep.colorMap.put(EnumColor.p, Blocks.bP);
    }
}
