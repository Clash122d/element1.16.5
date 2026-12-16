// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyCat;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.DyeColor;
import net.minecraft.server.v1_16_R3.ItemDye;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.8f)
public class EntityMyCat extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SIT_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    protected static final DataWatcherObject<Integer> TYPE_WATCHER;
    protected static final DataWatcherObject<Boolean> UNUSED_WATCHER_1;
    protected static final DataWatcherObject<Boolean> UNUSED_WATCHER_2;
    protected static final DataWatcherObject<Integer> COLLAR_COLOR_WATCHER;
    
    public EntityMyCat(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final byte i = (byte)this.getDataWatcher().get((DataWatcherObject)EntityMyCat.SIT_WATCHER);
        if (sitting) {
            this.getDataWatcher().set((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.getDataWatcher().set((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.cat.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.cat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return (this.random.nextInt(4) == 0) ? "entity.cat.purr" : "entity.cat.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.CONSUME;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack.getItem() instanceof ItemDye) {
                if (((ItemDye)itemStack.getItem()).d().getColorIndex() != this.getMyPet().getCollarColor().ordinal()) {
                    this.getMyPet().setCollarColor(DyeColor.values()[((ItemDye)itemStack.getItem()).d().getColorIndex()]);
                    if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                        itemStack.subtract(1);
                        if (itemStack.getCount() <= 0) {
                            entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                        }
                    }
                    return EnumInteractionResult.SUCCESS;
                }
            }
            else if (Configuration.MyPet.Cat.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.CONSUME;
            }
        }
        return EnumInteractionResult.PASS;
    }
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyCat.AGE_WATCHER, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)0);
        this.getDataWatcher().register((DataWatcherObject)EntityMyCat.OWNER_WATCHER, (Object)Optional.empty());
        this.getDataWatcher().register((DataWatcherObject)EntityMyCat.TYPE_WATCHER, (Object)1);
        this.getDataWatcher().register((DataWatcherObject)EntityMyCat.UNUSED_WATCHER_1, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyCat.UNUSED_WATCHER_2, (Object)false);
        this.getDataWatcher().register((DataWatcherObject)EntityMyCat.COLLAR_COLOR_WATCHER, (Object)14);
    }
    
    @Override
    public void updateVisuals() {
        this.getDataWatcher().set((DataWatcherObject)EntityMyCat.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.getDataWatcher().set((DataWatcherObject)EntityMyCat.TYPE_WATCHER, (Object)this.getMyPet().getCatType().ordinal());
        this.getDataWatcher().set((DataWatcherObject)EntityMyCat.COLLAR_COLOR_WATCHER, (Object)this.getMyPet().getCollarColor().ordinal());
        final byte b0 = (byte)this.getDataWatcher().get((DataWatcherObject)EntityMyCat.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.getDataWatcher().set((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.getDataWatcher().set((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
    }
    
    @Override
    public MyCat getMyPet() {
        return (MyCat)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.i);
        SIT_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.o);
        TYPE_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.b);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.i);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.i);
        COLLAR_COLOR_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.b);
    }
}
