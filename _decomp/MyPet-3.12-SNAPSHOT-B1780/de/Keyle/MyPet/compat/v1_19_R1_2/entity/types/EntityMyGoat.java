// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyGoat;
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
public class EntityMyGoat extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Boolean> SCREAMING_WATCHER;
    public static final DataWatcherObject<Boolean> LEFT_HORN_WATCHER;
    public static final DataWatcherObject<Boolean> RIGHT_HORN_WATCHER;
    
    public EntityMyGoat(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        if (this.Y.a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.death";
        }
        return "entity.goat.death";
    }
    
    @Override
    protected String getHurtSound() {
        if (this.Y.a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.hurt";
        }
        return "entity.goat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        if (this.Y.a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.ambient";
        }
        return "entity.goat.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.c() == Items.oH && Configuration.MyPet.Goat.CAN_GIVE_MILK) {
                final ItemStack milkBucket = new ItemStack((IMaterial)Items.oN);
                entityhuman.fA().a(entityhuman.fA().k, milkBucket);
                return EnumInteractionResult.b;
            }
            if (Configuration.MyPet.Goat.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.ai().a((DataWatcherObject)EntityMyGoat.AGE_WATCHER, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER, (Object)true);
        this.ai().a((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER, (Object)true);
        this.ai().a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.ai().b((DataWatcherObject)EntityMyGoat.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.ai().b((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER, (Object)this.getMyPet().hasLeftHorn());
        this.ai().b((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER, (Object)this.getMyPet().hasRightHorn());
        this.ai().b((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER, (Object)this.getMyPet().isScreaming());
    }
    
    public boolean hasLeftHorn() {
        return (boolean)this.Y.a((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER);
    }
    
    public boolean hasRightHorn() {
        return (boolean)this.Y.a((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER);
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.goat.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyGoat getMyPet() {
        return (MyGoat)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.i);
        SCREAMING_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.i);
        LEFT_HORN_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.i);
        RIGHT_HORN_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.i);
    }
}
