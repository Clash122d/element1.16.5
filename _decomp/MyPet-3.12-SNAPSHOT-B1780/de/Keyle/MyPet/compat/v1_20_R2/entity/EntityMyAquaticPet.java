// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R2.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.tags.TagsFluid;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_20_R2.entity.ai.movement.MyPetRandomSwim;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_20_R2.entity.ai.navigation.MyAquaticPetPathNavigation;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.world.level.World;
import de.Keyle.MyPet.api.entity.EntitySize;

@EntitySize(width = 0.5f, height = 0.3f)
public abstract class EntityMyAquaticPet extends EntityMyPet
{
    public EntityMyAquaticPet(final World world, final MyPet myPet) {
        super(world, myPet);
    }
    
    @Override
    protected NavigationAbstract setSpecialNav() {
        return (NavigationAbstract)new MyAquaticPetPathNavigation((EntityInsentient)this, this.dL());
    }
    
    @Override
    public boolean specialFloat() {
        return this.aX();
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.addGoal("RandomSwim", new MyPetRandomSwim(this, (int)Configuration.Entity.MYPET_FOLLOW_START_DISTANCE));
    }
    
    public boolean dQ() {
        return true;
    }
    
    @Override
    public boolean bP() {
        return false;
    }
    
    @Override
    protected void ride(final double motionSideways, final double motionForward, final double motionUpwards, final float speedModifier) {
        if (this.a(TagsFluid.a)) {
            final double minY = this.cG().b;
            float friction = 0.91f;
            if (this.aJ) {
                friction = this.dL().a_(new BlockPosition(MathHelper.a(this.dq()), MathHelper.a(minY) - 1, MathHelper.a(this.dw()))).b().h() * 0.91f;
            }
            final float speed = speedModifier * (0.16277136f / (friction * friction * friction));
            this.a(speed, new Vec3D(motionSideways, motionUpwards, motionForward));
            double motX = this.do().a();
            double motY = this.do().b();
            double motZ = this.do().c();
            final Vec3D mot = new Vec3D(motX, motY, motZ);
            this.a(EnumMoveType.a, mot);
            motY -= 0.1;
            motY *= 0.6;
            motY *= 0.9800000190734863;
            motX *= friction;
            motZ *= friction;
            this.o(motX, motY, motZ);
            this.a((Entity)this, false);
        }
        else {
            super.ride(motionSideways, motionForward, motionUpwards, speedModifier);
        }
    }
}
