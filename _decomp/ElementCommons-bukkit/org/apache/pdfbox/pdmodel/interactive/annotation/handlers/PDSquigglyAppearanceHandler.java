// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.PDPatternContentStream;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern;
import org.apache.pdfbox.pdmodel.PDFormContentStream;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationTextMarkup;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDSquigglyAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    
    public PDSquigglyAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDSquigglyAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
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
            for (int j = 0; j < pathsArray.length / 8; ++j) {
                final float height = pathsArray[j * 8 + 1] - pathsArray[j * 8 + 5];
                cs.transform(new Matrix(height / 40.0f, 0.0f, 0.0f, height / 40.0f / 1.8f, pathsArray[j * 8 + 4], pathsArray[j * 8 + 5]));
                final PDFormXObject form = new PDFormXObject(this.createCOSStream());
                form.setBBox(new PDRectangle(-0.5f, -0.5f, (pathsArray[j * 8 + 2] - pathsArray[j * 8]) / height * 40.0f + 0.5f, 13.0f));
                form.setResources(new PDResources());
                form.setMatrix(AffineTransform.getTranslateInstance(0.5, 0.5));
                cs.drawForm(form);
                PDFormContentStream formCS = null;
                try {
                    formCS = new PDFormContentStream(form);
                    final PDTilingPattern pattern = new PDTilingPattern();
                    pattern.setBBox(new PDRectangle(0.0f, 0.0f, 10.0f, 12.0f));
                    pattern.setXStep(10.0f);
                    pattern.setYStep(13.0f);
                    pattern.setTilingType(3);
                    pattern.setPaintType(2);
                    PDPatternContentStream patternCS = null;
                    try {
                        patternCS = new PDPatternContentStream(pattern);
                        patternCS.setLineCapStyle(1);
                        patternCS.setLineJoinStyle(1);
                        patternCS.setLineWidth(1.0f);
                        patternCS.setMiterLimit(10.0f);
                        patternCS.moveTo(0.0f, 1.0f);
                        patternCS.lineTo(5.0f, 11.0f);
                        patternCS.lineTo(10.0f, 1.0f);
                        patternCS.stroke();
                    }
                    finally {
                        IOUtils.closeQuietly(patternCS);
                    }
                    final COSName patternName = form.getResources().add(pattern);
                    final PDColorSpace patternColorSpace = new PDPattern(null, PDDeviceRGB.INSTANCE);
                    final PDColor patternColor = new PDColor(color.getComponents(), patternName, patternColorSpace);
                    formCS.setNonStrokingColor(patternColor);
                    formCS.addRect(0.0f, 0.0f, (pathsArray[j * 8 + 2] - pathsArray[j * 8]) / height * 40.0f, 12.0f);
                    formCS.fill();
                }
                finally {
                    IOUtils.closeQuietly(formCS);
                }
            }
        }
        catch (final IOException ex) {
            PDSquigglyAppearanceHandler.LOG.error(ex);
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
        LOG = LogFactory.getLog(PDSquigglyAppearanceHandler.class);
    }
}
