// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.types.MyPhantom;
import net.minecraft.world.entity.EntityAttachments;
import net.minecraft.world.entity.EntityPose;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyPet;
import de.Keyle.MyPet.compat.v1_21_R2.entity.ai.attack.MeleeAttack;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_21_R2.entity.EntityMyFlyingPet;

@EntitySize(width = 0.51f, height = 0.51f)
public class EntityMyPhantom extends EntityMyFlyingPet
{
    private static final DataWatcherObject<Integer> SIZE_WATCHER;
    
    public EntityMyPhantom(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.phantom.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.phantom.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return "entity.phantom.ambient";
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMyPhantom.SIZE_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        final int size = Math.max(1, this.getMyPet().getSize());
        this.au().a((DataWatcherObject)EntityMyPhantom.SIZE_WATCHER, (Object)size);
        this.m_();
        if (this.petPathfinderSelector != null && this.petPathfinderSelector.hasGoal("MeleeAttack")) {
            this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 3.0 + this.getMyPet().getSize() * 0.2, 20));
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
    public MyPhantom getMyPet() {
        return (MyPhantom)this.myPet;
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (Configuration.MyPet.Phantom.CAN_GLIDE && !this.aD && this.dz().b() < 0.0) {
            this.h(this.dz().d(1.0, 0.6, 1.0));
        }
    }
    
    static {
        SIZE_WATCHER = DataWatcher.a((Class)EntityMyPhantom.class, DataWatcherRegistry.b);
    }
}
