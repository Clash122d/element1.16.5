// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyGoat;
import net.minecraft.network.syncher.DataWatcher;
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
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;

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
        if (this.al.a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.death";
        }
        return "entity.goat.death";
    }
    
    @Override
    protected String getHurtSound() {
        if (this.al.a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.hurt";
        }
        return "entity.goat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        if (this.al.a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER)) {
            return "entity.goat.screaming.ambient";
        }
        return "entity.goat.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.h() == Items.rf && Configuration.MyPet.Goat.CAN_GIVE_MILK) {
                final ItemStack milkBucket = new ItemStack((IMaterial)Items.rl);
                entityhuman.gi().a(entityhuman.gi().j, milkBucket);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Goat.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.M() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                this.getMyPet().setBaby(false);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyGoat.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER, (Object)true);
        builder.a((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER, (Object)true);
        builder.a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyGoat.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER, (Object)this.getMyPet().hasLeftHorn());
        this.au().a((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER, (Object)this.getMyPet().hasRightHorn());
        this.au().a((DataWatcherObject)EntityMyGoat.SCREAMING_WATCHER, (Object)this.getMyPet().isScreaming());
    }
    
    public boolean hasLeftHorn() {
        return (boolean)this.al.a((DataWatcherObject)EntityMyGoat.LEFT_HORN_WATCHER);
    }
    
    public boolean hasRightHorn() {
        return (boolean)this.al.a((DataWatcherObject)EntityMyGoat.RIGHT_HORN_WATCHER);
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
