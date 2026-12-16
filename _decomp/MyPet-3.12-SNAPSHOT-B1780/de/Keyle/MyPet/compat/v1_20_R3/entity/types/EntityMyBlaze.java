// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyBlaze;
import de.Keyle.MyPet.api.Configuration;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.compat.v1_20_R3.CompatManager;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R3.entity.EntityMyPet;

@EntitySize(width = 0.6f, height = 1.7f)
public class EntityMyBlaze extends EntityMyPet
{
    private static final DataWatcherObject<Byte> BURNING_WATCHER;
    
    public EntityMyBlaze(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.blaze.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.blaze.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.blaze.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack) == EnumInteractionResult.b) {
            return EnumInteractionResult.b;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && this.canUseItem()) {
            if (this.getMyPet().isOnFire() && itemStack.d() == Items.qw && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setOnFire(false);
                this.makeSound("block.fire.extinguish", 1.0f, 1.0f);
                if (itemStack != ItemStack.f && !entityhuman.fT().b) {
                    itemStack.h(1);
                    if (itemStack.L() <= 0) {
                        entityhuman.fS().a(entityhuman.fS().l, new ItemStack((IMaterial)Items.qv));
                    }
                    else if (!entityhuman.fS().e(new ItemStack((IMaterial)Items.qv))) {
                        entityhuman.a(new ItemStack((IMaterial)Items.qv), true);
                    }
                }
                return EnumInteractionResult.b;
            }
            if (!this.getMyPet().isOnFire() && itemStack.d() == Items.op && this.getOwner().getPlayer().isSneaking()) {
                this.getMyPet().setOnFire(true);
                this.makeSound("item.flintandsteel.use", 1.0f, 1.0f);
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
        }
        return EnumInteractionResult.d;
    }
    
    protected void c_() {
        super.c_();
        this.an().a((DataWatcherObject)EntityMyBlaze.BURNING_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        this.an().b((DataWatcherObject)EntityMyBlaze.BURNING_WATCHER, (Object)(byte)(this.getMyPet().isOnFire() ? 1 : 0));
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Blaze.CAN_GLIDE && !this.aJ && this.dp().b() < 0.0) {
            this.g(this.dp().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    public MyBlaze getMyPet() {
        return (MyBlaze)this.myPet;
    }
    
    @Override
    public int d(final float f, final float f1) {
        if (!Configuration.MyPet.Blaze.CAN_GLIDE) {
            super.d(f, f1);
        }
        return 0;
    }
    
    @Override
    protected boolean checkInteractCooldown() {
        final boolean val = super.checkInteractCooldown();
        this.interactCooldown = 5;
        return val;
    }
    
    static {
        BURNING_WATCHER = DataWatcher.a((Class)EntityMyBlaze.class, DataWatcherRegistry.a);
    }
}
