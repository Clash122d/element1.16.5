// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.sevenz;

import java.util.BitSet;

class Archive
{
    long packPos;
    long[] packSizes;
    BitSet packCrcsDefined;
    long[] packCrcs;
    Folder[] folders;
    SubStreamsInfo subStreamsInfo;
    SevenZArchiveEntry[] files;
    StreamMap streamMap;
    
    Archive() {
        this.packSizes = new long[0];
        this.folders = new Folder[0];
        this.files = new SevenZArchiveEntry[0];
    }
    
    @Override
    public String toString() {
        return "Archive with packed streams starting at offset " + this.packPos + ", " + lengthOf(this.packSizes) + " pack sizes, " + lengthOf(this.packCrcs) + " CRCs, " + lengthOf(this.folders) + " folders, " + lengthOf(this.files) + " files and " + this.streamMap;
    }
    
    private static String lengthOf(final long[] a) {
        return (a == null) ? "(null)" : String.valueOf(a.length);
    }
    
    private static String lengthOf(final Object[] a) {
        return (a == null) ? "(null)" : String.valueOf(a.length);
    }
}
