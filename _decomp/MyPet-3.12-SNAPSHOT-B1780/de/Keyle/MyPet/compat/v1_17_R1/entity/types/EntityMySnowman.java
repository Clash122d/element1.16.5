// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MySnowman;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_17_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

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
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Item.getItemOf(Blocks.cS) && this.getMyPet().isSheared() && entityhuman.isSneaking()) {
                this.getMyPet().setSheared(false);
                if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.getItem() == Items.pq && !this.getMyPet().isSheared() && entityhuman.isSneaking()) {
                this.getMyPet().setSheared(true);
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
        }
        return EnumInteractionResult.d;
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
    protected String getMyPetDeathSound() {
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
