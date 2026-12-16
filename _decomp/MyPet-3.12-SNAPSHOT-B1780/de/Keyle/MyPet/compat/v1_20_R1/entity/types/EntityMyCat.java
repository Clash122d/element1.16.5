// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyCat;
import de.Keyle.MyPet.compat.v1_20_R1.util.VariantConverter;
import net.minecraft.core.registries.BuiltInRegistries;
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
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;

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
        final byte i = (byte)this.aj().b((DataWatcherObject)EntityMyCat.SIT_WATCHER);
        if (sitting) {
            this.aj().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.aj().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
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
        return (this.af.a(4) == 0) ? "entity.cat.purr" : "entity.cat.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack.d() instanceof final ItemDye itemDye) {
                if (itemDye.d().a() != this.getMyPet().getCollarColor().ordinal()) {
                    this.getMyPet().setCollarColor(DyeColor.values()[((ItemDye)itemStack.d()).d().a()]);
                    if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                        itemStack.h(1);
                        if (itemStack.L() <= 0) {
                            entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
                        }
                    }
                    return EnumInteractionResult.a;
                }
            }
            else if (Configuration.MyPet.Cat.GROW_UP_ITEM.compare(itemStack) && this.canUseItem() && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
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
        this.aj().a((DataWatcherObject)EntityMyCat.AGE_WATCHER, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)0);
        this.aj().a((DataWatcherObject)EntityMyCat.OWNER_WATCHER, (Object)Optional.empty());
        this.aj().a((DataWatcherObject)EntityMyCat.VARIANT_WATCHER, (Object)BuiltInRegistries.aj.e(CatVariant.b));
        this.aj().a((DataWatcherObject)EntityMyCat.UNUSED_WATCHER_1, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyCat.UNUSED_WATCHER_2, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyCat.COLLAR_COLOR_WATCHER, (Object)14);
    }
    
    @Override
    public void updateVisuals() {
        this.aj().b((DataWatcherObject)EntityMyCat.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.aj().b((DataWatcherObject)EntityMyCat.VARIANT_WATCHER, (Object)VariantConverter.convertCatVariant(this.getMyPet().getCatType().ordinal()));
        this.aj().b((DataWatcherObject)EntityMyCat.COLLAR_COLOR_WATCHER, (Object)this.getMyPet().getCollarColor().ordinal());
        final byte b0 = (byte)this.aj().b((DataWatcherObject)EntityMyCat.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.aj().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.aj().b((DataWatcherObject)EntityMyCat.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
    }
    
    @Override
    public MyCat getMyPet() {
        return (MyCat)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.k);
        SIT_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.q);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.w);
        UNUSED_WATCHER_1 = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.k);
        UNUSED_WATCHER_2 = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.k);
        COLLAR_COLOR_WATCHER = DataWatcher.a((Class)EntityMyCat.class, DataWatcherRegistry.b);
    }
}
