// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R1.entity.ai.movement;

import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import de.Keyle.MyPet.compat.v1_20_R1.entity.ai.navigation.MyAquaticPetPathNavigation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyFlyingPet;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftPlayer;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.compat.v1_20_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_20_R1")
public class FollowOwner implements AIGoal
{
    private final EntityMyPet petEntity;
    private AbstractNavigation nav;
    protected int setPathTimer;
    private final float stopDistance;
    private final double startDistance;
    private final float teleportDistance;
    private Control controlPathfinderGoal;
    private final EntityHuman owner;
    private boolean waitForGround;
    
    public FollowOwner(final EntityMyPet entityMyPet, final double startDistance, final float stopDistance, final float teleportDistance) {
        this.setPathTimer = 0;
        this.waitForGround = false;
        this.petEntity = entityMyPet;
        this.nav = entityMyPet.getPetNavigation();
        this.startDistance = startDistance * startDistance;
        this.stopDistance = stopDistance * stopDistance;
        this.teleportDistance = teleportDistance * teleportDistance;
        this.owner = (EntityHuman)((CraftPlayer)this.petEntity.getOwner().getPlayer()).getHandle();
    }
    
    @Override
    public boolean shouldStart() {
        if (this.controlPathfinderGoal == null && this.petEntity.getPathfinder().hasGoal("Control")) {
            this.controlPathfinderGoal = (Control)this.petEntity.getPathfinder().getGoal("Control");
        }
        return this.petEntity.canMove() && (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && this.petEntity.getOwner() != null && this.petEntity.f((Entity)this.owner) >= this.startDistance && (this.controlPathfinderGoal == null || this.controlPathfinderGoal.moveTo == null);
    }
    
    @Override
    public boolean shouldFinish() {
        return this.controlPathfinderGoal.moveTo != null || this.petEntity.getOwner() == null || this.petEntity.f((Entity)this.owner) < this.stopDistance || !this.petEntity.canMove() || (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead());
    }
    
    @Override
    public void start() {
        this.applyWalkSpeed();
        this.setPathTimer = 0;
    }
    
    @Override
    public void finish() {
        this.nav.getParameters().removeSpeedModifier("FollowOwner");
        this.nav.stop();
        this.setPathTimer = 0;
    }
    
    @Override
    public void tick() {
        final Location ownerLocation = this.petEntity.getOwner().getPlayer().getLocation();
        final Location petLocation = this.petEntity.getBukkitEntity().getLocation();
        if (ownerLocation.getWorld() != petLocation.getWorld()) {
            return;
        }
        this.petEntity.E().a((Entity)this.owner, (float)this.petEntity.X(), (float)this.petEntity.X());
        final boolean flyingPet = this.petEntity instanceof EntityMyFlyingPet;
        if (this.petEntity.canMove()) {
            if ((!this.owner.fO().b && !this.owner.getBukkitEntity().isGliding()) || flyingPet) {
                if (!this.waitForGround) {
                    if ((this.owner.aa <= 4.0f || flyingPet) && this.petEntity.f((Entity)this.owner) >= this.teleportDistance && this.controlPathfinderGoal.moveTo == null && !this.petEntity.hasTarget() && MyPetApi.getPlatformHelper().canSpawn(ownerLocation, this.petEntity)) {
                        this.petEntity.aa = 0.0f;
                        this.petEntity.b(ownerLocation.getX(), ownerLocation.getY(), ownerLocation.getZ(), this.petEntity.dy(), this.petEntity.dA());
                        this.setPathTimer = 0;
                        return;
                    }
                }
                else if (this.owner.ay()) {
                    this.waitForGround = false;
                }
            }
            else {
                this.waitForGround = true;
            }
            if (--this.setPathTimer <= 0) {
                this.setPathTimer = 10;
                if (this.nav.navigateTo((LivingEntity)this.owner.getBukkitEntity())) {
                    this.applyWalkSpeed();
                }
            }
        }
    }
    
    private void applyWalkSpeed() {
        float walkSpeed = this.owner.fO().g;
        if (this.owner.fO().b) {
            walkSpeed += this.owner.fO().f;
        }
        else if (this.owner.bV() || this.owner.getBukkitEntity().isGliding()) {
            if (this.owner.eM().a(GenericAttributes.d) != null) {
                walkSpeed += (float)(this.owner.eM().a(GenericAttributes.d).f() - 0.03700000047683716);
            }
        }
        else if (this.owner.bM() && this.owner.cW() instanceof EntityLiving) {
            final AttributeModifiable vehicleSpeedAttribute = ((EntityLiving)this.owner.cW()).eM().a(GenericAttributes.d);
            if (vehicleSpeedAttribute != null) {
                walkSpeed = (float)vehicleSpeedAttribute.f();
            }
        }
        else if (this.owner.a(MobEffects.a)) {
            walkSpeed += (float)(this.owner.b(MobEffects.a).e() * 0.2 * walkSpeed);
        }
        if (this.petEntity.aY() && this.petEntity.J() instanceof MyAquaticPetPathNavigation) {
            walkSpeed += 0.6f;
            if (this.owner.a(MobEffects.D)) {
                walkSpeed += 0.08f;
            }
        }
        if (this.petEntity.G() instanceof MyPetFlyingMoveControl) {
            walkSpeed += 0.575f;
            if (this.owner.bV()) {
                walkSpeed -= 0.05f;
            }
        }
        walkSpeed += 0.07f;
        this.nav.getParameters().addSpeedModifier("FollowOwner", walkSpeed);
    }
}
