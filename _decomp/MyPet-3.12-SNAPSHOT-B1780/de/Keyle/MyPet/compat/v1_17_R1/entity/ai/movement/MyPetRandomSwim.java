// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement;

import net.minecraft.world.entity.ai.util.PathfinderGoalUtil;
import net.minecraft.world.entity.ai.util.RandomPositionGenerator;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.entity.EntityCreature;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Location;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.Entity;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_18_R1")
public class MyPetRandomSwim extends MyPetRandomStroll
{
    protected EntityMyPet petEntity;
    
    public MyPetRandomSwim(final EntityMyPet petEntity, final int startDistance) {
        super(petEntity, startDistance);
        this.petEntity = petEntity;
    }
    
    @Override
    public boolean shouldFinish() {
        if (!this.petEntity.aO()) {
            return super.shouldFinish();
        }
        return this.controlPathfinderGoal.moveTo != null || this.petEntity.getOwner() == null || this.petEntity.f((Entity)this.owner) > this.startDistance || !this.petEntity.canMove() || this.moveTo == null || MyPetApi.getPlatformHelper().distance(this.petEntity.getMyPet().getLocation().get(), this.moveTo) < 2.5 || this.timeToMove <= 0 || (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead());
    }
    
    @Override
    protected Vec3D getPosition() {
        if (this.petEntity.aO() && this.owner.aO()) {
            final Vec3D leVec = this.makeWaterPos(this.petEntity, 10, 7);
            return leVec;
        }
        return super.getPosition();
    }
    
    private Vec3D makeWaterPos(final EntityCreature mobby, final int i, final int j) {
        Vec3D vec3d = leGen(mobby, i, j);
        final Vec3D vec4d = vec3d.add(0.0, 1.0, 0.0);
        for (int k = 0; vec3d != null && !mobby.t.getType(new BlockPosition(vec3d)).a((IBlockAccess)mobby.t, new BlockPosition(vec3d), PathMode.b) && !mobby.t.getType(new BlockPosition(vec4d)).getMaterial().isLiquid() && k++ < 10; vec3d = leGen(mobby, i, j)) {}
        return vec3d;
    }
    
    private static Vec3D leGen(final EntityCreature mobby, final int i, final int j) {
        return RandomPositionGenerator.a(mobby, () -> {
            final BlockPosition blockPos = RandomPositionGenerator.a(mobby.getRandom(), i, j);
            return generateRandomPosTowardDirection(mobby, i, PathfinderGoalUtil.a(mobby, i), blockPos);
        });
    }
    
    private static BlockPosition generateRandomPosTowardDirection(final EntityCreature entitycreature, final int i, final boolean flag, final BlockPosition blockposition) {
        final BlockPosition lePos = RandomPositionGenerator.a(entitycreature, i, entitycreature.getRandom(), blockposition);
        return (!PathfinderGoalUtil.a(lePos, entitycreature) && !PathfinderGoalUtil.a(flag, entitycreature, lePos) && !PathfinderGoalUtil.a(entitycreature.getNavigation(), lePos)) ? lePos : null;
    }
    
    @Override
    protected void applySpeed() {
        if (this.petEntity.aO()) {
            final double walkSpeed = this.owner.getAbilities().g + 0.3f;
            this.nav.getParameters().addSpeedModifier("RandomStroll", walkSpeed);
        }
        else {
            super.applySpeed();
        }
    }
}
