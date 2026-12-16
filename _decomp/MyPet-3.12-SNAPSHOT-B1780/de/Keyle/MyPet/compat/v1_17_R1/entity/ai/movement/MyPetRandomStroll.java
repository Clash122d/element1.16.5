// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement;

import net.minecraft.world.entity.EntityCreature;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3D;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.Location;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_17_R1")
public class MyPetRandomStroll implements AIGoal, de.Keyle.MyPet.api.entity.ai.movement.MyPetRandomStroll
{
    private final EntityMyPet petEntity;
    protected AbstractNavigation nav;
    protected Location moveTo;
    protected int timeToMove;
    protected final int startDistance;
    protected Control controlPathfinderGoal;
    protected final EntityHuman owner;
    protected float strollChance;
    
    public MyPetRandomStroll(final EntityMyPet entityMyPet, final int startDistance) {
        this.moveTo = null;
        this.timeToMove = 0;
        this.strollChance = 0.02f;
        this.petEntity = entityMyPet;
        this.nav = entityMyPet.getPetNavigation();
        this.startDistance = startDistance * startDistance;
        this.owner = (EntityHuman)((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle();
    }
    
    @Override
    public boolean shouldStart() {
        if (this.petEntity.getRandom().nextFloat() >= this.strollChance) {
            return false;
        }
        if (this.controlPathfinderGoal == null && this.petEntity.getPathfinder().hasGoal("Control")) {
            this.controlPathfinderGoal = (Control)this.petEntity.getPathfinder().getGoal("Control");
        }
        return this.petEntity.canMove() && (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && this.petEntity.getOwner() != null && ((FollowOwner)this.petEntity.getPathfinder().getGoal("FollowOwner")).setPathTimer <= 0 && this.petEntity.f((Entity)this.owner) < this.startDistance && (this.controlPathfinderGoal == null || this.controlPathfinderGoal.moveTo == null);
    }
    
    @Override
    public boolean shouldFinish() {
        return this.controlPathfinderGoal.moveTo != null || this.petEntity.getOwner() == null || this.petEntity.f((Entity)this.owner) > this.startDistance || !this.petEntity.canMove() || this.moveTo == null || MyPetApi.getPlatformHelper().distance(this.petEntity.getMyPet().getLocation().get(), this.moveTo) < 2.0 || this.timeToMove <= 0 || (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead());
    }
    
    @Override
    public void start() {
        final Vec3D vec = this.getPosition();
        if (vec == null) {
            return;
        }
        this.applySpeed();
        this.moveTo = new Location(this.petEntity.getBukkitEntity().getWorld(), vec.b, vec.c, vec.d);
        this.timeToMove = (int)MyPetApi.getPlatformHelper().distance(this.petEntity.getMyPet().getLocation().get(), this.moveTo) / 3;
        this.timeToMove = ((this.timeToMove < 3) ? 3 : this.timeToMove);
        if (!this.nav.navigateTo(this.moveTo)) {
            this.moveTo = null;
        }
    }
    
    @Override
    public void finish() {
        this.nav.getParameters().removeSpeedModifier("RandomStroll");
        this.nav.stop();
    }
    
    protected Vec3D getPosition() {
        return LandRandomPos.a((EntityCreature)this.petEntity, 5, 0);
    }
    
    protected void applySpeed() {
        final double walkSpeed = this.owner.getAbilities().g - 0.15;
        this.nav.getParameters().addSpeedModifier("RandomStroll", walkSpeed);
    }
    
    @Override
    public void schedule() {
        --this.timeToMove;
    }
}
