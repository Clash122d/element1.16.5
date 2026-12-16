// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.MathUtils;

public final class NoteColor extends ParticleColor
{
    public NoteColor(final int note) {
        super(MathUtils.getMaxOrMin(note, 24, 0), 0, 0);
        this.setEffect(ParticleEffect.NOTE);
    }
    
    @Override
    public void setEffect(final ParticleEffect effect) {
        super.setEffect(ParticleEffect.NOTE);
    }
    
    @Override
    public float getRed() {
        return super.getRed() / 24.0f;
    }
    
    @Override
    public float getGreen() {
        return 0.0f;
    }
    
    @Override
    public float getBlue() {
        return 0.0f;
    }
    
    @Override
    public Object toNMSData() {
        return new int[0];
    }
    
    public static NoteColor random() {
        return new NoteColor(MathUtils.generateRandomInteger(0, 24));
    }
}
