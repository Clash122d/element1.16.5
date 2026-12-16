// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity;

import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.MyPetRandomFly;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.navigation.NavigationFlying;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.ai.control.ControllerMove;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement.MyPetFlyingMoveControl;
import net.minecraft.world.level.pathfinder.PathType;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;

@EntitySize(width = 0.5f, height = 0.3f)
public abstract class EntityMyFlyingPet extends EntityMyPet
{
    public EntityMyFlyingPet(final World world, final MyPet myPet) {
        super(world, myPet);
        this.a(PathType.j, -1.0f);
        this.switchMovement(new MyPetFlyingMoveControl(this, this.maxTurn));
    }
    
    @Override
    protected NavigationAbstract setSpecialNav() {
        return (NavigationAbstract)new NavigationFlying((EntityInsentient)this, this.dI());
    }
    
    protected void a(final double d0, final boolean flag, final IBlockData iblockdata, final BlockPosition blockposition) {
    }
    
    @Override
    public void h(final Vec3D vec3d) {
        if (this.cU()) {
            if (this.aV() || this.bi() || this.hasRider || this.bN()) {
                super.h(vec3d);
                return;
            }
            float f = 0.91f;
            if (this.ay()) {
                f = this.dI().a_(this.aE()).b().h() * 0.91f;
            }
            final float f2 = 0.16277137f / (f * f * f);
            f = 0.91f;
            if (this.ay()) {
                f = this.dI().a_(this.aE()).b().h() * 0.91f;
            }
            this.a(this.ay() ? (0.1f * f2) : 0.02f, vec3d);
            this.a(EnumMoveType.a, this.dl());
            this.f(this.dl().a((double)f));
        }
        this.q(false);
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.addGoal("RandomFly", new MyPetRandomFly(this, (int)Configuration.Entity.MYPET_FOLLOW_START_DISTANCE));
    }
}
