// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers;

public interface EntryStreamOffsets
{
    public static final long OFFSET_UNKNOWN = -1L;
    
    long getDataOffset();
    
    boolean isStreamContiguous();
}
