// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.configuration.settings;

public class Setting
{
    String key;
    String value;
    
    public Setting(final String key) {
        this.value = null;
        this.key = key;
    }
    
    public Setting(final String key, final String value) {
        this.value = null;
        this.key = key;
        this.value = value;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public String getValue() {
        return (this.value != null) ? this.value : this.key;
    }
    
    @Override
    public String toString() {
        return "Setting{" + this.getKey() + ((this.value != null) ? ("='" + this.getValue() + "'") : "") + "}";
    }
}
