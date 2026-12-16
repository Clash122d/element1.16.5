// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R3.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.tags.TagsFluid;
import de.Keyle.MyPet.compat.v1_20_R3.entity.ai.attack.MeleeAttack;
import de.Keyle.MyPet.api.entity.ai.AIGoal;
import de.Keyle.MyPet.compat.v1_20_R3.entity.ai.movement.MyPetRandomSwim;
import de.Keyle.MyPet.api.Configuration;
import net.minecraft.world.entity.EntityInsentient;
import de.Keyle.MyPet.compat.v1_20_R3.entity.ai.navigation.MyAquaticPetPathNavigation;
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
        return (NavigationAbstract)new MyAquaticPetPathNavigation((EntityInsentient)this, this.dM());
    }
    
    protected int m(final int i) {
        return i;
    }
    
    @Override
    public boolean specialFloat() {
        return this.aZ();
    }
    
    @Override
    public void setPathfinder() {
        super.setPathfinder();
        this.petPathfinderSelector.addGoal("RandomSwim", new MyPetRandomSwim(this, (int)Configuration.Entity.MYPET_FOLLOW_START_DISTANCE));
        this.petPathfinderSelector.addGoal("MeleeAttack", new MeleeAttack(this, 0.8f, this.dg() + 1.9, 20));
    }
    
    @Override
    public boolean bQ() {
        return false;
    }
    
    @Override
    protected void ride(final double motionSideways, final double motionForward, final double motionUpwards, final float speedModifier) {
        if (this.a(TagsFluid.a)) {
            final double minY = this.cH().b;
            float friction = 0.91f;
            if (this.aJ) {
                friction = this.dM().a_(new BlockPosition(MathHelper.a(this.dr()), MathHelper.a(minY) - 1, MathHelper.a(this.dx()))).b().i() * 0.91f;
            }
            final float speed = speedModifier * (0.16277136f / (friction * friction * friction));
            this.a(speed, new Vec3D(motionSideways, motionUpwards, motionForward));
            double motX = this.dp().a();
            double motY = this.dp().b();
            double motZ = this.dp().c();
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
