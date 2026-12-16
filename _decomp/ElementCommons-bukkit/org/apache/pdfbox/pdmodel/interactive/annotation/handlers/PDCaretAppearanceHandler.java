// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDCaretAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    
    public PDCaretAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDCaretAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
        super(annotation, document);
    }
    
    @Override
    public void generateAppearanceStreams() {
        this.generateNormalAppearance();
        this.generateRolloverAppearance();
        this.generateDownAppearance();
    }
    
    @Override
    public void generateNormalAppearance() {
        final PDAnnotationMarkup annotation = (PDAnnotationMarkup)this.getAnnotation();
        PDAppearanceContentStream contentStream = null;
        try {
            contentStream = this.getNormalAppearanceAsContentStream();
            contentStream.setStrokingColor(this.getColor());
            contentStream.setNonStrokingColor(this.getColor());
            this.setOpacity(contentStream, annotation.getConstantOpacity());
            final PDRectangle rect = this.getRectangle();
            PDRectangle bbox = new PDRectangle(rect.getWidth(), rect.getHeight());
            if (!annotation.getCOSObject().containsKey(COSName.RD)) {
                final float rd = Math.min(rect.getHeight() / 10.0f, 5.0f);
                annotation.setRectDifferences(rd);
                bbox = new PDRectangle(-rd, -rd, rect.getWidth() + 2.0f * rd, rect.getHeight() + 2.0f * rd);
                final Matrix matrix = annotation.getNormalAppearanceStream().getMatrix();
                matrix.transformPoint(rd, rd);
                annotation.getNormalAppearanceStream().setMatrix(matrix.createAffineTransform());
                final PDRectangle rect2 = new PDRectangle(rect.getLowerLeftX() - rd, rect.getLowerLeftY() - rd, rect.getWidth() + 2.0f * rd, rect.getHeight() + 2.0f * rd);
                annotation.setRectangle(rect2);
            }
            annotation.getNormalAppearanceStream().setBBox(bbox);
            final float halfX = rect.getWidth() / 2.0f;
            final float halfY = rect.getHeight() / 2.0f;
            contentStream.moveTo(0.0f, 0.0f);
            contentStream.curveTo(halfX, 0.0f, halfX, halfY, halfX, rect.getHeight());
            contentStream.curveTo(halfX, halfY, halfX, 0.0f, rect.getWidth(), 0.0f);
            contentStream.closePath();
            contentStream.fill();
        }
        catch (final IOException e) {
            PDCaretAppearanceHandler.LOG.error(e);
        }
        finally {
            IOUtils.closeQuietly(contentStream);
        }
    }
    
    @Override
    public void generateRolloverAppearance() {
    }
    
    @Override
    public void generateDownAppearance() {
    }
    
    static {
        LOG = LogFactory.getLog(PDCaretAppearanceHandler.class);
    }
}
