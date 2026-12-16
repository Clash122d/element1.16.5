// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyArmadillo;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;

@EntitySize(width = 0.7f, height = 0.65f)
public class EntityMyArmadillo extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Armadillo.a> ARMADILLO_STATE_WATCHER;
    
    public EntityMyArmadillo(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.armadillo.ambient";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.armadillo.hurt";
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.armadillo.death";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Axolotl.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                itemStack.h(1);
                if (itemStack.M() <= 0) {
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
        builder.a((DataWatcherObject)EntityMyArmadillo.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyArmadillo.ARMADILLO_STATE_WATCHER, (Object)Armadillo.a.a);
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.armadillo.step", 0.15f, 1.0f);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyArmadillo.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public MyArmadillo getMyPet() {
        return (MyArmadillo)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyArmadillo.class, DataWatcherRegistry.k);
        ARMADILLO_STATE_WATCHER = DataWatcher.a((Class)EntityMyArmadillo.class, DataWatcherRegistry.B);
    }
}
