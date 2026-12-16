// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers;

import java.util.Date;

public interface ArchiveEntry
{
    public static final long SIZE_UNKNOWN = -1L;
    
    String getName();
    
    long getSize();
    
    boolean isDirectory();
    
    Date getLastModifiedDate();
}
