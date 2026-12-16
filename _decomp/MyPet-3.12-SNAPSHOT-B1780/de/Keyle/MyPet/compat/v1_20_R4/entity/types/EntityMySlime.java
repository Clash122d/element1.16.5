// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.entity.types;

import net.minecraft.network.syncher.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MySlime;
import net.minecraft.world.entity.EntityAttachments;
import net.minecraft.world.entity.EntityPose;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_20_R4.entity.ai.attack.MeleeAttack;
import net.minecraft.network.syncher.DataWatcher;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import net.minecraft.network.syncher.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_20_R4.entity.EntityMyPet;

@EntitySize(width = 0.51f, height = 0.51f)
public class EntityMySlime extends EntityMyPet
{
    private static final DataWatcherObject<Integer> SIZE_WATCHER;
    int jumpDelay;
    
    public EntityMySlime(final World world, final MyPet myPet) {
        super(world, myPet);
        this.jumpDelay = this.ah.a(20) + 10;
    }
    
    @Override
    protected String getMyPetDeathSound() {
        return "entity.slime.death";
    }
    
    @Override
    protected String getHurtSound() {
        return "entity.slime.hurt";
    }
    
    @Override
    protected String getLivingSound() {
        return null;
    }
    
    protected void a(final DataWatcher.a builder) {
        super.a(builder);
        builder.a((DataWatcherObject)EntityMySlime.SIZE_WATCHER, (Object)1);
    }
    
    @Override
    public void updateVisuals() {
        final int size = Math.max(1, this.getMyPet().getSize());
        this.ap().a((DataWatcherObject)EntityMySlime.SIZE_WATCHER, (Object)size);
        this.j_();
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
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.aI && this.jumpDelay-- <= 0) {
            this.I().a();
            this.jumpDelay = this.ah.a(20) + 50;
            this.makeSound("entity.slime.jump", 1.0f, ((this.ah.i() - this.ah.i()) * 0.2f + 1.0f) / 0.8f);
        }
    }
    
    @Override
    public MySlime getMyPet() {
        return (MySlime)this.myPet;
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 3.0 + this.getMyPet().getSize() * 0.51, 20));
    }
    
    static {
        SIZE_WATCHER = DataWatcher.a((Class)EntityMySlime.class, DataWatcherRegistry.b);
    }
}
