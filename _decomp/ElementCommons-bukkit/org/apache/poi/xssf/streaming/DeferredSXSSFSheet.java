// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.streaming;

import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class DeferredSXSSFSheet extends SXSSFSheet
{
    private RowGeneratorFunction rowGenerator;
    
    public DeferredSXSSFSheet(final DeferredSXSSFWorkbook workbook, final XSSFSheet xSheet) throws IOException {
        super(workbook, xSheet, workbook.getRandomAccessWindowSize());
    }
    
    @Override
    public InputStream getWorksheetXMLInputStream() throws IOException {
        throw new RuntimeException("Not supported by DeferredSXSSFSheet");
    }
    
    public void setRowGenerator(final RowGeneratorFunction rowGenerator) {
        this.rowGenerator = rowGenerator;
    }
    
    public void writeRows(final OutputStream out) throws IOException {
        this._writer = ((DeferredSXSSFWorkbook)this._workbook).createSheetDataWriter(out);
        try {
            if (this.rowGenerator != null) {
                this.rowGenerator.generateRows(this);
            }
        }
        catch (final Exception e) {
            throw new IOException("Error generating Excel rows", e);
        }
        finally {
            this.flushRows(0);
            this._writer.close();
            out.flush();
        }
    }
}
