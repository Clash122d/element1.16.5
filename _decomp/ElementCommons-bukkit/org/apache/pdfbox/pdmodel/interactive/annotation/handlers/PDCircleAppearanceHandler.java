// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderEffectDictionary;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquareCircle;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDCircleAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    
    public PDCircleAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDCircleAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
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
        final float lineWidth = this.getLineWidth();
        final PDAnnotationSquareCircle annotation = (PDAnnotationSquareCircle)this.getAnnotation();
        PDAppearanceContentStream contentStream = null;
        try {
            contentStream = this.getNormalAppearanceAsContentStream();
            final boolean hasStroke = contentStream.setStrokingColorOnDemand(this.getColor());
            final boolean hasBackground = contentStream.setNonStrokingColorOnDemand(annotation.getInteriorColor());
            this.setOpacity(contentStream, annotation.getConstantOpacity());
            contentStream.setBorderLine(lineWidth, annotation.getBorderStyle(), annotation.getBorder());
            final PDBorderEffectDictionary borderEffect = annotation.getBorderEffect();
            if (borderEffect != null && borderEffect.getStyle().equals("C")) {
                final CloudyBorder cloudyBorder = new CloudyBorder(contentStream, borderEffect.getIntensity(), lineWidth, this.getRectangle());
                cloudyBorder.createCloudyEllipse(annotation.getRectDifference());
                annotation.setRectangle(cloudyBorder.getRectangle());
                annotation.setRectDifference(cloudyBorder.getRectDifference());
                final PDAppearanceStream appearanceStream = annotation.getNormalAppearanceStream();
                appearanceStream.setBBox(cloudyBorder.getBBox());
                appearanceStream.setMatrix(cloudyBorder.getMatrix());
            }
            else {
                final PDRectangle borderBox = this.handleBorderBox(annotation, lineWidth);
                final float x0 = borderBox.getLowerLeftX();
                final float y0 = borderBox.getLowerLeftY();
                final float x2 = borderBox.getUpperRightX();
                final float y2 = borderBox.getUpperRightY();
                final float xm = x0 + borderBox.getWidth() / 2.0f;
                final float ym = y0 + borderBox.getHeight() / 2.0f;
                final float magic = 0.55555415f;
                final float vOffset = borderBox.getHeight() / 2.0f * magic;
                final float hOffset = borderBox.getWidth() / 2.0f * magic;
                contentStream.moveTo(xm, y2);
                contentStream.curveTo(xm + hOffset, y2, x2, ym + vOffset, x2, ym);
                contentStream.curveTo(x2, ym - vOffset, xm + hOffset, y0, xm, y0);
                contentStream.curveTo(xm - hOffset, y0, x0, ym - vOffset, x0, ym);
                contentStream.curveTo(x0, ym + vOffset, xm - hOffset, y2, xm, y2);
                contentStream.closePath();
            }
            contentStream.drawShape(lineWidth, hasStroke, hasBackground);
        }
        catch (final IOException e) {
            PDCircleAppearanceHandler.LOG.error(e);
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
    
    float getLineWidth() {
        final PDAnnotationMarkup annotation = (PDAnnotationMarkup)this.getAnnotation();
        final PDBorderStyleDictionary bs = annotation.getBorderStyle();
        if (bs != null) {
            return bs.getWidth();
        }
        final COSArray borderCharacteristics = annotation.getBorder();
        if (borderCharacteristics.size() >= 3) {
            final COSBase base = borderCharacteristics.getObject(2);
            if (base instanceof COSNumber) {
                return ((COSNumber)base).floatValue();
            }
        }
        return 1.0f;
    }
    
    static {
        LOG = LogFactory.getLog(PDCircleAppearanceHandler.class);
    }
}
