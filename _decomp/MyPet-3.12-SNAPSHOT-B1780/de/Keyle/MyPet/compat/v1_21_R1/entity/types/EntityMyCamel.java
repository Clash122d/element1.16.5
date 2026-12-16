// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyCamel;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_21_R1.inventory.CraftItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.EntityPose;
import net.minecraft.sounds.SoundEffects;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;

@EntitySize(width = 0.9f, height = 1.7f)
public class EntityMyCamel extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    protected static final DataWatcherObject<Byte> SADDLE_CHEST_WATCHER;
    public static final DataWatcherObject<Boolean> DASH;
    public static final DataWatcherObject<Long> LAST_POSE_CHANGE_TICK;
    private static final int SITDOWN_DURATION_TICKS = 40;
    private static final int STANDUP_DURATION_TICKS = 52;
    
    public EntityMyCamel(final World world, final MyPet myPet) {
        super(world, myPet);
        this.indirectRiding = true;
    }
    
    public void applySitting(final boolean sitting) {
        if (sitting) {
            this.sitDown();
        }
        else {
            this.standUp();
        }
    }
    
    public void sitDown() {
        this.a(SoundEffects.dE, 1.0f, 1.0f);
        this.b(EntityPose.k);
        this.resetLastPoseChangeTick(-this.dO().Z());
    }
    
    public void standUp() {
        this.a(SoundEffects.dF, 1.0f, 1.0f);
        this.b(EntityPose.a);
        this.resetLastPoseChangeTick(this.dO().Z());
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.camel.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.camel.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.camel.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.g() == Items.nL && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                this.makeSound("entity.camel.saddle", 1.0f, 1.0f);
                if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    itemStack.h(1);
                    if (itemStack.H() <= 0) {
                        entityhuman.fY().a(entityhuman.fY().k, ItemStack.l);
                    }
                }
                return EnumInteractionResult.c;
            }
            if (itemStack.g() == Items.rV && this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.dO(), this.dt(), this.dv() + 1.0, this.dz(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                entityitem.j = 10;
                entityitem.i(entityitem.dr().b(0.0, (double)(this.ah.i() * 0.05f), 0.0));
                this.dO().b((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setSaddle(null);
                if (itemStack != ItemStack.l && !entityhuman.fZ().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, d(enumhand));
                    }
                    catch (final Error error) {}
                }
                return EnumInteractionResult.c;
            }
            if (Configuration.MyPet.Camel.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        builder.a((DataWatcherObject)EntityMyCamel.AGE_WATCHER, (Object)false);
        builder.a((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER, (Object)0);
        builder.a((DataWatcherObject)EntityMyCamel.DASH, (Object)false);
        builder.a((DataWatcherObject)EntityMyCamel.LAST_POSE_CHANGE_TICK, (Object)Math.max(0L, this.dO().Z() - 52L - 1L));
    }
    
    private void resetLastPoseChangeTick(final long i) {
        this.ar().a((DataWatcherObject)EntityMyCamel.LAST_POSE_CHANGE_TICK, (Object)i);
    }
    
    public long getPoseTime() {
        return this.dO().Z() - Math.abs((long)this.ar().a((DataWatcherObject)EntityMyCamel.LAST_POSE_CHANGE_TICK));
    }
    
    @Override
    public void updateVisuals() {
        this.ar().a((DataWatcherObject)EntityMyCamel.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.applyVisual(4, this.getMyPet().hasSaddle());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.camel.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyCamel getMyPet() {
        return (MyCamel)this.myPet;
    }
    
    protected void applyVisual(final int value, final boolean flag) {
        final int i = (byte)this.ar().a((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER);
        if (flag) {
            this.ar().a((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.ar().a((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER, (Object)(byte)(i & ~value));
        }
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.k);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.a);
        DASH = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.k);
        LAST_POSE_CHANGE_TICK = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.c);
    }
}
