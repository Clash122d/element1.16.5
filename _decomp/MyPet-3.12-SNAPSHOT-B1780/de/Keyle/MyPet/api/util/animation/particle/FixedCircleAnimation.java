// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.animation.particle;

import org.bukkit.Location;
import de.Keyle.MyPet.api.util.location.LocationHolder;
import de.Keyle.MyPet.api.util.animation.ParticleAnimation;

public abstract class FixedCircleAnimation extends ParticleAnimation
{
    protected final double radius;
    protected final double height;
    private final int number;
    private final int anglePerSpot;
    
    public FixedCircleAnimation(final double radius, final double height, final int number, final LocationHolder location) {
        super(10, location);
        this.radius = radius;
        this.height = height / 2.0;
        this.number = number;
        this.anglePerSpot = 360 / number;
    }
    
    @Override
    public void tick(final int frame, final Location location) {
        final double y = location.getY() + this.height;
        for (int i = 0; i < this.number; ++i) {
            final double x = location.getX() + this.radius * Math.cos(i * this.anglePerSpot);
            final double z = location.getZ() + this.radius * Math.sin(i * this.anglePerSpot);
            this.playParticleEffect(new Location(location.getWorld(), x, y, z));
        }
    }
}
