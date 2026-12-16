// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.printing;

import java.awt.print.PrinterException;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import java.io.IOException;
import java.awt.print.PrinterIOException;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Stroke;
import java.awt.BasicStroke;
import org.apache.pdfbox.rendering.RenderDestination;
import java.awt.Color;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.Graphics;
import java.awt.RenderingHints;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.awt.print.Printable;

public final class PDFPrintable implements Printable
{
    private final PDDocument document;
    private final PDFRenderer renderer;
    private final boolean showPageBorder;
    private final Scaling scaling;
    private final float dpi;
    private final boolean center;
    private boolean subsamplingAllowed;
    private RenderingHints renderingHints;
    
    public PDFPrintable(final PDDocument document) {
        this(document, Scaling.SHRINK_TO_FIT);
    }
    
    public PDFPrintable(final PDDocument document, final Scaling scaling) {
        this(document, scaling, false, 0.0f);
    }
    
    public PDFPrintable(final PDDocument document, final Scaling scaling, final boolean showPageBorder) {
        this(document, scaling, showPageBorder, 0.0f);
    }
    
    public PDFPrintable(final PDDocument document, final Scaling scaling, final boolean showPageBorder, final float dpi) {
        this(document, scaling, showPageBorder, dpi, true);
    }
    
    public PDFPrintable(final PDDocument document, final Scaling scaling, final boolean showPageBorder, final float dpi, final boolean center) {
        this.subsamplingAllowed = false;
        this.renderingHints = null;
        this.document = document;
        this.renderer = new PDFRenderer(document);
        this.scaling = scaling;
        this.showPageBorder = showPageBorder;
        this.dpi = dpi;
        this.center = center;
    }
    
    public boolean isSubsamplingAllowed() {
        return this.subsamplingAllowed;
    }
    
    public void setSubsamplingAllowed(final boolean subsamplingAllowed) {
        this.subsamplingAllowed = subsamplingAllowed;
    }
    
    public RenderingHints getRenderingHints() {
        return this.renderingHints;
    }
    
    public void setRenderingHints(final RenderingHints renderingHints) {
        this.renderingHints = renderingHints;
    }
    
    @Override
    public int print(final Graphics graphics, final PageFormat pageFormat, final int pageIndex) throws PrinterException {
        if (pageIndex < 0 || pageIndex >= this.document.getNumberOfPages()) {
            return 1;
        }
        try {
            Graphics2D graphics2D = (Graphics2D)graphics;
            final PDPage page = this.document.getPage(pageIndex);
            final PDRectangle cropBox = getRotatedCropBox(page);
            final double imageableWidth = pageFormat.getImageableWidth();
            final double imageableHeight = pageFormat.getImageableHeight();
            double scale = 1.0;
            if (this.scaling != Scaling.ACTUAL_SIZE) {
                final double scaleX = imageableWidth / cropBox.getWidth();
                final double scaleY = imageableHeight / cropBox.getHeight();
                scale = Math.min(scaleX, scaleY);
                if (scale > 1.0 && this.scaling == Scaling.SHRINK_TO_FIT) {
                    scale = 1.0;
                }
                if (scale < 1.0 && this.scaling == Scaling.STRETCH_TO_FIT) {
                    scale = 1.0;
                }
            }
            graphics2D.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
            if (this.center) {
                graphics2D.translate((imageableWidth - cropBox.getWidth() * scale) / 2.0, (imageableHeight - cropBox.getHeight() * scale) / 2.0);
            }
            Graphics2D printerGraphics = null;
            BufferedImage image = null;
            if (this.dpi > 0.0f) {
                final float dpiScale = this.dpi / 72.0f;
                image = new BufferedImage((int)(imageableWidth * dpiScale / scale), (int)(imageableHeight * dpiScale / scale), 2);
                printerGraphics = graphics2D;
                graphics2D = image.createGraphics();
                printerGraphics.scale(scale / dpiScale, scale / dpiScale);
                scale = dpiScale;
            }
            final AffineTransform transform = (AffineTransform)graphics2D.getTransform().clone();
            graphics2D.setBackground(Color.WHITE);
            this.renderer.setSubsamplingAllowed(this.subsamplingAllowed);
            this.renderer.setRenderingHints(this.renderingHints);
            this.renderer.renderPageToGraphics(pageIndex, graphics2D, (float)scale, (float)scale, RenderDestination.PRINT);
            if (this.showPageBorder) {
                graphics2D.setTransform(transform);
                graphics2D.setClip(0, 0, (int)imageableWidth, (int)imageableHeight);
                graphics2D.scale(scale, scale);
                graphics2D.setColor(Color.GRAY);
                graphics2D.setStroke(new BasicStroke(0.5f));
                graphics.drawRect(0, 0, (int)cropBox.getWidth(), (int)cropBox.getHeight());
            }
            if (printerGraphics != null) {
                printerGraphics.setBackground(Color.WHITE);
                printerGraphics.clearRect(0, 0, image.getWidth(), image.getHeight());
                printerGraphics.drawImage(image, 0, 0, null);
                graphics2D.dispose();
            }
            return 0;
        }
        catch (final IOException e) {
            throw new PrinterIOException(e);
        }
    }
    
    static PDRectangle getRotatedCropBox(final PDPage page) {
        final PDRectangle cropBox = page.getCropBox();
        final int rotationAngle = page.getRotation();
        if (rotationAngle == 90 || rotationAngle == 270) {
            return new PDRectangle(cropBox.getLowerLeftY(), cropBox.getLowerLeftX(), cropBox.getHeight(), cropBox.getWidth());
        }
        return cropBox;
    }
    
    static PDRectangle getRotatedMediaBox(final PDPage page) {
        final PDRectangle mediaBox = page.getMediaBox();
        final int rotationAngle = page.getRotation();
        if (rotationAngle == 90 || rotationAngle == 270) {
            return new PDRectangle(mediaBox.getLowerLeftY(), mediaBox.getLowerLeftX(), mediaBox.getHeight(), mediaBox.getWidth());
        }
        return mediaBox;
    }
}
