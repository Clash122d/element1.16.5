// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.entity.types.MyFrog;
import de.Keyle.MyPet.compat.v1_21_R2.util.VariantConverter;
import net.minecraft.core.IRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import org.bukkit.craftbukkit.v1_21_R2.CraftRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.world.entity.EntityPose;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import java.util.OptionalInt;
import net.minecraft.world.entity.animal.FrogVariant;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyAquaticPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyFrog extends EntityMyAquaticPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<Holder<FrogVariant>> DATA_VARIANT_ID;
    private static final DataWatcherObject<OptionalInt> TONGUE_TARGET_ID;
    int jumpDelay;
    
    public EntityMyFrog(final World world, final MyPet myPet) {
        super(world, myPet);
        this.jumpDelay = this.ae.b(10, 50);
        this.setMaxUpStep(1.0f);
    }
    
    @Override
    public void h() {
        super.h();
        if (!this.aJ()) {
            this.b(EntityPose.g);
        }
        else {
            this.b(EntityPose.a);
        }
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.frog.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.frog.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.frog.ambient";
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyFrog.AGE_WATCHER, (Object)false);
        final IRegistry<FrogVariant> registry = (IRegistry<FrogVariant>)CraftRegistry.getMinecraftRegistry(Registries.F);
        builder.a((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID, (Object)registry.e((Object)BuiltInRegistries.aj.b(FrogVariant.b).a()));
        builder.a((DataWatcherObject)EntityMyFrog.TONGUE_TARGET_ID, (Object)OptionalInt.empty());
    }
    
    @Override
    public void updateVisuals() {
        this.setVariant(VariantConverter.convertFrogVariant(this.getMyPet().getFrogVariant()));
    }
    
    public FrogVariant getVariant() {
        return (FrogVariant)((Holder)this.al.a((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID)).a();
    }
    
    public void setVariant(final FrogVariant frogvariant) {
        final IRegistry<FrogVariant> registry = (IRegistry<FrogVariant>)CraftRegistry.getMinecraftRegistry(Registries.F);
        this.al.a((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID, (Object)registry.e((Object)frogvariant));
    }
    
    @Override
    public void playPetStepSound() {
        this.makeSound("entity.frog.step", 0.15f, 1.0f);
    }
    
    @Override
    public MyFrog getMyPet() {
        return (MyFrog)this.myPet;
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.aD && this.jumpDelay-- <= 0) {
            this.J().a();
            this.jumpDelay = this.ae.b(20, 500);
            if (this.O_() != null) {
                this.jumpDelay /= 3;
            }
            this.dW().a((Entity)this, (byte)1);
        }
    }
    
    public MinecraftKey getResourceLocation() {
        return ((FrogVariant)((Holder)this.al.a((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID)).a()).a();
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyFrog.class, DataWatcherRegistry.k);
        DATA_VARIANT_ID = DataWatcher.a((Class)EntityMyFrog.class, DataWatcherRegistry.z);
        TONGUE_TARGET_ID = DataWatcher.a((Class)EntityMyFrog.class, DataWatcherRegistry.v);
    }
}
