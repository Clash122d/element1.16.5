// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.types;

import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.syncher.DataWatcherRegistry;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.api.entity.types.MyFrog;
import de.Keyle.MyPet.compat.v1_20_R1.util.VariantConverter;
import net.minecraft.world.entity.EntityPose;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import java.util.OptionalInt;
import net.minecraft.world.entity.animal.FrogVariant;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyAquaticPet;

@EntitySize(width = 0.7f, height = 1.3f)
public class EntityMyFrog extends EntityMyAquaticPet
{
    private static final DataWatcherObject<Boolean> AGE_WATCHER;
    private static final DataWatcherObject<FrogVariant> DATA_VARIANT_ID;
    private static final DataWatcherObject<OptionalInt> TONGUE_TARGET_ID;
    int jumpDelay;
    
    public EntityMyFrog(final World world, final MyPet myPet) {
        super(world, myPet);
        this.jumpDelay = this.af.b(10, 50);
        this.r(1.0f);
    }
    
    @Override
    public void l() {
        super.l();
        if (!this.ay()) {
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
    
    protected void a_() {
        super.a_();
        this.am.a((DataWatcherObject)EntityMyFrog.AGE_WATCHER, (Object)false);
        this.am.a((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID, (Object)FrogVariant.a);
        this.am.a((DataWatcherObject)EntityMyFrog.TONGUE_TARGET_ID, (Object)OptionalInt.empty());
    }
    
    @Override
    public void updateVisuals() {
        this.setVariant(VariantConverter.convertFrogVariant(this.getMyPet().getFrogVariant()));
    }
    
    public FrogVariant getVariant() {
        return (FrogVariant)this.am.b((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID);
    }
    
    public void setVariant(final FrogVariant frogvariant) {
        this.am.b((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID, (Object)frogvariant);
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
        if (this.aJ && this.jumpDelay-- <= 0) {
            this.I().a();
            this.jumpDelay = this.af.b(20, 500);
            if (this.j() != null) {
                this.jumpDelay /= 3;
            }
            this.dI().a((Entity)this, (byte)1);
        }
    }
    
    public MinecraftKey getResourceLocation() {
        return ((FrogVariant)this.am.b((DataWatcherObject)EntityMyFrog.DATA_VARIANT_ID)).a();
    }
    
    static {
        AGE_WATCHER = DataWatcher.a((Class)EntityMyFrog.class, DataWatcherRegistry.k);
        DATA_VARIANT_ID = DataWatcher.a((Class)EntityMyFrog.class, DataWatcherRegistry.x);
        TONGUE_TARGET_ID = DataWatcher.a((Class)EntityMyFrog.class, DataWatcherRegistry.u);
    }
}
