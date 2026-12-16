// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.VersionUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Version;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.Versioned;

public final class PackageVersion implements Versioned
{
    public static final Version VERSION;
    
    @Override
    public Version version() {
        return PackageVersion.VERSION;
    }
    
    static {
        VERSION = VersionUtil.parseVersion("2.18.2", "ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core", "jackson-databind");
    }
}
