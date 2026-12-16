// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import java.net.URISyntaxException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.UrlMessageBundle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntryHandler;
import java.util.Enumeration;
import java.util.jar.JarFile;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import java.io.InputStream;
import java.util.jar.JarInputStream;
import java.io.BufferedInputStream;
import java.util.zip.ZipEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.AbstractArchiveDescriptor;

public class JarFileBasedArchiveDescriptor extends AbstractArchiveDescriptor
{
    public JarFileBasedArchiveDescriptor(final ArchiveDescriptorFactory archiveDescriptorFactory, final URL archiveUrl, final String entry) {
        super(archiveDescriptorFactory, archiveUrl, entry);
    }
    
    @Override
    public void visitArchive(final ArchiveContext context) {
        final JarFile jarFile = this.resolveJarFileReference();
        if (jarFile == null) {
            return;
        }
        try {
            final Enumeration<? extends ZipEntry> zipEntries = jarFile.entries();
            while (zipEntries.hasMoreElements()) {
                final ZipEntry zipEntry = (ZipEntry)zipEntries.nextElement();
                final String entryName = this.extractName(zipEntry);
                if (this.getEntryBasePrefix() != null && !entryName.startsWith(this.getEntryBasePrefix())) {
                    continue;
                }
                if (zipEntry.isDirectory()) {
                    continue;
                }
                if (entryName.equals(this.getEntryBasePrefix())) {
                    try {
                        try (final InputStream is = new BufferedInputStream(jarFile.getInputStream(zipEntry));
                             final JarInputStream jarInputStream = new JarInputStream(is)) {
                            for (ZipEntry subZipEntry = jarInputStream.getNextEntry(); subZipEntry != null; subZipEntry = jarInputStream.getNextEntry()) {
                                if (!subZipEntry.isDirectory()) {
                                    final String name = this.extractName(subZipEntry);
                                    final String relativeName = this.extractRelativeName(subZipEntry);
                                    final InputStreamAccess inputStreamAccess = this.buildByteBasedInputStreamAccess(name, jarInputStream);
                                    final ArchiveEntry entry = new ArchiveEntry() {
                                        @Override
                                        public String getName() {
                                            return name;
                                        }
                                        
                                        @Override
                                        public String getNameWithinArchive() {
                                            return relativeName;
                                        }
                                        
                                        @Override
                                        public InputStreamAccess getStreamAccess() {
                                            return inputStreamAccess;
                                        }
                                    };
                                    final ArchiveEntryHandler entryHandler = context.obtainArchiveEntryHandler(entry);
                                    entryHandler.handleEntry(entry, context);
                                }
                            }
                        }
                        continue;
                    }
                    catch (final Exception e) {
                        throw new ArchiveException("Error accessing JarFile entry [" + zipEntry.getName(), (Throwable)e);
                    }
                }
                final String name2 = this.extractName(zipEntry);
                final String relativeName2 = this.extractRelativeName(zipEntry);
                InputStreamAccess inputStreamAccess2;
                try (final InputStream is2 = jarFile.getInputStream(zipEntry)) {
                    inputStreamAccess2 = this.buildByteBasedInputStreamAccess(name2, is2);
                }
                catch (final IOException e2) {
                    throw new ArchiveException(String.format("Unable to access stream from jar file [%s] for entry [%s]", jarFile.getName(), zipEntry.getName()));
                }
                final ArchiveEntry entry2 = new ArchiveEntry() {
                    @Override
                    public String getName() {
                        return name2;
                    }
                    
                    @Override
                    public String getNameWithinArchive() {
                        return relativeName2;
                    }
                    
                    @Override
                    public InputStreamAccess getStreamAccess() {
                        return inputStreamAccess2;
                    }
                };
                final ArchiveEntryHandler entryHandler2 = context.obtainArchiveEntryHandler(entry2);
                entryHandler2.handleEntry(entry2, context);
            }
        }
        finally {
            try {
                jarFile.close();
            }
            catch (final Exception ex) {}
        }
    }
    
    private JarFile resolveJarFileReference() {
        try {
            final String filePart = this.getArchiveUrl().getFile();
            if (filePart != null && filePart.indexOf(32) != -1) {
                return new JarFile(this.getArchiveUrl().getFile());
            }
            return new JarFile(this.getArchiveUrl().toURI().getSchemeSpecificPart());
        }
        catch (final IOException e) {
            UrlMessageBundle.URL_MESSAGE_LOGGER.logUnableToFindFileByUrl(this.getArchiveUrl(), e);
        }
        catch (final URISyntaxException e2) {
            UrlMessageBundle.URL_MESSAGE_LOGGER.logMalformedUrl(this.getArchiveUrl(), e2);
        }
        return null;
    }
}
