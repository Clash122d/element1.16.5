// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.streaming;

import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetProtection;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.ss.usermodel.SheetConditionalFormatting;
import org.apache.poi.ss.usermodel.AutoFilter;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.xssf.usermodel.XSSFDataValidation;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellRange;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFHyperlink;
import org.apache.poi.xssf.usermodel.XSSFComment;
import org.apache.poi.ss.util.CellAddress;
import org.apache.poi.ss.util.SheetUtil;
import java.util.Set;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetFormatPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet;
import org.apache.poi.ss.util.PaneInformation;
import org.apache.poi.util.NotImplemented;
import org.apache.poi.ss.usermodel.Footer;
import org.apache.poi.ss.usermodel.Header;
import org.apache.poi.ss.usermodel.PrintSetup;
import java.util.List;
import java.util.Collection;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.CellStyle;
import java.util.Map;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.Row;
import java.util.Iterator;
import java.io.InputStream;
import org.apache.poi.util.Internal;
import java.io.IOException;
import java.util.TreeMap;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.ss.usermodel.Sheet;

public class SXSSFSheet implements Sheet
{
    final XSSFSheet _sh;
    protected final SXSSFWorkbook _workbook;
    private final TreeMap<Integer, SXSSFRow> _rows;
    protected SheetDataWriter _writer;
    private int _randomAccessWindowSize;
    protected final AutoSizeColumnTracker _autoSizeColumnTracker;
    private int outlineLevelRow;
    private int lastFlushedRowNumber;
    private boolean allFlushed;
    
    protected SXSSFSheet(final SXSSFWorkbook workbook, final XSSFSheet xSheet, final int randomAccessWindowSize) {
        this._rows = new TreeMap<Integer, SXSSFRow>();
        this._randomAccessWindowSize = 100;
        this.lastFlushedRowNumber = -1;
        this._workbook = workbook;
        this._sh = xSheet;
        this.setRandomAccessWindowSize(randomAccessWindowSize);
        this._autoSizeColumnTracker = new AutoSizeColumnTracker(this);
    }
    
    public SXSSFSheet(final SXSSFWorkbook workbook, final XSSFSheet xSheet) throws IOException {
        this._rows = new TreeMap<Integer, SXSSFRow>();
        this._randomAccessWindowSize = 100;
        this.lastFlushedRowNumber = -1;
        this._workbook = workbook;
        this._sh = xSheet;
        this._writer = workbook.createSheetDataWriter();
        this.setRandomAccessWindowSize(this._workbook.getRandomAccessWindowSize());
        this._autoSizeColumnTracker = new AutoSizeColumnTracker(this);
    }
    
    @Internal
    SheetDataWriter getSheetDataWriter() {
        return this._writer;
    }
    
    public InputStream getWorksheetXMLInputStream() throws IOException {
        this.flushRows(0);
        this._writer.close();
        return this._writer.getWorksheetXMLInputStream();
    }
    
    @Override
    public Iterator<Row> iterator() {
        return this.rowIterator();
    }
    
    @Override
    public SXSSFRow createRow(final int rownum) {
        final int maxrow = SpreadsheetVersion.EXCEL2007.getLastRowIndex();
        if (rownum < 0 || rownum > maxrow) {
            throw new IllegalArgumentException("Invalid row number (" + rownum + ") outside allowable range (0.." + maxrow + ")");
        }
        if (this._writer != null && rownum <= this._writer.getLastFlushedRow()) {
            throw new IllegalArgumentException("Attempting to write a row[" + rownum + "] in the range [0," + this._writer.getLastFlushedRow() + "] that is already written to disk.");
        }
        if (this._sh.getPhysicalNumberOfRows() > 0 && rownum <= this._sh.getLastRowNum()) {
            throw new IllegalArgumentException("Attempting to write a row[" + rownum + "] in the range [0," + this._sh.getLastRowNum() + "] that is already written to disk.");
        }
        final SXSSFRow newRow = new SXSSFRow(this);
        newRow.setRowNumWithoutUpdatingSheet(rownum);
        this._rows.put(rownum, newRow);
        this.allFlushed = false;
        if (this._randomAccessWindowSize >= 0 && this._rows.size() > this._randomAccessWindowSize) {
            try {
                this.flushRows(this._randomAccessWindowSize);
            }
            catch (final IOException ioe) {
                throw new RuntimeException(ioe);
            }
        }
        return newRow;
    }
    
    @Override
    public void removeRow(final Row row) {
        if (row.getSheet() != this) {
            throw new IllegalArgumentException("Specified row does not belong to this sheet");
        }
        final Iterator<Map.Entry<Integer, SXSSFRow>> iter = this._rows.entrySet().iterator();
        while (iter.hasNext()) {
            final Map.Entry<Integer, SXSSFRow> entry = iter.next();
            if (entry.getValue() == row) {
                iter.remove();
            }
        }
    }
    
    @Override
    public SXSSFRow getRow(final int rownum) {
        return this._rows.get(rownum);
    }
    
    @Override
    public int getPhysicalNumberOfRows() {
        return this._rows.size() + this._writer.getNumberOfFlushedRows();
    }
    
    @Override
    public int getFirstRowNum() {
        if (this._writer.getNumberOfFlushedRows() > 0) {
            return this._writer.getLowestIndexOfFlushedRows();
        }
        return (this._rows.size() == 0) ? -1 : this._rows.firstKey();
    }
    
    @Override
    public int getLastRowNum() {
        return (this._rows.size() == 0) ? -1 : this._rows.lastKey();
    }
    
    @Override
    public void setColumnHidden(final int columnIndex, final boolean hidden) {
        this._sh.setColumnHidden(columnIndex, hidden);
    }
    
    @Override
    public boolean isColumnHidden(final int columnIndex) {
        return this._sh.isColumnHidden(columnIndex);
    }
    
    @Override
    public void setColumnWidth(final int columnIndex, final int width) {
        this._sh.setColumnWidth(columnIndex, width);
    }
    
    @Override
    public int getColumnWidth(final int columnIndex) {
        return this._sh.getColumnWidth(columnIndex);
    }
    
    @Override
    public float getColumnWidthInPixels(final int columnIndex) {
        return this._sh.getColumnWidthInPixels(columnIndex);
    }
    
    @Override
    public void setDefaultColumnWidth(final int width) {
        this._sh.setDefaultColumnWidth(width);
    }
    
    @Override
    public int getDefaultColumnWidth() {
        return this._sh.getDefaultColumnWidth();
    }
    
    @Override
    public short getDefaultRowHeight() {
        return this._sh.getDefaultRowHeight();
    }
    
    @Override
    public float getDefaultRowHeightInPoints() {
        return this._sh.getDefaultRowHeightInPoints();
    }
    
    @Override
    public void setDefaultRowHeight(final short height) {
        this._sh.setDefaultRowHeight(height);
    }
    
    @Override
    public void setDefaultRowHeightInPoints(final float height) {
        this._sh.setDefaultRowHeightInPoints(height);
    }
    
    @Override
    public CellStyle getColumnStyle(final int column) {
        return this._sh.getColumnStyle(column);
    }
    
    @Override
    public int addMergedRegion(final CellRangeAddress region) {
        return this._sh.addMergedRegion(region);
    }
    
    @Override
    public int addMergedRegionUnsafe(final CellRangeAddress region) {
        return this._sh.addMergedRegionUnsafe(region);
    }
    
    @Override
    public void validateMergedRegions() {
        this._sh.validateMergedRegions();
    }
    
    @Override
    public void setVerticallyCenter(final boolean value) {
        this._sh.setVerticallyCenter(value);
    }
    
    @Override
    public void setHorizontallyCenter(final boolean value) {
        this._sh.setHorizontallyCenter(value);
    }
    
    @Override
    public boolean getHorizontallyCenter() {
        return this._sh.getHorizontallyCenter();
    }
    
    @Override
    public boolean getVerticallyCenter() {
        return this._sh.getVerticallyCenter();
    }
    
    @Override
    public void removeMergedRegion(final int index) {
        this._sh.removeMergedRegion(index);
    }
    
    @Override
    public void removeMergedRegions(final Collection<Integer> indices) {
        this._sh.removeMergedRegions(indices);
    }
    
    @Override
    public int getNumMergedRegions() {
        return this._sh.getNumMergedRegions();
    }
    
    @Override
    public CellRangeAddress getMergedRegion(final int index) {
        return this._sh.getMergedRegion(index);
    }
    
    @Override
    public List<CellRangeAddress> getMergedRegions() {
        return this._sh.getMergedRegions();
    }
    
    @Override
    public Iterator<Row> rowIterator() {
        final Iterator<Row> result = (Iterator<Row>)this._rows.values().iterator();
        return result;
    }
    
    @Override
    public void setAutobreaks(final boolean value) {
        this._sh.setAutobreaks(value);
    }
    
    @Override
    public void setDisplayGuts(final boolean value) {
        this._sh.setDisplayGuts(value);
    }
    
    @Override
    public void setDisplayZeros(final boolean value) {
        this._sh.setDisplayZeros(value);
    }
    
    @Override
    public boolean isDisplayZeros() {
        return this._sh.isDisplayZeros();
    }
    
    @Override
    public void setRightToLeft(final boolean value) {
        this._sh.setRightToLeft(value);
    }
    
    @Override
    public boolean isRightToLeft() {
        return this._sh.isRightToLeft();
    }
    
    @Override
    public void setFitToPage(final boolean value) {
        this._sh.setFitToPage(value);
    }
    
    @Override
    public void setRowSumsBelow(final boolean value) {
        this._sh.setRowSumsBelow(value);
    }
    
    @Override
    public void setRowSumsRight(final boolean value) {
        this._sh.setRowSumsRight(value);
    }
    
    @Override
    public boolean getAutobreaks() {
        return this._sh.getAutobreaks();
    }
    
    @Override
    public boolean getDisplayGuts() {
        return this._sh.getDisplayGuts();
    }
    
    @Override
    public boolean getFitToPage() {
        return this._sh.getFitToPage();
    }
    
    @Override
    public boolean getRowSumsBelow() {
        return this._sh.getRowSumsBelow();
    }
    
    @Override
    public boolean getRowSumsRight() {
        return this._sh.getRowSumsRight();
    }
    
    @Override
    public boolean isPrintGridlines() {
        return this._sh.isPrintGridlines();
    }
    
    @Override
    public void setPrintGridlines(final boolean show) {
        this._sh.setPrintGridlines(show);
    }
    
    @Override
    public boolean isPrintRowAndColumnHeadings() {
        return this._sh.isPrintRowAndColumnHeadings();
    }
    
    @Override
    public void setPrintRowAndColumnHeadings(final boolean show) {
        this._sh.setPrintRowAndColumnHeadings(show);
    }
    
    @Override
    public PrintSetup getPrintSetup() {
        return this._sh.getPrintSetup();
    }
    
    @Override
    public Header getHeader() {
        return this._sh.getHeader();
    }
    
    @Override
    public Footer getFooter() {
        return this._sh.getFooter();
    }
    
    @Override
    public void setSelected(final boolean value) {
        this._sh.setSelected(value);
    }
    
    @Override
    public double getMargin(final short margin) {
        return this._sh.getMargin(margin);
    }
    
    @Override
    public void setMargin(final short margin, final double size) {
        this._sh.setMargin(margin, size);
    }
    
    @Override
    public boolean getProtect() {
        return this._sh.getProtect();
    }
    
    @Override
    public void protectSheet(final String password) {
        this._sh.protectSheet(password);
    }
    
    @Override
    public boolean getScenarioProtect() {
        return this._sh.getScenarioProtect();
    }
    
    @Override
    public void setZoom(final int scale) {
        this._sh.setZoom(scale);
    }
    
    @Override
    public short getTopRow() {
        return this._sh.getTopRow();
    }
    
    @Override
    public short getLeftCol() {
        return this._sh.getLeftCol();
    }
    
    @Override
    public void showInPane(final int topRow, final int leftCol) {
        this._sh.showInPane(topRow, leftCol);
    }
    
    @Override
    public void setForceFormulaRecalculation(final boolean value) {
        this._sh.setForceFormulaRecalculation(value);
    }
    
    @Override
    public boolean getForceFormulaRecalculation() {
        return this._sh.getForceFormulaRecalculation();
    }
    
    @NotImplemented
    @Override
    public void shiftRows(final int startRow, final int endRow, final int n) {
        throw new RuntimeException("Not Implemented");
    }
    
    @NotImplemented
    @Override
    public void shiftRows(final int startRow, final int endRow, final int n, final boolean copyRowHeight, final boolean resetOriginalRowHeight) {
        throw new RuntimeException("Not Implemented");
    }
    
    @Override
    public void createFreezePane(final int colSplit, final int rowSplit, final int leftmostColumn, final int topRow) {
        this._sh.createFreezePane(colSplit, rowSplit, leftmostColumn, topRow);
    }
    
    @Override
    public void createFreezePane(final int colSplit, final int rowSplit) {
        this._sh.createFreezePane(colSplit, rowSplit);
    }
    
    @Override
    public void createSplitPane(final int xSplitPos, final int ySplitPos, final int leftmostColumn, final int topRow, final int activePane) {
        this._sh.createSplitPane(xSplitPos, ySplitPos, leftmostColumn, topRow, activePane);
    }
    
    @Override
    public PaneInformation getPaneInformation() {
        return this._sh.getPaneInformation();
    }
    
    @Override
    public void setDisplayGridlines(final boolean show) {
        this._sh.setDisplayGridlines(show);
    }
    
    @Override
    public boolean isDisplayGridlines() {
        return this._sh.isDisplayGridlines();
    }
    
    @Override
    public void setDisplayFormulas(final boolean show) {
        this._sh.setDisplayFormulas(show);
    }
    
    @Override
    public boolean isDisplayFormulas() {
        return this._sh.isDisplayFormulas();
    }
    
    @Override
    public void setDisplayRowColHeadings(final boolean show) {
        this._sh.setDisplayRowColHeadings(show);
    }
    
    @Override
    public boolean isDisplayRowColHeadings() {
        return this._sh.isDisplayRowColHeadings();
    }
    
    @Override
    public void setRowBreak(final int row) {
        this._sh.setRowBreak(row);
    }
    
    @Override
    public boolean isRowBroken(final int row) {
        return this._sh.isRowBroken(row);
    }
    
    @Override
    public void removeRowBreak(final int row) {
        this._sh.removeRowBreak(row);
    }
    
    @Override
    public int[] getRowBreaks() {
        return this._sh.getRowBreaks();
    }
    
    @Override
    public int[] getColumnBreaks() {
        return this._sh.getColumnBreaks();
    }
    
    @Override
    public void setColumnBreak(final int column) {
        this._sh.setColumnBreak(column);
    }
    
    @Override
    public boolean isColumnBroken(final int column) {
        return this._sh.isColumnBroken(column);
    }
    
    @Override
    public void removeColumnBreak(final int column) {
        this._sh.removeColumnBreak(column);
    }
    
    @Override
    public void setColumnGroupCollapsed(final int columnNumber, final boolean collapsed) {
        this._sh.setColumnGroupCollapsed(columnNumber, collapsed);
    }
    
    @Override
    public void groupColumn(final int fromColumn, final int toColumn) {
        this._sh.groupColumn(fromColumn, toColumn);
    }
    
    @Override
    public void ungroupColumn(final int fromColumn, final int toColumn) {
        this._sh.ungroupColumn(fromColumn, toColumn);
    }
    
    @Override
    public void groupRow(final int fromRow, final int toRow) {
        for (final SXSSFRow row : this._rows.subMap(fromRow, toRow + 1).values()) {
            final int level = row.getOutlineLevel() + 1;
            row.setOutlineLevel(level);
            if (level > this.outlineLevelRow) {
                this.outlineLevelRow = level;
            }
        }
        this.setWorksheetOutlineLevelRow();
    }
    
    public void setRowOutlineLevel(final int rownum, final int level) {
        final SXSSFRow row = this._rows.get(rownum);
        row.setOutlineLevel(level);
        if (level > 0 && level > this.outlineLevelRow) {
            this.outlineLevelRow = level;
            this.setWorksheetOutlineLevelRow();
        }
    }
    
    private void setWorksheetOutlineLevelRow() {
        final CTWorksheet ct = this._sh.getCTWorksheet();
        final CTSheetFormatPr pr = ct.isSetSheetFormatPr() ? ct.getSheetFormatPr() : ct.addNewSheetFormatPr();
        if (this.outlineLevelRow > 0) {
            pr.setOutlineLevelRow((short)this.outlineLevelRow);
        }
    }
    
    @Override
    public void ungroupRow(final int fromRow, final int toRow) {
        this._sh.ungroupRow(fromRow, toRow);
    }
    
    @Override
    public void setRowGroupCollapsed(final int row, final boolean collapse) {
        if (collapse) {
            this.collapseRow(row);
            return;
        }
        throw new RuntimeException("Unable to expand row: Not Implemented");
    }
    
    private void collapseRow(final int rowIndex) {
        final SXSSFRow row = this.getRow(rowIndex);
        if (row == null) {
            throw new IllegalArgumentException("Invalid row number(" + rowIndex + "). Row does not exist.");
        }
        final int startRow = this.findStartOfRowOutlineGroup(rowIndex);
        final int lastRow = this.writeHidden(row, startRow);
        final SXSSFRow lastRowObj = this.getRow(lastRow);
        if (lastRowObj != null) {
            lastRowObj.setCollapsed(true);
        }
        else {
            final SXSSFRow newRow = this.createRow(lastRow);
            newRow.setCollapsed(true);
        }
    }
    
    private int findStartOfRowOutlineGroup(final int rowIndex) {
        final Row row = this.getRow(rowIndex);
        final int level = row.getOutlineLevel();
        if (level == 0) {
            throw new IllegalArgumentException("Outline level is zero for the row (" + rowIndex + ").");
        }
        int currentRow;
        for (currentRow = rowIndex; this.getRow(currentRow) != null; --currentRow) {
            if (this.getRow(currentRow).getOutlineLevel() < level) {
                return currentRow + 1;
            }
        }
        return currentRow + 1;
    }
    
    private int writeHidden(final SXSSFRow xRow, int rowIndex) {
        final int level = xRow.getOutlineLevel();
        for (SXSSFRow currRow = this.getRow(rowIndex); currRow != null && currRow.getOutlineLevel() >= level; currRow = this.getRow(rowIndex)) {
            currRow.setHidden(true);
            ++rowIndex;
        }
        return rowIndex;
    }
    
    @Override
    public void setDefaultColumnStyle(final int column, final CellStyle style) {
        this._sh.setDefaultColumnStyle(column, style);
    }
    
    public void trackColumnForAutoSizing(final int column) {
        this._autoSizeColumnTracker.trackColumn(column);
    }
    
    public void trackColumnsForAutoSizing(final Collection<Integer> columns) {
        this._autoSizeColumnTracker.trackColumns(columns);
    }
    
    public void trackAllColumnsForAutoSizing() {
        this._autoSizeColumnTracker.trackAllColumns();
    }
    
    public boolean untrackColumnForAutoSizing(final int column) {
        return this._autoSizeColumnTracker.untrackColumn(column);
    }
    
    public boolean untrackColumnsForAutoSizing(final Collection<Integer> columns) {
        return this._autoSizeColumnTracker.untrackColumns(columns);
    }
    
    public void untrackAllColumnsForAutoSizing() {
        this._autoSizeColumnTracker.untrackAllColumns();
    }
    
    public boolean isColumnTrackedForAutoSizing(final int column) {
        return this._autoSizeColumnTracker.isColumnTracked(column);
    }
    
    public Set<Integer> getTrackedColumnsForAutoSizing() {
        return this._autoSizeColumnTracker.getTrackedColumns();
    }
    
    @Override
    public void autoSizeColumn(final int column) {
        this.autoSizeColumn(column, false);
    }
    
    @Override
    public void autoSizeColumn(final int column, final boolean useMergedCells) {
        int flushedWidth;
        try {
            flushedWidth = this._autoSizeColumnTracker.getBestFitColumnWidth(column, useMergedCells);
        }
        catch (final IllegalStateException e) {
            throw new IllegalStateException("Could not auto-size column. Make sure the column was tracked prior to auto-sizing the column.", e);
        }
        final int activeWidth = (int)(256.0 * SheetUtil.getColumnWidth(this, column, useMergedCells));
        final int bestFitWidth = Math.max(flushedWidth, activeWidth);
        if (bestFitWidth > 0) {
            final int maxColumnWidth = 65280;
            final int width = Math.min(bestFitWidth, 65280);
            this.setColumnWidth(column, width);
        }
    }
    
    @Override
    public XSSFComment getCellComment(final CellAddress ref) {
        return this._sh.getCellComment(ref);
    }
    
    @Override
    public Map<CellAddress, XSSFComment> getCellComments() {
        return this._sh.getCellComments();
    }
    
    @Override
    public XSSFHyperlink getHyperlink(final int row, final int column) {
        return this._sh.getHyperlink(row, column);
    }
    
    @Override
    public XSSFHyperlink getHyperlink(final CellAddress addr) {
        return this._sh.getHyperlink(addr);
    }
    
    @Override
    public List<XSSFHyperlink> getHyperlinkList() {
        return this._sh.getHyperlinkList();
    }
    
    @Override
    public XSSFDrawing getDrawingPatriarch() {
        return this._sh.getDrawingPatriarch();
    }
    
    @Override
    public SXSSFDrawing createDrawingPatriarch() {
        return new SXSSFDrawing(this.getWorkbook(), this._sh.createDrawingPatriarch());
    }
    
    @Override
    public SXSSFWorkbook getWorkbook() {
        return this._workbook;
    }
    
    @Override
    public String getSheetName() {
        return this._sh.getSheetName();
    }
    
    @Override
    public boolean isSelected() {
        return this._sh.isSelected();
    }
    
    @Override
    public CellRange<? extends Cell> setArrayFormula(final String formula, final CellRangeAddress range) {
        throw new RuntimeException("Not Implemented");
    }
    
    @Override
    public CellRange<? extends Cell> removeArrayFormula(final Cell cell) {
        throw new RuntimeException("Not Implemented");
    }
    
    @Override
    public DataValidationHelper getDataValidationHelper() {
        return this._sh.getDataValidationHelper();
    }
    
    @Override
    public List<XSSFDataValidation> getDataValidations() {
        return this._sh.getDataValidations();
    }
    
    @Override
    public void addValidationData(final DataValidation dataValidation) {
        this._sh.addValidationData(dataValidation);
    }
    
    @Override
    public AutoFilter setAutoFilter(final CellRangeAddress range) {
        return this._sh.setAutoFilter(range);
    }
    
    @Override
    public SheetConditionalFormatting getSheetConditionalFormatting() {
        return this._sh.getSheetConditionalFormatting();
    }
    
    @Override
    public CellRangeAddress getRepeatingRows() {
        return this._sh.getRepeatingRows();
    }
    
    @Override
    public CellRangeAddress getRepeatingColumns() {
        return this._sh.getRepeatingColumns();
    }
    
    @Override
    public void setRepeatingRows(final CellRangeAddress rowRangeRef) {
        this._sh.setRepeatingRows(rowRangeRef);
    }
    
    @Override
    public void setRepeatingColumns(final CellRangeAddress columnRangeRef) {
        this._sh.setRepeatingColumns(columnRangeRef);
    }
    
    public void setRandomAccessWindowSize(final int value) {
        if (value == 0 || value < -1) {
            throw new IllegalArgumentException("RandomAccessWindowSize must be either -1 or a positive integer");
        }
        this._randomAccessWindowSize = value;
    }
    
    public boolean areAllRowsFlushed() {
        return this.allFlushed;
    }
    
    public int getLastFlushedRowNum() {
        return this.lastFlushedRowNumber;
    }
    
    public void flushRows(final int remaining) throws IOException {
        while (this._rows.size() > remaining) {
            this.flushOneRow();
        }
        if (remaining == 0) {
            this.allFlushed = true;
        }
    }
    
    public void flushRows() throws IOException {
        this.flushRows(0);
    }
    
    private void flushOneRow() throws IOException {
        final Integer firstRowNum = this._rows.firstKey();
        if (firstRowNum != null) {
            final int rowIndex = firstRowNum;
            final SXSSFRow row = this._rows.get(firstRowNum);
            this._autoSizeColumnTracker.updateColumnWidths(row);
            if (this._writer != null) {
                this._writer.writeRow(rowIndex, row);
            }
            this._rows.remove(firstRowNum);
            this.lastFlushedRowNumber = rowIndex;
        }
    }
    
    public void changeRowNum(final SXSSFRow row, final int newRowNum) {
        this.removeRow(row);
        row.setRowNumWithoutUpdatingSheet(newRowNum);
        this._rows.put(newRowNum, row);
    }
    
    public int getRowNum(final SXSSFRow row) {
        return row.getRowNum();
    }
    
    boolean dispose() throws IOException {
        boolean ret;
        try {
            if (!this.allFlushed) {
                this.flushRows();
            }
        }
        finally {
            ret = (this._writer == null || this._writer.dispose());
        }
        return ret;
    }
    
    @Override
    public int getColumnOutlineLevel(final int columnIndex) {
        return this._sh.getColumnOutlineLevel(columnIndex);
    }
    
    @Override
    public CellAddress getActiveCell() {
        return this._sh.getActiveCell();
    }
    
    @Override
    public void setActiveCell(final CellAddress address) {
        this._sh.setActiveCell(address);
    }
    
    public XSSFColor getTabColor() {
        return this._sh.getTabColor();
    }
    
    public void setTabColor(final XSSFColor color) {
        this._sh.setTabColor(color);
    }
    
    public void enableLocking() {
        this.safeGetProtectionField().setSheet(true);
    }
    
    public void disableLocking() {
        this.safeGetProtectionField().setSheet(false);
    }
    
    public void lockAutoFilter(final boolean enabled) {
        this.safeGetProtectionField().setAutoFilter(enabled);
    }
    
    public void lockDeleteColumns(final boolean enabled) {
        this.safeGetProtectionField().setDeleteColumns(enabled);
    }
    
    public void lockDeleteRows(final boolean enabled) {
        this.safeGetProtectionField().setDeleteRows(enabled);
    }
    
    public void lockFormatCells(final boolean enabled) {
        this.safeGetProtectionField().setFormatCells(enabled);
    }
    
    public void lockFormatColumns(final boolean enabled) {
        this.safeGetProtectionField().setFormatColumns(enabled);
    }
    
    public void lockFormatRows(final boolean enabled) {
        this.safeGetProtectionField().setFormatRows(enabled);
    }
    
    public void lockInsertColumns(final boolean enabled) {
        this.safeGetProtectionField().setInsertColumns(enabled);
    }
    
    public void lockInsertHyperlinks(final boolean enabled) {
        this.safeGetProtectionField().setInsertHyperlinks(enabled);
    }
    
    public void lockInsertRows(final boolean enabled) {
        this.safeGetProtectionField().setInsertRows(enabled);
    }
    
    public void lockPivotTables(final boolean enabled) {
        this.safeGetProtectionField().setPivotTables(enabled);
    }
    
    public void lockSort(final boolean enabled) {
        this.safeGetProtectionField().setSort(enabled);
    }
    
    public void lockObjects(final boolean enabled) {
        this.safeGetProtectionField().setObjects(enabled);
    }
    
    public void lockScenarios(final boolean enabled) {
        this.safeGetProtectionField().setScenarios(enabled);
    }
    
    public void lockSelectLockedCells(final boolean enabled) {
        this.safeGetProtectionField().setSelectLockedCells(enabled);
    }
    
    public void lockSelectUnlockedCells(final boolean enabled) {
        this.safeGetProtectionField().setSelectUnlockedCells(enabled);
    }
    
    private CTSheetProtection safeGetProtectionField() {
        final CTWorksheet ct = this._sh.getCTWorksheet();
        if (!this.isSheetProtectionEnabled()) {
            return ct.addNewSheetProtection();
        }
        return ct.getSheetProtection();
    }
    
    boolean isSheetProtectionEnabled() {
        final CTWorksheet ct = this._sh.getCTWorksheet();
        return ct.isSetSheetProtection();
    }
    
    public void setTabColor(final int colorIndex) {
        final CTWorksheet ct = this._sh.getCTWorksheet();
        CTSheetPr pr = ct.getSheetPr();
        if (pr == null) {
            pr = ct.addNewSheetPr();
        }
        final CTColor color = CTColor.Factory.newInstance();
        color.setIndexed(colorIndex);
        pr.setTabColor(color);
    }
    
    @NotImplemented
    @Override
    public void shiftColumns(final int startColumn, final int endColumn, final int n) {
        throw new UnsupportedOperationException("Not Implemented");
    }
}
