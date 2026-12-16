// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyCow;
import net.minecraft.world.level.IMaterial;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyCow extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    
    public EntityMyCow(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.cow.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.cow.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.cow.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.c() == Items.oH && Configuration.MyPet.Cow.CAN_GIVE_MILK) {
                final ItemStack milkBucket = new ItemStack((IMaterial)Items.oN);
                itemStack.g(1);
                if (itemStack.K() <= 0) {
                    entityhuman.fA().a(entityhuman.fA().k, milkBucket);
                }
                else if (!entityhuman.fA().e(milkBucket)) {
                    entityhuman.a(milkBucket, true);
                }
                return EnumInteractionResult.b;
            }
            if (Configuration.MyPet.Cow.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.fB().d) {
                    itemStack.g(1);
                    if (itemStack.K() <= 0) {
                        entityhuman.fA().a(entityhuman.fA().k, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void a_() {
        super.a_();
        this.ai().a((DataWatcherObject)EntityMyCow.AGE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.ai().b((DataWatcherObject)EntityMyCow.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.cow.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyCow getMyPet() {
        return (MyCow)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyCow.class, DataWatcherRegistry.i);
    }
}
