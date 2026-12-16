// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.usermodel;

import java.util.Iterator;
import java.io.FileNotFoundException;
import java.io.File;
import org.apache.poi.EmptyFileException;
import org.apache.poi.EncryptedDocumentException;
import java.io.InputStream;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import java.io.IOException;
import org.apache.poi.poifs.filesystem.FileMagic;
import java.util.function.Consumer;
import java.util.ServiceLoader;
import java.util.ArrayList;
import java.util.List;

public final class SlideShowFactory
{
    private final List<SlideShowProvider<?, ?>> provider;
    
    private SlideShowFactory() {
        this.provider = new ArrayList<SlideShowProvider<?, ?>>();
        final ClassLoader cl = SlideShowFactory.class.getClassLoader();
        ServiceLoader.load(SlideShowProvider.class, cl).forEach(this.provider::add);
    }
    
    public static SlideShow<?, ?> create(final boolean XSLF) throws IOException {
        return wp(XSLF ? FileMagic.OOXML : FileMagic.OLE2, SlideShowProvider::create);
    }
    
    public static SlideShow<?, ?> create(final POIFSFileSystem fs) throws IOException {
        return create(fs, null);
    }
    
    private static SlideShow<?, ?> create(final POIFSFileSystem fs, final String password) throws IOException {
        return create(fs.getRoot(), password);
    }
    
    public static SlideShow<?, ?> create(final DirectoryNode root) throws IOException {
        return create(root, null);
    }
    
    public static SlideShow<?, ?> create(final DirectoryNode root, final String password) throws IOException {
        if (root.hasEntry("EncryptedPackage") || root.hasEntry("Package")) {
            return wp(FileMagic.OOXML, w -> w.create(root, password));
        }
        return wp(FileMagic.OLE2, w -> w.create(root, password));
    }
    
    public static SlideShow<?, ?> create(final InputStream inp) throws IOException, EncryptedDocumentException {
        return create(inp, null);
    }
    
    public static SlideShow<?, ?> create(final InputStream inp, final String password) throws IOException, EncryptedDocumentException {
        final InputStream is = FileMagic.prepareToCheckMagic(inp);
        final byte[] emptyFileCheck = { 0 };
        is.mark(emptyFileCheck.length);
        if (is.read(emptyFileCheck) < emptyFileCheck.length) {
            throw new EmptyFileException();
        }
        is.reset();
        final FileMagic fm = FileMagic.valueOf(is);
        if (FileMagic.OOXML == fm) {
            return wp(fm, w -> w.create(is));
        }
        if (FileMagic.OLE2 != fm) {
            throw new IOException("Can't open SlideShow - unsupported file type: " + fm);
        }
        final POIFSFileSystem poifs = new POIFSFileSystem(is);
        final DirectoryNode root = poifs.getRoot();
        final boolean isOOXML = root.hasEntry("EncryptedPackage") || root.hasEntry("Package");
        return wp(isOOXML ? FileMagic.OOXML : fm, w -> w.create(poifs.getRoot(), password));
    }
    
    public static SlideShow<?, ?> create(final File file) throws IOException, EncryptedDocumentException {
        return create(file, null);
    }
    
    public static SlideShow<?, ?> create(final File file, final String password) throws IOException, EncryptedDocumentException {
        return create(file, password, false);
    }
    
    public static SlideShow<?, ?> create(final File file, final String password, final boolean readOnly) throws IOException, EncryptedDocumentException {
        if (!file.exists()) {
            throw new FileNotFoundException(file.toString());
        }
        if (file.length() == 0L) {
            throw new EmptyFileException(file);
        }
        final FileMagic fm = FileMagic.valueOf(file);
        if (fm == FileMagic.OOXML) {
            return wp(fm, w -> w.create(file, password, readOnly));
        }
        if (fm == FileMagic.OLE2) {
            boolean ooxmlEnc;
            try (final POIFSFileSystem fs = new POIFSFileSystem(file, true)) {
                final DirectoryNode root = fs.getRoot();
                ooxmlEnc = (root.hasEntry("EncryptedPackage") || root.hasEntry("Package"));
            }
            return wp(ooxmlEnc ? FileMagic.OOXML : fm, w -> w.create(file, password, readOnly));
        }
        return null;
    }
    
    private static SlideShow<?, ?> wp(final FileMagic fm, final ProviderMethod fun) throws IOException {
        for (final SlideShowProvider<?, ?> prov : Singleton.INSTANCE.provider) {
            if (prov.accepts(fm)) {
                return fun.create(prov);
            }
        }
        throw new IOException("Your InputStream was neither an OLE2 stream, nor an OOXML stream or you haven't provide the poi-ooxml*.jar in the classpath/modulepath - FileMagic: " + fm);
    }
    
    public static void addProvider(final SlideShowProvider<?, ?> provider) {
        Singleton.INSTANCE.provider.add(provider);
    }
    
    public static void removeProvider(final Class<? extends SlideShowProvider<?, ?>> provider) {
        Singleton.INSTANCE.provider.removeIf(p -> p.getClass().isAssignableFrom(provider));
    }
    
    private static class Singleton
    {
        private static final SlideShowFactory INSTANCE;
        
        static {
            INSTANCE = new SlideShowFactory(null);
        }
    }
    
    private interface ProviderMethod
    {
        SlideShow<?, ?> create(final SlideShowProvider<?, ?> p0) throws IOException;
    }
}
