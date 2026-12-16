// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi;

import java.net.URL;

public interface ArchiveDescriptorFactory
{
    ArchiveDescriptor buildArchiveDescriptor(final URL p0);
    
    ArchiveDescriptor buildArchiveDescriptor(final URL p0, final String p1);
    
    URL getJarURLFromURLEntry(final URL p0, final String p1) throws IllegalArgumentException;
}
