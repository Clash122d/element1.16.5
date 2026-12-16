// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLink;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDLinkAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    
    public PDLinkAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDLinkAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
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
        final PDAnnotationLink annotation = (PDAnnotationLink)this.getAnnotation();
        if (annotation.getRectangle() == null) {
            return;
        }
        final float lineWidth = this.getLineWidth();
        PDAppearanceContentStream contentStream = null;
        try {
            contentStream = this.getNormalAppearanceAsContentStream();
            PDColor color = annotation.getColor();
            if (color == null) {
                color = new PDColor(new float[] { 0.0f }, PDDeviceGray.INSTANCE);
            }
            final boolean hasStroke = contentStream.setStrokingColorOnDemand(color);
            contentStream.setBorderLine(lineWidth, annotation.getBorderStyle(), annotation.getBorder());
            final PDRectangle borderEdge = this.getPaddedRectangle(this.getRectangle(), lineWidth / 2.0f);
            float[] pathsArray = annotation.getQuadPoints();
            if (pathsArray != null) {
                final PDRectangle rect = annotation.getRectangle();
                for (int i = 0; i < pathsArray.length / 2; ++i) {
                    if (!rect.contains(pathsArray[i * 2], pathsArray[i * 2 + 1])) {
                        PDLinkAppearanceHandler.LOG.warn("At least one /QuadPoints entry (" + pathsArray[i * 2] + ";" + pathsArray[i * 2 + 1] + ") is outside of rectangle, " + rect + ", /QuadPoints are ignored and /Rect is used instead");
                        pathsArray = null;
                        break;
                    }
                }
            }
            if (pathsArray == null) {
                pathsArray = new float[] { borderEdge.getLowerLeftX(), borderEdge.getLowerLeftY(), borderEdge.getUpperRightX(), borderEdge.getLowerLeftY(), borderEdge.getUpperRightX(), borderEdge.getUpperRightY(), borderEdge.getLowerLeftX(), borderEdge.getUpperRightY() };
            }
            for (int of = 0; of + 7 < pathsArray.length; of += 8) {
                if (annotation.getBorderStyle() != null && annotation.getBorderStyle().getStyle().equals("U")) {
                    contentStream.moveTo(pathsArray[of], pathsArray[of + 1]);
                    contentStream.lineTo(pathsArray[of + 2], pathsArray[of + 3]);
                }
                else {
                    contentStream.moveTo(pathsArray[of], pathsArray[of + 1]);
                    contentStream.lineTo(pathsArray[of + 2], pathsArray[of + 3]);
                    contentStream.lineTo(pathsArray[of + 4], pathsArray[of + 5]);
                    contentStream.lineTo(pathsArray[of + 6], pathsArray[of + 7]);
                    contentStream.closePath();
                }
            }
            contentStream.drawShape(lineWidth, hasStroke, false);
        }
        catch (final IOException e) {
            PDLinkAppearanceHandler.LOG.error(e);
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
        final PDAnnotationLink annotation = (PDAnnotationLink)this.getAnnotation();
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
        LOG = LogFactory.getLog(PDLinkAppearanceHandler.class);
    }
}
