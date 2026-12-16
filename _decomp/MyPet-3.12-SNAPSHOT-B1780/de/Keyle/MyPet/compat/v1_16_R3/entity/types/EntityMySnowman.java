// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MySnowman;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_16_R3.CompatManager;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.Items;
import net.minecraft.server.v1_16_R3.Item;
import net.minecraft.server.v1_16_R3.Blocks;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.7f)
public class EntityMySnowman extends EntityMyPet
{
    private static final DataWatcherObject<Byte> SHEARED_WATCHER;
    
    public EntityMySnowman(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Item.getItemOf(Blocks.PUMPKIN) && this.getMyPet().isSheared() && entityhuman.isSneaking()) {
                this.getMyPet().setSheared(false);
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                return EnumInteractionResult.CONSUME;
            }
            if (itemStack.getItem() == Items.SHEARS && !this.getMyPet().isSheared() && entityhuman.isSneaking()) {
                this.getMyPet().setSheared(true);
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
        }
        return EnumInteractionResult.PASS;
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMySnowman.SHEARED_WATCHER, (Object)(byte)(this.getMyPet().isSheared() ? 0 : 16));
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMySnowman.SHEARED_WATCHER, (Object)16);
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.snow_golem.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.snow_golem.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.snow_golem.ambient";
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
