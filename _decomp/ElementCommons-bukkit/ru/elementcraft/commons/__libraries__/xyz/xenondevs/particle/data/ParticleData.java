// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;

public abstract class ParticleData
{
    private ParticleEffect effect;
    
    public void setEffect(final ParticleEffect effect) {
        this.effect = effect;
    }
    
    public abstract Object toNMSData();
    
    public ParticleEffect getEffect() {
        return this.effect;
    }
}
