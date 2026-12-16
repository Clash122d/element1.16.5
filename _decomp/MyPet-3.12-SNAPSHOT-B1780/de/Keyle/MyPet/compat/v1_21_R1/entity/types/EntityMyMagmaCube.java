// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MyMagmaCube;
import net.minecraft.world.entity.EntityAttachments;
import net.minecraft.world.entity.EntityPose;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_21_R1.entity.ai.attack.MeleeAttack;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R1.entity.EntityMyPet;

@EntitySize(width = 0.5100001f, height = 0.5100001f)
public class EntityMyMagmaCube extends EntityMyPet
{
    private static final DataWatcherObject<Integer> SIZE_WATCHER;
    int jumpDelay;
    
    public EntityMyMagmaCube(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.magma_cube.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.magma_cube.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return null;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyMagmaCube.SIZE_WATCHER, (Object)1);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.aG && this.jumpDelay-- <= 0) {
            this.L().a();
            this.jumpDelay = this.ah.a(20) + 50;
            this.makeSound("entity.magma_cube.jump", 1.0f, ((this.ah.i() - this.ah.i()) * 0.2f + 1.0f) / 0.8f);
        }
    }
    
    @Override
    public void updateVisuals() {
        final int size = Math.max(1, this.getMyPet().getSize());
        this.ar().a((DataWatcherObject)EntityMyMagmaCube.SIZE_WATCHER, (Object)size);
        this.i_();
        if (this.petPathfinderSelector != null && this.petPathfinderSelector.hasGoal("MeleeAttack")) {
            this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 3.0 + this.getMyPet().getSize() * 0.51, 20));
        }
    }
    
    @Override
    public net.minecraft.world.entity.EntitySize e(final EntityPose entitypose) {
        final EntitySize es = this.getClass().getAnnotation(EntitySize.class);
        if (es != null) {
            final int size = Math.max(1, this.getMyPet().getSize());
            final float width = es.width();
            final float height = Float.isNaN(es.height()) ? width : es.height();
            return new net.minecraft.world.entity.EntitySize(width * size, height * size, (float)(0.85 * width * size), EntityAttachments.a(width * size, height * size), false);
        }
        return super.a(entitypose);
    }
    
    @Override
    public MyMagmaCube getMyPet() {
        return (MyMagmaCube)this.myPet;
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 3.0 + this.getMyPet().getSize() * 0.51, 20));
    }
    
    static {
        SIZE_WATCHER = DataWatcher.a((Class)EntityMyMagmaCube.class, DataWatcherRegistry.b);
    }
}
