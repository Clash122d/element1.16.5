// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.PDFormContentStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationTextMarkup;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDHighlightAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    
    public PDHighlightAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
    }
    
    public PDHighlightAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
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
        float maxDelta = 0.0f;
        for (int j = 0; j < pathsArray.length / 8; ++j) {
            final float delta = Math.max((pathsArray[j + 0] - pathsArray[j + 4]) / 4.0f, (pathsArray[j + 1] - pathsArray[j + 5]) / 4.0f);
            maxDelta = Math.max(delta, maxDelta);
        }
        rect.setLowerLeftX(Math.min(minX - ab.width / 2.0f - maxDelta, rect.getLowerLeftX()));
        rect.setLowerLeftY(Math.min(minY - ab.width / 2.0f - maxDelta, rect.getLowerLeftY()));
        rect.setUpperRightX(Math.max(maxX + ab.width + maxDelta, rect.getUpperRightX()));
        rect.setUpperRightY(Math.max(maxY + ab.width + maxDelta, rect.getUpperRightY()));
        annotation.setRectangle(rect);
        PDAppearanceContentStream cs = null;
        try {
            cs = this.getNormalAppearanceAsContentStream();
            final PDExtendedGraphicsState r0 = new PDExtendedGraphicsState();
            final PDExtendedGraphicsState r2 = new PDExtendedGraphicsState();
            r0.setAlphaSourceFlag(false);
            r0.setStrokingAlphaConstant(annotation.getConstantOpacity());
            r0.setNonStrokingAlphaConstant(annotation.getConstantOpacity());
            r2.setAlphaSourceFlag(false);
            r2.setBlendMode(BlendMode.MULTIPLY);
            cs.setGraphicsStateParameters(r0);
            cs.setGraphicsStateParameters(r2);
            final PDFormXObject frm1 = new PDFormXObject(this.createCOSStream());
            final PDFormXObject frm2 = new PDFormXObject(this.createCOSStream());
            frm1.setResources(new PDResources());
            PDFormContentStream mwfofrmCS = null;
            try {
                mwfofrmCS = new PDFormContentStream(frm1);
                mwfofrmCS.drawForm(frm2);
            }
            finally {
                IOUtils.closeQuietly(mwfofrmCS);
            }
            frm1.setBBox(annotation.getRectangle());
            final COSDictionary groupDict = new COSDictionary();
            groupDict.setItem(COSName.S, COSName.TRANSPARENCY);
            frm1.getCOSObject().setItem(COSName.GROUP, groupDict);
            cs.drawForm(frm1);
            frm2.setBBox(annotation.getRectangle());
            PDFormContentStream frm2CS = null;
            try {
                frm2CS = new PDFormContentStream(frm2);
                frm2CS.setNonStrokingColor(color);
                for (int of = 0; of + 7 < pathsArray.length; of += 8) {
                    float delta2 = 0.0f;
                    if (Float.compare(pathsArray[of + 0], pathsArray[of + 4]) == 0 && Float.compare(pathsArray[of + 1], pathsArray[of + 3]) == 0 && Float.compare(pathsArray[of + 2], pathsArray[of + 6]) == 0 && Float.compare(pathsArray[of + 5], pathsArray[of + 7]) == 0) {
                        delta2 = (pathsArray[of + 1] - pathsArray[of + 5]) / 4.0f;
                    }
                    else if (Float.compare(pathsArray[of + 1], pathsArray[of + 5]) == 0 && Float.compare(pathsArray[of + 0], pathsArray[of + 2]) == 0 && Float.compare(pathsArray[of + 3], pathsArray[of + 7]) == 0 && Float.compare(pathsArray[of + 4], pathsArray[of + 6]) == 0) {
                        delta2 = (pathsArray[of + 0] - pathsArray[of + 4]) / 4.0f;
                    }
                    frm2CS.moveTo(pathsArray[of + 4], pathsArray[of + 5]);
                    if (Float.compare(pathsArray[of + 0], pathsArray[of + 4]) == 0) {
                        frm2CS.curveTo(pathsArray[of + 4] - delta2, pathsArray[of + 5] + delta2, pathsArray[of + 0] - delta2, pathsArray[of + 1] - delta2, pathsArray[of + 0], pathsArray[of + 1]);
                    }
                    else if (Float.compare(pathsArray[of + 5], pathsArray[of + 1]) == 0) {
                        frm2CS.curveTo(pathsArray[of + 4] + delta2, pathsArray[of + 5] + delta2, pathsArray[of + 0] - delta2, pathsArray[of + 1] + delta2, pathsArray[of + 0], pathsArray[of + 1]);
                    }
                    else {
                        frm2CS.lineTo(pathsArray[of + 0], pathsArray[of + 1]);
                    }
                    frm2CS.lineTo(pathsArray[of + 2], pathsArray[of + 3]);
                    if (Float.compare(pathsArray[of + 2], pathsArray[of + 6]) == 0) {
                        frm2CS.curveTo(pathsArray[of + 2] + delta2, pathsArray[of + 3] - delta2, pathsArray[of + 6] + delta2, pathsArray[of + 7] + delta2, pathsArray[of + 6], pathsArray[of + 7]);
                    }
                    else if (Float.compare(pathsArray[of + 3], pathsArray[of + 7]) == 0) {
                        frm2CS.curveTo(pathsArray[of + 2] - delta2, pathsArray[of + 3] - delta2, pathsArray[of + 6] + delta2, pathsArray[of + 7] - delta2, pathsArray[of + 6], pathsArray[of + 7]);
                    }
                    else {
                        frm2CS.lineTo(pathsArray[of + 6], pathsArray[of + 7]);
                    }
                    frm2CS.fill();
                }
            }
            finally {
                IOUtils.closeQuietly(frm2CS);
            }
        }
        catch (final IOException ex) {
            PDHighlightAppearanceHandler.LOG.error(ex);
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
        LOG = LogFactory.getLog(PDHighlightAppearanceHandler.class);
    }
}
