// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyPanda;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;

@EntitySize(width = 1.825f, height = 1.25f)
public class EntityMyPanda extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> ASK_FOR_BAMBOO_TICKS_WATCHER;
    private static final DataWatcherObject<Integer> SNEEZE_PROGRESS_WATCHER;
    private static final DataWatcherObject<Integer> EATING_TICKS_WATCHER;
    private static final DataWatcherObject<Byte> MAIN_GENE_WATCHER;
    private static final DataWatcherObject<Byte> HIDDEN_GENE_WATCHER;
    private static final DataWatcherObject<Byte> ACTIONS_WATCHER;
    
    public EntityMyPanda(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.panda.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.panda.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.panda.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking() && Configuration.MyPet.Panda.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.getDataWatcher().register((DataWatcherObject)EntityMyPanda.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPanda.ASK_FOR_BAMBOO_TICKS_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPanda.SNEEZE_PROGRESS_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPanda.MAIN_GENE_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPanda.HIDDEN_GENE_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPanda.ACTIONS_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyPanda.EATING_TICKS_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyPanda.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.getDataWatcher().set((DataWatcherObject)EntityMyPanda.MAIN_GENE_WATCHER, (Object)(byte)this.getMyPet().getMainGene().ordinal());
        this.getDataWatcher().set((DataWatcherObject)EntityMyPanda.HIDDEN_GENE_WATCHER, (Object)(byte)this.getMyPet().getHiddenGene().ordinal());
    }
    
    public void updateActionsWatcher(final int i, final boolean flag) {
        if (flag) {
            this.Y.set((DataWatcherObject)EntityMyPanda.ACTIONS_WATCHER, (Object)(byte)((byte)this.Y.get((DataWatcherObject)EntityMyPanda.ACTIONS_WATCHER) | i));
        }
        else {
            this.Y.set((DataWatcherObject)EntityMyPanda.ACTIONS_WATCHER, (Object)(byte)((byte)this.Y.get((DataWatcherObject)EntityMyPanda.ACTIONS_WATCHER) & ~i));
        }
    }
    
    @Override
    public MyPanda getMyPet() {
        return (MyPanda)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyPanda.class, DataWatcherRegistry.i);
        ASK_FOR_BAMBOO_TICKS_WATCHER = DataWatcher.a((Class)EntityMyPanda.class, DataWatcherRegistry.b);
        SNEEZE_PROGRESS_WATCHER = DataWatcher.a((Class)EntityMyPanda.class, DataWatcherRegistry.b);
        EATING_TICKS_WATCHER = DataWatcher.a((Class)EntityMyPanda.class, DataWatcherRegistry.b);
        MAIN_GENE_WATCHER = DataWatcher.a((Class)EntityMyPanda.class, DataWatcherRegistry.a);
        HIDDEN_GENE_WATCHER = DataWatcher.a((Class)EntityMyPanda.class, DataWatcherRegistry.a);
        ACTIONS_WATCHER = DataWatcher.a((Class)EntityMyPanda.class, DataWatcherRegistry.a);
    }
}
