// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MySnowman;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.Item;
import net.minecraft.server.v1_12_R1.Blocks;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.7f)
public class EntityMySnowman extends EntityMyPet
{
    private static final DataWatcherObject<Byte> SHEARED_WATCHER;
    
    public EntityMySnowman(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Item.getItemOf(Blocks.PUMPKIN) && this.getMyPet().isSheared() && entityhuman.isSneaking()) {
                this.getMyPet().setSheared(false);
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                return true;
            }
            if (itemStack.getItem() == Items.SHEARS && !this.getMyPet().isSheared() && entityhuman.isSneaking()) {
                this.getMyPet().setSheared(true);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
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
        final byte oldValue = (byte)this.datawatcher.get((DataWatcherObject)EntityMySnowman.SHEARED_WATCHER);
        if (this.getMyPet().isSheared()) {
            this.datawatcher.set((DataWatcherObject)EntityMySnowman.SHEARED_WATCHER, (Object)(byte)(oldValue & 0xFFFFFFEF));
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMySnowman.SHEARED_WATCHER, (Object)(byte)(oldValue | 0x10));
        }
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMySnowman.SHEARED_WATCHER, (Object)0);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.snowman.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.snowman.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.snowman.ambient";
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("block.snow.step", 0.15f, 1.0f);
    }
    
    @Override
    public MySnowman getMyPet() {
        return (MySnowman)this.myPet;
    }
    
    static {
        SHEARED_WATCHER = DataWatcher.a((Class)EntityMySnowman.class, DataWatcherRegistry.a);
    }
}
