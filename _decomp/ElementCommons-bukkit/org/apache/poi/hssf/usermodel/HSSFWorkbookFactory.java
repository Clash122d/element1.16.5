// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.usermodel;

import java.io.File;
import org.apache.poi.ss.usermodel.Workbook;
import java.io.InputStream;
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import java.io.IOException;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.poifs.filesystem.FileMagic;
import org.apache.poi.util.Internal;
import org.apache.poi.ss.usermodel.WorkbookProvider;

@Internal
public class HSSFWorkbookFactory implements WorkbookProvider
{
    @Override
    public boolean accepts(final FileMagic fm) {
        return FileMagic.OLE2 == fm;
    }
    
    @Override
    public HSSFWorkbook create() {
        return new HSSFWorkbook();
    }
    
    public static HSSFWorkbook createWorkbook(final POIFSFileSystem fs) throws IOException {
        return new HSSFWorkbook(fs);
    }
    
    @Override
    public HSSFWorkbook create(final DirectoryNode root, final String password) throws IOException {
        boolean passwordSet = false;
        if (password != null) {
            Biff8EncryptionKey.setCurrentUserPassword(password);
            passwordSet = true;
        }
        try {
            return new HSSFWorkbook(root, true);
        }
        finally {
            if (passwordSet) {
                Biff8EncryptionKey.setCurrentUserPassword(null);
            }
        }
    }
    
    @Override
    public Workbook create(final InputStream inp) throws IOException {
        return this.create(inp, null);
    }
    
    @Override
    public Workbook create(final InputStream inp, final String password) throws IOException {
        final POIFSFileSystem fs = new POIFSFileSystem(inp);
        return this.create(fs.getRoot(), password);
    }
    
    @Override
    public Workbook create(final File file, final String password, final boolean readOnly) throws IOException {
        boolean passwordSet = false;
        if (password != null) {
            Biff8EncryptionKey.setCurrentUserPassword(password);
            passwordSet = true;
        }
        try {
            final POIFSFileSystem fs = new POIFSFileSystem(file, readOnly);
            try {
                return new HSSFWorkbook(fs, true);
            }
            catch (final RuntimeException e) {
                fs.close();
                throw e;
            }
        }
        finally {
            if (passwordSet) {
                Biff8EncryptionKey.setCurrentUserPassword(null);
            }
        }
    }
}
