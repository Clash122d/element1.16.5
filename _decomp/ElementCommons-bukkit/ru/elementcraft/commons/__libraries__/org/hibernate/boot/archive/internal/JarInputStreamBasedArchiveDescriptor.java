// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import java.util.jar.JarEntry;
import java.io.IOException;
import java.util.zip.ZipEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.UrlMessageBundle;
import java.util.jar.JarInputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.AbstractArchiveDescriptor;

public class JarInputStreamBasedArchiveDescriptor extends AbstractArchiveDescriptor
{
    public JarInputStreamBasedArchiveDescriptor(final ArchiveDescriptorFactory archiveDescriptorFactory, final URL url, final String entry) {
        super(archiveDescriptorFactory, url, entry);
    }
    
    @Override
    public void visitArchive(final ArchiveContext context) {
        JarInputStream jarInputStream;
        try {
            jarInputStream = new JarInputStream(this.getArchiveUrl().openStream());
        }
        catch (final Exception e) {
            UrlMessageBundle.URL_MESSAGE_LOGGER.logUnableToFindFileByUrl(this.getArchiveUrl(), e);
            return;
        }
        try {
            JarEntry jarEntry;
            while ((jarEntry = jarInputStream.getNextJarEntry()) != null) {
                final String jarEntryName = jarEntry.getName();
                if (this.getEntryBasePrefix() != null && !jarEntryName.startsWith(this.getEntryBasePrefix())) {
                    continue;
                }
                if (jarEntry.isDirectory()) {
                    continue;
                }
                if (jarEntryName.equals(this.getEntryBasePrefix())) {
                    try {
                        final JarInputStream subJarInputStream = new JarInputStream(jarInputStream);
                        try {
                            for (ZipEntry subZipEntry = jarInputStream.getNextEntry(); subZipEntry != null; subZipEntry = jarInputStream.getNextJarEntry()) {
                                if (!subZipEntry.isDirectory()) {
                                    final String subName = this.extractName(subZipEntry);
                                    final InputStreamAccess inputStreamAccess = this.buildByteBasedInputStreamAccess(subName, subJarInputStream);
                                    final ArchiveEntry entry = new ArchiveEntry() {
                                        @Override
                                        public String getName() {
                                            return subName;
                                        }
                                        
                                        @Override
                                        public String getNameWithinArchive() {
                                            return subName;
                                        }
                                        
                                        @Override
                                        public InputStreamAccess getStreamAccess() {
                                            return inputStreamAccess;
                                        }
                                    };
                                    context.obtainArchiveEntryHandler(entry).handleEntry(entry, context);
                                }
                            }
                        }
                        finally {
                            subJarInputStream.close();
                        }
                        continue;
                    }
                    catch (final Exception e2) {
                        throw new ArchiveException("Error accessing nested jar", e2);
                    }
                }
                final String entryName = this.extractName(jarEntry);
                final InputStreamAccess inputStreamAccess2 = this.buildByteBasedInputStreamAccess(entryName, jarInputStream);
                final String relativeName = this.extractRelativeName(jarEntry);
                final ArchiveEntry entry2 = new ArchiveEntry() {
                    @Override
                    public String getName() {
                        return entryName;
                    }
                    
                    @Override
                    public String getNameWithinArchive() {
                        return relativeName;
                    }
                    
                    @Override
                    public InputStreamAccess getStreamAccess() {
                        return inputStreamAccess2;
                    }
                };
                context.obtainArchiveEntryHandler(entry2).handleEntry(entry2, context);
            }
            jarInputStream.close();
        }
        catch (final IOException ioe) {
            throw new ArchiveException(String.format("Error accessing JarInputStream [%s]", this.getArchiveUrl()), ioe);
        }
    }
}
