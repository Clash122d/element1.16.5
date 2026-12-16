// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.requests;

import net.skinsrestorer.shadow.google.gson.JsonObject;
import net.skinsrestorer.shared.info.PlatformInfo;
import net.skinsrestorer.shared.info.EnvironmentInfo;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class DumpInfo
{
    final BuildInfo buildInfo;
    final PluginInfo pluginInfo;
    final EnvironmentInfo environmentInfo;
    final PlatformInfo platformInfo;
    final OSInfo osInfo;
    final JavaInfo javaInfo;
    final UserInfo userInfo;
    
    public DumpInfo(final BuildInfo buildInfo, final PluginInfo pluginInfo, final EnvironmentInfo environmentInfo, final PlatformInfo platformInfo, final OSInfo osInfo, final JavaInfo javaInfo, final UserInfo userInfo) {
        this.buildInfo = buildInfo;
        this.pluginInfo = pluginInfo;
        this.environmentInfo = environmentInfo;
        this.platformInfo = platformInfo;
        this.osInfo = osInfo;
        this.javaInfo = javaInfo;
        this.userInfo = userInfo;
    }
    
    @SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
    public static class BuildInfo
    {
        final String version = "15.0.13";
        final String commit = "8e4c6e289e04613fea6eae08d1e18d75a27b9427";
        final String branch = "unknown";
        final String buildTime = "05 May 2024 18:30:43";
        final String ciName = "jenkins";
        final String ciBuildNumber = "1028";
    }
    
    @SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
    public static class PluginInfo
    {
        final Boolean proxyMode;
        final JsonObject configData;
        
        public PluginInfo(final Boolean proxyMode, final JsonObject configData) {
            this.proxyMode = proxyMode;
            this.configData = configData;
        }
    }
    
    @SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
    public static class OSInfo
    {
        final String name;
        final String version;
        final String arch;
        
        public OSInfo() {
            this.name = System.getProperty("os.name");
            this.version = System.getProperty("os.version");
            this.arch = System.getProperty("os.arch");
        }
    }
    
    @SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
    public static class JavaInfo
    {
        final String version;
        final String vendor;
        final String vmVersion;
        final String vmVendor;
        final String vmName;
        
        public JavaInfo() {
            this.version = System.getProperty("java.version");
            this.vendor = System.getProperty("java.vendor");
            this.vmVersion = System.getProperty("java.vm.version");
            this.vmVendor = System.getProperty("java.vm.vendor");
            this.vmName = System.getProperty("java.vm.name");
        }
    }
    
    @SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
    public static class UserInfo
    {
        final String name;
        final String home;
        final String dir;
        
        public UserInfo() {
            this.name = System.getProperty("user.name");
            this.home = System.getProperty("user.home");
            this.dir = System.getProperty("user.dir");
        }
    }
}
