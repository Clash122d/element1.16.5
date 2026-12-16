// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDPolylineAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    
    public PDPolylineAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDPolylineAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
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
        final PDRectangle rect = annotation.getRectangle();
        final float[] pathsArray = annotation.getVertices();
        if (pathsArray == null || pathsArray.length < 4) {
            return;
        }
        final AnnotationBorder ab = AnnotationBorder.getAnnotationBorder(annotation, annotation.getBorderStyle());
        final PDColor color = annotation.getColor();
        if (color == null || color.getComponents().length == 0 || Float.compare(ab.width, 0.0f) == 0) {
            return;
        }
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxX = Float.MIN_VALUE;
        float maxY = Float.MIN_VALUE;
        for (int i = 0; i < pathsArray.length / 2; ++i) {
            final float x = pathsArray[i * 2];
            final float y = pathsArray[i * 2 + 1];
            minX = Math.min(minX, x);
            minY = Math.min(minY, y);
            maxX = Math.max(maxX, x);
            maxY = Math.max(maxY, y);
        }
        rect.setLowerLeftX(Math.min(minX - ab.width * 10.0f, rect.getLowerLeftX()));
        rect.setLowerLeftY(Math.min(minY - ab.width * 10.0f, rect.getLowerLeftY()));
        rect.setUpperRightX(Math.max(maxX + ab.width * 10.0f, rect.getUpperRightX()));
        rect.setUpperRightY(Math.max(maxY + ab.width * 10.0f, rect.getUpperRightY()));
        annotation.setRectangle(rect);
        PDAppearanceContentStream cs = null;
        try {
            cs = this.getNormalAppearanceAsContentStream();
            final boolean hasBackground = cs.setNonStrokingColorOnDemand(annotation.getInteriorColor());
            this.setOpacity(cs, annotation.getConstantOpacity());
            final boolean hasStroke = cs.setStrokingColorOnDemand(color);
            if (ab.dashArray != null) {
                cs.setLineDashPattern(ab.dashArray, 0.0f);
            }
            cs.setLineWidth(ab.width);
            for (int j = 0; j < pathsArray.length / 2; ++j) {
                float x2 = pathsArray[j * 2];
                float y2 = pathsArray[j * 2 + 1];
                if (j == 0) {
                    if (PDPolylineAppearanceHandler.SHORT_STYLES.contains(annotation.getStartPointEndingStyle())) {
                        final float x3 = pathsArray[2];
                        final float y3 = pathsArray[3];
                        final float len = (float)Math.sqrt(Math.pow(x2 - x3, 2.0) + Math.pow(y2 - y3, 2.0));
                        if (Float.compare(len, 0.0f) != 0) {
                            x2 += (x3 - x2) / len * ab.width;
                            y2 += (y3 - y2) / len * ab.width;
                        }
                    }
                    cs.moveTo(x2, y2);
                }
                else {
                    if (j == pathsArray.length / 2 - 1 && PDPolylineAppearanceHandler.SHORT_STYLES.contains(annotation.getEndPointEndingStyle())) {
                        final float x4 = pathsArray[pathsArray.length - 4];
                        final float y4 = pathsArray[pathsArray.length - 3];
                        final float len = (float)Math.sqrt(Math.pow(x4 - x2, 2.0) + Math.pow(y4 - y2, 2.0));
                        if (Float.compare(len, 0.0f) != 0) {
                            x2 -= (x2 - x4) / len * ab.width;
                            y2 -= (y2 - y4) / len * ab.width;
                        }
                    }
                    cs.lineTo(x2, y2);
                }
            }
            cs.stroke();
            if (!"None".equals(annotation.getStartPointEndingStyle())) {
                final float x5 = pathsArray[2];
                final float y5 = pathsArray[3];
                final float x6 = pathsArray[0];
                final float y6 = pathsArray[1];
                cs.saveGraphicsState();
                if (PDPolylineAppearanceHandler.ANGLED_STYLES.contains(annotation.getStartPointEndingStyle())) {
                    final double angle = Math.atan2(y5 - y6, x5 - x6);
                    cs.transform(Matrix.getRotateInstance(angle, x6, y6));
                }
                else {
                    cs.transform(Matrix.getTranslateInstance(x6, y6));
                }
                this.drawStyle(annotation.getStartPointEndingStyle(), cs, 0.0f, 0.0f, ab.width, hasStroke, hasBackground, false);
                cs.restoreGraphicsState();
            }
            if (!"None".equals(annotation.getEndPointEndingStyle())) {
                final float x7 = pathsArray[pathsArray.length - 4];
                final float y7 = pathsArray[pathsArray.length - 3];
                final float x8 = pathsArray[pathsArray.length - 2];
                final float y8 = pathsArray[pathsArray.length - 1];
                if (PDPolylineAppearanceHandler.ANGLED_STYLES.contains(annotation.getEndPointEndingStyle())) {
                    final double angle = Math.atan2(y8 - y7, x8 - x7);
                    cs.transform(Matrix.getRotateInstance(angle, x8, y8));
                }
                else {
                    cs.transform(Matrix.getTranslateInstance(x8, y8));
                }
                this.drawStyle(annotation.getEndPointEndingStyle(), cs, 0.0f, 0.0f, ab.width, hasStroke, hasBackground, true);
            }
        }
        catch (final IOException ex) {
            PDPolylineAppearanceHandler.LOG.error(ex);
        }
        finally {
            IOUtils.closeQuietly(cs);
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
        LOG = LogFactory.getLog(PDPolylineAppearanceHandler.class);
    }
}
