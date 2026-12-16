// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import java.util.Enumeration;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveException;
import java.util.zip.ZipEntry;
import java.util.jar.JarFile;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveEntry;
import java.net.URISyntaxException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.UrlMessageBundle;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveContext;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.AbstractArchiveDescriptor;

public class ExplodedArchiveDescriptor extends AbstractArchiveDescriptor
{
    public ExplodedArchiveDescriptor(final ArchiveDescriptorFactory archiveDescriptorFactory, final URL archiveUrl, final String entryBasePrefix) {
        super(archiveDescriptorFactory, archiveUrl, entryBasePrefix);
    }
    
    @Override
    public void visitArchive(final ArchiveContext context) {
        final File rootDirectory = this.resolveRootDirectory();
        if (rootDirectory == null) {
            return;
        }
        if (rootDirectory.isDirectory()) {
            this.processDirectory(rootDirectory, null, context);
        }
        else {
            this.processZippedRoot(rootDirectory, context);
        }
    }
    
    private File resolveRootDirectory() {
        File archiveUrlDirectory;
        try {
            final String filePart = this.getArchiveUrl().getFile();
            if (filePart != null && filePart.indexOf(32) != -1) {
                archiveUrlDirectory = new File(filePart);
            }
            else {
                archiveUrlDirectory = new File(this.getArchiveUrl().toURI().getSchemeSpecificPart());
            }
        }
        catch (final URISyntaxException e) {
            UrlMessageBundle.URL_MESSAGE_LOGGER.logMalformedUrl(this.getArchiveUrl(), e);
            return null;
        }
        if (!archiveUrlDirectory.exists()) {
            UrlMessageBundle.URL_MESSAGE_LOGGER.logFileDoesNotExist(this.getArchiveUrl());
            return null;
        }
        if (!archiveUrlDirectory.isDirectory()) {
            UrlMessageBundle.URL_MESSAGE_LOGGER.logFileIsNotDirectory(this.getArchiveUrl());
            return null;
        }
        final String entryBase = this.getEntryBasePrefix();
        if (entryBase != null && entryBase.length() > 0 && !"/".equals(entryBase)) {
            return new File(archiveUrlDirectory, entryBase);
        }
        return archiveUrlDirectory;
    }
    
    private void processDirectory(final File directory, String path, final ArchiveContext context) {
        if (directory == null) {
            return;
        }
        final File[] files = directory.listFiles();
        if (files == null) {
            return;
        }
        path = ((path == null) ? "" : path);
        final File[] array = files;
        for (int length = array.length, i = 0; i < length; ++i) {
            final File localFile = array[i];
            if (localFile.exists()) {
                if (localFile.isDirectory()) {
                    this.processDirectory(localFile, path + localFile.getName(), context);
                }
                else {
                    final String name = localFile.getAbsolutePath();
                    final String relativeName = path + localFile.getName();
                    final InputStreamAccess inputStreamAccess = new FileInputStreamAccess(name, localFile);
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
                    context.obtainArchiveEntryHandler(entry).handleEntry(entry, context);
                }
            }
        }
    }
    
    private void processZippedRoot(final File rootFile, final ArchiveContext context) {
        try (final JarFile jarFile = new JarFile(rootFile)) {
            final Enumeration<? extends ZipEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                final ZipEntry zipEntry = (ZipEntry)entries.nextElement();
                if (zipEntry.isDirectory()) {
                    continue;
                }
                final String name = this.extractName(zipEntry);
                final String relativeName = this.extractRelativeName(zipEntry);
                InputStreamAccess inputStreamAccess;
                try {
                    inputStreamAccess = this.buildByteBasedInputStreamAccess(name, jarFile.getInputStream(zipEntry));
                }
                catch (final IOException e) {
                    throw new ArchiveException(String.format("Unable to access stream from jar file [%s] for entry [%s]", jarFile.getName(), zipEntry.getName()));
                }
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
                context.obtainArchiveEntryHandler(entry).handleEntry(entry, context);
            }
        }
        catch (final IOException e2) {
            throw new ArchiveException("Error accessing jar file [" + rootFile.getAbsolutePath(), (Throwable)e2);
        }
    }
}
