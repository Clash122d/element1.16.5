// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.particles;

import org.bukkit.World;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.Particle;
import com.destroystokyo.paper.ParticleBuilder;
import org.bukkit.Color;

public class ParticlesUtils
{
    public static ParticleBuilder getRedstoneParticle(final Color color, final int size) {
        return Particle.REDSTONE.builder().count(0).extra(1.0).color(color, (float)size);
    }
    
    public static void drawLineParticles(final Location start, final Location end, final Particle particle, final double particleSpacing) {
        drawLineParticles(start, end, particle.builder(), particleSpacing);
    }
    
    public static void drawLineParticles(final Location start, final Location end, final ParticleBuilder particle, final double particleSpacing) {
        final Vector direction = end.toVector().subtract(start.toVector()).normalize();
        final double distance = start.distance(end);
        for (int numParticles = (int)Math.ceil(distance / particleSpacing), i = 0; i < numParticles; ++i) {
            final Location particleLocation = start.clone().add(direction.clone().multiply(particleSpacing * i));
            particle.location(particleLocation).spawn();
        }
    }
    
    public static void drawHollowCuboid(final Location corner1, final Location corner2, final Particle particle, final double particleSpacing) {
        drawHollowCuboid(corner1, corner2, particle.builder(), particleSpacing);
    }
    
    public static void drawHollowCuboid(final Location corner1, final Location corner2, final ParticleBuilder particle, final double particleSpacing) {
        final double minX = Math.min(corner1.getX(), corner2.getX());
        final double minY = Math.min(corner1.getY(), corner2.getY());
        final double minZ = Math.min(corner1.getZ(), corner2.getZ());
        final double maxX = Math.max(corner1.getX(), corner2.getX());
        final double maxY = Math.max(corner1.getY(), corner2.getY());
        final double maxZ = Math.max(corner1.getZ(), corner2.getZ());
        final World world = corner1.getWorld();
        for (double x = minX; x <= maxX; x += particleSpacing) {
            drawLineParticles(new Location(world, x, minY, minZ), new Location(world, x, maxY, minZ), particle, particleSpacing);
            drawLineParticles(new Location(world, x, minY, maxZ), new Location(world, x, maxY, maxZ), particle, particleSpacing);
            drawLineParticles(new Location(world, x, minY, minZ), new Location(world, x, minY, maxZ), particle, particleSpacing);
            drawLineParticles(new Location(world, x, maxY, minZ), new Location(world, x, maxY, maxZ), particle, particleSpacing);
        }
        for (double z = minZ; z <= maxZ; z += particleSpacing) {
            drawLineParticles(new Location(world, minX, minY, z), new Location(world, minX, maxY, z), particle, particleSpacing);
            drawLineParticles(new Location(world, maxX, minY, z), new Location(world, maxX, maxY, z), particle, particleSpacing);
        }
    }
}
