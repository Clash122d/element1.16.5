// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.info;

import java.util.Objects;
import java.util.List;

public final class PlatformInfo
{
    private final String platformName;
    private final String platformVendor;
    private final String platformVersion;
    private final List<PluginInfo> plugins;
    
    public PlatformInfo(final String platformName, final String platformVendor, final String platformVersion, final List<PluginInfo> plugins) {
        this.platformName = platformName;
        this.platformVendor = platformVendor;
        this.platformVersion = platformVersion;
        this.plugins = plugins;
    }
    
    public String platformName() {
        return this.platformName;
    }
    
    public String platformVendor() {
        return this.platformVendor;
    }
    
    public String platformVersion() {
        return this.platformVersion;
    }
    
    public List<PluginInfo> plugins() {
        return this.plugins;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PlatformInfo)) {
            return false;
        }
        final PlatformInfo platformInfo = (PlatformInfo)o;
        return Objects.equals(this.platformName, platformInfo.platformName) && Objects.equals(this.platformVendor, platformInfo.platformVendor) && Objects.equals(this.platformVersion, platformInfo.platformVersion) && Objects.equals(this.plugins, platformInfo.plugins);
    }
    
    @Override
    public int hashCode() {
        return (((0 * 31 + Objects.hashCode(this.platformName)) * 31 + Objects.hashCode(this.platformVendor)) * 31 + Objects.hashCode(this.platformVersion)) * 31 + Objects.hashCode(this.plugins);
    }
    
    @Override
    public String toString() {
        return String.format("%s[platformName=%s, platformVendor=%s, platformVersion=%s, plugins=%s]", this.getClass().getSimpleName(), Objects.toString(this.platformName), Objects.toString(this.platformVendor), Objects.toString(this.platformVersion), Objects.toString(this.plugins));
    }
}
