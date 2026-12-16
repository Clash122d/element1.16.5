// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.usermodel;

import org.apache.poi.sl.usermodel.SlideShow;
import org.apache.poi.openxml4j.opc.PackageAccess;
import java.io.File;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.poifs.filesystem.DocumentFactoryHelper;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.FileMagic;
import org.apache.poi.util.Internal;
import org.apache.poi.sl.usermodel.SlideShowProvider;

@Internal
public class XSLFSlideShowFactory implements SlideShowProvider<XSLFShape, XSLFTextParagraph>
{
    @Override
    public boolean accepts(final FileMagic fm) {
        return fm == FileMagic.OOXML;
    }
    
    @Override
    public XMLSlideShow create() {
        return new XMLSlideShow();
    }
    
    @Override
    public XMLSlideShow create(final DirectoryNode root, final String password) throws IOException {
        try (final InputStream stream = DocumentFactoryHelper.getDecryptedStream(root, password)) {
            return this.create(stream);
        }
        finally {
            root.getFileSystem().close();
        }
    }
    
    @Override
    public XMLSlideShow create(final InputStream inp, final String password) throws IOException {
        final InputStream bufInp = FileMagic.prepareToCheckMagic(inp);
        final FileMagic fm = FileMagic.valueOf(bufInp);
        if (fm == FileMagic.OLE2) {
            try (final POIFSFileSystem poifs = new POIFSFileSystem(bufInp);
                 final InputStream stream = DocumentFactoryHelper.getDecryptedStream(poifs.getRoot(), password)) {
                return this.create(stream);
            }
        }
        if (fm == FileMagic.OOXML) {
            return this.create(bufInp);
        }
        return null;
    }
    
    @Override
    public XMLSlideShow create(final InputStream stream) throws IOException {
        try {
            final OPCPackage pkg = OPCPackage.open(stream);
            return createSlideShow(pkg);
        }
        catch (final InvalidFormatException e) {
            throw new IOException(e);
        }
    }
    
    public static XMLSlideShow createSlideShow(final OPCPackage pkg) throws IOException {
        try {
            return new XMLSlideShow(pkg);
        }
        catch (final RuntimeException ioe) {
            pkg.revert();
            throw ioe;
        }
    }
    
    @Override
    public XMLSlideShow create(final File file, final String password, final boolean readOnly) throws IOException {
        final FileMagic fm = FileMagic.valueOf(file);
        if (fm == FileMagic.OLE2) {
            try (final POIFSFileSystem poifs = new POIFSFileSystem(file, true);
                 final InputStream stream = DocumentFactoryHelper.getDecryptedStream(poifs.getRoot(), password)) {
                return this.create(stream);
            }
        }
        try {
            final OPCPackage pkg = OPCPackage.open(file, readOnly ? PackageAccess.READ : PackageAccess.READ_WRITE);
            return createSlideShow(pkg);
        }
        catch (final InvalidFormatException e) {
            throw new IOException(e);
        }
    }
}
