// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import org.apache.poi.openxml4j.opc.PackageAccess;
import java.io.File;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Workbook;
import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.poifs.filesystem.DocumentFactoryHelper;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.FileMagic;
import org.apache.poi.util.Internal;
import org.apache.poi.ss.usermodel.WorkbookProvider;

@Internal
public class XSSFWorkbookFactory implements WorkbookProvider
{
    @Override
    public boolean accepts(final FileMagic fm) {
        return fm == FileMagic.OOXML;
    }
    
    @Override
    public XSSFWorkbook create() {
        return new XSSFWorkbook();
    }
    
    @Override
    public XSSFWorkbook create(final DirectoryNode root, final String password) throws IOException {
        try (final InputStream stream = DocumentFactoryHelper.getDecryptedStream(root, password)) {
            return this.create(stream);
        }
    }
    
    @Override
    public Workbook create(final InputStream inp, final String password) throws IOException {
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
    public XSSFWorkbook create(final InputStream stream) throws IOException {
        try {
            final OPCPackage pkg = OPCPackage.open(stream);
            return createWorkbook(pkg);
        }
        catch (final InvalidFormatException e) {
            throw new IOException(e);
        }
    }
    
    public static XSSFWorkbook createWorkbook(final OPCPackage pkg) throws IOException {
        try {
            return new XSSFWorkbook(pkg);
        }
        catch (final RuntimeException ioe) {
            pkg.revert();
            throw ioe;
        }
    }
    
    @Override
    public XSSFWorkbook create(final File file, final String password, final boolean readOnly) throws IOException {
        final FileMagic fm = FileMagic.valueOf(file);
        if (fm == FileMagic.OLE2) {
            try (final POIFSFileSystem poifs = new POIFSFileSystem(file, true);
                 final InputStream stream = DocumentFactoryHelper.getDecryptedStream(poifs.getRoot(), password)) {
                return this.create(stream);
            }
        }
        try {
            final OPCPackage pkg = OPCPackage.open(file, readOnly ? PackageAccess.READ : PackageAccess.READ_WRITE);
            return createWorkbook(pkg);
        }
        catch (final InvalidFormatException e) {
            throw new IOException(e);
        }
    }
}
