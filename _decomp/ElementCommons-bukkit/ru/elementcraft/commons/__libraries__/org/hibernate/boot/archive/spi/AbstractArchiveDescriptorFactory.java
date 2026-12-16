// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal.ArchiveHelper;
import java.net.URL;

public abstract class AbstractArchiveDescriptorFactory implements ArchiveDescriptorFactory
{
    @Override
    public ArchiveDescriptor buildArchiveDescriptor(final URL url) {
        return this.buildArchiveDescriptor(url, "");
    }
    
    @Override
    public URL getJarURLFromURLEntry(final URL url, final String entry) throws IllegalArgumentException {
        return ArchiveHelper.getJarURLFromURLEntry(url, entry);
    }
}
