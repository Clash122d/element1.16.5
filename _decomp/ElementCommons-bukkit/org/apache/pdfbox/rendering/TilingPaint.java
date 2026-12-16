// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.math.RoundingMode;
import java.math.BigDecimal;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.PaintContext;
import java.awt.RenderingHints;
import java.awt.Rectangle;
import java.awt.image.ColorModel;
import java.awt.geom.Rectangle2D;
import java.awt.TexturePaint;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern;
import org.apache.pdfbox.util.Matrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.awt.Paint;

class TilingPaint implements Paint
{
    private static final Log LOG;
    private final Paint paint;
    private final Matrix patternMatrix;
    private static final int MAXEDGE;
    private static final String DEFAULTMAXEDGE = "3000";
    
    TilingPaint(final PageDrawer drawer, final PDTilingPattern pattern, final AffineTransform xform) throws IOException {
        this(drawer, pattern, null, null, xform);
    }
    
    TilingPaint(final PageDrawer drawer, final PDTilingPattern pattern, final PDColorSpace colorSpace, final PDColor color, final AffineTransform xform) throws IOException {
        this.patternMatrix = Matrix.concatenate(drawer.getInitialMatrix(), pattern.getMatrix());
        final Rectangle2D anchorRect = this.getAnchorRect(pattern);
        this.paint = new TexturePaint(this.getImage(drawer, pattern, colorSpace, color, xform, anchorRect), anchorRect);
    }
    
    @Override
    public PaintContext createContext(final ColorModel cm, final Rectangle deviceBounds, final Rectangle2D userBounds, final AffineTransform xform, final RenderingHints hints) {
        final AffineTransform xformPattern = (AffineTransform)xform.clone();
        final AffineTransform patternNoScale = this.patternMatrix.createAffineTransform();
        patternNoScale.scale(1.0f / this.patternMatrix.getScalingFactorX(), 1.0f / this.patternMatrix.getScalingFactorY());
        xformPattern.concatenate(patternNoScale);
        return this.paint.createContext(cm, deviceBounds, userBounds, xformPattern, hints);
    }
    
    private BufferedImage getImage(final PageDrawer drawer, final PDTilingPattern pattern, final PDColorSpace colorSpace, final PDColor color, final AffineTransform xform, final Rectangle2D anchorRect) throws IOException {
        float width = (float)Math.abs(anchorRect.getWidth());
        float height = (float)Math.abs(anchorRect.getHeight());
        final Matrix xformMatrix = new Matrix(xform);
        final float xScale = Math.abs(xformMatrix.getScalingFactorX());
        final float yScale = Math.abs(xformMatrix.getScalingFactorY());
        width *= xScale;
        height *= yScale;
        final int rasterWidth = Math.max(1, ceiling(width));
        final int rasterHeight = Math.max(1, ceiling(height));
        final BufferedImage image = new BufferedImage(rasterWidth, rasterHeight, 2);
        final Graphics2D graphics = image.createGraphics();
        if (pattern.getYStep() < 0.0f) {
            graphics.translate(0, rasterHeight);
            graphics.scale(1.0, -1.0);
        }
        if (pattern.getXStep() < 0.0f) {
            graphics.translate(rasterWidth, 0);
            graphics.scale(-1.0, 1.0);
        }
        graphics.scale(xScale, yScale);
        final Matrix newPatternMatrix = Matrix.getScaleInstance(Math.abs(this.patternMatrix.getScalingFactorX()), Math.abs(this.patternMatrix.getScalingFactorY()));
        newPatternMatrix.concatenate(Matrix.getTranslateInstance(-pattern.getBBox().getLowerLeftX(), -pattern.getBBox().getLowerLeftY()));
        drawer.drawTilingPattern(graphics, pattern, colorSpace, color, newPatternMatrix);
        graphics.dispose();
        return image;
    }
    
    private static int ceiling(final double num) {
        BigDecimal decimal = BigDecimal.valueOf(num);
        decimal = decimal.setScale(5, RoundingMode.CEILING);
        return decimal.intValue();
    }
    
    @Override
    public int getTransparency() {
        return 3;
    }
    
    private Rectangle2D getAnchorRect(final PDTilingPattern pattern) {
        float xStep = pattern.getXStep();
        if (xStep == 0.0f) {
            xStep = pattern.getBBox().getWidth();
        }
        float yStep = pattern.getYStep();
        if (yStep == 0.0f) {
            yStep = pattern.getBBox().getHeight();
        }
        final float xScale = this.patternMatrix.getScalingFactorX();
        final float yScale = this.patternMatrix.getScalingFactorY();
        float width = xStep * xScale;
        float height = yStep * yScale;
        if (Math.abs(width * height) > TilingPaint.MAXEDGE * TilingPaint.MAXEDGE) {
            TilingPaint.LOG.info("Pattern surface is too large, will be clipped");
            TilingPaint.LOG.info("width: " + width + ", height: " + height);
            TilingPaint.LOG.info("XStep: " + xStep + ", YStep: " + yStep);
            TilingPaint.LOG.info("bbox: " + pattern.getBBox());
            TilingPaint.LOG.info("pattern matrix: " + pattern.getMatrix());
            TilingPaint.LOG.info("concatenated matrix: " + this.patternMatrix);
            width = Math.min((float)TilingPaint.MAXEDGE, Math.abs(width)) * Math.signum(width);
            height = Math.min((float)TilingPaint.MAXEDGE, Math.abs(height)) * Math.signum(height);
        }
        final PDRectangle anchor = pattern.getBBox();
        return new Rectangle2D.Float(anchor.getLowerLeftX() * xScale, anchor.getLowerLeftY() * yScale, width, height);
    }
    
    static {
        LOG = LogFactory.getLog(TilingPaint.class);
        final String s = System.getProperty("pdfbox.rendering.tilingpaint.maxedge", "3000");
        int val;
        try {
            val = Integer.parseInt(s);
        }
        catch (final NumberFormatException ex) {
            TilingPaint.LOG.error("Default will be used", ex);
            val = Integer.parseInt("3000");
        }
        MAXEDGE = val;
    }
}
