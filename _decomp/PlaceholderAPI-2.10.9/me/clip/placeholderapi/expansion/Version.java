// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.expansion;

public final class Version
{
    private final boolean isSpigot;
    private final String version;
    
    public Version(final String version, final boolean isSpigot) {
        this.version = version;
        this.isSpigot = isSpigot;
    }
    
    public String getVersion() {
        return (this.version == null) ? "unknown" : this.version;
    }
    
    public boolean isSpigot() {
        return this.isSpigot;
    }
    
    public boolean compareTo(final String version) {
        return this.getVersion().equalsIgnoreCase(version);
    }
}
