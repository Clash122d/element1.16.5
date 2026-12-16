// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.extractor;

import org.apache.poi.util.POILogFactory;
import java.util.Iterator;
import org.apache.poi.poifs.filesystem.DirectoryEntry;
import java.util.stream.StreamSupport;
import org.apache.poi.hssf.extractor.ExcelExtractor;
import org.apache.poi.poifs.filesystem.Entry;
import java.io.Closeable;
import org.apache.poi.util.IOUtils;
import java.io.File;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.EmptyFileException;
import org.apache.poi.poifs.filesystem.FileMagic;
import java.io.InputStream;
import java.io.IOException;
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import java.util.function.Consumer;
import java.util.ServiceLoader;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.util.POILogger;

public final class ExtractorFactory
{
    public static final String OOXML_PACKAGE = "Package";
    private static final POILogger LOGGER;
    private static final ThreadLocal<Boolean> threadPreferEventExtractors;
    private static Boolean allPreferEventExtractors;
    private final List<ExtractorProvider> provider;
    
    private ExtractorFactory() {
        this.provider = new ArrayList<ExtractorProvider>();
        final ClassLoader cl = ExtractorFactory.class.getClassLoader();
        ServiceLoader.load(ExtractorProvider.class, cl).forEach(this.provider::add);
    }
    
    public static boolean getThreadPrefersEventExtractors() {
        return ExtractorFactory.threadPreferEventExtractors.get();
    }
    
    public static Boolean getAllThreadsPreferEventExtractors() {
        return ExtractorFactory.allPreferEventExtractors;
    }
    
    public static void setThreadPrefersEventExtractors(final boolean preferEventExtractors) {
        ExtractorFactory.threadPreferEventExtractors.set(preferEventExtractors);
    }
    
    public static void setAllThreadsPreferEventExtractors(final Boolean preferEventExtractors) {
        ExtractorFactory.allPreferEventExtractors = preferEventExtractors;
    }
    
    public static boolean getPreferEventExtractor() {
        return (ExtractorFactory.allPreferEventExtractors != null) ? ExtractorFactory.allPreferEventExtractors : ((boolean)ExtractorFactory.threadPreferEventExtractors.get());
    }
    
    public static POITextExtractor createExtractor(final POIFSFileSystem fs) throws IOException {
        return createExtractor(fs, Biff8EncryptionKey.getCurrentUserPassword());
    }
    
    public static POITextExtractor createExtractor(final POIFSFileSystem fs, final String password) throws IOException {
        return createExtractor(fs.getRoot(), password);
    }
    
    public static POITextExtractor createExtractor(final InputStream input) throws IOException {
        return createExtractor(input, Biff8EncryptionKey.getCurrentUserPassword());
    }
    
    public static POITextExtractor createExtractor(final InputStream input, final String password) throws IOException {
        final InputStream is = FileMagic.prepareToCheckMagic(input);
        final byte[] emptyFileCheck = { 0 };
        is.mark(emptyFileCheck.length);
        if (is.read(emptyFileCheck) < emptyFileCheck.length) {
            throw new EmptyFileException();
        }
        is.reset();
        final FileMagic fm = FileMagic.valueOf(is);
        if (FileMagic.OOXML == fm) {
            return wp(fm, w -> w.create(is, password));
        }
        if (FileMagic.OLE2 != fm) {
            throw new IOException("Can't create extractor - unsupported file type: " + fm);
        }
        final POIFSFileSystem poifs = new POIFSFileSystem(is);
        final DirectoryNode root = poifs.getRoot();
        final boolean isOOXML = root.hasEntry("EncryptedPackage") || root.hasEntry("Package");
        return wp(isOOXML ? FileMagic.OOXML : fm, w -> w.create(root, password));
    }
    
    public static POITextExtractor createExtractor(final File file) throws IOException {
        return createExtractor(file, Biff8EncryptionKey.getCurrentUserPassword());
    }
    
    public static POITextExtractor createExtractor(final File file, final String password) throws IOException {
        if (file.length() == 0L) {
            throw new EmptyFileException(file);
        }
        final FileMagic fm = FileMagic.valueOf(file);
        if (FileMagic.OOXML == fm) {
            return wp(fm, w -> w.create(file, password));
        }
        if (FileMagic.OLE2 != fm) {
            throw new IOException("Can't create extractor - unsupported file type: " + fm);
        }
        final POIFSFileSystem poifs = new POIFSFileSystem(file, true);
        try {
            final DirectoryNode root = poifs.getRoot();
            final boolean isOOXML = root.hasEntry("EncryptedPackage") || root.hasEntry("Package");
            return wp(isOOXML ? FileMagic.OOXML : fm, w -> w.create(root, password));
        }
        catch (final IOException | RuntimeException e) {
            IOUtils.closeQuietly(poifs);
            throw e;
        }
    }
    
    public static POITextExtractor createExtractor(final DirectoryNode root) throws IOException {
        return createExtractor(root, Biff8EncryptionKey.getCurrentUserPassword());
    }
    
    public static POITextExtractor createExtractor(final DirectoryNode root, final String password) throws IOException {
        if (root.hasEntry("EncryptedPackage") || root.hasEntry("Package")) {
            return wp(FileMagic.OOXML, w -> w.create(root, password));
        }
        return wp(FileMagic.OLE2, w -> w.create(root, password));
    }
    
    public static POITextExtractor[] getEmbeddedDocsTextExtractors(final POIOLE2TextExtractor ext) throws IOException {
        if (ext == null) {
            throw new IllegalStateException("extractor must be given");
        }
        final List<Entry> dirs = new ArrayList<Entry>();
        final List<InputStream> nonPOIFS = new ArrayList<InputStream>();
        final DirectoryEntry root = ext.getRoot();
        if (root == null) {
            throw new IllegalStateException("The extractor didn't know which POIFS it came from!");
        }
        if (ext instanceof ExcelExtractor) {
            StreamSupport.stream(root.spliterator(), false).filter(entry -> entry.getName().startsWith("MBD")).forEach(dirs::add);
        }
        else {
            for (final ExtractorProvider prov : Singleton.INSTANCE.provider) {
                if (prov.accepts(FileMagic.OLE2)) {
                    prov.identifyEmbeddedResources(ext, dirs, nonPOIFS);
                    break;
                }
            }
        }
        if (dirs.size() == 0 && nonPOIFS.size() == 0) {
            return new POITextExtractor[0];
        }
        final ArrayList<POITextExtractor> textExtractors = new ArrayList<POITextExtractor>();
        for (final Entry dir : dirs) {
            textExtractors.add(createExtractor((DirectoryNode)dir));
        }
        for (final InputStream stream : nonPOIFS) {
            try {
                textExtractors.add(createExtractor(stream));
            }
            catch (final IOException e) {
                ExtractorFactory.LOGGER.log(3, "Format not supported yet", e.getLocalizedMessage());
            }
        }
        return textExtractors.toArray(new POITextExtractor[0]);
    }
    
    private static POITextExtractor wp(final FileMagic fm, final ProviderMethod fun) throws IOException {
        for (final ExtractorProvider prov : Singleton.INSTANCE.provider) {
            if (prov.accepts(fm)) {
                final POITextExtractor ext = fun.create(prov);
                if (ext != null) {
                    return ext;
                }
                continue;
            }
        }
        throw new IOException("Your InputStream was neither an OLE2 stream, nor an OOXML stream or you haven't provide the poi-ooxml*.jar and/or poi-scratchpad*.jar in the classpath/modulepath - FileMagic: " + fm + ", providers: " + Singleton.INSTANCE.provider);
    }
    
    public static void addProvider(final ExtractorProvider provider) {
        Singleton.INSTANCE.provider.add(provider);
    }
    
    public static void removeProvider(final Class<? extends ExtractorProvider> provider) {
        Singleton.INSTANCE.provider.removeIf(p -> p.getClass().isAssignableFrom(provider));
    }
    
    static {
        LOGGER = POILogFactory.getLogger(ExtractorFactory.class);
        threadPreferEventExtractors = ThreadLocal.withInitial(() -> Boolean.FALSE);
    }
    
    private static class Singleton
    {
        private static final ExtractorFactory INSTANCE;
        
        static {
            INSTANCE = new ExtractorFactory(null);
        }
    }
    
    private interface ProviderMethod
    {
        POITextExtractor create(final ExtractorProvider p0) throws IOException;
    }
}
