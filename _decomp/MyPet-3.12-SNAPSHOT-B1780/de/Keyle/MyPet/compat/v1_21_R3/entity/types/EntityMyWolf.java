// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.core.particles.Particles;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import java.util.function.Supplier;
import java.util.Objects;
import net.minecraft.world.entity.animal.WolfVariants;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.DyeColor;
import net.minecraft.world.item.ItemDye;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.core.IRegistry;
import net.minecraft.world.entity.animal.WolfVariant;
import net.minecraft.core.Holder;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.64f)
public class EntityMyWolf extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SIT_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER;
    private static final DataWatcherObject<Integer> COLLAR_COLOR_WATCHER;
    private static final DataWatcherObject<Integer> ANGER_WATCHER;
    private static final DataWatcherObject<Holder<WolfVariant>> VARIANT_WATCHER;
    protected boolean shaking;
    protected boolean isWet;
    protected float shakeCounter;
    IRegistry<WolfVariant> varRegistry;
    
    public EntityMyWolf(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final int i = (byte)this.au().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (sitting) {
            this.au().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.au().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.wolf.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.wolf.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return (this.ae.a(5) == 0) ? ((this.eD() * 100.0f / this.eS() <= 25.0f) ? "entity.wolf.whine" : "entity.wolf.pant") : "entity.wolf.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && itemStack.h() != Items.a && this.canUseItem()) {
            if (itemStack.h() instanceof ItemDye && ((ItemDye)itemStack.h()).b().ordinal() != this.getMyPet().getCollarColor().ordinal()) {
                if (this.getOwner().getPlayer().isSneaking()) {
                    this.getMyPet().setCollarColor(DyeColor.values()[((ItemDye)itemStack.h()).b().ordinal()]);
                    if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                        itemStack.h(1);
                        if (itemStack.M() <= 0) {
                            entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                        }
                    }
                    return (EnumInteractionResult)EnumInteractionResult.c;
                }
                this.au().a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)0);
                this.updateVisuals();
            }
            else if (Configuration.MyPet.Wolf.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                    itemStack.h(1);
                    if (itemStack.M() <= 0) {
                        entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                    }
                }
                this.getMyPet().setBaby(false);
                return (EnumInteractionResult)EnumInteractionResult.c;
            }
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyWolf.OWNER_WATCHER, (Object)Optional.empty());
        builder.a((DataWatcherObject)EntityMyWolf.UNUSED_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)14);
        builder.a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)0);
        if (this.varRegistry == null) {
            this.varRegistry = (IRegistry<WolfVariant>)this.dX().e(Registries.m);
        }
        final Optional a = this.varRegistry.a(WolfVariants.j);
        final IRegistry<WolfVariant> varRegistry = this.varRegistry;
        Objects.requireNonNull(varRegistry);
        final Holder<WolfVariant> variant = (Holder<WolfVariant>)a.or(varRegistry::a).orElseThrow();
        builder.a((DataWatcherObject)EntityMyWolf.VARIANT_WATCHER, (Object)variant);
    }
    
    @Override
    protected void initAttributes() {
        this.g(GenericAttributes.s).a(20.0);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final byte b0 = (byte)this.au().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.au().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.au().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
        if (this.getMyPet().isAngry()) {
            this.au().a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)1);
        }
        else {
            this.au().a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)0);
        }
        this.au().a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)this.getMyPet().getCollarColor().ordinal());
        if (this.varRegistry == null) {
            this.varRegistry = (IRegistry<WolfVariant>)this.dX().e(Registries.m);
        }
        final Optional<Holder.c<WolfVariant>> variantOptional = this.varRegistry.c(MinecraftKey.c(this.getMyPet().getVariant()));
        variantOptional.ifPresent(wolfVariantReference -> this.au().a((DataWatcherObject)EntityMyWolf.VARIANT_WATCHER, (Object)wolfVariantReference));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isWet && !this.shaking && this.aD) {
            this.shaking = true;
            this.shakeCounter = 0.0f;
            this.dV().a((Entity)this, (byte)8);
        }
        if (this.bj()) {
            this.isWet = true;
            this.shaking = false;
            this.shakeCounter = 0.0f;
        }
        else if ((this.isWet || this.shaking) && this.shaking) {
            if (this.shakeCounter == 0.0f) {
                this.makeSound("entity.wolf.shake", 1.0f, (this.ae.i() - this.ae.i()) * 0.2f + 1.0f);
            }
            this.shakeCounter += 0.05f;
            if (this.shakeCounter - 0.05f >= 2.0f) {
                this.isWet = false;
                this.shaking = false;
                this.shakeCounter = 0.0f;
            }
            if (this.shakeCounter > 0.4f) {
                for (int i = (int)(MathHelper.a((this.shakeCounter - 0.4f) * 3.141593f) * 7.0f); i >= 0; --i) {
                    final float offsetX = (this.ae.i() * 2.0f - 1.0f) * this.dq() * 0.5f;
                    final float offsetZ = (this.ae.i() * 2.0f - 1.0f) * this.dq() * 0.5f;
                    this.dV().a((ParticleParam)Particles.ao, this.dA() + offsetX, this.dC() + 0.800000011920929, this.dG() + offsetZ, this.dy().a(), this.dy().b(), this.dy().c());
                }
            }
        }
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.wolf.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyWolf getMyPet() {
        return (MyWolf)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.k);
        SIT_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.r);
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.k);
        COLLAR_COLOR_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.b);
        ANGER_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.b);
        VARIANT_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.y);
    }
}
