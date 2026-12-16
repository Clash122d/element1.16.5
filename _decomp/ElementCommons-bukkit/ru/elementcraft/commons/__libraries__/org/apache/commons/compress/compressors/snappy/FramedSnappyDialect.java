// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.compressors.snappy;

public enum FramedSnappyDialect
{
    STANDARD(true, true), 
    IWORK_ARCHIVE(false, false);
    
    private final boolean streamIdentifier;
    private final boolean checksumWithCompressedChunks;
    
    private FramedSnappyDialect(final boolean hasStreamIdentifier, final boolean usesChecksumWithCompressedChunks) {
        this.streamIdentifier = hasStreamIdentifier;
        this.checksumWithCompressedChunks = usesChecksumWithCompressedChunks;
    }
    
    boolean hasStreamIdentifier() {
        return this.streamIdentifier;
    }
    
    boolean usesChecksumWithCompressedChunks() {
        return this.checksumWithCompressedChunks;
    }
}
