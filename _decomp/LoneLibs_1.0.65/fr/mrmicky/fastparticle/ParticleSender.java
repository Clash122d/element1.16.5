// 
// Decompiled by Procyon v0.6.0
// 

package fr.mrmicky.fastparticle;

import org.bukkit.Bukkit;
import org.bukkit.material.MaterialData;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.Color;
import org.bukkit.Particle;

interface ParticleSender
{
    void spawnParticle(final Object p0, final ParticleType p1, final double p2, final double p3, final double p4, final int p5, final double p6, final double p7, final double p8, final double p9, final Object p10);
    
    Object getParticle(final ParticleType p0);
    
    boolean isValidData(final Object p0, final Object p1);
    
    default double color(final double color) {
        return color / 255.0;
    }
    
    public static class ParticleSenderImpl implements ParticleSender
    {
        @Override
        public void spawnParticle(final Object receiver, final ParticleType particle, final double x, final double y, final double z, int count, double offsetX, double offsetY, double offsetZ, double extra, Object data) {
            final Particle bukkitParticle = Particle.valueOf(particle.toString());
            if (data instanceof Color) {
                if (particle.getDataType() == Color.class) {
                    final Color color = (Color)data;
                    count = 0;
                    offsetX = this.color(color.getRed());
                    offsetY = this.color(color.getGreen());
                    offsetZ = this.color(color.getBlue());
                    extra = 1.0;
                }
                data = null;
            }
            if (receiver instanceof World) {
                ((World)receiver).spawnParticle(bukkitParticle, x, y, z, count, offsetX, offsetY, offsetZ, extra, data);
            }
            else if (receiver instanceof Player) {
                ((Player)receiver).spawnParticle(bukkitParticle, x, y, z, count, offsetX, offsetY, offsetZ, extra, data);
            }
        }
        
        @Override
        public Particle getParticle(final ParticleType particle) {
            try {
                return Particle.valueOf(particle.toString());
            }
            catch (final IllegalArgumentException e) {
                return null;
            }
        }
        
        @Override
        public boolean isValidData(final Object particle, final Object data) {
            return this.isValidDataBukkit((Particle)particle, data);
        }
        
        public boolean isValidDataBukkit(final Particle particle, final Object data) {
            return particle.getDataType() == Void.class || particle.getDataType().isInstance(data);
        }
    }
    
    public static class ParticleSender1_13 extends ParticleSenderImpl
    {
        @Override
        public void spawnParticle(final Object receiver, final ParticleType particle, final double x, final double y, final double z, final int count, final double offsetX, final double offsetY, final double offsetZ, final double extra, Object data) {
            final Particle bukkitParticle = Particle.valueOf(particle.toString());
            if (bukkitParticle.getDataType() == Particle.DustOptions.class) {
                if (data instanceof Color) {
                    data = new Particle.DustOptions((Color)data, 1.0f);
                }
                else if (data == null) {
                    data = new Particle.DustOptions(Color.RED, 1.0f);
                }
            }
            else if (bukkitParticle.getDataType() == BlockData.class && data instanceof MaterialData) {
                data = Bukkit.createBlockData(((MaterialData)data).getItemType());
            }
            super.spawnParticle(receiver, particle, x, y, z, count, offsetX, offsetY, offsetZ, extra, data);
        }
        
        @Override
        public boolean isValidDataBukkit(final Particle particle, final Object data) {
            return (particle.getDataType() == Particle.DustOptions.class && data instanceof Color) || (particle.getDataType() == BlockData.class && data instanceof MaterialData) || super.isValidDataBukkit(particle, data);
        }
    }
}
