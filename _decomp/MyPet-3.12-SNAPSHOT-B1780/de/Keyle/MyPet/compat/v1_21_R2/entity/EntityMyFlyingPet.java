// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity;

import de.Keyle.MyPet.compat.v1_21_R2.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_21_R2.entity.ai.movement.MyPetRandomFly;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.navigation.NavigationFlying;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.ai.control.ControllerMove;
import de.Keyle.MyPet.compat.v1_21_R2.entity.ai.movement.MyPetFlyingMoveControl;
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
        return (NavigationAbstract)new NavigationFlying((EntityInsentient)this, this.dW());
    }
    
    protected void a(final double d0, final boolean flag, final IBlockData iblockdata, final BlockPosition blockposition) {
    }
    
    @Override
    public void a_(final Vec3D vec3d) {
        if (this.di()) {
            if (this.bj() || this.bx() || this.hasRider || this.ca()) {
                super.a_(vec3d);
                return;
            }
            float f = 0.91f;
            if (this.aJ()) {
                f = this.dW().a_(this.aQ()).b().g() * 0.91f;
            }
            final float f2 = 0.16277137f / (f * f * f);
            f = 0.91f;
            if (this.aJ()) {
                f = this.dW().a_(this.aQ()).b().g() * 0.91f;
            }
            this.a(this.aJ() ? (0.1f * f2) : 0.02f, vec3d);
            this.a(EnumMoveType.a, this.dz());
            this.h(this.dz().c((double)f));
        }
        this.s(false);
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.addGoal("RandomFly", new MyPetRandomFly(this, (int)Configuration.Entity.MYPET_FOLLOW_START_DISTANCE));
        this.petPathfinderSelector.addGoal("MeleeAttack", new MeleeAttack(this, 0.7f, this.dr() + 1.3, 20));
    }
}
