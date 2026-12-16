// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptor;

public class JarProtocolArchiveDescriptor implements ArchiveDescriptor
{
    private final ArchiveDescriptor delegateDescriptor;
    
    public JarProtocolArchiveDescriptor(final ArchiveDescriptorFactory archiveDescriptorFactory, final URL url, final String incomingEntry) {
        if (incomingEntry != null && incomingEntry.length() > 0) {
            throw new IllegalArgumentException("jar:jar: not supported: " + url);
        }
        final String urlFile = url.getFile();
        final int subEntryIndex = urlFile.lastIndexOf(33);
        if (subEntryIndex == -1) {
            throw new AssertionFailure("JAR URL does not contain '!/' : " + url);
        }
        String subEntry;
        if (subEntryIndex + 1 >= urlFile.length()) {
            subEntry = "";
        }
        else {
            subEntry = urlFile.substring(subEntryIndex + 1);
        }
        final URL fileUrl = archiveDescriptorFactory.getJarURLFromURLEntry(url, subEntry);
        this.delegateDescriptor = archiveDescriptorFactory.buildArchiveDescriptor(fileUrl, subEntry);
    }
    
    @Override
    public void visitArchive(final ArchiveContext context) {
        this.delegateDescriptor.visitArchive(context);
    }
}
