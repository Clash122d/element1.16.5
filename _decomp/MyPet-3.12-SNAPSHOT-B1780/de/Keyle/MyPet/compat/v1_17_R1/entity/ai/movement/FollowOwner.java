// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1.entity.ai.movement;

import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import de.Keyle.MyPet.compat.v1_17_R1.entity.ai.navigation.MyAquaticPetPathNavigation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.MyPetApi;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.compat.v1_17_R1.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_17_R1")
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
        this.petEntity.getControllerLook().a((Entity)this.owner, (float)this.petEntity.eZ(), (float)this.petEntity.eZ());
        if (this.petEntity.canMove()) {
            if (!this.owner.getAbilities().b && !this.owner.getBukkitEntity().isGliding()) {
                if (!this.waitForGround) {
                    if (this.owner.K <= 4.0f && this.petEntity.f((Entity)this.owner) >= this.teleportDistance && this.controlPathfinderGoal.moveTo == null && !this.petEntity.hasTarget() && MyPetApi.getPlatformHelper().canSpawn(ownerLocation, this.petEntity)) {
                        this.petEntity.K = 0.0f;
                        this.petEntity.setPositionRotation(ownerLocation.getX(), ownerLocation.getY(), ownerLocation.getZ(), this.petEntity.getYRot(), this.petEntity.getXRot());
                        this.setPathTimer = 0;
                        return;
                    }
                }
                else if (this.owner.isOnGround()) {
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
        float walkSpeed = this.owner.getAbilities().g;
        if (this.owner.getAbilities().b) {
            walkSpeed += this.owner.getAbilities().f;
        }
        else if (this.owner.isSprinting() || this.owner.getBukkitEntity().isGliding()) {
            if (this.owner.getAttributeMap().a(GenericAttributes.d) != null) {
                walkSpeed += (float)this.owner.getAttributeMap().a(GenericAttributes.d).getValue();
            }
        }
        else if (this.owner.isPassenger() && this.owner.getVehicle() instanceof EntityLiving) {
            final AttributeModifiable vehicleSpeedAttribute = ((EntityLiving)this.owner.getVehicle()).getAttributeMap().a(GenericAttributes.d);
            if (vehicleSpeedAttribute != null) {
                walkSpeed = (float)vehicleSpeedAttribute.getValue();
            }
        }
        else if (this.owner.hasEffect(MobEffects.a)) {
            walkSpeed += (float)(this.owner.getEffect(MobEffects.a).getAmplifier() * 0.2 * walkSpeed);
        }
        if (this.petEntity.aO() && this.petEntity.getNavigation() instanceof MyAquaticPetPathNavigation) {
            walkSpeed += 0.6f;
            if (this.owner.isSwimming()) {
                walkSpeed -= 0.035f;
            }
            if (this.owner.hasEffect(MobEffects.D)) {
                walkSpeed += 0.08f;
            }
        }
        walkSpeed += 0.07f;
        this.nav.getParameters().addSpeedModifier("FollowOwner", walkSpeed);
    }
}
