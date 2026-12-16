// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyChicken;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;

@EntitySize(width = 0.4f, height = 0.7f)
public class EntityMyChicken extends EntityMyPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private int nextEggTimer;
    
    public EntityMyChicken(final World world, final MyPet myPet) {
        super(world, myPet);
        this.nextEggTimer = this.ae.a(6000) + 6000;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.chicken.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.chicken.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.chicken.ambient";
    }
    
    @Override
    public EnumInteractionResult handlePlayerInteraction(final EntityHuman entityhuman, final EnumHand enumhand, final ItemStack itemStack) {
        if (super.handlePlayerInteraction(entityhuman, enumhand, itemStack).a()) {
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        if (this.getOwner().equals(entityhuman) && itemStack != null && Configuration.MyPet.Chicken.GROW_UP_ITEM.compare(itemStack) && this.getMyPet().isBaby() && this.getOwner().getPlayer().isSneaking()) {
            if (itemStack != ItemStack.j && !entityhuman.gj().d) {
                itemStack.h(1);
                if (itemStack.L() <= 0) {
                    entityhuman.gi().a(entityhuman.gi().j, ItemStack.j);
                }
            }
            this.getMyPet().setBaby(false);
            return (EnumInteractionResult)EnumInteractionResult.c;
        }
        return (EnumInteractionResult)EnumInteractionResult.e;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyChicken.AGE_WATCHER, (Object)false);
    }
    
    @Override
    public void updateVisuals() {
        this.au().a((DataWatcherObject)EntityMyChicken.AGE_WATCHER, (Object)this.getMyPet().isBaby());
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Chicken.CAN_GLIDE && !this.aD && this.dz().b() < 0.0) {
            this.h(this.dz().d(1.0, 0.6, 1.0));
        }
        if (Configuration.MyPet.Chicken.CAN_LAY_EGGS && this.canUseItem() && --this.nextEggTimer <= 0) {
            this.makeSound("entity.chicken.egg", 1.0f, (this.ae.i() - this.ae.i()) * 0.2f + 1.0f);
            this.forceDrops = true;
            this.a(this.dW().getMinecraftWorld(), (IMaterial)Items.rp);
            this.forceDrops = false;
            this.nextEggTimer = this.ae.a(6000) + 6000;
        }
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.chicken.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyChicken getMyPet() {
        return (MyChicken)this.myPet;
    }
    
    @Override
    public int f(final float f, final float f1) {
        if (!Configuration.MyPet.Chicken.CAN_GLIDE) {
            super.f(f, f1);
        }
        return 0;
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyChicken.class, DataWatcherRegistry.k);
    }
}
