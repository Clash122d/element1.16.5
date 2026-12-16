// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

public class Version
{
    private final String version;
    private final int majorVersion;
    private final int minorVersion;
    private final int patchVersion;
    private final String qualifier;
    
    public Version(final String versionString) {
        this.version = versionString;
        int major = 0;
        int minor = 0;
        int patch = 0;
        String qualif = "";
        final int length = this.version.length();
        int offset = 0;
        int type = 0;
        int val = 0;
        while (offset < length) {
            final char car = this.version.charAt(offset);
            if (car < '0' || car > '9') {
                switch (type) {
                    case 0: {
                        major = val;
                        break;
                    }
                    case 1: {
                        minor = val;
                        break;
                    }
                    case 2: {
                        patch = val;
                        qualif = this.version.substring(offset);
                        offset = length;
                        break;
                    }
                }
                ++type;
                val = 0;
            }
            else {
                val = val * 10 + car - 48;
            }
            ++offset;
        }
        if (type == 2) {
            patch = val;
        }
        this.majorVersion = major;
        this.minorVersion = minor;
        this.patchVersion = patch;
        this.qualifier = qualif;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public int getMajorVersion() {
        return this.majorVersion;
    }
    
    public int getMinorVersion() {
        return this.minorVersion;
    }
    
    public int getPatchVersion() {
        return this.patchVersion;
    }
    
    public String getQualifier() {
        return this.qualifier;
    }
    
    public boolean versionFixedMajorMinorGreaterOrEqual(final int major, final int minor, final int patch) {
        return this.majorVersion == major && this.minorVersion == minor && this.patchVersion >= patch;
    }
    
    public boolean versionGreaterOrEqual(final int major, final int minor, final int patch) {
        return this.majorVersion > major || (this.majorVersion >= major && (this.minorVersion > minor || (this.minorVersion >= minor && this.patchVersion >= patch)));
    }
}
