// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;

public final class SculkChargeData extends ParticleData
{
    private final float roll;
    
    public SculkChargeData(final float roll) {
        this.roll = roll;
    }
    
    public float getRoll() {
        return this.roll;
    }
    
    @Override
    public Object toNMSData() {
        if (ReflectionUtils.MINECRAFT_VERSION < 19.0 || this.getEffect() != ParticleEffect.SCULK_CHARGE) {
            return null;
        }
        try {
            return ParticleConstants.PARTICLE_PARAM_SCULK_CHARGE_CONSTRUCTOR.newInstance(this.getRoll());
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
