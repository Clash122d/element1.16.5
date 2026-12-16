// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.streaming;

import org.apache.poi.util.POILogFactory;
import org.apache.poi.ss.usermodel.Sheet;
import java.util.Iterator;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import java.io.OutputStream;
import org.apache.poi.util.NotImplemented;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.util.POILogger;

public class DeferredSXSSFWorkbook extends SXSSFWorkbook
{
    private static final POILogger logger;
    
    public DeferredSXSSFWorkbook() {
        this(null);
    }
    
    public DeferredSXSSFWorkbook(final int rowAccessWindowSize) {
        this(null, rowAccessWindowSize);
    }
    
    public DeferredSXSSFWorkbook(final XSSFWorkbook workbook) {
        this(workbook, 100);
    }
    
    public DeferredSXSSFWorkbook(final XSSFWorkbook workbook, final int rowAccessWindowSize) {
        super(workbook, rowAccessWindowSize, false, false);
    }
    
    @NotImplemented
    @Override
    protected SheetDataWriter createSheetDataWriter() throws IOException {
        throw new RuntimeException("Not supported by DeferredSXSSFWorkbook");
    }
    
    protected StreamingSheetWriter createSheetDataWriter(final OutputStream out) throws IOException {
        return new StreamingSheetWriter(out);
    }
    
    @Override
    protected ISheetInjector createSheetInjector(final SXSSFSheet sxSheet) throws IOException {
        final DeferredSXSSFSheet ssxSheet = (DeferredSXSSFSheet)sxSheet;
        return output -> ssxSheet.writeRows(output);
    }
    
    @Override
    SXSSFSheet createAndRegisterSXSSFSheet(final XSSFSheet xSheet) {
        DeferredSXSSFSheet sxSheet;
        try {
            sxSheet = new DeferredSXSSFSheet(this, xSheet);
        }
        catch (final IOException ioe) {
            throw new RuntimeException(ioe);
        }
        this.registerSheetMapping(sxSheet, xSheet);
        return sxSheet;
    }
    
    @Override
    public DeferredSXSSFSheet createSheet() {
        return (DeferredSXSSFSheet)super.createSheet();
    }
    
    @Override
    public DeferredSXSSFSheet createSheet(final String sheetname) {
        return (DeferredSXSSFSheet)super.createSheet(sheetname);
    }
    
    @Override
    public Iterator<Sheet> sheetIterator() {
        return new SheetIterator<Sheet>();
    }
    
    public DeferredSXSSFSheet getStreamingSheetAt(final int index) {
        final XSSFSheet xSheet = this._wb.getSheetAt(index);
        final SXSSFSheet sxSheet = this.getSXSSFSheet(xSheet);
        if (sxSheet == null && xSheet != null) {
            return (DeferredSXSSFSheet)this.createAndRegisterSXSSFSheet(xSheet);
        }
        return (DeferredSXSSFSheet)sxSheet;
    }
    
    public XSSFSheet getXSSFSheet(final String name) {
        return this._wb.getSheet(name);
    }
    
    public DeferredSXSSFSheet getStreamingSheet(final String name) {
        final XSSFSheet xSheet = this._wb.getSheet(name);
        final DeferredSXSSFSheet sxSheet = (DeferredSXSSFSheet)this.getSXSSFSheet(xSheet);
        if (sxSheet == null && xSheet != null) {
            return (DeferredSXSSFSheet)this.createAndRegisterSXSSFSheet(xSheet);
        }
        return sxSheet;
    }
    
    @Override
    public void removeSheetAt(final int index) {
        final XSSFSheet xSheet = this._wb.getSheetAt(index);
        final SXSSFSheet sxSheet = this.getSXSSFSheet(xSheet);
        this._wb.removeSheetAt(index);
        if (sxSheet != null) {
            this.deregisterSheetMapping(xSheet);
            try {
                sxSheet.dispose();
            }
            catch (final IOException e) {
                DeferredSXSSFWorkbook.logger.log(5, e);
            }
        }
    }
    
    static {
        logger = POILogFactory.getLogger(DeferredSXSSFWorkbook.class);
    }
}
