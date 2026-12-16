// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.SourceType;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.SerializationHelper;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;

public class CacheableFileXmlSource extends XmlSource
{
    private static final CoreMessageLogger log;
    private final File xmlFile;
    private final File serFile;
    private final boolean strict;
    
    public CacheableFileXmlSource(final Origin origin, final File xmlFile, final File cachedFileDir, final boolean strict) {
        super(origin);
        this.xmlFile = xmlFile;
        this.strict = strict;
        this.serFile = new File(cachedFileDir, xmlFile.getName() + ".bin");
        if (strict) {
            if (!this.serFile.exists()) {
                throw new MappingException(String.format("Cached file [%s] could not be found", origin.getName()), origin);
            }
            if (this.isSerfileObsolete()) {
                throw new MappingException(String.format("Cached file [%s] could not be used as the mapping file is newer", origin.getName()), origin);
            }
        }
    }
    
    public static File determineCachedFile(final File xmlFile) {
        return new File(xmlFile.getAbsolutePath() + ".bin");
    }
    
    @Override
    public Binding doBind(final Binder binder) {
        if (this.strict) {
            try {
                return new Binding(this.readSerFile(), this.getOrigin());
            }
            catch (final SerializationException e) {
                throw new MappingException(String.format("Unable to deserialize from cached file [%s]", this.getOrigin().getName()), e, this.getOrigin());
            }
            catch (final FileNotFoundException e2) {
                throw new MappingException(String.format("Unable to locate cached file [%s]", this.getOrigin().getName()), e2, this.getOrigin());
            }
        }
        Label_0156: {
            if (!this.isSerfileObsolete()) {
                try {
                    return this.readSerFile();
                }
                catch (final SerializationException e) {
                    CacheableFileXmlSource.log.unableToDeserializeCache(this.serFile.getName(), e);
                    break Label_0156;
                }
                catch (final FileNotFoundException e2) {
                    CacheableFileXmlSource.log.cachedFileNotFound(this.serFile.getName(), e2);
                    break Label_0156;
                }
            }
            CacheableFileXmlSource.log.cachedFileObsolete(this.serFile);
        }
        CacheableFileXmlSource.log.readingMappingsFromFile(this.xmlFile.getPath());
        final Binding binding = FileXmlSource.doBind(binder, this.xmlFile, this.getOrigin());
        this.writeSerFile(binding);
        return binding;
    }
    
    private <T> T readSerFile() throws SerializationException, FileNotFoundException {
        CacheableFileXmlSource.log.readingCachedMappings(this.serFile);
        return SerializationHelper.deserialize(new FileInputStream(this.serFile));
    }
    
    private void writeSerFile(final Object binding) {
        writeSerFile((Serializable)binding, this.xmlFile, this.serFile);
    }
    
    private static void writeSerFile(final Serializable binding, final File xmlFile, final File serFile) {
        try (final FileOutputStream fos = new FileOutputStream(serFile)) {
            if (CacheableFileXmlSource.log.isDebugEnabled()) {
                CacheableFileXmlSource.log.debugf("Writing cache file for: %s to: %s", xmlFile.getAbsolutePath(), serFile.getAbsolutePath());
            }
            SerializationHelper.serialize(binding, fos);
            final boolean success = serFile.setLastModified(System.currentTimeMillis());
            if (!success) {
                CacheableFileXmlSource.log.warn("Could not update cacheable hbm.xml bin file timestamp");
            }
        }
        catch (final Exception e) {
            CacheableFileXmlSource.log.unableToWriteCachedFile(serFile.getAbsolutePath(), e.getMessage());
        }
    }
    
    public static void createSerFile(final File xmlFile, final Binder binder) {
        createSerFile(xmlFile, determineCachedFile(xmlFile), binder);
    }
    
    public static void createSerFile(final File xmlFile, final File outputFile, final Binder binder) {
        final Origin origin = new Origin(SourceType.FILE, xmlFile.getAbsolutePath());
        writeSerFile(FileXmlSource.doBind(binder, xmlFile, origin), xmlFile, outputFile);
    }
    
    private boolean isSerfileObsolete() {
        return this.xmlFile.exists() && this.serFile.exists() && this.xmlFile.lastModified() > this.serFile.lastModified();
    }
    
    static {
        log = CoreLogging.messageLogger(CacheableFileXmlSource.class);
    }
}
