// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.core.particles.Particles;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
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
import java.util.UUID;
import java.util.Optional;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.64f)
public class EntityMyWolf extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SIT_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER;
    private static final DataWatcherObject<Integer> COLLAR_COLOR_WATCHER;
    private static final DataWatcherObject<Integer> ANGER_WATCHER;
    protected boolean shaking;
    protected boolean isWet;
    protected float shakeCounter;
    
    public EntityMyWolf(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final int i = (byte)this.ap().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (sitting) {
            this.ap().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.ap().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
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
        return (this.ah.a(5) == 0) ? ((this.eA() * 100.0f / this.eR() <= 25.0f) ? "entity.wolf.whine" : "entity.wolf.pant") : "entity.wolf.ambient";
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
                    if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                        itemStack.h(1);
                        if (itemStack.I() <= 0) {
                            entityhuman.gc().a(entityhuman.gc().k, ItemStack.l);
                        }
                    }
                    return EnumInteractionResult.c;
                }
                this.ap().a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)0);
                this.updateVisuals();
            }
            else if (Configuration.MyPet.Wolf.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.l && !entityhuman.gd().d) {
                    itemStack.h(1);
                    if (itemStack.I() <= 0) {
                        entityhuman.gc().a(entityhuman.gc().k, ItemStack.l);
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
    }
    
    @Override
    protected void initAttributes() {
        this.f(GenericAttributes.q).a(20.0);
    }
    
    @Override
    public void updateVisuals() {
        this.ap().a((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final byte b0 = (byte)this.ap().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.ap().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.ap().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
        if (this.getMyPet().isAngry()) {
            this.ap().a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)1);
        }
        else {
            this.ap().a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)0);
        }
        this.ap().a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)this.getMyPet().getCollarColor().ordinal());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isWet && !this.shaking && this.aI) {
            this.shaking = true;
            this.shakeCounter = 0.0f;
            this.dP().a((Entity)this, (byte)8);
        }
        if (this.be()) {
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
                    this.dP().a((ParticleParam)Particles.am, this.du() + offsetX, this.dw() + 0.800000011920929, this.dA() + offsetZ, this.ds().a(), this.ds().b(), this.ds().c());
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
    }
}
