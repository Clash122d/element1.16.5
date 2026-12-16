// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity.types;

import net.minecraft.server.v1_16_R3.DataWatcher;
import net.minecraft.server.v1_16_R3.DataWatcherRegistry;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.types.MyPhantom;
import net.minecraft.server.v1_16_R3.EntityPose;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_16_R3.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_16_R3.entity.EntityMyPet;

@EntitySize(width = 0.51f, height = 0.51f)
public class EntityMyPhantom extends EntityMyPet
{
    private static final DataWatcherObject<Integer> SIZE_WATCHER;
    
    public EntityMyPhantom(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected String getDeathSound() {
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
    
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.getDataWatcher().register((DataWatcherObject)EntityMyPhantom.SIZE_WATCHER, (Object)0);
    }
    
    @Override
    public void updateVisuals() {
        final int size = Math.max(1, this.getMyPet().getSize());
        this.getDataWatcher().set((DataWatcherObject)EntityMyPhantom.SIZE_WATCHER, (Object)size);
        this.updateSize();
        if (this.petPathfinderSelector != null && this.petPathfinderSelector.hasGoal("MeleeAttack")) {
            this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 3.0 + this.getMyPet().getSize() * 0.2, 20));
        }
    }
    
    @Override
    public net.minecraft.server.v1_16_R3.EntitySize a(final EntityPose entitypose) {
        final EntitySize es = this.getClass().getAnnotation(EntitySize.class);
        if (es != null) {
            final int size = Math.max(1, this.getMyPet().getSize());
            final float width = es.width();
            final float height = Float.isNaN(es.height()) ? width : es.height();
            return new net.minecraft.server.v1_16_R3.EntitySize(width * size, height * size, false);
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
        if (Configuration.MyPet.Phantom.CAN_GLIDE && !this.onGround && this.getMot().y < 0.0) {
            this.setMot(this.getMot().d(1.0, 0.6, 1.0));
        }
    }
    
    @Override
    public int e(final float f, final float f1) {
        if (!Configuration.MyPet.Phantom.CAN_GLIDE) {
            super.e(f, f1);
        }
        return 0;
    }
    
    static {
        SIZE_WATCHER = DataWatcher.a((Class)EntityMyPhantom.class, DataWatcherRegistry.b);
    }
}
