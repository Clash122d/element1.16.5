// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.animation;

import org.bukkit.Location;
import de.Keyle.MyPet.api.util.location.LocationHolder;

public abstract class ParticleAnimation extends Animation
{
    public ParticleAnimation(final int length, final LocationHolder location) {
        super(length, location);
    }
    
    protected abstract void playParticleEffect(final Location p0);
}
