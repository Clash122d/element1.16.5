// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import java.awt.image.DataBuffer;
import java.awt.image.ColorModel;
import java.util.Hashtable;
import java.awt.Point;
import java.awt.image.DataBufferByte;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.StringTokenizer;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentMembershipDictionary;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import java.util.Set;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationUnknown;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import java.awt.TexturePaint;
import java.awt.image.WritableRaster;
import java.awt.GraphicsConfiguration;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImage;
import java.awt.geom.PathIterator;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import java.awt.BasicStroke;
import java.awt.geom.Rectangle2D;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroup;
import org.apache.pdfbox.cos.COSArray;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.Raster;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDSoftMask;
import java.awt.geom.Point2D;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType0;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType2;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1CFont;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.PDTrueTypeFont;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import java.awt.Stroke;
import org.apache.pdfbox.util.Vector;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import java.util.ArrayList;
import java.awt.Rectangle;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDShadingPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import java.awt.Color;
import org.apache.pdfbox.pdmodel.graphics.color.PDSeparation;
import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern;
import java.util.Iterator;
import java.awt.Graphics;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import java.util.ArrayDeque;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.interactive.annotation.AnnotationFilter;
import java.awt.RenderingHints;
import java.util.Deque;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.util.Map;
import java.util.List;
import java.awt.Shape;
import java.awt.geom.Area;
import java.awt.geom.GeneralPath;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.awt.geom.AffineTransform;
import java.awt.Graphics2D;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;

public class PageDrawer extends PDFGraphicsStreamEngine
{
    private static final Log LOG;
    private final PDFRenderer renderer;
    private final boolean subsamplingAllowed;
    private Graphics2D graphics;
    private AffineTransform xform;
    private PDRectangle pageSize;
    private boolean flipTG;
    private int clipWindingRule;
    private GeneralPath linePath;
    private Area lastClip;
    private Shape initialClip;
    private List<Shape> textClippings;
    private final Map<PDFont, Glyph2D> fontGlyph2D;
    private final TilingPaintFactory tilingPaintFactory;
    private final Deque<TransparencyGroup> transparencyGroupStack;
    private int nestedHiddenOCGCount;
    private final RenderDestination destination;
    private final RenderingHints renderingHints;
    private final float imageDownscalingOptimizationThreshold;
    static final int JAVA_VERSION;
    private AnnotationFilter annotationFilter;
    
    public PageDrawer(final PageDrawerParameters parameters) throws IOException {
        super(parameters.getPage());
        this.flipTG = false;
        this.clipWindingRule = -1;
        this.linePath = new GeneralPath();
        this.fontGlyph2D = new HashMap<PDFont, Glyph2D>();
        this.tilingPaintFactory = new TilingPaintFactory(this);
        this.transparencyGroupStack = new ArrayDeque<TransparencyGroup>();
        this.annotationFilter = new AnnotationFilter() {
            @Override
            public boolean accept(final PDAnnotation annotation) {
                return true;
            }
        };
        this.renderer = parameters.getRenderer();
        this.subsamplingAllowed = parameters.isSubsamplingAllowed();
        this.destination = parameters.getDestination();
        this.renderingHints = parameters.getRenderingHints();
        this.imageDownscalingOptimizationThreshold = parameters.getImageDownscalingOptimizationThreshold();
    }
    
    public AnnotationFilter getAnnotationFilter() {
        return this.annotationFilter;
    }
    
    public void setAnnotationFilter(final AnnotationFilter annotationFilter) {
        this.annotationFilter = annotationFilter;
    }
    
    public final PDFRenderer getRenderer() {
        return this.renderer;
    }
    
    protected final Graphics2D getGraphics() {
        return this.graphics;
    }
    
    protected final GeneralPath getLinePath() {
        return this.linePath;
    }
    
    private void setRenderingHints() {
        this.graphics.addRenderingHints(this.renderingHints);
    }
    
    public void drawPage(final Graphics g, final PDRectangle pageSize) throws IOException {
        this.graphics = (Graphics2D)g;
        this.xform = this.graphics.getTransform();
        this.initialClip = this.graphics.getClip();
        this.pageSize = pageSize;
        this.setRenderingHints();
        this.graphics.translate(0.0, pageSize.getHeight());
        this.graphics.scale(1.0, -1.0);
        this.graphics.translate(-pageSize.getLowerLeftX(), -pageSize.getLowerLeftY());
        this.processPage(this.getPage());
        for (final PDAnnotation annotation : this.getPage().getAnnotations(this.annotationFilter)) {
            this.showAnnotation(annotation);
        }
        this.graphics = null;
    }
    
    void drawTilingPattern(final Graphics2D g, final PDTilingPattern pattern, final PDColorSpace colorSpace, final PDColor color, final Matrix patternMatrix) throws IOException {
        final Graphics2D savedGraphics = this.graphics;
        this.graphics = g;
        final GeneralPath savedLinePath = this.linePath;
        this.linePath = new GeneralPath();
        final int savedClipWindingRule = this.clipWindingRule;
        this.clipWindingRule = -1;
        final Area savedLastClip = this.lastClip;
        this.lastClip = null;
        final Shape savedInitialClip = this.initialClip;
        this.initialClip = null;
        final boolean savedFlipTG = this.flipTG;
        this.flipTG = true;
        this.setRenderingHints();
        this.processTilingPattern(pattern, color, colorSpace, patternMatrix);
        this.flipTG = savedFlipTG;
        this.graphics = savedGraphics;
        this.linePath = savedLinePath;
        this.lastClip = savedLastClip;
        this.initialClip = savedInitialClip;
        this.clipWindingRule = savedClipWindingRule;
    }
    
    private float clampColor(final float color) {
        return (color < 0.0f) ? 0.0f : ((color > 1.0f) ? 1.0f : color);
    }
    
    protected Paint getPaint(final PDColor color) throws IOException {
        final PDColorSpace colorSpace = color.getColorSpace();
        if (colorSpace instanceof PDSeparation && "None".equals(((PDSeparation)colorSpace).getColorantName())) {
            return new Color(0, 0, 0, 0);
        }
        if (!(colorSpace instanceof PDPattern)) {
            final float[] rgb = colorSpace.toRGB(color.getComponents());
            return new Color(this.clampColor(rgb[0]), this.clampColor(rgb[1]), this.clampColor(rgb[2]));
        }
        final PDPattern patternSpace = (PDPattern)colorSpace;
        final PDAbstractPattern pattern = patternSpace.getPattern(color);
        if (pattern instanceof PDTilingPattern) {
            final PDTilingPattern tilingPattern = (PDTilingPattern)pattern;
            if (tilingPattern.getPaintType() == 1) {
                return this.tilingPaintFactory.create(tilingPattern, null, null, this.xform);
            }
            return this.tilingPaintFactory.create(tilingPattern, patternSpace.getUnderlyingColorSpace(), color, this.xform);
        }
        else {
            final PDShadingPattern shadingPattern = (PDShadingPattern)pattern;
            final PDShading shading = shadingPattern.getShading();
            if (shading == null) {
                PageDrawer.LOG.error("shadingPattern is null, will be filled with transparency");
                return new Color(0, 0, 0, 0);
            }
            return shading.toPaint(Matrix.concatenate(this.getInitialMatrix(), shadingPattern.getMatrix()));
        }
    }
    
    private void setClip() {
        final Area clippingPath = this.getGraphicsState().getCurrentClippingPath();
        if (clippingPath != this.lastClip) {
            if (clippingPath.getPathIterator(null).isDone()) {
                this.graphics.setClip(new Rectangle());
            }
            else {
                this.graphics.setClip(clippingPath);
            }
            if (this.initialClip != null) {}
            this.lastClip = clippingPath;
        }
    }
    
    @Override
    public void beginText() throws IOException {
        this.setClip();
        this.beginTextClip();
    }
    
    @Override
    public void endText() throws IOException {
        this.endTextClip();
    }
    
    private void beginTextClip() {
        this.textClippings = new ArrayList<Shape>();
    }
    
    private void endTextClip() {
        final PDGraphicsState state = this.getGraphicsState();
        final RenderingMode renderingMode = state.getTextState().getRenderingMode();
        if (renderingMode.isClip() && !this.textClippings.isEmpty()) {
            final GeneralPath path = new GeneralPath();
            for (final Shape shape : this.textClippings) {
                path.append(shape, false);
            }
            state.intersectClippingPath(path);
            this.textClippings = new ArrayList<Shape>();
            this.lastClip = null;
        }
    }
    
    @Override
    protected void showFontGlyph(final Matrix textRenderingMatrix, final PDFont font, final int code, final Vector displacement) throws IOException {
        final AffineTransform at = textRenderingMatrix.createAffineTransform();
        at.concatenate(font.getFontMatrix().createAffineTransform());
        final Glyph2D glyph2D = this.createGlyph2D(font);
        this.drawGlyph2D(glyph2D, font, code, displacement, at);
    }
    
    private void drawGlyph2D(final Glyph2D glyph2D, final PDFont font, final int code, final Vector displacement, final AffineTransform at) throws IOException {
        final PDGraphicsState state = this.getGraphicsState();
        final RenderingMode renderingMode = state.getTextState().getRenderingMode();
        final GeneralPath path = glyph2D.getPathForCharacterCode(code);
        if (path != null) {
            if (!font.isEmbedded() && !font.isVertical() && !font.isStandard14() && font.hasExplicitWidth(code)) {
                final float fontWidth = font.getWidthFromFont(code);
                if (fontWidth > 0.0f && Math.abs(fontWidth - displacement.getX() * 1000.0f) > 1.0E-4) {
                    final float pdfWidth = displacement.getX() * 1000.0f;
                    at.scale(pdfWidth / fontWidth, 1.0);
                }
            }
            final Shape glyph = at.createTransformedShape(path);
            if (renderingMode.isFill()) {
                this.graphics.setComposite(state.getNonStrokingJavaComposite());
                this.graphics.setPaint(this.getNonStrokingPaint());
                this.setClip();
                if (this.isContentRendered()) {
                    this.graphics.fill(glyph);
                }
            }
            if (renderingMode.isStroke()) {
                this.graphics.setComposite(state.getStrokingJavaComposite());
                this.graphics.setPaint(this.getStrokingPaint());
                this.graphics.setStroke(this.getStroke());
                this.setClip();
                if (this.isContentRendered()) {
                    this.graphics.draw(glyph);
                }
            }
            if (renderingMode.isClip()) {
                this.textClippings.add(glyph);
            }
        }
    }
    
    @Override
    protected void showType3Glyph(final Matrix textRenderingMatrix, final PDType3Font font, final int code, final Vector displacement) throws IOException {
        final PDGraphicsState state = this.getGraphicsState();
        final RenderingMode renderingMode = state.getTextState().getRenderingMode();
        if (!RenderingMode.NEITHER.equals(renderingMode)) {
            super.showType3Glyph(textRenderingMatrix, font, code, displacement);
        }
    }
    
    private Glyph2D createGlyph2D(final PDFont font) throws IOException {
        Glyph2D glyph2D = this.fontGlyph2D.get(font);
        if (glyph2D != null) {
            return glyph2D;
        }
        if (font instanceof PDTrueTypeFont) {
            final PDTrueTypeFont ttfFont = (PDTrueTypeFont)font;
            glyph2D = new TTFGlyph2D(ttfFont);
        }
        else if (font instanceof PDType1Font) {
            final PDType1Font pdType1Font = (PDType1Font)font;
            glyph2D = new Type1Glyph2D(pdType1Font);
        }
        else if (font instanceof PDType1CFont) {
            final PDType1CFont type1CFont = (PDType1CFont)font;
            glyph2D = new Type1Glyph2D(type1CFont);
        }
        else {
            if (!(font instanceof PDType0Font)) {
                throw new IllegalStateException("Bad font type: " + font.getClass().getSimpleName());
            }
            final PDType0Font type0Font = (PDType0Font)font;
            if (type0Font.getDescendantFont() instanceof PDCIDFontType2) {
                glyph2D = new TTFGlyph2D(type0Font);
            }
            else if (type0Font.getDescendantFont() instanceof PDCIDFontType0) {
                final PDCIDFontType0 cidType0Font = (PDCIDFontType0)type0Font.getDescendantFont();
                glyph2D = new CIDType0Glyph2D(cidType0Font);
            }
        }
        if (glyph2D != null) {
            this.fontGlyph2D.put(font, glyph2D);
        }
        if (glyph2D == null) {
            throw new UnsupportedOperationException("No font for " + font.getName());
        }
        return glyph2D;
    }
    
    @Override
    public void appendRectangle(final Point2D p0, final Point2D p1, final Point2D p2, final Point2D p3) {
        this.linePath.moveTo((float)p0.getX(), (float)p0.getY());
        this.linePath.lineTo((float)p1.getX(), (float)p1.getY());
        this.linePath.lineTo((float)p2.getX(), (float)p2.getY());
        this.linePath.lineTo((float)p3.getX(), (float)p3.getY());
        this.linePath.closePath();
    }
    
    private Paint applySoftMaskToPaint(final Paint parentPaint, final PDSoftMask softMask) throws IOException {
        if (softMask == null || softMask.getGroup() == null) {
            return parentPaint;
        }
        PDColor backdropColor = null;
        if (COSName.LUMINOSITY.equals(softMask.getSubType())) {
            final COSArray backdropColorArray = softMask.getBackdropColor();
            final PDTransparencyGroup form = softMask.getGroup();
            final PDColorSpace colorSpace = form.getGroup().getColorSpace(form.getResources());
            if (colorSpace != null && backdropColorArray != null) {
                backdropColor = new PDColor(backdropColorArray, colorSpace);
            }
        }
        final TransparencyGroup transparencyGroup = new TransparencyGroup(softMask.getGroup(), true, softMask.getInitialTransformationMatrix(), backdropColor);
        final BufferedImage image = transparencyGroup.getImage();
        if (image == null) {
            return parentPaint;
        }
        BufferedImage gray = new BufferedImage(image.getWidth(), image.getHeight(), 10);
        if (COSName.ALPHA.equals(softMask.getSubType())) {
            gray.setData(image.getAlphaRaster());
        }
        else {
            if (!COSName.LUMINOSITY.equals(softMask.getSubType())) {
                throw new IOException("Invalid soft mask subtype.");
            }
            final Graphics g = gray.getGraphics();
            g.drawImage(image, 0, 0, null);
            g.dispose();
        }
        gray = this.adjustImage(gray);
        final Rectangle2D tpgBounds = transparencyGroup.getBounds();
        this.adjustRectangle(tpgBounds);
        return new SoftMask(parentPaint, gray, tpgBounds, backdropColor, softMask.getTransferFunction());
    }
    
    private void adjustRectangle(final Rectangle2D r) {
        final Matrix m = new Matrix(this.xform);
        final float scaleX = Math.abs(m.getScalingFactorX());
        final float scaleY = Math.abs(m.getScalingFactorY());
        final AffineTransform adjustedTransform = new AffineTransform(this.xform);
        adjustedTransform.scale(1.0 / scaleX, 1.0 / scaleY);
        r.setRect(adjustedTransform.createTransformedShape(r).getBounds2D());
    }
    
    private BufferedImage adjustImage(final BufferedImage gray) {
        final AffineTransform at = new AffineTransform(this.xform);
        final Matrix m = new Matrix(at);
        at.scale(1.0 / Math.abs(m.getScalingFactorX()), 1.0 / Math.abs(m.getScalingFactorY()));
        final Rectangle originalBounds = new Rectangle(gray.getWidth(), gray.getHeight());
        final Rectangle2D transformedBounds = at.createTransformedShape(originalBounds).getBounds2D();
        at.preConcatenate(AffineTransform.getTranslateInstance(-transformedBounds.getMinX(), -transformedBounds.getMinY()));
        final int width = (int)Math.ceil(transformedBounds.getWidth());
        final int height = (int)Math.ceil(transformedBounds.getHeight());
        final BufferedImage transformedGray = new BufferedImage(width, height, 10);
        final Graphics2D g2 = (Graphics2D)transformedGray.getGraphics();
        g2.drawImage(gray, at, null);
        g2.dispose();
        return transformedGray;
    }
    
    private Paint getStrokingPaint() throws IOException {
        return this.applySoftMaskToPaint(this.getPaint(this.getGraphicsState().getStrokingColor()), this.getGraphicsState().getSoftMask());
    }
    
    private Paint getNonStrokingPaint() throws IOException {
        return this.applySoftMaskToPaint(this.getPaint(this.getGraphicsState().getNonStrokingColor()), this.getGraphicsState().getSoftMask());
    }
    
    private BasicStroke getStroke() {
        final PDGraphicsState state = this.getGraphicsState();
        float lineWidth = this.transformWidth(state.getLineWidth());
        if (lineWidth < 0.25) {
            lineWidth = 0.25f;
        }
        final PDLineDashPattern dashPattern = state.getLineDashPattern();
        float phaseStart = (float)dashPattern.getPhase();
        float[] dashArray = this.getDashArray(dashPattern);
        phaseStart = this.transformWidth(phaseStart);
        if (dashArray.length == 0 || Float.isInfinite(phaseStart) || Float.isNaN(phaseStart)) {
            dashArray = null;
        }
        else {
            for (int i = 0; i < dashArray.length; ++i) {
                if (Float.isInfinite(dashArray[i]) || Float.isNaN(dashArray[i])) {
                    dashArray = null;
                    break;
                }
            }
        }
        final int lineCap = Math.min(2, Math.max(0, state.getLineCap()));
        final int lineJoin = Math.min(2, Math.max(0, state.getLineJoin()));
        float miterLimit = state.getMiterLimit();
        if (miterLimit < 1.0f) {
            PageDrawer.LOG.warn("Miter limit must be >= 1, value " + miterLimit + " is ignored");
            miterLimit = 10.0f;
        }
        return new BasicStroke(lineWidth, lineCap, lineJoin, miterLimit, dashArray, phaseStart);
    }
    
    private float[] getDashArray(final PDLineDashPattern dashPattern) {
        final float[] dashArray = dashPattern.getDashArray();
        if (PageDrawer.JAVA_VERSION < 10) {
            final float scalingFactorX = new Matrix(this.xform).getScalingFactorX();
            for (int i = 0; i < dashArray.length; ++i) {
                final float w = this.transformWidth(dashArray[i]);
                if (scalingFactorX < 0.5f) {
                    dashArray[i] = Math.max(w, 0.2f);
                }
                else {
                    dashArray[i] = Math.max(w, 0.062f);
                }
            }
        }
        else {
            for (int j = 0; j < dashArray.length; ++j) {
                dashArray[j] = this.transformWidth(dashArray[j]);
            }
        }
        return dashArray;
    }
    
    @Override
    public void strokePath() throws IOException {
        this.graphics.setComposite(this.getGraphicsState().getStrokingJavaComposite());
        this.graphics.setPaint(this.getStrokingPaint());
        this.graphics.setStroke(this.getStroke());
        this.setClip();
        if (this.isContentRendered()) {
            this.graphics.draw(this.linePath);
        }
        this.linePath.reset();
    }
    
    @Override
    public void fillPath(final int windingRule) throws IOException {
        this.graphics.setComposite(this.getGraphicsState().getNonStrokingJavaComposite());
        this.graphics.setPaint(this.getNonStrokingPaint());
        this.setClip();
        this.linePath.setWindingRule(windingRule);
        final Rectangle2D bounds = this.linePath.getBounds2D();
        final boolean noAntiAlias = this.isRectangular(this.linePath) && bounds.getWidth() > 1.0 && bounds.getHeight() > 1.0;
        if (noAntiAlias) {
            this.graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        }
        Shape shape;
        if (!(this.graphics.getPaint() instanceof Color)) {
            final Area area = new Area(this.linePath);
            area.intersect(new Area(this.graphics.getClip()));
            this.intersectShadingBBox(this.getGraphicsState().getNonStrokingColor(), area);
            shape = area;
        }
        else {
            shape = this.linePath;
        }
        if (this.isContentRendered()) {
            this.graphics.fill(shape);
        }
        this.linePath.reset();
        if (noAntiAlias) {
            this.setRenderingHints();
        }
    }
    
    private void intersectShadingBBox(final PDColor color, final Area area) throws IOException {
        if (color.getColorSpace() instanceof PDPattern) {
            final PDColorSpace colorSpace = color.getColorSpace();
            final PDAbstractPattern pat = ((PDPattern)colorSpace).getPattern(color);
            if (pat instanceof PDShadingPattern) {
                final PDShading shading = ((PDShadingPattern)pat).getShading();
                final PDRectangle bbox = shading.getBBox();
                if (bbox != null) {
                    final Matrix m = Matrix.concatenate(this.getInitialMatrix(), pat.getMatrix());
                    final Area bboxArea = new Area(bbox.transform(m));
                    area.intersect(bboxArea);
                }
            }
        }
    }
    
    private boolean isRectangular(final GeneralPath path) {
        final PathIterator iter = path.getPathIterator(null);
        final double[] coords = new double[6];
        int count = 0;
        final int[] xs = new int[4];
        final int[] ys = new int[4];
        while (!iter.isDone()) {
            switch (iter.currentSegment(coords)) {
                case 0: {
                    if (count == 0) {
                        xs[count] = (int)Math.floor(coords[0]);
                        ys[count] = (int)Math.floor(coords[1]);
                        ++count;
                        break;
                    }
                    return false;
                }
                case 1: {
                    if (count < 4) {
                        xs[count] = (int)Math.floor(coords[0]);
                        ys[count] = (int)Math.floor(coords[1]);
                        ++count;
                        break;
                    }
                    return false;
                }
                case 3: {
                    return false;
                }
            }
            iter.next();
        }
        return count == 4 && (xs[0] == xs[1] || xs[0] == xs[2] || ys[0] == ys[1] || ys[0] == ys[3]);
    }
    
    @Override
    public void fillAndStrokePath(final int windingRule) throws IOException {
        final GeneralPath path = (GeneralPath)this.linePath.clone();
        this.fillPath(windingRule);
        this.linePath = path;
        this.strokePath();
    }
    
    @Override
    public void clip(final int windingRule) {
        this.clipWindingRule = windingRule;
    }
    
    @Override
    public void moveTo(final float x, final float y) {
        this.linePath.moveTo(x, y);
    }
    
    @Override
    public void lineTo(final float x, final float y) {
        this.linePath.lineTo(x, y);
    }
    
    @Override
    public void curveTo(final float x1, final float y1, final float x2, final float y2, final float x3, final float y3) {
        this.linePath.curveTo(x1, y1, x2, y2, x3, y3);
    }
    
    @Override
    public Point2D getCurrentPoint() {
        return this.linePath.getCurrentPoint();
    }
    
    @Override
    public void closePath() {
        this.linePath.closePath();
    }
    
    @Override
    public void endPath() {
        if (this.clipWindingRule != -1) {
            this.linePath.setWindingRule(this.clipWindingRule);
            if (!this.linePath.getPathIterator(null).isDone()) {
                this.getGraphicsState().intersectClippingPath(this.linePath);
            }
            this.lastClip = null;
            this.clipWindingRule = -1;
        }
        this.linePath.reset();
    }
    
    @Override
    public void drawImage(final PDImage pdImage) throws IOException {
        if (pdImage instanceof PDImageXObject && this.isHiddenOCG(((PDImageXObject)pdImage).getOptionalContent())) {
            return;
        }
        if (!this.isContentRendered()) {
            return;
        }
        final Matrix ctm = this.getGraphicsState().getCurrentTransformationMatrix();
        final AffineTransform at = ctm.createAffineTransform();
        if (!pdImage.getInterpolate()) {
            final boolean isScaledUp = pdImage.getImage().getWidth() < Math.round(at.getScaleX()) || pdImage.getImage().getHeight() < Math.round(at.getScaleY());
            if (isScaledUp) {
                this.graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            }
        }
        if (pdImage.isStencil()) {
            if (this.getGraphicsState().getNonStrokingColor().getColorSpace() instanceof PDPattern) {
                final Paint paint = this.getNonStrokingPaint();
                final Rectangle2D unitRect = new Rectangle2D.Float(0.0f, 0.0f, 1.0f, 1.0f);
                final Rectangle2D bounds = at.createTransformedShape(unitRect).getBounds2D();
                final GraphicsConfiguration deviceConfiguration = this.graphics.getDeviceConfiguration();
                int w;
                int h;
                if (deviceConfiguration != null && deviceConfiguration.getBounds() != null) {
                    final Rectangle deviceBounds = deviceConfiguration.getBounds();
                    w = (int)Math.ceil(Math.min(bounds.getWidth(), deviceBounds.getWidth()));
                    h = (int)Math.ceil(Math.min(bounds.getHeight(), deviceBounds.getHeight()));
                }
                else {
                    w = (int)Math.ceil(bounds.getWidth());
                    h = (int)Math.ceil(bounds.getHeight());
                }
                final BufferedImage renderedPaint = new BufferedImage(w, h, 2);
                Graphics2D g = (Graphics2D)renderedPaint.getGraphics();
                g.translate(-bounds.getMinX(), -bounds.getMinY());
                g.setPaint(paint);
                g.setRenderingHints(this.graphics.getRenderingHints());
                g.fill(bounds);
                g.dispose();
                final BufferedImage mask = pdImage.getImage();
                final BufferedImage renderedMask = new BufferedImage(w, h, 1);
                g = (Graphics2D)renderedMask.getGraphics();
                g.translate(-bounds.getMinX(), -bounds.getMinY());
                final AffineTransform imageTransform = new AffineTransform(at);
                imageTransform.scale(1.0 / mask.getWidth(), -1.0 / mask.getHeight());
                imageTransform.translate(0.0, -mask.getHeight());
                g.setRenderingHints(this.graphics.getRenderingHints());
                g.drawImage(mask, imageTransform, null);
                g.dispose();
                final int[] transparent = new int[4];
                int[] alphaPixel = null;
                final WritableRaster raster = renderedPaint.getRaster();
                final WritableRaster alpha = renderedMask.getRaster();
                for (int y = 0; y < h; ++y) {
                    for (int x = 0; x < w; ++x) {
                        alphaPixel = alpha.getPixel(x, y, alphaPixel);
                        if (alphaPixel[0] == 255) {
                            raster.setPixel(x, y, transparent);
                        }
                    }
                }
                this.setClip();
                this.graphics.setComposite(this.getGraphicsState().getNonStrokingJavaComposite());
                if (this.isContentRendered()) {
                    this.graphics.drawImage(renderedPaint, AffineTransform.getTranslateInstance(bounds.getMinX(), bounds.getMinY()), null);
                }
            }
            else {
                final BufferedImage image = pdImage.getStencilImage(this.getNonStrokingPaint());
                this.drawBufferedImage(image, at);
            }
        }
        else if (this.subsamplingAllowed) {
            final int subsampling = this.getSubsampling(pdImage, at);
            this.drawBufferedImage(pdImage.getImage(null, subsampling), at);
        }
        else {
            this.drawBufferedImage(pdImage.getImage(), at);
        }
        if (!pdImage.getInterpolate()) {
            this.setRenderingHints();
        }
    }
    
    private int getSubsampling(final PDImage pdImage, final AffineTransform at) {
        final double scale = Math.abs(at.getDeterminant() * this.xform.getDeterminant());
        int subsampling = (int)Math.floor(Math.sqrt(pdImage.getWidth() * pdImage.getHeight() / scale));
        if (subsampling > 8) {
            subsampling = 8;
        }
        if (subsampling < 1) {
            subsampling = 1;
        }
        if (subsampling > pdImage.getWidth() || subsampling > pdImage.getHeight()) {
            subsampling = Math.min(pdImage.getWidth(), pdImage.getHeight());
        }
        return subsampling;
    }
    
    private void drawBufferedImage(BufferedImage image, final AffineTransform at) throws IOException {
        this.graphics.setComposite(this.getGraphicsState().getNonStrokingJavaComposite());
        this.setClip();
        final AffineTransform imageTransform = new AffineTransform(at);
        final int width = image.getWidth();
        final int height = image.getHeight();
        imageTransform.scale(1.0 / width, -1.0 / height);
        imageTransform.translate(0.0, -height);
        final PDSoftMask softMask = this.getGraphicsState().getSoftMask();
        if (softMask != null) {
            final Rectangle2D rectangle = new Rectangle2D.Float(0.0f, 0.0f, (float)width, (float)height);
            Paint awtPaint = new TexturePaint(image, rectangle);
            awtPaint = this.applySoftMaskToPaint(awtPaint, softMask);
            this.graphics.setPaint(awtPaint);
            final AffineTransform originalTransform = this.graphics.getTransform();
            this.graphics.transform(imageTransform);
            this.graphics.fill(rectangle);
            this.graphics.setTransform(originalTransform);
        }
        else {
            final COSBase transfer = this.getGraphicsState().getTransfer();
            if (transfer instanceof COSArray || transfer instanceof COSDictionary) {
                image = this.applyTransferFunction(image, transfer);
            }
            final Matrix imageTransformMatrix = new Matrix(imageTransform);
            final AffineTransform graphicsTransformA = this.graphics.getTransform();
            final Matrix graphicsTransformMatrix = new Matrix(graphicsTransformA);
            final float scaleX = Math.abs(imageTransformMatrix.getScalingFactorX() * graphicsTransformMatrix.getScalingFactorX());
            final float scaleY = Math.abs(imageTransformMatrix.getScalingFactorY() * graphicsTransformMatrix.getScalingFactorY());
            if ((scaleX < this.imageDownscalingOptimizationThreshold || scaleY < this.imageDownscalingOptimizationThreshold) && RenderingHints.VALUE_RENDER_QUALITY.equals(this.graphics.getRenderingHint(RenderingHints.KEY_RENDERING)) && RenderingHints.VALUE_INTERPOLATION_BICUBIC.equals(this.graphics.getRenderingHint(RenderingHints.KEY_INTERPOLATION))) {
                final int w = Math.round(image.getWidth() * scaleX);
                final int h = Math.round(image.getHeight() * scaleY);
                if (w < 1 || h < 1) {
                    this.graphics.drawImage(image, imageTransform, null);
                    return;
                }
                final Image imageToDraw = image.getScaledInstance(w, h, 4);
                imageTransform.scale(1.0f / w * image.getWidth(), 1.0f / h * image.getHeight());
                imageTransform.preConcatenate(graphicsTransformA);
                this.graphics.setTransform(new AffineTransform());
                this.graphics.drawImage(imageToDraw, imageTransform, null);
                this.graphics.setTransform(graphicsTransformA);
            }
            else {
                this.graphics.drawImage(image, imageTransform, null);
            }
        }
    }
    
    private BufferedImage applyTransferFunction(final BufferedImage image, final COSBase transfer) throws IOException {
        BufferedImage bim;
        if (image.getColorModel().hasAlpha()) {
            bim = new BufferedImage(image.getWidth(), image.getHeight(), 2);
        }
        else {
            bim = new BufferedImage(image.getWidth(), image.getHeight(), 1);
        }
        PDFunction rf;
        PDFunction gf;
        PDFunction bf;
        Integer[] rMap;
        Integer[] gMap;
        Integer[] bMap;
        if (transfer instanceof COSArray) {
            final COSArray ar = (COSArray)transfer;
            rf = PDFunction.create(ar.getObject(0));
            gf = PDFunction.create(ar.getObject(1));
            bf = PDFunction.create(ar.getObject(2));
            rMap = new Integer[256];
            gMap = new Integer[256];
            bMap = new Integer[256];
        }
        else {
            rf = (bf = (gf = PDFunction.create(transfer)));
            rMap = (bMap = (gMap = new Integer[256]));
        }
        final float[] input = { 0.0f };
        for (int x = 0; x < image.getWidth(); ++x) {
            for (int y = 0; y < image.getHeight(); ++y) {
                final int rgb = image.getRGB(x, y);
                final int ri = rgb >> 16 & 0xFF;
                final int gi = rgb >> 8 & 0xFF;
                final int bi = rgb & 0xFF;
                int ro;
                if (rMap[ri] != null) {
                    ro = rMap[ri];
                }
                else {
                    input[0] = (ri & 0xFF) / 255.0f;
                    ro = (int)(rf.eval(input)[0] * 255.0f);
                    rMap[ri] = ro;
                }
                int go;
                if (gMap[gi] != null) {
                    go = gMap[gi];
                }
                else {
                    input[0] = (gi & 0xFF) / 255.0f;
                    go = (int)(gf.eval(input)[0] * 255.0f);
                    gMap[gi] = go;
                }
                int bo;
                if (bMap[bi] != null) {
                    bo = bMap[bi];
                }
                else {
                    input[0] = (bi & 0xFF) / 255.0f;
                    bo = (int)(bf.eval(input)[0] * 255.0f);
                    bMap[bi] = bo;
                }
                bim.setRGB(x, y, (rgb & 0xFF000000) | ro << 16 | go << 8 | bo);
            }
        }
        return bim;
    }
    
    @Override
    public void shadingFill(final COSName shadingName) throws IOException {
        final PDShading shading = this.getResources().getShading(shadingName);
        if (shading == null) {
            PageDrawer.LOG.error("shading " + shadingName + " does not exist in resources dictionary");
            return;
        }
        final Matrix ctm = this.getGraphicsState().getCurrentTransformationMatrix();
        Paint paint = shading.toPaint(ctm);
        paint = this.applySoftMaskToPaint(paint, this.getGraphicsState().getSoftMask());
        this.graphics.setComposite(this.getGraphicsState().getNonStrokingJavaComposite());
        this.graphics.setPaint(paint);
        this.graphics.setClip(null);
        this.lastClip = null;
        final PDRectangle bbox = shading.getBBox();
        Area area;
        if (bbox != null) {
            area = new Area(bbox.transform(ctm));
            area.intersect(this.getGraphicsState().getCurrentClippingPath());
        }
        else {
            area = this.getGraphicsState().getCurrentClippingPath();
        }
        if (this.isContentRendered()) {
            this.graphics.fill(area);
        }
    }
    
    @Override
    public void showAnnotation(final PDAnnotation annotation) throws IOException {
        this.lastClip = null;
        int deviceType = -1;
        if (this.graphics.getDeviceConfiguration() != null && this.graphics.getDeviceConfiguration().getDevice() != null) {
            deviceType = this.graphics.getDeviceConfiguration().getDevice().getType();
        }
        if (deviceType == 1 && !annotation.isPrinted()) {
            return;
        }
        if (deviceType == 0 && annotation.isNoView()) {
            return;
        }
        if (annotation.isHidden()) {
            return;
        }
        if (annotation.isInvisible() && annotation instanceof PDAnnotationUnknown) {
            return;
        }
        if (this.isHiddenOCG(annotation.getOptionalContent())) {
            return;
        }
        final PDAppearanceDictionary appearance = annotation.getAppearance();
        if (appearance == null || appearance.getNormalAppearance() == null) {
            annotation.constructAppearances(this.renderer.document);
        }
        if (annotation.isNoRotate() && this.getCurrentPage().getRotation() != 0) {
            final PDRectangle rect = annotation.getRectangle();
            final AffineTransform savedTransform = this.graphics.getTransform();
            this.graphics.rotate(Math.toRadians(this.getCurrentPage().getRotation()), rect.getLowerLeftX(), rect.getUpperRightY());
            super.showAnnotation(annotation);
            this.graphics.setTransform(savedTransform);
        }
        else {
            super.showAnnotation(annotation);
        }
    }
    
    @Override
    public void showForm(final PDFormXObject form) throws IOException {
        if (this.isHiddenOCG(form.getOptionalContent())) {
            return;
        }
        if (this.isContentRendered()) {
            super.showForm(form);
        }
    }
    
    @Override
    public void showTransparencyGroup(final PDTransparencyGroup form) throws IOException {
        if (this.isHiddenOCG(form.getOptionalContent())) {
            return;
        }
        if (!this.isContentRendered()) {
            return;
        }
        final TransparencyGroup group = new TransparencyGroup(form, false, this.getGraphicsState().getCurrentTransformationMatrix(), (PDColor)null);
        final BufferedImage image = group.getImage();
        if (image == null) {
            return;
        }
        this.graphics.setComposite(this.getGraphicsState().getNonStrokingJavaComposite());
        this.setClip();
        final PDRectangle bbox = group.getBBox();
        final AffineTransform savedTransform = this.graphics.getTransform();
        final Matrix m = new Matrix(this.xform);
        final float xScale = Math.abs(m.getScalingFactorX());
        final float yScale = Math.abs(m.getScalingFactorY());
        final AffineTransform transform = new AffineTransform(this.xform);
        transform.scale(1.0 / xScale, 1.0 / yScale);
        this.graphics.setTransform(transform);
        final float x = bbox.getLowerLeftX() - this.pageSize.getLowerLeftX();
        final float y = this.pageSize.getUpperRightY() - bbox.getUpperRightY();
        if (this.flipTG) {
            this.graphics.translate(0, image.getHeight());
            this.graphics.scale(1.0, -1.0);
        }
        else {
            this.graphics.translate(x * xScale, y * yScale);
        }
        final PDSoftMask softMask = this.getGraphicsState().getSoftMask();
        if (softMask != null) {
            Paint awtPaint = new TexturePaint(image, new Rectangle2D.Float(0.0f, 0.0f, (float)image.getWidth(), (float)image.getHeight()));
            awtPaint = this.applySoftMaskToPaint(awtPaint, softMask);
            this.graphics.setPaint(awtPaint);
            if (this.isContentRendered()) {
                this.graphics.fill(new Rectangle2D.Float(0.0f, 0.0f, bbox.getWidth() * xScale, bbox.getHeight() * yScale));
            }
        }
        else if (this.isContentRendered()) {
            try {
                this.graphics.drawImage(image, null, null);
            }
            catch (final InternalError ie) {
                PageDrawer.LOG.error("Exception drawing image, see JDK-6689349, try rendering into a BufferedImage instead", ie);
            }
        }
        this.graphics.setTransform(savedTransform);
    }
    
    private boolean hasBlendMode(final PDTransparencyGroup group, final Set<COSBase> groupsDone) {
        if (groupsDone.contains(group.getCOSObject())) {
            return false;
        }
        groupsDone.add(group.getCOSObject());
        final PDResources resources = group.getResources();
        if (resources == null) {
            return false;
        }
        for (final COSName name : resources.getExtGStateNames()) {
            final PDExtendedGraphicsState extGState = resources.getExtGState(name);
            if (extGState == null) {
                continue;
            }
            final BlendMode blendMode = extGState.getBlendMode();
            if (blendMode != BlendMode.NORMAL) {
                return true;
            }
        }
        for (final COSName name : resources.getXObjectNames()) {
            PDXObject xObject;
            try {
                xObject = resources.getXObject(name);
            }
            catch (final IOException ex) {
                continue;
            }
            if (xObject instanceof PDTransparencyGroup && this.hasBlendMode((PDTransparencyGroup)xObject, groupsDone)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void beginMarkedContentSequence(final COSName tag, final COSDictionary properties) {
        if (this.nestedHiddenOCGCount > 0) {
            ++this.nestedHiddenOCGCount;
            return;
        }
        if (tag == null || this.getPage().getResources() == null) {
            return;
        }
        if (this.isHiddenOCG(this.getPage().getResources().getProperties(tag))) {
            this.nestedHiddenOCGCount = 1;
        }
    }
    
    @Override
    public void endMarkedContentSequence() {
        if (this.nestedHiddenOCGCount > 0) {
            --this.nestedHiddenOCGCount;
        }
    }
    
    private boolean isContentRendered() {
        return this.nestedHiddenOCGCount <= 0;
    }
    
    private boolean isHiddenOCG(final PDPropertyList propertyList) {
        if (propertyList instanceof PDOptionalContentGroup) {
            final PDOptionalContentGroup group = (PDOptionalContentGroup)propertyList;
            final PDOptionalContentGroup.RenderState printState = group.getRenderState(this.destination);
            if (printState == null) {
                if (!this.getRenderer().isGroupEnabled(group)) {
                    return true;
                }
            }
            else if (PDOptionalContentGroup.RenderState.OFF.equals(printState)) {
                return true;
            }
        }
        else if (propertyList instanceof PDOptionalContentMembershipDictionary) {
            return this.isHiddenOCMD((PDOptionalContentMembershipDictionary)propertyList);
        }
        return false;
    }
    
    private boolean isHiddenOCMD(final PDOptionalContentMembershipDictionary ocmd) {
        if (ocmd.getCOSObject().getCOSArray(COSName.VE) != null) {
            PageDrawer.LOG.info("/VE entry ignored in Optional Content Membership Dictionary");
        }
        final List<Boolean> visibles = new ArrayList<Boolean>();
        for (final PDPropertyList prop : ocmd.getOCGs()) {
            visibles.add(!this.isHiddenOCG(prop));
        }
        final COSName visibilityPolicy = ocmd.getVisibilityPolicy();
        if (COSName.ANY_OFF.equals(visibilityPolicy)) {
            for (final boolean visible : visibles) {
                if (!visible) {
                    return false;
                }
            }
            return true;
        }
        if (COSName.ALL_ON.equals(visibilityPolicy)) {
            for (final boolean visible : visibles) {
                if (!visible) {
                    return true;
                }
            }
            return false;
        }
        if (COSName.ALL_OFF.equals(visibilityPolicy)) {
            for (final boolean visible : visibles) {
                if (visible) {
                    return true;
                }
            }
            return false;
        }
        for (final boolean visible : visibles) {
            if (visible) {
                return false;
            }
        }
        return true;
    }
    
    private static int getJavaVersion() {
        final String version = System.getProperty("java.specification.version");
        final StringTokenizer st = new StringTokenizer(version, ".");
        try {
            final int major = Integer.parseInt(st.nextToken());
            int minor = 0;
            if (st.hasMoreTokens()) {
                minor = Integer.parseInt(st.nextToken());
            }
            return (major == 1) ? minor : major;
        }
        catch (final NumberFormatException nfe) {
            return 0;
        }
    }
    
    static {
        LOG = LogFactory.getLog(PageDrawer.class);
        JAVA_VERSION = getJavaVersion();
    }
    
    private final class TransparencyGroup
    {
        private final BufferedImage image;
        private final PDRectangle bbox;
        private final int minX;
        private final int minY;
        private final int maxX;
        private final int maxY;
        private final int width;
        private final int height;
        private final float scaleX;
        private final float scaleY;
        
        private TransparencyGroup(final PDTransparencyGroup form, final boolean isSoftMask, final Matrix ctm, final PDColor backdropColor) throws IOException {
            final Graphics2D savedGraphics = PageDrawer.this.graphics;
            final Area savedLastClip = PageDrawer.this.lastClip;
            final Shape savedInitialClip = PageDrawer.this.initialClip;
            final Matrix transform = Matrix.concatenate(ctm, form.getMatrix());
            final GeneralPath transformedBox = form.getBBox().transform(transform);
            final Area clip = (Area)PageDrawer.this.getGraphicsState().getCurrentClippingPath().clone();
            clip.intersect(new Area(transformedBox));
            final Rectangle2D clipRect = clip.getBounds2D();
            final Matrix m = new Matrix(PageDrawer.this.xform);
            this.scaleX = Math.abs(m.getScalingFactorX());
            this.scaleY = Math.abs(m.getScalingFactorY());
            if (clipRect.isEmpty()) {
                this.image = null;
                this.bbox = null;
                this.minX = 0;
                this.minY = 0;
                this.maxX = 0;
                this.maxY = 0;
                this.width = 0;
                this.height = 0;
                return;
            }
            this.bbox = new PDRectangle((float)clipRect.getX(), (float)clipRect.getY(), (float)clipRect.getWidth(), (float)clipRect.getHeight());
            final AffineTransform dpiTransform = AffineTransform.getScaleInstance(this.scaleX, this.scaleY);
            final Rectangle2D bounds = dpiTransform.createTransformedShape(clip.getBounds2D()).getBounds2D();
            this.minX = (int)Math.floor(bounds.getMinX());
            this.minY = (int)Math.floor(bounds.getMinY());
            this.maxX = (int)Math.floor(bounds.getMaxX()) + 1;
            this.maxY = (int)Math.floor(bounds.getMaxY()) + 1;
            this.width = this.maxX - this.minX;
            this.height = this.maxY - this.minY;
            if (this.isGray(form.getGroup().getColorSpace(form.getResources()))) {
                this.image = this.create2ByteGrayAlphaImage(this.width, this.height);
            }
            else {
                this.image = new BufferedImage(this.width, this.height, 2);
            }
            boolean needsBackdrop = !isSoftMask && !form.getGroup().isIsolated() && PageDrawer.this.hasBlendMode(form, new HashSet());
            BufferedImage backdropImage = null;
            int backdropX = 0;
            int backdropY = 0;
            if (needsBackdrop) {
                if (PageDrawer.this.transparencyGroupStack.isEmpty()) {
                    backdropImage = PageDrawer.this.renderer.getPageImage();
                    needsBackdrop = (backdropImage != null);
                    backdropX = this.minX;
                    backdropY = ((backdropImage != null) ? (backdropImage.getHeight() - this.maxY) : 0);
                }
                else {
                    final TransparencyGroup parentGroup = PageDrawer.this.transparencyGroupStack.peek();
                    backdropImage = parentGroup.image;
                    backdropX = this.minX - parentGroup.minX;
                    backdropY = parentGroup.maxY - this.maxY;
                }
            }
            Graphics2D g = this.image.createGraphics();
            if (needsBackdrop) {
                g.drawImage(backdropImage, 0, 0, this.width, this.height, backdropX, backdropY, backdropX + this.width, backdropY + this.height, null);
                g = new GroupGraphics(this.image, g);
            }
            if (isSoftMask && backdropColor != null) {
                g.setBackground(new Color(backdropColor.toRGB()));
                g.clearRect(0, 0, this.width, this.height);
            }
            g.translate(0, this.image.getHeight());
            g.scale(1.0, -1.0);
            final boolean savedFlipTG = PageDrawer.this.flipTG;
            PageDrawer.this.flipTG = false;
            g.transform(dpiTransform);
            final AffineTransform xformOriginal = PageDrawer.this.xform;
            PageDrawer.this.xform = AffineTransform.getScaleInstance(this.scaleX, this.scaleY);
            final PDRectangle pageSizeOriginal = PageDrawer.this.pageSize;
            PageDrawer.this.pageSize = new PDRectangle(this.minX / this.scaleX, this.minY / this.scaleY, (float)bounds.getWidth() / this.scaleX, (float)bounds.getHeight() / this.scaleY);
            final int clipWindingRuleOriginal = PageDrawer.this.clipWindingRule;
            PageDrawer.this.clipWindingRule = -1;
            final GeneralPath linePathOriginal = PageDrawer.this.linePath;
            PageDrawer.this.linePath = new GeneralPath();
            g.translate(-clipRect.getX(), -clipRect.getY());
            PageDrawer.this.graphics = g;
            PageDrawer.this.setRenderingHints();
            try {
                if (isSoftMask) {
                    PageDrawer.this.processSoftMask(form);
                }
                else {
                    PageDrawer.this.transparencyGroupStack.push(this);
                    PageDrawer.this.processTransparencyGroup(form);
                    if (!PageDrawer.this.transparencyGroupStack.isEmpty()) {
                        PageDrawer.this.transparencyGroupStack.pop();
                    }
                }
            }
            finally {
                PageDrawer.this.flipTG = savedFlipTG;
                PageDrawer.this.lastClip = savedLastClip;
                PageDrawer.this.graphics.dispose();
                PageDrawer.this.graphics = savedGraphics;
                PageDrawer.this.initialClip = savedInitialClip;
                PageDrawer.this.clipWindingRule = clipWindingRuleOriginal;
                PageDrawer.this.linePath = linePathOriginal;
                PageDrawer.this.pageSize = pageSizeOriginal;
                PageDrawer.this.xform = xformOriginal;
                if (needsBackdrop) {
                    ((GroupGraphics)g).removeBackdrop(backdropImage, backdropX, backdropY);
                }
            }
        }
        
        private BufferedImage create2ByteGrayAlphaImage(final int width, final int height) {
            final int[] bandOffsets = { 1, 0 };
            final int bands = bandOffsets.length;
            final ColorModel CM_GRAY_ALPHA = new ComponentColorModel(ColorSpace.getInstance(1003), true, false, 3, 0);
            final DataBuffer buffer = new DataBufferByte(width * height * bands);
            final WritableRaster raster = Raster.createInterleavedRaster(buffer, width, height, width * bands, bands, bandOffsets, new Point(0, 0));
            return new BufferedImage(CM_GRAY_ALPHA, raster, false, null);
        }
        
        private boolean isGray(final PDColorSpace colorSpace) {
            if (colorSpace instanceof PDDeviceGray) {
                return true;
            }
            if (colorSpace instanceof PDICCBased) {
                try {
                    return ((PDICCBased)colorSpace).getAlternateColorSpace() instanceof PDDeviceGray;
                }
                catch (final IOException ex) {
                    return false;
                }
            }
            return false;
        }
        
        public BufferedImage getImage() {
            return this.image;
        }
        
        public PDRectangle getBBox() {
            return this.bbox;
        }
        
        public Rectangle2D getBounds() {
            Point2D size = new Point2D.Double(PageDrawer.this.pageSize.getWidth(), PageDrawer.this.pageSize.getHeight());
            final AffineTransform dpiTransform = AffineTransform.getScaleInstance(this.scaleX, this.scaleY);
            size = dpiTransform.transform(size, size);
            return new Rectangle2D.Double(this.minX - PageDrawer.this.pageSize.getLowerLeftX() * this.scaleX, size.getY() - this.minY - this.height + PageDrawer.this.pageSize.getLowerLeftY() * this.scaleY, this.width, this.height);
        }
    }
}
