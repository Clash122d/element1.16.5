// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.sound;

import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.util.ShadyPines;

abstract class SoundImpl implements Sound
{
    private final Source source;
    private final float volume;
    private final float pitch;
    
    SoundImpl(final Source source, final float volume, final float pitch) {
        this.source = source;
        this.volume = volume;
        this.pitch = pitch;
    }
    
    @Override
    public Source source() {
        return this.source;
    }
    
    @Override
    public float volume() {
        return this.volume;
    }
    
    @Override
    public float pitch() {
        return this.pitch;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoundImpl)) {
            return false;
        }
        final SoundImpl that = (SoundImpl)other;
        return this.name().equals(that.name()) && this.source == that.source && ShadyPines.equals(this.volume, that.volume) && ShadyPines.equals(this.pitch, that.pitch);
    }
    
    @Override
    public int hashCode() {
        int result = this.name().hashCode();
        result = 31 * result + this.source.hashCode();
        result = 31 * result + Float.hashCode(this.volume);
        result = 31 * result + Float.hashCode(this.pitch);
        return result;
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("name", this.name()), ExaminableProperty.of("source", this.source), ExaminableProperty.of("volume", this.volume), ExaminableProperty.of("pitch", this.pitch) });
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
}
