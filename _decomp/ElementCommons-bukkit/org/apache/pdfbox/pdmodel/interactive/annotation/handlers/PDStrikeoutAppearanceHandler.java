// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationTextMarkup;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDStrikeoutAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    
    public PDStrikeoutAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDStrikeoutAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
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
        final PDAnnotationTextMarkup annotation = (PDAnnotationTextMarkup)this.getAnnotation();
        final PDRectangle rect = annotation.getRectangle();
        final float[] pathsArray = annotation.getQuadPoints();
        if (pathsArray == null) {
            return;
        }
        final AnnotationBorder ab = AnnotationBorder.getAnnotationBorder(annotation, annotation.getBorderStyle());
        final PDColor color = annotation.getColor();
        if (color == null || color.getComponents().length == 0) {
            return;
        }
        if (Float.compare(ab.width, 0.0f) == 0) {
            ab.width = 1.5f;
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
        rect.setLowerLeftX(Math.min(minX - ab.width / 2.0f, rect.getLowerLeftX()));
        rect.setLowerLeftY(Math.min(minY - ab.width / 2.0f, rect.getLowerLeftY()));
        rect.setUpperRightX(Math.max(maxX + ab.width / 2.0f, rect.getUpperRightX()));
        rect.setUpperRightY(Math.max(maxY + ab.width / 2.0f, rect.getUpperRightY()));
        annotation.setRectangle(rect);
        PDAppearanceContentStream cs = null;
        try {
            cs = this.getNormalAppearanceAsContentStream();
            this.setOpacity(cs, annotation.getConstantOpacity());
            cs.setStrokingColor(color);
            if (ab.dashArray != null) {
                cs.setLineDashPattern(ab.dashArray, 0.0f);
            }
            cs.setLineWidth(ab.width);
            for (int j = 0; j < pathsArray.length / 8; ++j) {
                final float len0 = (float)Math.sqrt(Math.pow(pathsArray[j * 8] - pathsArray[j * 8 + 4], 2.0) + Math.pow(pathsArray[j * 8 + 1] - pathsArray[j * 8 + 5], 2.0));
                float x2 = pathsArray[j * 8 + 4];
                float y2 = pathsArray[j * 8 + 5];
                if (Float.compare(len0, 0.0f) != 0) {
                    x2 += (pathsArray[j * 8] - pathsArray[j * 8 + 4]) / len0 * (len0 / 2.0f - ab.width);
                    y2 += (pathsArray[j * 8 + 1] - pathsArray[j * 8 + 5]) / len0 * (len0 / 2.0f - ab.width);
                }
                final float len2 = (float)Math.sqrt(Math.pow(pathsArray[j * 8 + 2] - pathsArray[j * 8 + 6], 2.0) + Math.pow(pathsArray[j * 8 + 3] - pathsArray[j * 8 + 7], 2.0));
                float x3 = pathsArray[j * 8 + 6];
                float y3 = pathsArray[j * 8 + 7];
                if (Float.compare(len2, 0.0f) != 0) {
                    x3 += (pathsArray[j * 8 + 2] - pathsArray[j * 8 + 6]) / len2 * (len2 / 2.0f - ab.width);
                    y3 += (pathsArray[j * 8 + 3] - pathsArray[j * 8 + 7]) / len2 * (len2 / 2.0f - ab.width);
                }
                cs.moveTo(x2, y2);
                cs.lineTo(x3, y3);
            }
            cs.stroke();
        }
        catch (final IOException ex) {
            PDStrikeoutAppearanceHandler.LOG.error(ex);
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
    
    static {
        LOG = LogFactory.getLog(PDStrikeoutAppearanceHandler.class);
    }
}
