// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.PropertyType;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import java.awt.Color;

public class DustData extends RegularColor
{
    private final float size;
    
    public DustData(final Color color, final float size) {
        super(color);
        this.size = size;
    }
    
    public DustData(final int red, final int green, final int blue, final float size) {
        super(red, green, blue);
        this.size = size;
    }
    
    public float getSize() {
        return this.size;
    }
    
    @Override
    public Object toNMSData() {
        try {
            if (ReflectionUtils.MINECRAFT_VERSION < 13.0 || this.getEffect() == null || !this.getEffect().hasProperty(PropertyType.DUST)) {
                return new int[0];
            }
            if (ReflectionUtils.MINECRAFT_VERSION < 17.0 && this.getEffect() == ParticleEffect.REDSTONE) {
                return ParticleConstants.PARTICLE_PARAM_REDSTONE_CONSTRUCTOR.newInstance(this.getRed(), this.getGreen(), this.getBlue(), this.getSize());
            }
            if (ReflectionUtils.MINECRAFT_VERSION >= 17.0) {
                final Object colorVector = ReflectionUtils.createVector3fa(this.getRed(), this.getGreen(), this.getBlue());
                return (this.getEffect() == ParticleEffect.REDSTONE) ? ParticleConstants.PARTICLE_PARAM_REDSTONE_CONSTRUCTOR.newInstance(colorVector, this.getSize()) : ParticleConstants.PARTICLE_PARAM_DUST_COLOR_TRANSITION_CONSTRUCTOR.newInstance(colorVector, colorVector, this.getSize());
            }
        }
        catch (final Exception ex) {}
        return null;
    }
}
