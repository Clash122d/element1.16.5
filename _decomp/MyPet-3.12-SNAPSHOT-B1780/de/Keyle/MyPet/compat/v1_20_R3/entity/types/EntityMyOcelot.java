// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyOcelot;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.8f)
public class EntityMyOcelot extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Boolean> TRUSTING_WATCHER;
    
    public EntityMyOcelot(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.ocelot.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.ocelot.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.ocelot.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking() && Configuration.MyPet.Ocelot.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                itemStack.h(1);
                if (itemStack.L() <= 0) {
                    entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.b;
        }
        return EnumInteractionResult.d;
    }
    
    protected void c_() {
        super.c_();
        this.an().a((DataWatcherObject)EntityMyOcelot.AGE_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyOcelot.TRUSTING_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyOcelot.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public MyOcelot getMyPet() {
        return (MyOcelot)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.k);
        TRUSTING_WATCHER = DataWatcher.a((Class)EntityMyOcelot.class, DataWatcherRegistry.k);
    }
}
