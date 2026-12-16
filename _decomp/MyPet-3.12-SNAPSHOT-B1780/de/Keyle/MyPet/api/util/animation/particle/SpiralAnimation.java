// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.animation.particle;

import org.bukkit.Location;
import de.Keyle.MyPet.api.util.location.LocationHolder;
import de.Keyle.MyPet.api.util.animation.ParticleAnimation;

public abstract class SpiralAnimation extends ParticleAnimation
{
    protected final double radius;
    protected final double stepY;
    protected final double stepRadius;
    protected final double height;
    protected double factor;
    
    public SpiralAnimation(final double radius, final double height, final LocationHolder location) {
        super(90, location);
        this.factor = 15.0;
        this.setFramesPerTick(3);
        this.radius = radius;
        this.height = height;
        this.stepY = height / this.length;
        this.stepRadius = 1.0 / this.length;
    }
    
    @Override
    public void tick(final int frame, final Location location) {
        final double y = location.getY() + frame * this.stepY;
        final double x = location.getX() + this.radius * Math.cos(frame * this.stepRadius * this.factor);
        final double z = location.getZ() + this.radius * Math.sin(frame * this.stepRadius * this.factor);
        this.playParticleEffect(new Location(location.getWorld(), x, y, z));
    }
}
