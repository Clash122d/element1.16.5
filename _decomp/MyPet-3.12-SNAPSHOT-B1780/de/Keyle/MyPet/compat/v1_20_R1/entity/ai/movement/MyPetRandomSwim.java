// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement;

import net.minecraft.world.entity.ai.util.PathfinderGoalUtil;
import net.minecraft.world.entity.ai.util.RandomPositionGenerator;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.world.entity.EntityCreature;
import net.minecraft.world.phys.Vec3D;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_20_R1")
public class MyPetRandomSwim extends MyPetRandomStroll
{
    protected EntityMyPet petEntity;
    
    public MyPetRandomSwim(final EntityMyPet petEntity, final int startDistance) {
        super(petEntity, startDistance);
        this.petEntity = petEntity;
    }
    
    @Override
    protected Vec3D getPosition() {
        if (this.petEntity.aY() && this.owner.aY()) {
            final Vec3D leVec = this.makeWaterPos(this.petEntity, 10, 7);
            return leVec;
        }
        return super.getPosition();
    }
    
    private Vec3D makeWaterPos(final EntityCreature mobby, final int i, final int j) {
        Vec3D vec3d = leGen(mobby, i, j);
        final BaseBlockPosition vec3i = new BaseBlockPosition((int)vec3d.c, (int)vec3d.d, (int)vec3d.e);
        final BaseBlockPosition vec4i = vec3i.c(0, 1, 0);
        for (int k = 0; vec3d != null && !mobby.dI().a_(new BlockPosition(vec3i)).a((IBlockAccess)mobby.dI(), new BlockPosition(vec3i), PathMode.b) && !mobby.dI().a_(new BlockPosition(vec4i)).k() && k++ < 10; vec3d = leGen(mobby, i, j)) {}
        return vec3d;
    }
    
    private static Vec3D leGen(final EntityCreature mobby, final int i, final int j) {
        return RandomPositionGenerator.a(mobby, () -> {
            final BlockPosition blockPos = RandomPositionGenerator.a(mobby.ec(), i, j);
            return generateRandomPosTowardDirection(mobby, i, PathfinderGoalUtil.a(mobby, i), blockPos);
        });
    }
    
    private static BlockPosition generateRandomPosTowardDirection(final EntityCreature entitycreature, final int i, final boolean flag, final BlockPosition blockposition) {
        final BlockPosition lePos = RandomPositionGenerator.a(entitycreature, i, entitycreature.ec(), blockposition);
        return (!PathfinderGoalUtil.a(lePos, entitycreature) && !PathfinderGoalUtil.a(flag, entitycreature, lePos) && !PathfinderGoalUtil.a(entitycreature.J(), lePos)) ? lePos : null;
    }
    
    @Override
    protected void applySpeed() {
        if (this.petEntity.aY()) {
            final double walkSpeed = this.owner.fO().g + 0.3f;
            this.nav.getParameters().addSpeedModifier("RandomStroll", walkSpeed);
        }
        else {
            super.applySpeed();
        }
    }
}
