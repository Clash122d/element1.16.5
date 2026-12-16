// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import java.util.Enumeration;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.function.Consumer;
import javax.xml.transform.Source;
import org.w3c.dom.Node;
import javax.xml.transform.dom.DOMSource;
import org.w3c.dom.Document;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import java.io.File;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.JaxbLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;

public class XmlSources
{
    public static XmlSource fromResource(final String resourceName, final ClassLoaderService classLoaderService) {
        JaxbLogger.JAXB_LOGGER.tracef("reading mappings from resource : %s", resourceName);
        final Origin origin = new Origin(SourceType.RESOURCE, resourceName);
        final URL url = classLoaderService.locateResource(resourceName);
        if (url == null) {
            throw new MappingNotFoundException(origin);
        }
        return new UrlXmlSource(origin, url);
    }
    
    public static XmlSource fromUrl(final URL url) {
        final String urlExternalForm = url.toExternalForm();
        JaxbLogger.JAXB_LOGGER.tracef("Reading mapping document from URL : %s", urlExternalForm);
        final Origin origin = new Origin(SourceType.URL, urlExternalForm);
        return new UrlXmlSource(origin, url);
    }
    
    public static XmlSource fromFile(final File file) {
        final String filePath = file.getPath();
        JaxbLogger.JAXB_LOGGER.tracef("reading mappings from file : %s", filePath);
        final Origin origin = new Origin(SourceType.FILE, filePath);
        if (!file.exists()) {
            throw new MappingNotFoundException(origin);
        }
        return new FileXmlSource(origin, file);
    }
    
    public static XmlSource fromCacheableFile(final File file) {
        return fromCacheableFile(file, file.getParentFile());
    }
    
    public static XmlSource fromCacheableFile(final File file, final File cacheableDir) {
        return fromCacheableFile(file, cacheableDir, false);
    }
    
    public static XmlSource fromCacheableFile(final File file, final boolean strict) {
        return fromCacheableFile(file, file.getParentFile(), strict);
    }
    
    public static XmlSource fromCacheableFile(final File file, final File cacheableDir, final boolean strict) {
        final String filePath = file.getPath();
        JaxbLogger.JAXB_LOGGER.tracef("reading mappings from cacheable-file : %s", filePath);
        final Origin origin = new Origin(SourceType.FILE, filePath);
        return new CacheableFileXmlSource(origin, file, cacheableDir, strict);
    }
    
    public static XmlSource fromStream(final InputStreamAccess inputStreamAccess) {
        final String streamName = inputStreamAccess.getStreamName();
        JaxbLogger.JAXB_LOGGER.tracef("reading mappings from InputStreamAccess : %s", streamName);
        final Origin origin = new Origin(SourceType.INPUT_STREAM, streamName);
        return new InputStreamAccessXmlSource(origin, inputStreamAccess);
    }
    
    public static XmlSource fromStream(final InputStream inputStream) {
        JaxbLogger.JAXB_LOGGER.trace("reading mappings from InputStream");
        final Origin origin = new Origin(SourceType.INPUT_STREAM, null);
        return new InputStreamXmlSource(origin, inputStream, false);
    }
    
    public static XmlSource fromDocument(final Document document) {
        JaxbLogger.JAXB_LOGGER.trace("reading mappings from DOM");
        final Origin origin = new Origin(SourceType.DOM, "<unknown>");
        return new JaxpSourceXmlSource(origin, new DOMSource(document));
    }
    
    public static void fromJar(final File jar, final Consumer<XmlSource> consumer) {
        JaxbLogger.JAXB_LOGGER.tracef("Seeking mapping documents in jar file : %s", jar.getName());
        final Origin origin = new Origin(SourceType.JAR, jar.getAbsolutePath());
        try (final JarFile jarFile = new JarFile(jar)) {
            final Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                final JarEntry jarEntry = entries.nextElement();
                if (jarEntry.getName().endsWith(".hbm.xml")) {
                    JaxbLogger.JAXB_LOGGER.tracef("Found hbm.xml mapping in jar : %s", jarEntry.getName());
                    consumer.accept(new JarFileEntryXmlSource(origin, jarFile, jarEntry));
                }
            }
        }
        catch (final IOException e) {
            throw new MappingNotFoundException(e, origin);
        }
    }
}
