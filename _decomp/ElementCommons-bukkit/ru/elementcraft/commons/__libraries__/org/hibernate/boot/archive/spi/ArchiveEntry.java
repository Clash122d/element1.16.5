// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi;

public interface ArchiveEntry
{
    String getName();
    
    String getNameWithinArchive();
    
    InputStreamAccess getStreamAccess();
}
