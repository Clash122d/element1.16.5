// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MySniffer;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R2.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.7f)
public class EntityMySniffer extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    
    public EntityMySniffer(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.sniffer.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.sniffer.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.sniffer.idle";
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.sniffer.step", 1.0f, 1.0f);
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Sniffer.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.b && !entityhuman.fS().d) {
                itemStack.h(1);
                if (itemStack.L() <= 0) {
                    entityhuman.fR().a(entityhuman.fR().l, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.b;
        }
        return EnumInteractionResult.d;
    }
    
    public void a_() {
        super.a_();
        this.al().a((DataWatcherObject)EntityMySniffer.AGE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.al().b((DataWatcherObject)EntityMySniffer.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public MySniffer getMyPet() {
        return (MySniffer)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMySniffer.class, DataWatcherRegistry.k);
    }
}
