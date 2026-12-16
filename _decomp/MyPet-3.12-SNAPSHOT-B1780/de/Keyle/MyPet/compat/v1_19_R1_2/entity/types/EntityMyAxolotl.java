// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyAxolotl;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyAquaticPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyAxolotl extends EntityMyAquaticPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> VARIANT_WATCHER;
    private static final DataWatcherObject<Boolean> PLAYING_DEAD_WATCHER;
    
    public EntityMyAxolotl(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.axolotl.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.axolotl.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.axolotl.idle_air";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && Configuration.MyPet.Axolotl.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.b && !entityhuman.fB().d) {
                itemStack.g(1);
                if (itemStack.K() <= 0) {
                    entityhuman.fA().a(entityhuman.fA().k, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.b;
        }
        return EnumInteractionResult.d;
    }
    
    protected void a_() {
        super.a_();
        this.ai().a((DataWatcherObject)EntityMyAxolotl.AGE_WATCHER, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyAxolotl.VARIANT_WATCHER, (Object)0);
        this.ai().a((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)false);
    }
    
    @Override
    public void k() {
        super.k();
        if (this.dd().a() <= 0.0 && this.dd().b() <= 0.0 && this.dd().c() <= 0.0) {
            this.ai().b((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)(this.getMyPet().getHealth() <= 1.0));
        }
        else if (this.ai().a((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER)) {
            this.ai().b((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)false);
        }
    }
    
    @Override
    public void updateVisuals() {
        this.ai().b((DataWatcherObject)EntityMyAxolotl.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.ai().b((DataWatcherObject)EntityMyAxolotl.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.axolotl.splash", 0.15f, 1.0f);
    }
    
    @Override
    public MyAxolotl getMyPet() {
        return (MyAxolotl)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyAxolotl.class, DataWatcherRegistry.i);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyAxolotl.class, DataWatcherRegistry.b);
        PLAYING_DEAD_WATCHER = DataWatcher.a((Class)EntityMyAxolotl.class, DataWatcherRegistry.i);
    }
}
