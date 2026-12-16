// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal.ByteArrayInputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal.ArchiveHelper;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.net.URL;

public abstract class AbstractArchiveDescriptor implements ArchiveDescriptor
{
    private final ArchiveDescriptorFactory archiveDescriptorFactory;
    private final URL archiveUrl;
    private final String entryBasePrefix;
    
    protected AbstractArchiveDescriptor(final ArchiveDescriptorFactory archiveDescriptorFactory, final URL archiveUrl, final String entryBasePrefix) {
        this.archiveDescriptorFactory = archiveDescriptorFactory;
        this.archiveUrl = archiveUrl;
        this.entryBasePrefix = normalizeEntryBasePrefix(entryBasePrefix);
    }
    
    private static String normalizeEntryBasePrefix(final String entryBasePrefix) {
        if (StringHelper.isEmpty(entryBasePrefix) || entryBasePrefix.length() == 1) {
            return null;
        }
        return entryBasePrefix.startsWith("/") ? entryBasePrefix.substring(1) : entryBasePrefix;
    }
    
    protected ArchiveDescriptorFactory getArchiveDescriptorFactory() {
        return this.archiveDescriptorFactory;
    }
    
    protected URL getArchiveUrl() {
        return this.archiveUrl;
    }
    
    protected String getEntryBasePrefix() {
        return this.entryBasePrefix;
    }
    
    protected String extractRelativeName(final ZipEntry zipEntry) {
        final String entryName = this.extractName(zipEntry);
        return (this.entryBasePrefix != null && entryName.contains(this.entryBasePrefix)) ? entryName.substring(this.entryBasePrefix.length()) : entryName;
    }
    
    protected String extractName(final ZipEntry zipEntry) {
        return this.normalizePathName(zipEntry.getName());
    }
    
    protected String normalizePathName(final String pathName) {
        return pathName.startsWith("/") ? pathName.substring(1) : pathName;
    }
    
    protected InputStreamAccess buildByteBasedInputStreamAccess(final String name, final InputStream inputStream) {
        final byte[] bytes = ArchiveHelper.getBytesFromInputStreamSafely(inputStream);
        return new ByteArrayInputStreamAccess(name, bytes);
    }
}
