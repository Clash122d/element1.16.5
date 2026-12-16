// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyCamel;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R3.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R3.inventory.CraftItemStack;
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
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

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
        this.a(SoundEffects.dg, 1.0f, 1.0f);
        this.b(EntityPose.k);
        this.resetLastPoseChangeTick(-this.dM().X());
    }
    
    public void standUp() {
        this.a(SoundEffects.dh, 1.0f, 1.0f);
        this.b(EntityPose.a);
        this.resetLastPoseChangeTick(this.dM().X());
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
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.d() == Items.nK && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                this.makeSound("entity.camel.saddle", 1.0f, 1.0f);
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, ItemStack.f);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.d() == Items.rS && this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.dM(), this.dr(), this.dt() + 1.0, this.dx(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                entityitem.h = 10;
                entityitem.g(entityitem.dp().b(0.0, (double)(this.ag.i() * 0.05f), 0.0));
                this.dM().b((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setSaddle(null);
                if (itemStack != ItemStack.f && !entityhuman.fT().d) {
                    try {
                        itemStack.a(1, (EntityLiving)entityhuman, entityhuman1 -> entityhuman1.d(enumhand));
                    }
                    catch (final Error e) {
                        itemStack.a(1, (EntityLiving)entityhuman, entityhuman1 -> {
                            try {
                                CompatManager.ENTITY_LIVING_broadcastItemBreak.invoke(entityhuman1, enumhand);
                            }
                            catch (final IllegalAccessException | InvocationTargetException ex) {
                                ex.printStackTrace();
                            }
                            return;
                        });
                    }
                }
                return EnumInteractionResult.b;
            }
            if (Configuration.MyPet.Camel.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.an().a((DataWatcherObject)EntityMyCamel.AGE_WATCHER, (Object)false);
        this.an().a((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER, (Object)0);
        this.an().a((DataWatcherObject)EntityMyCamel.LAST_POSE_CHANGE_TICK, (Object)0L);
        this.resetLastPoseChangeTickToFullStand(this.dM().X());
    }
    
    private void resetLastPoseChangeTickToFullStand(final long i) {
        this.resetLastPoseChangeTick(Math.max(0L, i - 52L - 1L));
    }
    
    private void resetLastPoseChangeTick(final long i) {
        this.an.b((DataWatcherObject)EntityMyCamel.LAST_POSE_CHANGE_TICK, (Object)i);
    }
    
    public long getPoseTime() {
        return this.dM().X() - Math.abs((long)this.an.b((DataWatcherObject)EntityMyCamel.LAST_POSE_CHANGE_TICK));
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyCamel.AGE_WATCHER, (Object)this.getMyPet().isBaby());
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
        final int i = (byte)this.an().b((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER);
        if (flag) {
            this.an().b((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER, (Object)(byte)(i | value));
        }
        else {
            this.an().b((DataWatcherObject)EntityMyCamel.SADDLE_CHEST_WATCHER, (Object)(byte)(i & ~value));
        }
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.k);
        SADDLE_CHEST_WATCHER = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.a);
        DASH = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.k);
        LAST_POSE_CHANGE_TICK = DataWatcher.a((Class)EntityMyCamel.class, DataWatcherRegistry.c);
    }
}
