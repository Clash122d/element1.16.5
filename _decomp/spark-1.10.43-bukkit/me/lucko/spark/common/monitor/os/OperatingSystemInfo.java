// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.monitor.os;

import java.util.Iterator;
import me.lucko.spark.common.monitor.WindowsWmic;
import me.lucko.spark.common.monitor.LinuxProc;

public final class OperatingSystemInfo
{
    private final String name;
    private final String version;
    private final String arch;
    
    public OperatingSystemInfo(final String name, final String version, final String arch) {
        this.name = name;
        this.version = version;
        this.arch = arch;
    }
    
    public String name() {
        return this.name;
    }
    
    public String version() {
        return this.version;
    }
    
    public String arch() {
        return this.arch;
    }
    
    public static OperatingSystemInfo poll() {
        String name = null;
        String version = null;
        for (final String line : LinuxProc.OSINFO.read()) {
            if (line.startsWith("PRETTY_NAME") && line.length() > 13) {
                name = line.substring(13).replace('\"', ' ').trim();
            }
        }
        for (final String line : WindowsWmic.OS_GET_CAPTION_AND_VERSION.read()) {
            if (line.startsWith("Caption") && line.length() > 18) {
                name = line.substring(18).trim();
            }
            else {
                if (!line.startsWith("Version")) {
                    continue;
                }
                version = line.substring(8).trim();
            }
        }
        if (name == null) {
            name = System.getProperty("os.name");
        }
        if (version == null) {
            version = System.getProperty("os.version");
        }
        final String arch = System.getProperty("os.arch");
        return new OperatingSystemInfo(name, version, arch);
    }
}
