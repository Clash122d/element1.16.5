// 
// Decompiled by Procyon v0.6.0
// 

package fr.mrmicky.fastparticle;

import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.World;

public final class FastParticle
{
    private static final ParticleSender PARTICLE_SENDER;
    
    private FastParticle() {
        throw new UnsupportedOperationException();
    }
    
    public static void spawnParticle(final World world, final ParticleType particle, final Location location, final int count) {
        spawnParticle(world, particle, location.getX(), location.getY(), location.getZ(), count);
    }
    
    public static void spawnParticle(final World world, final ParticleType particle, final double x, final double y, final double z, final int count) {
        spawnParticle(world, particle, x, y, z, count, (Object)null);
    }
    
    public static <T> void spawnParticle(final World world, final ParticleType particle, final Location location, final int count, final T data) {
        spawnParticle(world, particle, location.getX(), location.getY(), location.getZ(), count, data);
    }
    
    public static <T> void spawnParticle(final World world, final ParticleType particle, final double x, final double y, final double z, final int count, final T data) {
        spawnParticle(world, particle, x, y, z, count, 0.0, 0.0, 0.0, data);
    }
    
    public static void spawnParticle(final World world, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ) {
        spawnParticle(world, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ);
    }
    
    public static void spawnParticle(final World world, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ) {
        spawnParticle(world, particle, x, y, z, count, offsetX, offsetY, offsetZ, (Object)null);
    }
    
    public static <T> void spawnParticle(final World world, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final T data) {
        spawnParticle(world, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ, data);
    }
    
    public static <T> void spawnParticle(final World world, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final T data) {
        spawnParticle(world, particle, x, y, z, count, offsetX, offsetY, offsetZ, 1.0, data);
    }
    
    public static void spawnParticle(final World world, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra) {
        spawnParticle(world, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ, extra);
    }
    
    public static void spawnParticle(final World world, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra) {
        spawnParticle(world, particle, x, y, z, count, offsetX, offsetY, offsetZ, extra, (Object)null);
    }
    
    public static <T> void spawnParticle(final World world, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, final T data) {
        spawnParticle(world, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ, extra, data);
    }
    
    public static <T> void spawnParticle(final World world, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, final T data) {
        sendParticle(world, particle, x, y, z, count, offsetX, offsetY, offsetZ, extra, data);
    }
    
    public static void spawnParticle(final Player player, final ParticleType particle, final Location location, final int count) {
        spawnParticle(player, particle, location.getX(), location.getY(), location.getZ(), count);
    }
    
    public static void spawnParticle(final Player player, final ParticleType particle, final double x, final double y, final double z, final int count) {
        spawnParticle(player, particle, x, y, z, count, (Object)null);
    }
    
    public static <T> void spawnParticle(final Player player, final ParticleType particle, final Location location, final int count, final T data) {
        spawnParticle(player, particle, location.getX(), location.getY(), location.getZ(), count, data);
    }
    
    public static <T> void spawnParticle(final Player player, final ParticleType particle, final double x, final double y, final double z, final int count, final T data) {
        spawnParticle(player, particle, x, y, z, count, 0.0, 0.0, 0.0, data);
    }
    
    public static void spawnParticle(final Player player, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ) {
        spawnParticle(player, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ);
    }
    
    public static void spawnParticle(final Player player, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ) {
        spawnParticle(player, particle, x, y, z, count, offsetX, offsetY, offsetZ, (Object)null);
    }
    
    public static <T> void spawnParticle(final Player player, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final T data) {
        spawnParticle(player, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ, data);
    }
    
    public static <T> void spawnParticle(final Player player, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final T data) {
        spawnParticle(player, particle, x, y, z, count, offsetX, offsetY, offsetZ, 1.0, data);
    }
    
    public static void spawnParticle(final Player player, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra) {
        spawnParticle(player, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ, extra);
    }
    
    public static void spawnParticle(final Player player, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra) {
        spawnParticle(player, particle, x, y, z, count, offsetX, offsetY, offsetZ, extra, (Object)null);
    }
    
    public static <T> void spawnParticle(final Player player, final ParticleType particle, final Location location, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, final T data) {
        spawnParticle(player, particle, location.getX(), location.getY(), location.getZ(), count, offsetX, offsetY, offsetZ, extra, data);
    }
    
    public static <T> void spawnParticle(final Player player, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, final T data) {
        sendParticle(player, particle, x, y, z, count, offsetX, offsetY, offsetZ, extra, data);
    }
    
    private static void sendParticle(final Object receiver, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, final Object data) {
        if (!particle.isSupported()) {
            throw new IllegalArgumentException("The particle '" + particle + "' is not compatible with your server version");
        }
        FastParticle.PARTICLE_SENDER.spawnParticle(receiver, particle, x, y, z, count, offsetX, offsetY, offsetZ, extra, data);
    }
    
    static {
        if (FastReflection.optionalClass("org.bukkit.Particle$DustOptions").isPresent()) {
            PARTICLE_SENDER = new ParticleSender.ParticleSender1_13();
        }
        else if (FastReflection.optionalClass("org.bukkit.Particle").isPresent()) {
            PARTICLE_SENDER = new ParticleSender.ParticleSenderImpl();
        }
        else {
            PARTICLE_SENDER = new ParticleSenderLegacy();
        }
    }
}
