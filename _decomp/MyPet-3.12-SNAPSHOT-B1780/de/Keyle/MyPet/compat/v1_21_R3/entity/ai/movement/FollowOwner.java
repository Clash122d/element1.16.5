// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.entity.ai.movement;

import java.util.Iterator;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import de.Keyle.MyPet.compat.v1_21_R3.entity.ai.navigation.MyAquaticPetPathNavigation;
import net.minecraft.world.effect.MobEffectList;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyFlyingPet;
import net.minecraft.world.entity.Entity;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyPet;
import de.Keyle.MyPet.api.util.Compat;
import de.Keyle.MyPet.api.entity.ai.AIGoal;

@Compat("v1_21_R3")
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
        return this.petEntity.canMove() && (this.petEntity.getMyPetTarget() == null || this.petEntity.getMyPetTarget().isDead()) && this.petEntity.getOwner() != null && this.petEntity.g((Entity)this.owner) >= this.startDistance && (this.controlPathfinderGoal == null || this.controlPathfinderGoal.moveTo == null);
    }
    
    @Override
    public boolean shouldFinish() {
        return this.controlPathfinderGoal.moveTo != null || this.petEntity.getOwner() == null || this.petEntity.g((Entity)this.owner) < this.stopDistance || !this.petEntity.canMove() || (this.petEntity.getMyPetTarget() != null && !this.petEntity.getMyPetTarget().isDead());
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
        this.petEntity.L().a((Entity)this.owner, (float)this.petEntity.ad(), (float)this.petEntity.ad());
        final boolean flyingPet = this.petEntity instanceof EntityMyFlyingPet;
        if (this.petEntity.canMove()) {
            if ((!this.owner.gj().b && !this.owner.getBukkitEntity().isGliding()) || flyingPet) {
                if (!this.waitForGround) {
                    if ((this.owner.Z <= 4.0f || flyingPet) && this.petEntity.g((Entity)this.owner) >= this.teleportDistance && this.controlPathfinderGoal.moveTo == null && !this.petEntity.hasTarget() && MyPetApi.getPlatformHelper().canSpawn(ownerLocation, this.petEntity)) {
                        this.petEntity.Z = 0.0f;
                        this.petEntity.b(ownerLocation.getX(), ownerLocation.getY(), ownerLocation.getZ(), this.petEntity.dL(), this.petEntity.dN());
                        this.setPathTimer = 0;
                        return;
                    }
                }
                else if (this.owner.aJ()) {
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
        float walkSpeed = this.owner.gj().g;
        if (this.owner.gj().b) {
            walkSpeed += this.owner.gj().f;
        }
        else if (this.owner.cj() || this.owner.getBukkitEntity().isGliding()) {
            if (this.owner.eY().a(GenericAttributes.v) != null) {
                walkSpeed += (float)(this.owner.eY().a(GenericAttributes.v).g() - 0.03700000047683716);
            }
        }
        else if (this.owner.bZ() && this.owner.dk() instanceof EntityLiving) {
            final AttributeModifiable vehicleSpeedAttribute = ((EntityLiving)this.owner.dk()).eY().a(GenericAttributes.v);
            if (vehicleSpeedAttribute != null) {
                walkSpeed = (float)vehicleSpeedAttribute.g();
            }
        }
        else if (this.owner.b(MobEffects.a)) {
            for (final MobEffect eff : this.owner.eA()) {
                if (eff.c() instanceof MobEffectList && eff.c() == MobEffects.a) {
                    walkSpeed += (float)(eff.e() * 0.2 * walkSpeed);
                    break;
                }
            }
        }
        if (this.petEntity.bm() && this.petEntity.P() instanceof MyAquaticPetPathNavigation) {
            walkSpeed += 0.6f;
            if (this.owner.b(MobEffects.D)) {
                walkSpeed += 0.08f;
            }
        }
        if (this.petEntity.N() instanceof MyPetFlyingMoveControl) {
            walkSpeed += 0.575f;
            if (this.owner.cj()) {
                walkSpeed -= 0.05f;
            }
        }
        walkSpeed += 0.07f;
        this.nav.getParameters().addSpeedModifier("FollowOwner", walkSpeed);
    }
}
