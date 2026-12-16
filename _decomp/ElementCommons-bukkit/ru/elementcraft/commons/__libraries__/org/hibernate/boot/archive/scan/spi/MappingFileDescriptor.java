// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;

public interface MappingFileDescriptor
{
    String getName();
    
    InputStreamAccess getStreamAccess();
}
