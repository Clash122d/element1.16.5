// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPageOrder;
import org.apache.poi.ss.usermodel.PrintCellComments;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STOrientation;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellComments;
import org.apache.poi.ss.usermodel.PrintOrientation;
import org.apache.poi.ss.usermodel.PageOrder;
import org.apache.poi.ooxml.POIXMLException;
import org.apache.poi.ss.usermodel.PaperSize;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageMargins;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageSetup;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet;
import org.apache.poi.ss.usermodel.PrintSetup;

public class XSSFPrintSetup implements PrintSetup
{
    private CTWorksheet ctWorksheet;
    private CTPageSetup pageSetup;
    private CTPageMargins pageMargins;
    
    protected XSSFPrintSetup(final CTWorksheet worksheet) {
        this.ctWorksheet = worksheet;
        if (this.ctWorksheet.isSetPageSetup()) {
            this.pageSetup = this.ctWorksheet.getPageSetup();
        }
        else {
            this.pageSetup = this.ctWorksheet.addNewPageSetup();
        }
        if (this.ctWorksheet.isSetPageMargins()) {
            this.pageMargins = this.ctWorksheet.getPageMargins();
        }
        else {
            this.pageMargins = this.ctWorksheet.addNewPageMargins();
        }
    }
    
    @Override
    public void setPaperSize(final short size) {
        this.pageSetup.setPaperSize(size);
    }
    
    public void setPaperSize(final PaperSize size) {
        this.setPaperSize((short)(size.ordinal() + 1));
    }
    
    @Override
    public void setScale(final short scale) {
        if (scale < 10 || scale > 400) {
            throw new POIXMLException("Scale value not accepted: you must choose a value between 10 and 400.");
        }
        this.pageSetup.setScale(scale);
    }
    
    @Override
    public void setPageStart(final short start) {
        this.pageSetup.setFirstPageNumber(start);
    }
    
    @Override
    public void setFitWidth(final short width) {
        this.pageSetup.setFitToWidth(width);
    }
    
    @Override
    public void setFitHeight(final short height) {
        this.pageSetup.setFitToHeight(height);
    }
    
    @Override
    public void setLeftToRight(final boolean leftToRight) {
        if (leftToRight) {
            this.setPageOrder(PageOrder.OVER_THEN_DOWN);
        }
        else {
            this.setPageOrder(PageOrder.DOWN_THEN_OVER);
        }
    }
    
    @Override
    public void setLandscape(final boolean ls) {
        if (ls) {
            this.setOrientation(PrintOrientation.LANDSCAPE);
        }
        else {
            this.setOrientation(PrintOrientation.PORTRAIT);
        }
    }
    
    @Override
    public void setValidSettings(final boolean valid) {
        this.pageSetup.setUsePrinterDefaults(valid);
    }
    
    @Override
    public void setNoColor(final boolean mono) {
        this.pageSetup.setBlackAndWhite(mono);
    }
    
    @Override
    public void setDraft(final boolean d) {
        this.pageSetup.setDraft(d);
    }
    
    @Override
    public void setNotes(final boolean printNotes) {
        if (printNotes) {
            this.pageSetup.setCellComments(STCellComments.AS_DISPLAYED);
        }
    }
    
    @Override
    public void setNoOrientation(final boolean orientation) {
        if (orientation) {
            this.setOrientation(PrintOrientation.DEFAULT);
        }
    }
    
    @Override
    public void setUsePage(final boolean page) {
        this.pageSetup.setUseFirstPageNumber(page);
    }
    
    @Override
    public void setHResolution(final short resolution) {
        this.pageSetup.setHorizontalDpi(resolution);
    }
    
    @Override
    public void setVResolution(final short resolution) {
        this.pageSetup.setVerticalDpi(resolution);
    }
    
    @Override
    public void setHeaderMargin(final double headerMargin) {
        this.pageMargins.setHeader(headerMargin);
    }
    
    @Override
    public void setFooterMargin(final double footerMargin) {
        this.pageMargins.setFooter(footerMargin);
    }
    
    @Override
    public void setCopies(final short copies) {
        this.pageSetup.setCopies(copies);
    }
    
    public void setOrientation(final PrintOrientation orientation) {
        final STOrientation.Enum v = STOrientation.Enum.forInt(orientation.getValue());
        this.pageSetup.setOrientation(v);
    }
    
    public PrintOrientation getOrientation() {
        final STOrientation.Enum val = this.pageSetup.getOrientation();
        return (val == null) ? PrintOrientation.DEFAULT : PrintOrientation.valueOf(val.intValue());
    }
    
    public PrintCellComments getCellComment() {
        final STCellComments.Enum val = this.pageSetup.getCellComments();
        return (val == null) ? PrintCellComments.NONE : PrintCellComments.valueOf(val.intValue());
    }
    
    public void setPageOrder(final PageOrder pageOrder) {
        final STPageOrder.Enum v = STPageOrder.Enum.forInt(pageOrder.getValue());
        this.pageSetup.setPageOrder(v);
    }
    
    public PageOrder getPageOrder() {
        return (this.pageSetup.getPageOrder() == null) ? null : PageOrder.valueOf(this.pageSetup.getPageOrder().intValue());
    }
    
    @Override
    public short getPaperSize() {
        return (short)this.pageSetup.getPaperSize();
    }
    
    public PaperSize getPaperSizeEnum() {
        return PaperSize.values()[this.getPaperSize() - 1];
    }
    
    @Override
    public short getScale() {
        return (short)this.pageSetup.getScale();
    }
    
    @Override
    public short getPageStart() {
        return (short)this.pageSetup.getFirstPageNumber();
    }
    
    @Override
    public short getFitWidth() {
        return (short)this.pageSetup.getFitToWidth();
    }
    
    @Override
    public short getFitHeight() {
        return (short)this.pageSetup.getFitToHeight();
    }
    
    @Override
    public boolean getLeftToRight() {
        return this.getPageOrder() == PageOrder.OVER_THEN_DOWN;
    }
    
    @Override
    public boolean getLandscape() {
        return this.getOrientation() == PrintOrientation.LANDSCAPE;
    }
    
    @Override
    public boolean getValidSettings() {
        return this.pageSetup.getUsePrinterDefaults();
    }
    
    @Override
    public boolean getNoColor() {
        return this.pageSetup.getBlackAndWhite();
    }
    
    @Override
    public boolean getDraft() {
        return this.pageSetup.getDraft();
    }
    
    @Override
    public boolean getNotes() {
        return this.getCellComment() == PrintCellComments.AS_DISPLAYED;
    }
    
    @Override
    public boolean getNoOrientation() {
        return this.getOrientation() == PrintOrientation.DEFAULT;
    }
    
    @Override
    public boolean getUsePage() {
        return this.pageSetup.getUseFirstPageNumber();
    }
    
    @Override
    public short getHResolution() {
        return (short)this.pageSetup.getHorizontalDpi();
    }
    
    @Override
    public short getVResolution() {
        return (short)this.pageSetup.getVerticalDpi();
    }
    
    @Override
    public double getHeaderMargin() {
        return this.pageMargins.getHeader();
    }
    
    @Override
    public double getFooterMargin() {
        return this.pageMargins.getFooter();
    }
    
    @Override
    public short getCopies() {
        return (short)this.pageSetup.getCopies();
    }
    
    public void setTopMargin(final double topMargin) {
        this.pageMargins.setTop(topMargin);
    }
    
    public double getTopMargin() {
        return this.pageMargins.getTop();
    }
    
    public void setBottomMargin(final double bottomMargin) {
        this.pageMargins.setBottom(bottomMargin);
    }
    
    public double getBottomMargin() {
        return this.pageMargins.getBottom();
    }
    
    public void setLeftMargin(final double leftMargin) {
        this.pageMargins.setLeft(leftMargin);
    }
    
    public double getLeftMargin() {
        return this.pageMargins.getLeft();
    }
    
    public void setRightMargin(final double rightMargin) {
        this.pageMargins.setRight(rightMargin);
    }
    
    public double getRightMargin() {
        return this.pageMargins.getRight();
    }
}
