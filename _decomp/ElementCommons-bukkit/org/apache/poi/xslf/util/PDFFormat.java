// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.util;

import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import java.io.File;
import java.io.IOException;
import de.rototor.pdfbox.graphics2d.IPdfBoxGraphics2DFontTextDrawer;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.awt.Graphics2D;
import de.rototor.pdfbox.graphics2d.PdfBoxGraphics2DFontTextDrawer;
import de.rototor.pdfbox.graphics2d.PdfBoxGraphics2D;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.poi.util.Internal;

@Internal
public class PDFFormat implements OutputFormat
{
    private final PDDocument document;
    private PDPageContentStream contentStream;
    private PdfBoxGraphics2D pdfBoxGraphics2D;
    private PdfBoxGraphics2DFontTextDrawer fontTextDrawer;
    
    public PDFFormat(final boolean textAsShapes, final String fontDir, final String fontTtf) {
        if (!textAsShapes) {
            this.fontTextDrawer = new PDFFontMapper(fontDir, fontTtf);
        }
        this.document = new PDDocument();
    }
    
    @Override
    public Graphics2D addSlide(final double width, final double height) throws IOException {
        final PDPage page = new PDPage(new PDRectangle((float)width, (float)height));
        this.document.addPage(page);
        this.contentStream = new PDPageContentStream(this.document, page);
        this.pdfBoxGraphics2D = new PdfBoxGraphics2D(this.document, (float)width, (float)height);
        if (this.fontTextDrawer != null) {
            this.pdfBoxGraphics2D.setFontTextDrawer(this.fontTextDrawer);
        }
        return this.pdfBoxGraphics2D;
    }
    
    @Override
    public void writeSlide(final MFProxy proxy, final File outFile) throws IOException {
        this.pdfBoxGraphics2D.dispose();
        final PDFormXObject appearanceStream = this.pdfBoxGraphics2D.getXFormObject();
        this.contentStream.drawForm(appearanceStream);
        this.contentStream.close();
    }
    
    @Override
    public void writeDocument(final MFProxy proxy, final File outFile) throws IOException {
        this.document.save(new File(outFile.getCanonicalPath()));
    }
    
    @Override
    public void close() throws IOException {
        this.document.close();
        if (this.fontTextDrawer != null) {
            this.fontTextDrawer.close();
        }
    }
}
