// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyIronGolem;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EntityItem;
import net.minecraft.server.v1_12_R1.Items;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.Blocks;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.server.v1_12_R1.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 1.4f, height = 2.7f)
public class EntityMyIronGolem extends EntityMyPet
{
    protected static final DataWatcherObject<Byte> UNUSED_WATCHER;
    int flowerCounter;
    boolean flower;
    
    public EntityMyIronGolem(final World world, final MyPet myPet) {
        super(world, myPet);
        this.flowerCounter = 0;
        this.flower = false;
    }
    
    @Override
    public boolean attack(final Entity entity) {
        boolean flag = false;
        try {
            this.world.broadcastEntityEffect((Entity)this, (byte)4);
            flag = super.attack(entity);
            if (Configuration.MyPet.IronGolem.CAN_TOSS_UP && flag) {
                entity.motY += 0.4000000059604645;
                this.makeSound("entity.irongolem.attack", 1.0f, 1.0f);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.irongolem.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.irongolem.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return null;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyIronGolem.UNUSED_WATCHER, (Object)0);
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Item.getItemOf((Block)Blocks.RED_FLOWER) && !this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setFlower(CraftItemStack.asBukkitCopy(itemStack));
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && this.getMyPet().hasFlower() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.world, this.locX, this.locY + 1.0, this.locZ, CraftItemStack.asNMSCopy(this.getMyPet().getFlower()));
                entityitem.pickupDelay = 10;
                final EntityItem entityItem = entityitem;
                entityItem.motY += this.random.nextFloat() * 0.05f;
                this.world.addEntity((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setFlower(null);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.damage(1, (EntityLiving)entityhuman);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void updateVisuals() {
        this.flower = this.getMyPet().hasFlower();
        this.flowerCounter = 0;
    }
    
    @Override
    public MyIronGolem getMyPet() {
        return (MyIronGolem)this.myPet;
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.irongolem.step", 1.0f, 1.0f);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.flower && this.flowerCounter-- <= 0) {
            this.world.broadcastEntityEffect((Entity)this, (byte)11);
            this.flowerCounter = 300;
        }
    }
    
    static {
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyIronGolem.class, DataWatcherRegistry.a);
    }
}
