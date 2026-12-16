// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity.types;

import net.minecraft.server.v1_12_R1.DataWatcher;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import de.Keyle.MyPet.api.entity.types.MySlime;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_12_R1.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import de.Keyle.MyPet.api.entity.EntitySize;
import de.Keyle.MyPet.compat.v1_12_R1.entity.EntityMyPet;

@EntitySize(width = 0.5100001f, height = 0.5100001f)
public class EntityMySlime extends EntityMyPet
{
    private static final DataWatcherObject<Integer> SIZE_WATCHER;
    int jumpDelay;
    
    public EntityMySlime(final World world, final MyPet myPet) {
        super(world, myPet);
        this.jumpDelay = this.random.nextInt(20) + 10;
    }
    
    @Override
    protected String getDeathSound() {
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
    
    @Override
    protected void initDatawatcher() {
        super.initDatawatcher();
        this.datawatcher.register((DataWatcherObject)EntityMySlime.SIZE_WATCHER, (Object)1);
    }
    
    @Override
    public void updateVisuals() {
        final int size = Math.max(1, this.getMyPet().getSize());
        this.datawatcher.set((DataWatcherObject)EntityMySlime.SIZE_WATCHER, (Object)size);
        final EntitySize es = EntityMySlime.class.getAnnotation(EntitySize.class);
        if (es != null) {
            this.setSize(es.width() * size, es.width() * size);
        }
        if (this.petPathfinderSelector != null && this.petPathfinderSelector.hasGoal("MeleeAttack")) {
            this.petPathfinderSelector.replaceGoal("MeleeAttack", new MeleeAttack(this, 0.1f, 3.0 + this.getMyPet().getSize() * 0.51, 20));
        }
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.onGround && this.jumpDelay-- <= 0) {
            this.getControllerJump().a();
            this.jumpDelay = this.random.nextInt(20) + 50;
            this.makeSound("entity.slime.jump", 1.0f, ((this.random.nextFloat() - this.random.nextFloat()) * 0.2f + 1.0f) / 0.8f);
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
