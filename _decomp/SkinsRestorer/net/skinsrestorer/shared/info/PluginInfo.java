// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.info;

import java.util.Objects;

public final class PluginInfo
{
    private final boolean enabled;
    private final String name;
    private final String version;
    private final String entryPoint;
    private final String[] authors;
    
    public PluginInfo(final boolean enabled, final String name, final String version, final String entryPoint, final String[] authors) {
        this.enabled = enabled;
        this.name = name;
        this.version = version;
        this.entryPoint = entryPoint;
        this.authors = authors;
    }
    
    public boolean enabled() {
        return this.enabled;
    }
    
    public String name() {
        return this.name;
    }
    
    public String version() {
        return this.version;
    }
    
    public String entryPoint() {
        return this.entryPoint;
    }
    
    public String[] authors() {
        return this.authors;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PluginInfo)) {
            return false;
        }
        final PluginInfo pluginInfo = (PluginInfo)o;
        return this.enabled == pluginInfo.enabled && Objects.equals(this.name, pluginInfo.name) && Objects.equals(this.version, pluginInfo.version) && Objects.equals(this.entryPoint, pluginInfo.entryPoint) && Objects.equals(this.authors, pluginInfo.authors);
    }
    
    @Override
    public int hashCode() {
        return ((((0 * 31 + Boolean.hashCode(this.enabled)) * 31 + Objects.hashCode(this.name)) * 31 + Objects.hashCode(this.version)) * 31 + Objects.hashCode(this.entryPoint)) * 31 + Objects.hashCode(this.authors);
    }
    
    @Override
    public String toString() {
        return String.format("%s[enabled=%s, name=%s, version=%s, entryPoint=%s, authors=%s]", this.getClass().getSimpleName(), Boolean.toString(this.enabled), Objects.toString(this.name), Objects.toString(this.version), Objects.toString(this.entryPoint), Objects.toString(this.authors));
    }
}
