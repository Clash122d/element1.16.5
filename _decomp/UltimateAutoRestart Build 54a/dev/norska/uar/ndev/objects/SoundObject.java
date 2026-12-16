// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.objects;

public class SoundObject
{
    private Boolean enabled;
    private String name;
    private float volume;
    private float pitch;
    
    public Boolean getEnabled() {
        return this.enabled;
    }
    
    public String getName() {
        return this.name;
    }
    
    public float getVolume() {
        return this.volume;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public void setEnabled(final Boolean enabled) {
        this.enabled = enabled;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setVolume(final float volume) {
        this.volume = volume;
    }
    
    public void setPitch(final float pitch) {
        this.pitch = pitch;
    }
}
