// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.world.level.block.BlockFluids;
import net.minecraft.world.phys.shapes.VoxelShapeCollision;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.level.material.Fluid;
import de.Keyle.MyPet.api.entity.types.MyStrider;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R1.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.craftbukkit.v1_20_R1.inventory.CraftItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;

@EntitySize(width = 0.9f, height = 1.7f)
public class EntityMyStrider extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Integer> BOOST_TICKS_WATCHER;
    private static final DataWatcherObject<Boolean> SUFFOCATING_WATCHER;
    private static final DataWatcherObject<Boolean> SADDLE_WATCHER;
    
    public EntityMyStrider(final World world, final MyPet myPet) {
        super(world, myPet);
        this.indirectRiding = true;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.strider.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.strider.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.strider.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (itemStack.d() == Items.mZ && !this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setSaddle(CraftItemStack.asBukkitCopy(itemStack));
                if (itemStack != ItemStack.b && !entityhuman.fO().d) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fN().a(entityhuman.fN().l, ItemStack.b);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (itemStack.d() == Items.rg && this.getMyPet().hasSaddle() && this.getOwner().getPlayer().isSneaking()) {
                final EntityItem entityitem = new EntityItem(this.dI(), this.dn(), this.dp() + 1.0, this.dt(), CraftItemStack.asNMSCopy(this.getMyPet().getSaddle()));
                entityitem.h = 10;
                entityitem.f(entityitem.dl().b(0.0, (double)(this.af.i() * 0.05f), 0.0));
                this.dI().b((Entity)entityitem);
                this.makeSound("entity.sheep.shear", 1.0f, 1.0f);
                this.getMyPet().setSaddle(null);
                if (itemStack != ItemStack.b && !entityhuman.fO().d) {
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
            if (Configuration.MyPet.Strider.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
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
        this.aj().a((DataWatcherObject)EntityMyStrider.AGE_WATCHER, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyStrider.BOOST_TICKS_WATCHER, (Object)0);
        this.aj().a((DataWatcherObject)EntityMyStrider.SUFFOCATING_WATCHER, (Object)false);
        this.aj().a((DataWatcherObject)EntityMyStrider.SADDLE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.aj().b((DataWatcherObject)EntityMyStrider.AGE_WATCHER, (Object)this.getMyPet().isBaby());
        this.aj().b((DataWatcherObject)EntityMyStrider.SADDLE_WATCHER, (Object)this.getMyPet().hasSaddle());
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.strider.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyStrider getMyPet() {
        return (MyStrider)this.myPet;
    }
    
    @Override
    public boolean floatsInLava() {
        return true;
    }
    
    public boolean a(final Fluid fluid) {
        return fluid.a(TagsFluid.b);
    }
    
    @Override
    protected void ride(final double motionSideways, final double motionForward, final double motionUpwards, final float speedModifier) {
        if (this.specialFloat()) {
            final double minY = this.cE().b;
            float friction = 0.91f;
            if (this.aJ) {
                friction = this.dI().a_(new BlockPosition(MathHelper.a(this.dn()), MathHelper.a(minY) - 1, MathHelper.a(this.dt()))).b().h() * 0.91f;
            }
            final float speed = speedModifier * (0.16277136f / (friction * friction * friction));
            this.a(speed, new Vec3D(motionSideways, motionUpwards, motionForward));
            double motX = this.dl().a();
            double motY = this.dl().b();
            double motZ = this.dl().c();
            final Vec3D mot = new Vec3D(motX, motY, motZ);
            this.a(EnumMoveType.a, mot);
            if (this.O && this.i_()) {
                motY = 0.2;
            }
            motY -= 0.08;
            motY *= 0.9800000190734863;
            motX *= friction;
            motZ *= friction;
            this.o(motX, motY, motZ);
            this.a((Entity)this, false);
        }
        else {
            super.ride(motionSideways, motionForward, motionUpwards, speedModifier);
        }
    }
    
    @Override
    public boolean specialFloat() {
        if (this.bi()) {
            final VoxelShapeCollision collisioncontext = VoxelShapeCollision.a((Entity)this);
            if (collisioncontext.a(BlockFluids.c, this.di(), true) && !this.dI().b_(this.di().c()).a(TagsFluid.b)) {
                this.aJ = true;
            }
            else {
                this.f(this.dl().a(0.5).b(0.0, 0.05, 0.0));
            }
            return true;
        }
        return false;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyStrider.class, DataWatcherRegistry.k);
        BOOST_TICKS_WATCHER = DataWatcher.a((Class)EntityMyStrider.class, DataWatcherRegistry.b);
        SUFFOCATING_WATCHER = DataWatcher.a((Class)EntityMyStrider.class, DataWatcherRegistry.k);
        SADDLE_WATCHER = DataWatcher.a((Class)EntityMyStrider.class, DataWatcherRegistry.k);
    }
}
