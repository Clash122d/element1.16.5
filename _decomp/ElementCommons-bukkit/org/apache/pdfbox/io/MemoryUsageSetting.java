// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.io;

import java.io.File;

public final class MemoryUsageSetting
{
    private final boolean useMainMemory;
    private final boolean useTempFile;
    private final long maxMainMemoryBytes;
    private final long maxStorageBytes;
    private File tempDir;
    
    private MemoryUsageSetting(final boolean useMainMemory, final boolean useTempFile, final long maxMainMemoryBytes, final long maxStorageBytes) {
        boolean locUseMainMemory = !useTempFile || useMainMemory;
        long locMaxMainMemoryBytes = useMainMemory ? maxMainMemoryBytes : -1L;
        long locMaxStorageBytes = (maxStorageBytes > 0L) ? maxStorageBytes : -1L;
        if (locMaxMainMemoryBytes < -1L) {
            locMaxMainMemoryBytes = -1L;
        }
        if (locUseMainMemory && locMaxMainMemoryBytes == 0L) {
            if (useTempFile) {
                locUseMainMemory = false;
            }
            else {
                locMaxMainMemoryBytes = locMaxStorageBytes;
            }
        }
        if (locUseMainMemory && locMaxStorageBytes > -1L && (locMaxMainMemoryBytes == -1L || locMaxMainMemoryBytes > locMaxStorageBytes)) {
            locMaxStorageBytes = locMaxMainMemoryBytes;
        }
        this.useMainMemory = locUseMainMemory;
        this.useTempFile = useTempFile;
        this.maxMainMemoryBytes = locMaxMainMemoryBytes;
        this.maxStorageBytes = locMaxStorageBytes;
    }
    
    public static MemoryUsageSetting setupMainMemoryOnly() {
        return setupMainMemoryOnly(-1L);
    }
    
    public static MemoryUsageSetting setupMainMemoryOnly(final long maxMainMemoryBytes) {
        return new MemoryUsageSetting(true, false, maxMainMemoryBytes, maxMainMemoryBytes);
    }
    
    public static MemoryUsageSetting setupTempFileOnly() {
        return setupTempFileOnly(-1L);
    }
    
    public static MemoryUsageSetting setupTempFileOnly(final long maxStorageBytes) {
        return new MemoryUsageSetting(false, true, 0L, maxStorageBytes);
    }
    
    public static MemoryUsageSetting setupMixed(final long maxMainMemoryBytes) {
        return setupMixed(maxMainMemoryBytes, -1L);
    }
    
    public static MemoryUsageSetting setupMixed(final long maxMainMemoryBytes, final long maxStorageBytes) {
        return new MemoryUsageSetting(true, true, maxMainMemoryBytes, maxStorageBytes);
    }
    
    public MemoryUsageSetting getPartitionedCopy(final int parallelUseCount) {
        final long newMaxMainMemoryBytes = (this.maxMainMemoryBytes <= 0L) ? this.maxMainMemoryBytes : (this.maxMainMemoryBytes / parallelUseCount);
        final long newMaxStorageBytes = (this.maxStorageBytes <= 0L) ? this.maxStorageBytes : (this.maxStorageBytes / parallelUseCount);
        final MemoryUsageSetting copy = new MemoryUsageSetting(this.useMainMemory, this.useTempFile, newMaxMainMemoryBytes, newMaxStorageBytes);
        copy.tempDir = this.tempDir;
        return copy;
    }
    
    public MemoryUsageSetting setTempDir(final File tempDir) {
        this.tempDir = tempDir;
        return this;
    }
    
    public boolean useMainMemory() {
        return this.useMainMemory;
    }
    
    public boolean useTempFile() {
        return this.useTempFile;
    }
    
    public boolean isMainMemoryRestricted() {
        return this.maxMainMemoryBytes >= 0L;
    }
    
    public boolean isStorageRestricted() {
        return this.maxStorageBytes > 0L;
    }
    
    public long getMaxMainMemoryBytes() {
        return this.maxMainMemoryBytes;
    }
    
    public long getMaxStorageBytes() {
        return this.maxStorageBytes;
    }
    
    public File getTempDir() {
        return this.tempDir;
    }
    
    @Override
    public String toString() {
        return this.useMainMemory ? (this.useTempFile ? ("Mixed mode with max. of " + this.maxMainMemoryBytes + " main memory bytes" + (this.isStorageRestricted() ? (" and max. of " + this.maxStorageBytes + " storage bytes") : " and unrestricted scratch file size")) : (this.isMainMemoryRestricted() ? ("Main memory only with max. of " + this.maxMainMemoryBytes + " bytes") : "Main memory only with no size restriction")) : (this.isStorageRestricted() ? ("Scratch file only with max. of " + this.maxStorageBytes + " bytes") : "Scratch file only with no size restriction");
    }
}
