// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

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
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;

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
        if (this.am.b((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.death";
        }
        return "entity.goat.death";
    }
    
    @Override
    protected String getHurtSound() {
        if (this.am.b((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.hurt";
        }
        return "entity.goat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        if (this.am.b((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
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
            if (itemStack.d() == Items.pK && Configuration.MyPet.Goat.CAN_GIVE_MILK) {
                final ItemStack milkBucket = new ItemStack((IMaterial)Items.pQ);
                entityhuman.fN().a(entityhuman.fN().l, milkBucket);
                return EnumInteractionResult.b;
            }
            if (Configuration.MyPet.Goat.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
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
        this.aj().a((DataWatcherObject)EntityMyGoat.AGE_WATCHER, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER, (Object)true);
        this.aj().a((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER, (Object)true);
        this.aj().a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.aj().b((DataWatcherObject)EntityMyGoat.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.aj().b((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER, (Object)this.getMyPet().hasLeftHorn());
        this.aj().b((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER, (Object)this.getMyPet().hasRightHorn());
        this.aj().b((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER, (Object)this.getMyPet().isScreaming());
    }
    
    public boolean hasLeftHorn() {
        return (boolean)this.am.b((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER);
    }
    
    public boolean hasRightHorn() {
        return (boolean)this.am.b((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER);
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.k);
        SCREAMING_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.k);
        LEFT_HORN_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.k);
        RIGHT_HORN_WATCHER = DataWatcher.a((Class)EntityMyGoat.class, DataWatcherRegistry.k);
    }
}
