// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyAxolotl;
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
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyAquaticPet;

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
        builder.a((DataWatcherObject)EntityMyAxolotl.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyAxolotl.VARIANT_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)false);
    }
    
    @Override
    public void h() {
        super.h();
        if (this.dy().a() <= 0.0 && this.dy().b() <= 0.0 && this.dy().c() <= 0.0) {
            this.au().a((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)(this.getMyPet().getHealth() <= 1.0));
        }
        else if (this.au().a((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER)) {
            this.au().a((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)false);
        }
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyAxolotl.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.au().a((DataWatcherObject)EntityMyAxolotl.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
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
        AGE_WATCHER = DataWatcher.a((Class)EntityMyAxolotl.class, DataWatcherRegistry.k);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyAxolotl.class, DataWatcherRegistry.b);
        PLAYING_DEAD_WATCHER = DataWatcher.a((Class)EntityMyAxolotl.class, DataWatcherRegistry.k);
    }
}
