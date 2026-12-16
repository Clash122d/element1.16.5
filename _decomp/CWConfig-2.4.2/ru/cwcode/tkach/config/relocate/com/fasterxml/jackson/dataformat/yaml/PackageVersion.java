// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat.yaml;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.util.VersionUtil;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.Version;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.Versioned;

public final class PackageVersion implements Versioned
{
    public static final Version VERSION;
    
    @Override
    public Version version() {
        return PackageVersion.VERSION;
    }
    
    static {
        VERSION = VersionUtil.parseVersion("2.18.1", "ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat", "jackson-dataformat-yaml");
    }
}
