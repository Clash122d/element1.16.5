// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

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
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyAquaticPet;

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
            if (itemStack != ItemStack.b && !entityhuman.getAbilities().d) {
                itemStack.subtract(1);
                if (itemStack.getCount() <= 0) {
                    entityhuman.getInventory().setItem(entityhuman.getInventory().k, ItemStack.b);
                }
            }
            this.getMyPet().setBaby(false);
            return EnumInteractionResult.b;
        }
        return EnumInteractionResult.d;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyAxolotl.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyAxolotl.VARIANT_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)false);
    }
    
    @Override
    public void tick() {
        super.tick();
        if (this.getMot().getX() <= 0.0 && this.getMot().getY() <= 0.0 && this.getMot().getZ() <= 0.0) {
            this.getDataWatcher().set((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)(this.getMyPet().getHealth() <= 1.0));
        }
        else if (this.getDataWatcher().get((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER)) {
            this.getDataWatcher().set((DataWatcherObject)EntityMyAxolotl.PLAYING_DEAD_WATCHER, (Object)false);
        }
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyAxolotl.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.getDataWatcher().set((DataWatcherObject)EntityMyAxolotl.VARIANT_WATCHER, (Object)this.getMyPet().getVariant());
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
