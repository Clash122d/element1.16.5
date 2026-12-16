// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.core.particles.Particles;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.resources.MinecraftKey;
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
import net.minecraft.world.entity.animal.WolfVariant;
import net.minecraft.core.Holder;
import java.util.UUID;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;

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
    
    public EntityMyWolf(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final int i = (byte)this.ar().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (sitting) {
            this.ar().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.ar().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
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
        return (this.ah.a(5) == 0) ? ((this.ew() * 100.0f / this.eN() <= 25.0f) ? "entity.wolf.whine" : "entity.wolf.pant") : "entity.wolf.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && itemStack.g() != Items.a && this.canUseItem()) {
            if (itemStack.g() instanceof ItemDye && ((ItemDye)itemStack.g()).c().ordinal() != this.getMyPet().getCollarColor().ordinal()) {
                if (this.getOwner().getPlayer().isSneaking()) {
                    this.getMyPet().setCollarColor(DyeColor.values()[((ItemDye)itemStack.g()).c().ordinal()]);
                    if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                        itemStack.h(1);
                        if (itemStack.H() <= 0) {
                            entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                        }
                    }
                    return EnumInteractionResult.c;
                }
                this.ar().a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)0);
                this.updateVisuals();
            }
            else if (Configuration.MyPet.Wolf.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    itemStack.h(1);
                    if (itemStack.H() <= 0) {
                        entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.c;
            }
        }
        return EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyWolf.OWNER_WATCHER, (Object)Optional.empty());
        builder.a((DataWatcherObject)EntityMyWolf.UNUSED_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)14);
        builder.a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)0);
        final Holder<WolfVariant> variant = (Holder<WolfVariant>)this.dQ().d(Registries.m).c(MinecraftKey.c("pale")).get();
        builder.a((DataWatcherObject)EntityMyWolf.VARIANT_WATCHER, (Object)variant);
    }
    
    @Override
    protected void initAttributes() {
        this.f(GenericAttributes.s).a(20.0);
    }
    
    @Override
    public void updateVisuals() {
        this.ar().a((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final byte b0 = (byte)this.ar().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.ar().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.ar().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
        if (this.getMyPet().isAngry()) {
            this.ar().a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)1);
        }
        else {
            this.ar().a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)0);
        }
        this.ar().a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)this.getMyPet().getCollarColor().ordinal());
        final Optional<Holder.c<WolfVariant>> variantOptional = this.dQ().d(Registries.m).c(MinecraftKey.c(this.getMyPet().getVariant()));
        if (variantOptional.isPresent()) {
            this.ar().a((DataWatcherObject)EntityMyWolf.VARIANT_WATCHER, (Object)variantOptional.get());
        }
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isWet && !this.shaking && this.aG) {
            this.shaking = true;
            this.shakeCounter = 0.0f;
            this.dO().a((Entity)this, (byte)8);
        }
        if (this.bf()) {
            this.isWet = true;
            this.shaking = false;
            this.shakeCounter = 0.0f;
        }
        else if ((this.isWet || this.shaking) && this.shaking) {
            if (this.shakeCounter == 0.0f) {
                this.makeSound("entity.wolf.shake", 1.0f, (this.ah.i() - this.ah.i()) * 0.2f + 1.0f);
            }
            this.shakeCounter += 0.05f;
            if (this.shakeCounter - 0.05f >= 2.0f) {
                this.isWet = false;
                this.shaking = false;
                this.shakeCounter = 0.0f;
            }
            if (this.shakeCounter > 0.4f) {
                for (int i = (int)(MathHelper.a((this.shakeCounter - 0.4f) * 3.141593f) * 7.0f); i >= 0; --i) {
                    final float offsetX = (this.ah.i() * 2.0f - 1.0f) * this.dj() * 0.5f;
                    final float offsetZ = (this.ah.i() * 2.0f - 1.0f) * this.dj() * 0.5f;
                    this.dO().a((ParticleParam)Particles.am, this.dt() + offsetX, this.dv() + 0.800000011920929, this.dz() + offsetZ, this.dr().a(), this.dr().b(), this.dr().c());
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
