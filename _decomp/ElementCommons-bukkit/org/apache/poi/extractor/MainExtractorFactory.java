// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.extractor;

import org.apache.poi.hssf.extractor.OldExcelExtractor;
import org.apache.poi.hssf.extractor.ExcelExtractor;
import org.apache.poi.hssf.extractor.EventBasedExcelExtractor;
import org.apache.poi.hssf.model.InternalWorkbook;
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import java.io.InputStream;
import java.io.IOException;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import java.io.File;
import org.apache.poi.poifs.filesystem.FileMagic;

public class MainExtractorFactory implements ExtractorProvider
{
    @Override
    public boolean accepts(final FileMagic fm) {
        return FileMagic.OLE2 == fm;
    }
    
    @Override
    public POITextExtractor create(final File file, final String password) throws IOException {
        return this.create(new POIFSFileSystem(file, true).getRoot(), password);
    }
    
    @Override
    public POITextExtractor create(final InputStream inputStream, final String password) throws IOException {
        return this.create(new POIFSFileSystem(inputStream).getRoot(), password);
    }
    
    @Override
    public POITextExtractor create(final DirectoryNode poifsDir, final String password) throws IOException {
        final String oldPW = Biff8EncryptionKey.getCurrentUserPassword();
        try {
            Biff8EncryptionKey.setCurrentUserPassword(password);
            for (final String workbookName : InternalWorkbook.WORKBOOK_DIR_ENTRY_NAMES) {
                if (poifsDir.hasEntry(workbookName)) {
                    return ExtractorFactory.getPreferEventExtractor() ? new EventBasedExcelExtractor(poifsDir) : new ExcelExtractor(poifsDir);
                }
            }
            if (poifsDir.hasEntry("Book")) {
                return new OldExcelExtractor(poifsDir);
            }
        }
        finally {
            Biff8EncryptionKey.setCurrentUserPassword(oldPW);
        }
        return null;
    }
}
