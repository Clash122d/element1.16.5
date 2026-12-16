// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import java.awt.Color;

public final class DustColorTransitionData extends DustData
{
    private final int fadeRed;
    private final int fadeGreen;
    private final int fadeBlue;
    
    public DustColorTransitionData(final Color color, final Color fadeColor, final float size) {
        super(color, size);
        this.fadeRed = fadeColor.getRed();
        this.fadeGreen = fadeColor.getGreen();
        this.fadeBlue = fadeColor.getBlue();
    }
    
    public DustColorTransitionData(final int red, final int green, final int blue, final int fadeRed, final int fadeGreen, final int fadeBlue, final float size) {
        super(red, green, blue, size);
        this.fadeRed = fadeRed;
        this.fadeGreen = fadeGreen;
        this.fadeBlue = fadeBlue;
    }
    
    public float getFadeRed() {
        return this.fadeRed / 255.0f;
    }
    
    public float getFadeGreen() {
        return this.fadeGreen / 255.0f;
    }
    
    public float getFadeBlue() {
        return this.fadeBlue / 255.0f;
    }
    
    @Override
    public Object toNMSData() {
        if (ReflectionUtils.MINECRAFT_VERSION < 17.0 || this.getEffect() != ParticleEffect.DUST_COLOR_TRANSITION) {
            return null;
        }
        final Object fadeStart = ReflectionUtils.createVector3fa(this.getRed(), this.getGreen(), this.getBlue());
        final Object fadeEnd = ReflectionUtils.createVector3fa(this.getFadeRed(), this.getFadeGreen(), this.getFadeBlue());
        try {
            return ParticleConstants.PARTICLE_PARAM_DUST_COLOR_TRANSITION_CONSTRUCTOR.newInstance(fadeStart, fadeEnd, this.getSize());
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
