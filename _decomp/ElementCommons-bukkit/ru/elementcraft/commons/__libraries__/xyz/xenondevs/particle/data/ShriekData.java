// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;

public final class ShriekData extends ParticleData
{
    private final int delay;
    
    public ShriekData(final int delay) {
        this.delay = delay;
    }
    
    public int getDelay() {
        return this.delay;
    }
    
    @Override
    public Object toNMSData() {
        if (ReflectionUtils.MINECRAFT_VERSION < 19.0 || this.getEffect() != ParticleEffect.SHRIEK) {
            return null;
        }
        try {
            return ParticleConstants.PARTICLE_PARAM_SHRIEK_CONSTRUCTOR.newInstance(this.getDelay());
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
