// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public interface DatabaseVersion
{
    public static final int NO_VERSION = -9999;
    
    default DatabaseVersion make(final Integer major) {
        return make(major, 0);
    }
    
    default DatabaseVersion make(final Integer major, final Integer minor) {
        return make(major, minor, 0);
    }
    
    default DatabaseVersion make(final Integer major, final Integer minor, final Integer micro) {
        return new SimpleDatabaseVersion(major, minor, micro);
    }
    
    int getDatabaseMajorVersion();
    
    int getDatabaseMinorVersion();
    
    default int getDatabaseMicroVersion() {
        return 0;
    }
    
    default int getMajor() {
        return this.getDatabaseMajorVersion();
    }
    
    default int getMinor() {
        return this.getDatabaseMinorVersion();
    }
    
    default int getMicro() {
        return this.getDatabaseMicroVersion();
    }
    
    default DatabaseVersion makeCopyOrDefault(final DatabaseVersion defaultVersion) {
        if (this.getMajor() == -9999 && this.getMinor() == -9999 && this.getMicro() == -9999) {
            return defaultVersion;
        }
        return this.makeCopy();
    }
    
    @Deprecated
    default DatabaseVersion makeCopy() {
        return new SimpleDatabaseVersion(this);
    }
    
    @Deprecated
    default DatabaseVersion makeCopy(final boolean noVersionAsZero) {
        return new SimpleDatabaseVersion(this, noVersionAsZero);
    }
    
    default boolean isSame(final DatabaseVersion other) {
        return this.isSame(other.getDatabaseMajorVersion(), other.getDatabaseMinorVersion(), other.getDatabaseMicroVersion());
    }
    
    default boolean isSame(final int otherMajor) {
        return this.getDatabaseMajorVersion() == otherMajor;
    }
    
    default boolean isSame(final int otherMajor, final int otherMinor) {
        return this.isSame(otherMajor) && this.getDatabaseMinorVersion() == otherMinor;
    }
    
    default boolean isSame(final int otherMajor, final int otherMinor, final int otherMicro) {
        return this.isSame(otherMajor, otherMinor) && this.getDatabaseMicroVersion() == otherMicro;
    }
    
    default boolean isSameOrAfter(final DatabaseVersion other) {
        return this.isSameOrAfter(other.getDatabaseMajorVersion(), other.getDatabaseMinorVersion());
    }
    
    default boolean isSameOrAfter(final Integer otherMajor, final Integer otherMinor) {
        return this.isSameOrAfter((int)otherMajor, (otherMinor == null) ? -9999 : ((int)otherMinor));
    }
    
    default boolean isSameOrAfter(final int otherMajor) {
        final int major = this.getDatabaseMajorVersion();
        return major >= otherMajor;
    }
    
    default boolean isSameOrAfter(final int otherMajor, final int otherMinor) {
        final int major = this.getDatabaseMajorVersion();
        final int minor = this.getDatabaseMinorVersion();
        return major > otherMajor || (major == otherMajor && minor >= otherMinor);
    }
    
    default boolean isSameOrAfter(final int otherMajor, final int otherMinor, final int otherMicro) {
        final int major = this.getDatabaseMajorVersion();
        final int minor = this.getDatabaseMinorVersion();
        final int micro = this.getDatabaseMicroVersion();
        return major > otherMajor || (major == otherMajor && minor > otherMinor) || (major == otherMajor && minor == otherMinor && micro >= otherMicro);
    }
    
    default boolean isAfter(final DatabaseVersion other) {
        return this.isAfter(other.getDatabaseMajorVersion(), other.getDatabaseMinorVersion());
    }
    
    default boolean isAfter(final Integer major, final Integer minor) {
        return this.isAfter((int)major, (minor == null) ? -9999 : ((int)minor));
    }
    
    default boolean isAfter(final int major) {
        return this.getDatabaseMajorVersion() > major;
    }
    
    default boolean isAfter(final int major, final int minor) {
        return this.getDatabaseMajorVersion() > major || (this.getDatabaseMajorVersion() == major && this.getDatabaseMinorVersion() > minor);
    }
    
    default boolean isAfter(final int otherMajor, final int otherMinor, final int otherMicro) {
        final int major = this.getDatabaseMajorVersion();
        final int minor = this.getDatabaseMinorVersion();
        final int micro = this.getDatabaseMicroVersion();
        return major > otherMajor || (major == otherMajor && minor > otherMinor) || (major == otherMajor && minor == otherMinor && otherMicro > micro);
    }
    
    default boolean isBefore(final DatabaseVersion other) {
        return this.isBefore(other.getDatabaseMajorVersion(), other.getDatabaseMinorVersion());
    }
    
    default boolean isBefore(final int major, final int minor) {
        return !this.isSameOrAfter(major, minor);
    }
    
    default boolean isBefore(final int major) {
        return !this.isSameOrAfter(major);
    }
    
    default boolean isBefore(final Integer major, final Integer minor) {
        return this.isBefore((int)major, (minor == null) ? -9999 : ((int)minor));
    }
    
    default boolean isBefore(final int otherMajor, final int otherMinor, final int otherMicro) {
        return !this.isSameOrAfter(otherMajor, otherMinor, otherMicro);
    }
}
