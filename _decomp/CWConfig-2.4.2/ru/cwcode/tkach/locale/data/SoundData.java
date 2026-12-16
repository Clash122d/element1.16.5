// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.data;

import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.sound.Sound;
import java.io.Serializable;

public class SoundData implements Serializable
{
    private static final long serialVersionUID = 1L;
    String key;
    float pitch;
    float volume;
    Sound.Source source;
    
    public void play(final Audience audience) {
        audience.playSound(this.getSound(), Sound.Emitter.self());
    }
    
    public void play(final Audience audience, final double x, final double y, final double z) {
        audience.playSound(this.getSound(), x, y, z);
    }
    
    @NotNull
    public Sound getSound() {
        return Sound.sound().type(Key.key(this.key)).pitch(this.pitch).volume(this.volume).source(this.source).build();
    }
    
    public String getKey() {
        return this.key;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public float getVolume() {
        return this.volume;
    }
    
    public Sound.Source getSource() {
        return this.source;
    }
    
    public void setKey(final String key) {
        this.key = key;
    }
    
    public void setPitch(final float pitch) {
        this.pitch = pitch;
    }
    
    public void setVolume(final float volume) {
        this.volume = volume;
    }
    
    public void setSource(final Sound.Source source) {
        this.source = source;
    }
    
    public SoundData(final String key, final float pitch, final float volume, final Sound.Source source) {
        this.key = "ui.button.click";
        this.pitch = 1.0f;
        this.volume = 1.0f;
        this.source = Sound.Source.MASTER;
        this.key = key;
        this.pitch = pitch;
        this.volume = volume;
        this.source = source;
    }
    
    public SoundData(final String key, final Sound.Source source) {
        this.key = "ui.button.click";
        this.pitch = 1.0f;
        this.volume = 1.0f;
        this.source = Sound.Source.MASTER;
        this.key = key;
        this.source = source;
    }
    
    public SoundData(final String key) {
        this.key = "ui.button.click";
        this.pitch = 1.0f;
        this.volume = 1.0f;
        this.source = Sound.Source.MASTER;
        this.key = key;
    }
    
    public SoundData() {
        this.key = "ui.button.click";
        this.pitch = 1.0f;
        this.volume = 1.0f;
        this.source = Sound.Source.MASTER;
    }
}
