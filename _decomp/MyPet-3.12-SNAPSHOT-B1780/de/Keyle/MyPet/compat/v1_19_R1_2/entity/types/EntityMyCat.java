// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyCat;
import de.Keyle.MyPet.compat.v1_19_R1_2.util.VariantConverter;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.DyeColor;
import net.minecraft.world.item.ItemDye;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.animal.CatVariant;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_19_R1_2.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.8f)
public class EntityMyCat extends EntityMyPet
{
    protected static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SIT_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    protected static final DataWatcherObject<CatVariant> VARIANT_WATCHER;
    protected static final DataWatcherObject<Boolean> UNUSED_WATCHER_1;
    protected static final DataWatcherObject<Boolean> UNUSED_WATCHER_2;
    protected static final DataWatcherObject<Integer> COLLAR_COLOR_WATCHER;
    
    public EntityMyCat(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final byte i = (byte)this.ai().a((DataWatcherObject)EntityMyCat.SIT_WATCHER);
        if (sitting) {
            this.ai().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.ai().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.cat.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.cat.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return (this.R.a(4) == 0) ? "entity.cat.purr" : "entity.cat.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack.c() instanceof final ItemDye itemDye) {
                if (itemDye.d().a() != this.getMyPet().getCollarColor().ordinal()) {
                    this.getMyPet().setCollarColor(DyeColor.values()[((ItemDye)itemStack.c()).d().a()]);
                    if (itemStack != ItemStack.b && !entityhuman.fB().d) {
                        itemStack.g(1);
                        if (itemStack.K() <= 0) {
                            entityhuman.fA().a(entityhuman.fA().k, ItemStack.b);
                        }
                    }
                    return EnumInteractionResult.a;
                }
            }
            else if (Configuration.MyPet.Cat.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.fB().d) {
                    itemStack.g(1);
                    if (itemStack.K() <= 0) {
                        entityhuman.fA().a(entityhuman.fA().k, ItemStack.b);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void a_() {
        super.a_();
        this.ai().a((DataWatcherObject)EntityMyCat.AGE_WATCHER, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)0);
        this.ai().a((DataWatcherObject)EntityMyCat.OWNER_WATCHER, (Object)Optional.empty());
        this.ai().a((DataWatcherObject)EntityMyCat.VARIANT_WATCHER, (Object)CatVariant.b);
        this.ai().a((DataWatcherObject)EntityMyCat.UNUSED_WATCHER_1, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyCat.UNUSED_WATCHER_2, (Object)false);
        this.ai().a((DataWatcherObject)EntityMyCat.COLLAR_COLOR_WATCHER, (Object)14);
    }
    
    @Override
    public void updateVisuals() {
        this.ai().b((DataWatcherObject)EntityMyCat.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.ai().b((DataWatcherObject)EntityMyCat.VARIANT_WATCHER, (Object)VariantConverter.convertCatVariant(this.getMyPet().getCatType().ordinal()));
        this.ai().b((DataWatcherObject)EntityMyCat.COLLAR_COLOR_WATCHER, (Object)this.getMyPet().getCollarColor().ordinal());
        final byte b0 = (byte)this.ai().a((DataWatcherObject)EntityMyCat.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.ai().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.ai().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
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
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.u);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.i);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.i);
        COLLAR_COLOR_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.b);
    }
}
