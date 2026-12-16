// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.core.particles.Particles;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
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
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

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
        final int i = (byte)this.an().b((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (sitting) {
            this.an().b((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.an().b((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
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
        return (this.ag.a(5) == 0) ? ((this.ev() * 100.0f / this.eM() <= 25.0f) ? "entity.wolf.whine" : "entity.wolf.pant") : "entity.wolf.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && itemStack.d() != Items.a && this.canUseItem()) {
            if (itemStack.d() instanceof ItemDye && ((ItemDye)itemStack.d()).d().ordinal() != this.getMyPet().getCollarColor().ordinal()) {
                if (this.getOwner().getPlayer().isSneaking()) {
                    this.getMyPet().setCollarColor(DyeColor.values()[((ItemDye)itemStack.d()).d().ordinal()]);
                    if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                        itemStack.h(1);
                        if (itemStack.L() <= 0) {
                            entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                        }
                    }
                    return EnumInteractionResult.b;
                }
                this.an().b((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)0);
                this.updateVisuals();
            }
            else if (Configuration.MyPet.Wolf.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                this.getMyPet().setBaby(false);
                return EnumInteractionResult.b;
            }
        }
        return EnumInteractionResult.d;
    }
    
    protected void c_() {
        super.c_();
        this.an().a((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)0);
        this.an().a((DataWatcherObject)EntityMyWolf.OWNER_WATCHER, (Object)Optional.empty());
        this.an().a((DataWatcherObject)EntityMyWolf.UNUSED_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)14);
        this.an().a((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)0);
    }
    
    @Override
    protected void initAttributes() {
        this.a(GenericAttributes.l).a(20.0);
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        final byte b0 = (byte)this.an().b((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.an().b((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.an().b((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
        if (this.getMyPet().isAngry()) {
            this.an().b((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)1);
        }
        else {
            this.an().b((DataWatcherObject)EntityMyWolf.ANGER_WATCHER, (Object)0);
        }
        this.an().b((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)this.getMyPet().getCollarColor().ordinal());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isWet && !this.shaking && this.aJ) {
            this.shaking = true;
            this.shakeCounter = 0.0f;
            this.dM().a((Entity)this, (byte)8);
        }
        if (this.aZ()) {
            this.isWet = true;
            this.shaking = false;
            this.shakeCounter = 0.0f;
        }
        else if ((this.isWet || this.shaking) && this.shaking) {
            if (this.shakeCounter == 0.0f) {
                this.makeSound("entity.wolf.shake", 1.0f, (this.ag.i() - this.ag.i()) * 0.2f + 1.0f);
            }
            this.shakeCounter += 0.05f;
            if (this.shakeCounter - 0.05f >= 2.0f) {
                this.isWet = false;
                this.shaking = false;
                this.shakeCounter = 0.0f;
            }
            if (this.shakeCounter > 0.4f) {
                for (int i = (int)(MathHelper.a((this.shakeCounter - 0.4f) * 3.141593f) * 7.0f); i >= 0; --i) {
                    final float offsetX = (this.ag.i() * 2.0f - 1.0f) * this.dg() * 0.5f;
                    final float offsetZ = (this.ag.i() * 2.0f - 1.0f) * this.dg() * 0.5f;
                    this.dM().a((ParticleParam)Particles.aj, this.dr() + offsetX, this.dt() + 0.800000011920929, this.dx() + offsetZ, this.dp().a(), this.dp().b(), this.dp().c());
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
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.q);
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.k);
        COLLAR_COLOR_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.b);
        ANGER_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.b);
    }
}
