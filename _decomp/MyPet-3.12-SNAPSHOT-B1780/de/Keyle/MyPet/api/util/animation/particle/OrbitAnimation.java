// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.animation.particle;

import org.bukkit.Location;
import de.Keyle.MyPet.api.util.location.LocationHolder;
import de.Keyle.MyPet.api.util.animation.ParticleAnimation;

public abstract class OrbitAnimation extends ParticleAnimation
{
    protected final double radius;
    protected final double stepAngle;
    protected int rotationAngle;
    
    public OrbitAnimation(final double radius, final LocationHolder location) {
        super(9000, location);
        this.rotationAngle = 0;
        this.setFramesPerTick(1);
        this.radius = radius;
        this.stepAngle = 0.08;
        this.tickRate = 3;
    }
    
    @Override
    public void reset() {
        super.reset();
        this.rotationAngle = 0;
    }
    
    @Override
    public void tick(final int frame, final Location location) {
        final Location loc = location.clone();
        final double zangle = Math.toRadians(this.rotationAngle++);
        final double zAxisCos = Math.cos(zangle);
        final double zAxisSin = Math.sin(zangle);
        final Location rotLoc = new Location(loc.getWorld(), this.radius * Math.cos(frame * this.stepAngle), 0.0, this.radius * Math.sin(frame * this.stepAngle));
        this.rotateAroundAxisZ(rotLoc, zAxisCos, zAxisSin);
        loc.add(rotLoc);
        this.playParticleEffect(loc);
    }
    
    private void rotateAroundAxisX(final Location v, final double cos, final double sin) {
        final double y = v.getY() * cos - v.getZ() * sin;
        final double z = v.getY() * sin + v.getZ() * cos;
        v.setY(y);
        v.setZ(z);
    }
    
    private void rotateAroundAxisY(final Location v, final double cos, final double sin) {
        final double x = v.getX() * cos + v.getZ() * sin;
        final double z = v.getX() * -sin + v.getZ() * cos;
        v.setX(x);
        v.setZ(z);
    }
    
    private void rotateAroundAxisZ(final Location v, final double cos, final double sin) {
        final double x = v.getX() * cos - v.getY() * sin;
        final double y = v.getX() * sin + v.getY() * cos;
        v.setX(x);
        v.setY(y);
    }
}
