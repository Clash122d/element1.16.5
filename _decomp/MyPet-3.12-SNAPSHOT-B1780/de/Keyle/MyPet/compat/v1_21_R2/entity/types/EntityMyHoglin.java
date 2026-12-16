// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyHoglin;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;

@EntitySize(width = 1.3965f, height = 1.4f)
public class EntityMyHoglin extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Boolean> NO_SHAKE_WATCHER;
    
    public EntityMyHoglin(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.hoglin.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.hoglin.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.hoglin.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Hoglin.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                itemStack.h(1);
                if (itemStack.L() <= 0) {
                    entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                }
            }
            this.getMyPet().setBaby(false);
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyHoglin.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyHoglin.NO_SHAKE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyHoglin.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyHoglin.NO_SHAKE_WATCHER, (Object)this.getMyPet().isShakeImmune());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.hoglin.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyHoglin getMyPet() {
        return (MyHoglin)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyHoglin.class, DataWatcherRegistry.k);
        NO_SHAKE_WATCHER = DataWatcher.a((Class)EntityMyHoglin.class, DataWatcherRegistry.k);
    }
}
