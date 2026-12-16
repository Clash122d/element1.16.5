// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.ai;

import org.bukkit.World;
import org.bukkit.block.Block;
import net.citizensnpcs.util.Util;
import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.util.NMS;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.ai.TargetType;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.ai.NavigatorParameters;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.api.ai.AbstractPathStrategy;

public class StraightLineNavigationStrategy extends AbstractPathStrategy
{
    private Location destination;
    private final NPC npc;
    private final NavigatorParameters params;
    private Entity target;
    private static final Location NPC_LOCATION;
    
    public StraightLineNavigationStrategy(final NPC npc, final Entity target, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        this.params = params;
        this.target = target;
        this.npc = npc;
        this.destination = params.entityTargetLocationMapper().apply(target);
    }
    
    public StraightLineNavigationStrategy(final NPC npc, final Location dest, final NavigatorParameters params) {
        super(TargetType.LOCATION);
        this.params = params;
        this.destination = dest;
        this.npc = npc;
    }
    
    @Override
    public Location getCurrentDestination() {
        return this.destination;
    }
    
    @Override
    public Iterable<Vector> getPath() {
        return null;
    }
    
    @Override
    public Location getTargetAsLocation() {
        return this.destination;
    }
    
    @Override
    public void stop() {
    }
    
    @Override
    public boolean update() {
        if (this.getCancelReason() != null || this.npc.getStoredLocation().getWorld() != this.destination.getWorld()) {
            return true;
        }
        final Location currLoc = this.npc.getEntity().getLocation(StraightLineNavigationStrategy.NPC_LOCATION);
        if (currLoc.distance(this.destination) <= this.params.distanceMargin()) {
            return true;
        }
        if (this.target != null) {
            this.destination = this.params.entityTargetLocationMapper().apply(this.target);
        }
        Vector destVector = this.npc.getStoredLocation().toVector().add(this.destination.toVector().subtract(this.npc.getStoredLocation().toVector()).normalize());
        Location destLoc = destVector.toLocation(this.destination.getWorld());
        if (!this.npc.isFlyable() && destVector.getBlockY() > currLoc.getBlockY()) {
            Block block = destLoc.getBlock();
            while (block.getY() > currLoc.getBlockY() && !MinecraftBlockExaminer.canStandOn(block.getRelative(BlockFace.DOWN))) {
                block = block.getRelative(BlockFace.DOWN);
                if (block.getY() <= 0) {
                    block = destLoc.getBlock();
                    break;
                }
            }
            destLoc = block.getLocation();
            destVector = destLoc.toVector();
        }
        final double dX = destVector.getX() - currLoc.getX();
        final double dZ = destVector.getZ() - currLoc.getZ();
        final double dY = destVector.getY() - currLoc.getY();
        final double xzDistance = dX * dX + dZ * dZ;
        final double distance = xzDistance + dY * dY;
        if (this.npc.isFlyable()) {
            final Vector velocity = this.npc.getEntity().getVelocity();
            double motX = velocity.getX();
            double motY = velocity.getY();
            double motZ = velocity.getZ();
            motX += (Math.signum(dX) * 0.5 - motX) * 0.1;
            motY += (Math.signum(dY) - motY) * 0.1;
            motZ += (Math.signum(dZ) * 0.5 - motZ) * 0.1;
            velocity.setX(motX).setY(motY).setZ(motZ).multiply(this.params.speed());
            this.npc.getEntity().setVelocity(velocity);
            final float targetYaw = (float)(Math.atan2(motZ, motX) * 180.0 / 3.141592653589793) - 90.0f;
            float normalisedTargetYaw;
            for (normalisedTargetYaw = targetYaw - currLoc.getYaw(); normalisedTargetYaw >= 180.0f; normalisedTargetYaw -= 360.0f) {}
            while (normalisedTargetYaw < -180.0f) {
                normalisedTargetYaw += 360.0f;
            }
            if (this.npc.getEntity().getType() != EntityType.ENDER_DRAGON) {
                NMS.setVerticalMovement(this.npc.getEntity(), 0.5);
                NMS.setHeadYaw(this.npc.getEntity(), currLoc.getYaw() + normalisedTargetYaw);
            }
        }
        else if (this.npc.getEntity() instanceof LivingEntity) {
            NMS.setDestination(this.npc.getEntity(), destVector.getX(), destVector.getY(), destVector.getZ(), this.params.speed());
        }
        else {
            final Vector dir = destVector.subtract(currLoc.toVector()).normalize().multiply(0.2);
            final Block in = currLoc.getBlock();
            if ((distance > 0.0 && dY >= 1.0 && xzDistance <= 2.75) || (dY >= 0.2 && MinecraftBlockExaminer.isLiquidOrInLiquid(in))) {
                dir.add(new Vector(0.0, 0.75, 0.0));
            }
            Util.faceLocation(this.npc.getEntity(), destLoc);
            this.npc.getEntity().setVelocity(dir);
        }
        return false;
    }
    
    static {
        NPC_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
}
