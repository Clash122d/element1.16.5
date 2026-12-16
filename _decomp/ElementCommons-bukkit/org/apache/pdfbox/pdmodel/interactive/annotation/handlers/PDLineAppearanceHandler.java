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
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDLineAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    static final int FONT_SIZE = 9;
    
    public PDLineAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDLineAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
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
        final PDAnnotationLine annotation = (PDAnnotationLine)this.getAnnotation();
        final PDRectangle rect = annotation.getRectangle();
        final float[] pathsArray = annotation.getLine();
        if (pathsArray == null) {
            return;
        }
        final AnnotationBorder ab = AnnotationBorder.getAnnotationBorder(annotation, annotation.getBorderStyle());
        final PDColor color = annotation.getColor();
        if (color == null || color.getComponents().length == 0) {
            return;
        }
        final float ll = annotation.getLeaderLineLength();
        float lle = annotation.getLeaderLineExtensionLength();
        float llo = annotation.getLeaderLineOffsetLength();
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
        if (ll < 0.0f) {
            llo = -llo;
            lle = -lle;
        }
        final float lineEndingSize = (ab.width < 1.0E-5) ? 1.0f : ab.width;
        rect.setLowerLeftX(Math.min(minX - Math.max(lineEndingSize * 10.0f, Math.abs(llo + ll + lle)), rect.getLowerLeftX()));
        rect.setLowerLeftY(Math.min(minY - Math.max(lineEndingSize * 10.0f, Math.abs(llo + ll + lle)), rect.getLowerLeftY()));
        rect.setUpperRightX(Math.max(maxX + Math.max(lineEndingSize * 10.0f, Math.abs(llo + ll + lle)), rect.getUpperRightX()));
        rect.setUpperRightY(Math.max(maxY + Math.max(lineEndingSize * 10.0f, Math.abs(llo + ll + lle)), rect.getUpperRightY()));
        annotation.setRectangle(rect);
        PDAppearanceContentStream cs = null;
        try {
            cs = this.getNormalAppearanceAsContentStream();
            this.setOpacity(cs, annotation.getConstantOpacity());
            boolean hasStroke = cs.setStrokingColorOnDemand(color);
            if (ab.dashArray != null) {
                cs.setLineDashPattern(ab.dashArray, 0.0f);
            }
            cs.setLineWidth(ab.width);
            final float x2 = pathsArray[0];
            final float y2 = pathsArray[1];
            final float x3 = pathsArray[2];
            final float y3 = pathsArray[3];
            final float y4 = llo + ll;
            String contents = annotation.getContents();
            if (contents == null) {
                contents = "";
            }
            cs.saveGraphicsState();
            final double angle = Math.atan2(y3 - y2, x3 - x2);
            cs.transform(Matrix.getRotateInstance(angle, x2, y2));
            final float lineLength = (float)Math.sqrt((x3 - x2) * (x3 - x2) + (y3 - y2) * (y3 - y2));
            cs.moveTo(0.0f, llo);
            cs.lineTo(0.0f, llo + ll + lle);
            cs.moveTo(lineLength, llo);
            cs.lineTo(lineLength, llo + ll + lle);
            if (annotation.getCaption() && !contents.isEmpty()) {
                final PDType1Font font = PDType1Font.HELVETICA;
                float contentLength = 0.0f;
                try {
                    contentLength = font.getStringWidth(annotation.getContents()) / 1000.0f * 9.0f;
                }
                catch (final IllegalArgumentException ex) {
                    PDLineAppearanceHandler.LOG.error("line text '" + annotation.getContents() + "' can't be shown", ex);
                }
                final float xOffset = (lineLength - contentLength) / 2.0f;
                final String captionPositioning = annotation.getCaptionPositioning();
                if (PDLineAppearanceHandler.SHORT_STYLES.contains(annotation.getStartPointEndingStyle())) {
                    cs.moveTo(lineEndingSize, y4);
                }
                else {
                    cs.moveTo(0.0f, y4);
                }
                float yOffset;
                if ("Top".equals(captionPositioning)) {
                    yOffset = 1.908f;
                }
                else {
                    yOffset = -2.6f;
                    cs.lineTo(xOffset - lineEndingSize, y4);
                    cs.moveTo(lineLength - xOffset + lineEndingSize, y4);
                }
                if (PDLineAppearanceHandler.SHORT_STYLES.contains(annotation.getEndPointEndingStyle())) {
                    cs.lineTo(lineLength - lineEndingSize, y4);
                }
                else {
                    cs.lineTo(lineLength, y4);
                }
                cs.drawShape(lineEndingSize, hasStroke, false);
                final float captionHorizontalOffset = annotation.getCaptionHorizontalOffset();
                final float captionVerticalOffset = annotation.getCaptionVerticalOffset();
                if (contentLength > 0.0f) {
                    cs.beginText();
                    cs.setFont(font, 9.0f);
                    cs.newLineAtOffset(xOffset + captionHorizontalOffset, y4 + yOffset + captionVerticalOffset);
                    cs.showText(annotation.getContents());
                    cs.endText();
                }
                if (Float.compare(captionVerticalOffset, 0.0f) != 0) {
                    cs.moveTo(0.0f + lineLength / 2.0f, y4);
                    cs.lineTo(0.0f + lineLength / 2.0f, y4 + captionVerticalOffset);
                    cs.drawShape(lineEndingSize, hasStroke, false);
                }
            }
            else {
                if (PDLineAppearanceHandler.SHORT_STYLES.contains(annotation.getStartPointEndingStyle())) {
                    cs.moveTo(lineEndingSize, y4);
                }
                else {
                    cs.moveTo(0.0f, y4);
                }
                if (PDLineAppearanceHandler.SHORT_STYLES.contains(annotation.getEndPointEndingStyle())) {
                    cs.lineTo(lineLength - lineEndingSize, y4);
                }
                else {
                    cs.lineTo(lineLength, y4);
                }
                cs.drawShape(lineEndingSize, hasStroke, false);
            }
            cs.restoreGraphicsState();
            final boolean hasBackground = cs.setNonStrokingColorOnDemand(annotation.getInteriorColor());
            if (ab.width < 1.0E-5) {
                hasStroke = false;
            }
            if (!"None".equals(annotation.getStartPointEndingStyle())) {
                cs.saveGraphicsState();
                if (PDLineAppearanceHandler.ANGLED_STYLES.contains(annotation.getStartPointEndingStyle())) {
                    cs.transform(Matrix.getRotateInstance(angle, x2, y2));
                    this.drawStyle(annotation.getStartPointEndingStyle(), cs, 0.0f, y4, lineEndingSize, hasStroke, hasBackground, false);
                }
                else {
                    final float xx1 = x2 - (float)(y4 * Math.sin(angle));
                    final float yy1 = y2 + (float)(y4 * Math.cos(angle));
                    this.drawStyle(annotation.getStartPointEndingStyle(), cs, xx1, yy1, lineEndingSize, hasStroke, hasBackground, false);
                }
                cs.restoreGraphicsState();
            }
            if (!"None".equals(annotation.getEndPointEndingStyle())) {
                if (PDLineAppearanceHandler.ANGLED_STYLES.contains(annotation.getEndPointEndingStyle())) {
                    cs.transform(Matrix.getRotateInstance(angle, x3, y3));
                    this.drawStyle(annotation.getEndPointEndingStyle(), cs, 0.0f, y4, lineEndingSize, hasStroke, hasBackground, true);
                }
                else {
                    final float xx2 = x3 - (float)(y4 * Math.sin(angle));
                    final float yy2 = y3 + (float)(y4 * Math.cos(angle));
                    this.drawStyle(annotation.getEndPointEndingStyle(), cs, xx2, yy2, lineEndingSize, hasStroke, hasBackground, true);
                }
            }
        }
        catch (final IOException ex2) {
            PDLineAppearanceHandler.LOG.error(ex2);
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
        LOG = LogFactory.getLog(PDLineAppearanceHandler.class);
    }
}
