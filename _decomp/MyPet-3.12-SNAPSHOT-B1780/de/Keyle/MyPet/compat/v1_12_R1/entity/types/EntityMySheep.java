// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.movement.EatGrass;
import de.Keyle.MyPet.api.entity.types.MySheep;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.EntityItem;
import net.minecraft.server.v1_12_R1.Blocks;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.DyeColor;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.2349999f)
public class EntityMySheep extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Byte> COLOR_WATCHER;
    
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
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.DYE && itemStack.getData() <= 15 && itemStack.getData() != this.getMyPet().getColor().getDyeData() && !this.getMyPet().isSheared()) {
                this.getMyPet().setColor(DyeColor.getByDyeData((byte)itemStack.getData()));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && Configuration.MyPet.Sheep.CAN_BE_SHEARED && !this.getMyPet().isSheared()) {
                this.getMyPet().setSheared(true);
                for (int woolDropCount = 1 + this.random.nextInt(3), j = 0; j < woolDropCount; ++j) {
                    final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, new ItemStack(Blocks.WOOL, 1, this.getMyPet().getColor().ordinal()));
                    entityitem.pickupDelay = 10;
                    final EntityItem entityItem = entityitem;
                    entityItem.motY += this.random.nextFloat() * 0.05f;
                    this.world.addEntity((Entity)entityitem);
                }
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
            if (Configuration.MyPet.Sheep.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMySheep.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMySheep.COLOR_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMySheep.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final byte data = (byte)(this.getMyPet().isSheared() ? 16 : 0);
        this.datawatcher.set((DataWatcherObject)EntityMySheep.COLOR_WATCHER, (Object)(byte)((data & 0xF0) | (this.getMyPet().getColor().ordinal() & 0xF)));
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMySheep.class, DataWatcherRegistry.h);
        COLOR_WATCHER = DataWatcher.a((Class)EntityMySheep.class, DataWatcherRegistry.a);
    }
}
