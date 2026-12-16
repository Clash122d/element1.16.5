// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.printing;

import java.awt.print.Printable;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import java.awt.print.Paper;
import java.awt.print.PageFormat;
import java.awt.RenderingHints;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.awt.print.Book;

public final class PDFPageable extends Book
{
    private final PDDocument document;
    private final boolean showPageBorder;
    private final float dpi;
    private final Orientation orientation;
    private boolean subsamplingAllowed;
    private RenderingHints renderingHints;
    
    public PDFPageable(final PDDocument document) {
        this(document, Orientation.AUTO, false, 0.0f);
    }
    
    public PDFPageable(final PDDocument document, final Orientation orientation) {
        this(document, orientation, false, 0.0f);
    }
    
    public PDFPageable(final PDDocument document, final Orientation orientation, final boolean showPageBorder) {
        this(document, orientation, showPageBorder, 0.0f);
    }
    
    public PDFPageable(final PDDocument document, final Orientation orientation, final boolean showPageBorder, final float dpi) {
        this.subsamplingAllowed = false;
        this.renderingHints = null;
        this.document = document;
        this.orientation = orientation;
        this.showPageBorder = showPageBorder;
        this.dpi = dpi;
    }
    
    public RenderingHints getRenderingHints() {
        return this.renderingHints;
    }
    
    public void setRenderingHints(final RenderingHints renderingHints) {
        this.renderingHints = renderingHints;
    }
    
    public boolean isSubsamplingAllowed() {
        return this.subsamplingAllowed;
    }
    
    public void setSubsamplingAllowed(final boolean subsamplingAllowed) {
        this.subsamplingAllowed = subsamplingAllowed;
    }
    
    @Override
    public int getNumberOfPages() {
        return this.document.getNumberOfPages();
    }
    
    @Override
    public PageFormat getPageFormat(final int pageIndex) {
        final PDPage page = this.document.getPage(pageIndex);
        final PDRectangle mediaBox = PDFPrintable.getRotatedMediaBox(page);
        final PDRectangle cropBox = PDFPrintable.getRotatedCropBox(page);
        Paper paper;
        boolean isLandscape;
        if (mediaBox.getWidth() > mediaBox.getHeight()) {
            paper = new Paper();
            paper.setSize(mediaBox.getHeight(), mediaBox.getWidth());
            paper.setImageableArea(cropBox.getLowerLeftY(), cropBox.getLowerLeftX(), cropBox.getHeight(), cropBox.getWidth());
            isLandscape = true;
        }
        else {
            paper = new Paper();
            paper.setSize(mediaBox.getWidth(), mediaBox.getHeight());
            paper.setImageableArea(cropBox.getLowerLeftX(), cropBox.getLowerLeftY(), cropBox.getWidth(), cropBox.getHeight());
            isLandscape = false;
        }
        final PageFormat format = new PageFormat();
        format.setPaper(paper);
        switch (this.orientation) {
            case AUTO: {
                format.setOrientation(isLandscape ? 0 : 1);
                break;
            }
            case LANDSCAPE: {
                format.setOrientation(0);
                break;
            }
            case PORTRAIT: {
                format.setOrientation(1);
                break;
            }
        }
        return format;
    }
    
    @Override
    public Printable getPrintable(final int i) {
        if (i >= this.getNumberOfPages()) {
            throw new IndexOutOfBoundsException(i + " >= " + this.getNumberOfPages());
        }
        final PDFPrintable printable = new PDFPrintable(this.document, Scaling.ACTUAL_SIZE, this.showPageBorder, this.dpi);
        printable.setSubsamplingAllowed(this.subsamplingAllowed);
        printable.setRenderingHints(this.renderingHints);
        return printable;
    }
}
