// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyWolf;
import net.minecraft.server.v1_12_R1.EnumParticle;
import net.minecraft.server.v1_12_R1.MathHelper;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.GenericAttributes;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.DyeColor;
import net.minecraft.server.v1_12_R1.Items;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import java.util.UUID;
import com.google.common.base.Optional;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 0.64f)
public class EntityMyWolf extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SIT_WATCHER;
    protected static final DataWatcherObject<Optional<UUID>> OWNER_WATCHER;
    private static final DataWatcherObject<Float> TAIL_WATCHER;
    private static final DataWatcherObject<Boolean> UNUSED_WATCHER;
    private static final DataWatcherObject<Integer> COLLAR_COLOR_WATCHER;
    protected boolean shaking;
    protected boolean isWet;
    protected float shakeCounter;
    
    public EntityMyWolf(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    public void applySitting(final boolean sitting) {
        final int i = (byte)this.datawatcher.get((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (sitting) {
            this.datawatcher.set((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i | 0x1));
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(i & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getDeathSound() {
        return "entity.wolf.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.wolf.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return (this.random.nextInt(5) == 0) ? ((this.getHealth() * 100.0f / this.getMaxHealth() <= 25.0f) ? "entity.wolf.whine" : "entity.wolf.pant") : "entity.wolf.ambient";
    }
    
    @Override
    public boolean handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack)) {
            return true;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.getItem() == Items.DYE && itemStack.getData() != this.getMyPet().getCollarColor().getWoolData()) {
                if (itemStack.getData() <= 15) {
                    if (this.getOwner().getPlayer().isSneaking()) {
                        this.getMyPet().setCollarColor(DyeColor.getByWoolData((byte)itemStack.getData()));
                        if (!entityhuman.abilities.canInstantlyBuild) {
                            itemStack.subtract(1);
                            if (itemStack.getCount() <= 0) {
                                entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                            }
                        }
                        return true;
                    }
                    this.datawatcher.set((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)0);
                    this.updateVisuals();
                    return false;
                }
            }
            else if (Configuration.MyPet.Wolf.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
                if (!entityhuman.abilities.canInstantlyBuild) {
                    itemStack.subtract(1);
                    if (itemStack.getCount() <= 0) {
                        entityhuman.inventory.setItem(entityhuman.inventory.itemInHandIndex, ItemStack.a);
                    }
                }
                this.getMyPet().setBaby(false);
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)0);
        this.datawatcher.register((DataWatcherObject)EntityMyWolf.OWNER_WATCHER, (Object)Optional.absent());
        this.datawatcher.register((DataWatcherObject)EntityMyWolf.TAIL_WATCHER, (Object)30.0f);
        this.datawatcher.register((DataWatcherObject)EntityMyWolf.UNUSED_WATCHER, (Object)false);
        this.datawatcher.register((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)14);
    }
    
    protected void initAttributes() {
        super.initAttributes();
        this.getAttributeInstance(GenericAttributes.maxHealth).setValue(20.0);
    }
    
    @Override
    public void updateVisuals() {
        this.datawatcher.set((DataWatcherObject)EntityMyWolf.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        byte b0 = (byte)this.datawatcher.get((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (this.getMyPet().isTamed()) {
            this.datawatcher.set((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 | 0x4));
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFB));
        }
        b0 = (byte)this.datawatcher.get((DataWatcherObject)EntityMyWolf.SIT_WATCHER);
        if (this.getMyPet().isAngry()) {
            this.datawatcher.set((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 | 0x2));
        }
        else {
            this.datawatcher.set((DataWatcherObject)EntityMyWolf.SIT_WATCHER, (Object)(byte)(b0 & 0xFFFFFFFD));
        }
        this.datawatcher.set((DataWatcherObject)EntityMyWolf.COLLAR_COLOR_WATCHER, (Object)(int)this.getMyPet().getCollarColor().getWoolData());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isWet && !this.shaking && this.onGround) {
            this.shaking = true;
            this.shakeCounter = 0.0f;
            this.world.broadcastEntityEffect((Entity)this, (byte)8);
        }
        if (this.isInWater()) {
            this.isWet = true;
            this.shaking = false;
            this.shakeCounter = 0.0f;
        }
        else if ((this.isWet || this.shaking) && this.shaking) {
            if (this.shakeCounter == 0.0f) {
                this.makeSound("entity.wolf.shake", 1.0f, (this.random.nextFloat() - this.random.nextFloat()) * 0.2f + 1.0f);
            }
            this.shakeCounter += 0.05f;
            if (this.shakeCounter - 0.05f >= 2.0f) {
                this.isWet = false;
                this.shaking = false;
                this.shakeCounter = 0.0f;
            }
            if (this.shakeCounter > 0.4f) {
                final float locY = (float)this.getBoundingBox().b;
                for (int i = (int)(MathHelper.sin((this.shakeCounter - 0.4f) * 3.141593f) * 7.0f); i >= 0; --i) {
                    final float offsetX = (this.random.nextFloat() * 2.0f - 1.0f) * this.width * 0.5f;
                    final float offsetZ = (this.random.nextFloat() * 2.0f - 1.0f) * this.width * 0.5f;
                    this.world.addParticle(EnumParticle.WATER_SPLASH, this.locX + offsetX, (double)(locY + 0.8f), this.locZ + offsetZ, this.motX, this.motY, this.motZ, new int[0]);
                }
            }
        }
        final float tailHeight = 30.0f * (this.getHealth() / this.getMaxHealth());
        if ((float)this.datawatcher.get((DataWatcherObject)EntityMyWolf.TAIL_WATCHER) != tailHeight) {
            this.datawatcher.set((DataWatcherObject)EntityMyWolf.TAIL_WATCHER, (Object)tailHeight);
        }
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.wolf.step", 0.15f, 1.0f);
    }
    
    @Override
    public void setHealth(final float i) {
        super.setHealth(i);
        final float tailHeight = 30.0f * (i / this.getMaxHealth());
        this.datawatcher.set((DataWatcherObject)EntityMyWolf.TAIL_WATCHER, (Object)tailHeight);
    }
    
    @Override
    public MyWolf getMyPet() {
        return (MyWolf)this.myPet;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.h);
        SIT_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.a);
        OWNER_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.m);
        TAIL_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.c);
        UNUSED_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.h);
        COLLAR_COLOR_WATCHER = DataWatcher.a((Class)EntityMyWolf.class, DataWatcherRegistry.b);
    }
}
