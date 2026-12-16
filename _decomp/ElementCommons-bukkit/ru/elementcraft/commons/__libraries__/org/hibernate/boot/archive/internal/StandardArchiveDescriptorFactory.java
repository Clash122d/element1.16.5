// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptor;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.JarFileEntryUrlAdjuster;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.ArchiveDescriptorFactory;

public class StandardArchiveDescriptorFactory implements ArchiveDescriptorFactory, JarFileEntryUrlAdjuster
{
    private static final Logger log;
    public static final StandardArchiveDescriptorFactory INSTANCE;
    
    @Override
    public ArchiveDescriptor buildArchiveDescriptor(final URL url) {
        return this.buildArchiveDescriptor(url, "");
    }
    
    @Override
    public ArchiveDescriptor buildArchiveDescriptor(final URL url, final String entry) {
        final String protocol = url.getProtocol();
        if ("jar".equals(protocol)) {
            return new JarProtocolArchiveDescriptor(this, url, entry);
        }
        if (!StringHelper.isEmpty(protocol) && !"file".equals(protocol) && !"vfszip".equals(protocol) && !"vfsfile".equals(protocol)) {
            return new JarInputStreamBasedArchiveDescriptor(this, url, entry);
        }
        final File file = new File(this.extractLocalFilePath(url));
        if (file.isDirectory()) {
            return new ExplodedArchiveDescriptor(this, url, entry);
        }
        return new JarFileBasedArchiveDescriptor(this, url, entry);
    }
    
    protected String extractLocalFilePath(final URL url) {
        final String filePart = url.getFile();
        if (filePart != null && filePart.indexOf(32) != -1) {
            return filePart;
        }
        try {
            return url.toURI().getSchemeSpecificPart();
        }
        catch (final URISyntaxException e) {
            throw new IllegalArgumentException("Unable to visit JAR " + url + ". Cause: " + e.getMessage(), (Throwable)e);
        }
    }
    
    @Override
    public URL getJarURLFromURLEntry(final URL url, final String entry) throws IllegalArgumentException {
        return ArchiveHelper.getJarURLFromURLEntry(url, entry);
    }
    
    @Override
    public URL adjustJarFileEntryUrl(final URL url, final URL rootUrl) {
        final String protocol = url.getProtocol();
        final boolean check = StringHelper.isEmpty(protocol) || "file".equals(protocol) || "vfszip".equals(protocol) || "vfsfile".equals(protocol);
        if (!check) {
            return url;
        }
        final String filePart = this.extractLocalFilePath(url);
        if (filePart.startsWith("/") || new File(url.getFile()).isAbsolute()) {
            return url;
        }
        final File urlAsFile = new File(url.getFile());
        if (urlAsFile.exists() && urlAsFile.isFile()) {
            return url;
        }
        final File rootUrlFile = new File(this.extractLocalFilePath(rootUrl));
        try {
            if (!rootUrlFile.isDirectory()) {
                return new URL("jar:" + protocol + "://" + rootUrlFile.getAbsolutePath() + "!/" + filePart);
            }
            final File combined = new File(rootUrlFile, filePart);
            if (combined.exists()) {
                return combined.toURI().toURL();
            }
        }
        catch (final MalformedURLException e) {
            if (StandardArchiveDescriptorFactory.log.isDebugEnabled()) {
                StandardArchiveDescriptorFactory.log.debugf(e, "Unable to adjust relative <jar-file/> URL [%s] relative to root URL [%s]", filePart, rootUrlFile.getAbsolutePath());
            }
        }
        return url;
    }
    
    static {
        log = Logger.getLogger(StandardArchiveDescriptorFactory.class);
        INSTANCE = new StandardArchiveDescriptorFactory();
    }
}
