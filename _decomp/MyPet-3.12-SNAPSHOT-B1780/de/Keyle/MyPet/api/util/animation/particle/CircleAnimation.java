// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.animation.particle;

import org.bukkit.Location;
import de.Keyle.MyPet.api.util.location.LocationHolder;
import de.Keyle.MyPet.api.util.animation.ParticleAnimation;

public abstract class CircleAnimation extends ParticleAnimation
{
    protected final double radius;
    protected final double anglePerTick;
    protected final double height;
    
    public CircleAnimation(final double radius, final double height, final LocationHolder location) {
        super(20, location);
        this.radius = radius;
        this.height = height / 2.0;
        this.anglePerTick = 6.283185307179586 / this.length;
    }
    
    @Override
    public void tick(final int frame, final Location location) {
        final double y = location.getY() + this.height;
        final double x = location.getX() + this.radius * Math.cos(frame * this.anglePerTick);
        final double z = location.getZ() + this.radius * Math.sin(frame * this.anglePerTick);
        this.playParticleEffect(new Location(location.getWorld(), x, y, z));
    }
}
