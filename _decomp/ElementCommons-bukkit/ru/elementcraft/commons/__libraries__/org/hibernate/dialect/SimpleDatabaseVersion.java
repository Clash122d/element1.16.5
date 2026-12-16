// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public class SimpleDatabaseVersion implements DatabaseVersion
{
    public static final SimpleDatabaseVersion ZERO_VERSION;
    private final int major;
    private final int minor;
    private final int micro;
    
    public SimpleDatabaseVersion(final DatabaseVersion copySource) {
        this(copySource, true);
    }
    
    public SimpleDatabaseVersion(final DatabaseVersion version, final boolean noVersionAsZero) {
        this.major = version.getDatabaseMajorVersion();
        if (version.getDatabaseMinorVersion() == -9999) {
            this.minor = (noVersionAsZero ? 0 : -9999);
        }
        else {
            this.minor = version.getDatabaseMinorVersion();
        }
        if (version.getDatabaseMicroVersion() == -9999) {
            this.micro = (noVersionAsZero ? 0 : -9999);
        }
        else {
            this.micro = version.getDatabaseMicroVersion();
        }
    }
    
    public SimpleDatabaseVersion(final int major, final int minor) {
        this(major, minor, 0);
    }
    
    public SimpleDatabaseVersion(final int major, final int minor, final int micro) {
        this.major = major;
        this.minor = minor;
        this.micro = micro;
    }
    
    public SimpleDatabaseVersion(final Integer major, final Integer minor) {
        if (major == null) {
            throw new IllegalArgumentException("Major version can not be null");
        }
        this.major = major;
        this.minor = ((minor == null) ? -9999 : minor);
        this.micro = 0;
    }
    
    @Override
    public int getDatabaseMajorVersion() {
        return this.major;
    }
    
    @Override
    public int getDatabaseMinorVersion() {
        return this.minor;
    }
    
    @Override
    public int getDatabaseMicroVersion() {
        return this.micro;
    }
    
    @Override
    public int getMajor() {
        return this.major;
    }
    
    @Override
    public int getMinor() {
        return this.minor;
    }
    
    @Override
    public int getMicro() {
        return this.micro;
    }
    
    @Override
    public String toString() {
        final StringBuilder version = new StringBuilder();
        if (this.major != -9999) {
            version.append(this.major);
        }
        if (this.minor != -9999) {
            version.append(".");
            version.append(this.minor);
            if (this.micro > 0) {
                version.append(".");
                version.append(this.micro);
            }
        }
        return version.toString();
    }
    
    static {
        ZERO_VERSION = new SimpleDatabaseVersion(0, 0);
    }
}
