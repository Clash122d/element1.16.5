// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.ParticleData;

public abstract class ParticleColor extends ParticleData
{
    private final int red;
    private final int green;
    private final int blue;
    
    ParticleColor(final int red, final int green, final int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }
    
    @Override
    public abstract Object toNMSData();
    
    public float getRed() {
        return (float)this.red;
    }
    
    public float getGreen() {
        return (float)this.green;
    }
    
    public float getBlue() {
        return (float)this.blue;
    }
}
