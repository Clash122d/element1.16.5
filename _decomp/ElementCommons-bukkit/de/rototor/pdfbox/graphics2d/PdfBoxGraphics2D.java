// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.awt.Graphics;
import java.awt.geom.Area;
import java.awt.Polygon;
import java.awt.geom.Path2D;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.geom.Line2D;
import java.util.Iterator;
import java.awt.geom.PathIterator;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.FontMetrics;
import java.awt.GraphicsConfiguration;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern;
import java.awt.font.GlyphVector;
import java.awt.FontFormatException;
import java.awt.font.TextLayout;
import java.awt.geom.Rectangle2D;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.util.Matrix;
import java.awt.Rectangle;
import java.text.AttributedCharacterIterator;
import java.awt.font.TextAttribute;
import java.text.AttributedString;
import java.awt.image.renderable.RenderableImage;
import java.util.Hashtable;
import java.awt.image.WritableRaster;
import java.awt.image.RenderedImage;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImageOp;
import java.awt.BasicStroke;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.PDResources;
import java.awt.font.FontRenderContext;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import java.util.ArrayList;
import java.io.IOException;
import java.awt.RenderingHints;
import java.util.Map;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.awt.Shape;
import java.awt.Composite;
import java.awt.Font;
import java.awt.Color;
import java.awt.Stroke;
import java.awt.Paint;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import java.awt.Graphics2D;

public class PdfBoxGraphics2D extends Graphics2D
{
    private final PDFormXObject xFormObject;
    private final Graphics2D calcGfx;
    private final PDPageContentStream contentStream;
    private BufferedImage calcImage;
    private PDDocument document;
    private final AffineTransform baseTransform;
    private AffineTransform transform;
    private IPdfBoxGraphics2DImageEncoder imageEncoder;
    private IPdfBoxGraphics2DColorMapper colorMapper;
    private IPdfBoxGraphics2DPaintApplier paintApplier;
    private IPdfBoxGraphics2DFontTextDrawer fontTextDrawer;
    private IPdfBoxGraphics2DDrawControl drawControl;
    private Paint paint;
    private Stroke stroke;
    private Color xorColor;
    private Font font;
    private Composite composite;
    private Shape clipShape;
    private Color backgroundColor;
    private final CopyInfo copyInfo;
    private final PDRectangle bbox;
    private int saveCounter;
    private final List<CopyInfo> copyList;
    public static boolean ENABLE_CHILD_CREATING_DEBUG;
    private final IPdfBoxGraphics2DDrawControl.IDrawControlEnv drawControlEnv;
    private final IPdfBoxGraphics2DFontTextDrawer.IFontTextDrawerEnv fontDrawerEnv;
    private final PaintEnvImpl paintEnv;
    private Map<RenderingHints.Key, Object> renderingHints;
    private boolean hasPathOnStream;
    
    public void setColorMapper(final IPdfBoxGraphics2DColorMapper colorMapper) {
        this.colorMapper = colorMapper;
    }
    
    public void setImageEncoder(final IPdfBoxGraphics2DImageEncoder imageEncoder) {
        this.imageEncoder = imageEncoder;
    }
    
    public void setPaintApplier(final IPdfBoxGraphics2DPaintApplier paintApplier) {
        this.paintApplier = paintApplier;
    }
    
    public void setDrawControl(final IPdfBoxGraphics2DDrawControl drawControl) {
        this.drawControl = drawControl;
    }
    
    public PdfBoxGraphics2D(final PDDocument document, final int pixelWidth, final int pixelHeight) throws IOException {
        this(document, new PDRectangle((float)pixelWidth, (float)pixelHeight));
    }
    
    public PdfBoxGraphics2D(final PDDocument document, final float pixelWidth, final float pixelHeight) throws IOException {
        this(document, new PDRectangle(pixelWidth, pixelHeight));
    }
    
    public void setFontTextDrawer(final IPdfBoxGraphics2DFontTextDrawer fontTextDrawer) {
        this.fontTextDrawer = fontTextDrawer;
    }
    
    public PdfBoxGraphics2D(final PDDocument document, final PDRectangle bbox) throws IOException {
        this(document, bbox, null);
    }
    
    PdfBoxGraphics2D(final PDDocument document, final PDRectangle bbox, final PdfBoxGraphics2D parentGfx) throws IOException {
        this.transform = new AffineTransform();
        this.imageEncoder = new PdfBoxGraphics2DLosslessImageEncoder();
        this.colorMapper = new PdfBoxGraphics2DColorMapper();
        this.paintApplier = new PdfBoxGraphics2DPaintApplier();
        this.fontTextDrawer = new PdfBoxGraphics2DFontTextDrawer();
        this.drawControl = PdfBoxGraphics2DDrawControlDefault.INSTANCE;
        this.saveCounter = 0;
        this.copyList = new ArrayList<CopyInfo>();
        this.drawControlEnv = new IPdfBoxGraphics2DDrawControl.IDrawControlEnv() {
            @Override
            public Paint getPaint() {
                return PdfBoxGraphics2D.this.paint;
            }
            
            @Override
            public PdfBoxGraphics2D getGraphics() {
                return PdfBoxGraphics2D.this;
            }
        };
        this.fontDrawerEnv = new IPdfBoxGraphics2DFontTextDrawer.IFontTextDrawerEnv() {
            @Override
            public PDDocument getDocument() {
                return PdfBoxGraphics2D.this.document;
            }
            
            @Override
            public PDPageContentStream getContentStream() {
                return PdfBoxGraphics2D.this.contentStream;
            }
            
            @Override
            public Font getFont() {
                return PdfBoxGraphics2D.this.font;
            }
            
            @Override
            public Paint getPaint() {
                return PdfBoxGraphics2D.this.paint;
            }
            
            @Override
            public void applyPaint(final Paint paint, final Shape shapeToDraw) throws IOException {
                final PDShading pdShading = PdfBoxGraphics2D.this.applyPaint(paint, shapeToDraw);
                if (pdShading != null) {
                    PdfBoxGraphics2D.this.applyShadingAsColor(pdShading);
                }
            }
            
            @Override
            public FontRenderContext getFontRenderContext() {
                return PdfBoxGraphics2D.this.getFontRenderContext();
            }
            
            @Override
            public PDRectangle getGraphicsBBox() {
                return PdfBoxGraphics2D.this.bbox;
            }
            
            @Override
            public PDResources getResources() {
                return PdfBoxGraphics2D.this.xFormObject.getResources();
            }
            
            @Override
            public Graphics2D getCalculationGraphics() {
                return PdfBoxGraphics2D.this.calcGfx;
            }
            
            @Override
            public void applyStroke(final Stroke stroke) throws IOException {
                PdfBoxGraphics2D.this.applyStroke(stroke);
            }
            
            @Override
            public AffineTransform getCurrentEffectiveTransform() {
                return PdfBoxGraphics2D.this.getCurrentEffectiveTransform();
            }
        };
        this.paintEnv = new PaintEnvImpl();
        this.renderingHints = new HashMap<RenderingHints.Key, Object>();
        this.hasPathOnStream = false;
        this.document = document;
        this.bbox = bbox;
        final PDAppearanceStream appearance = new PDAppearanceStream(document);
        (this.xFormObject = appearance).setResources(new PDResources());
        this.xFormObject.setBBox(bbox);
        this.contentStream = new PDPageContentStream(document, appearance, this.xFormObject.getStream().createOutputStream(COSName.FLATE_DECODE));
        this.contentStreamSaveState();
        if (parentGfx != null) {
            this.colorMapper = parentGfx.colorMapper;
            this.fontTextDrawer = parentGfx.fontTextDrawer;
            this.imageEncoder = parentGfx.imageEncoder;
            this.paintApplier = parentGfx.paintApplier;
        }
        (this.baseTransform = new AffineTransform()).translate(0.0, bbox.getHeight());
        this.baseTransform.scale(1.0, -1.0);
        this.calcImage = new BufferedImage(100, 100, 6);
        this.calcGfx = this.calcImage.createGraphics();
        this.font = this.calcGfx.getFont();
        this.copyInfo = null;
    }
    
    public PDFormXObject getXFormObject() {
        if (this.document != null) {
            throw new IllegalStateException("You can only get the XformObject after you disposed the Graphics2D!");
        }
        if (this.copyInfo != null) {
            throw new IllegalStateException("You can not get the Xform stream from the copy");
        }
        return this.xFormObject;
    }
    
    private PdfBoxGraphics2D(final PdfBoxGraphics2D gfx) throws IOException {
        this.transform = new AffineTransform();
        this.imageEncoder = new PdfBoxGraphics2DLosslessImageEncoder();
        this.colorMapper = new PdfBoxGraphics2DColorMapper();
        this.paintApplier = new PdfBoxGraphics2DPaintApplier();
        this.fontTextDrawer = new PdfBoxGraphics2DFontTextDrawer();
        this.drawControl = PdfBoxGraphics2DDrawControlDefault.INSTANCE;
        this.saveCounter = 0;
        this.copyList = new ArrayList<CopyInfo>();
        this.drawControlEnv = new IPdfBoxGraphics2DDrawControl.IDrawControlEnv() {
            @Override
            public Paint getPaint() {
                return PdfBoxGraphics2D.this.paint;
            }
            
            @Override
            public PdfBoxGraphics2D getGraphics() {
                return PdfBoxGraphics2D.this;
            }
        };
        this.fontDrawerEnv = new IPdfBoxGraphics2DFontTextDrawer.IFontTextDrawerEnv() {
            @Override
            public PDDocument getDocument() {
                return PdfBoxGraphics2D.this.document;
            }
            
            @Override
            public PDPageContentStream getContentStream() {
                return PdfBoxGraphics2D.this.contentStream;
            }
            
            @Override
            public Font getFont() {
                return PdfBoxGraphics2D.this.font;
            }
            
            @Override
            public Paint getPaint() {
                return PdfBoxGraphics2D.this.paint;
            }
            
            @Override
            public void applyPaint(final Paint paint, final Shape shapeToDraw) throws IOException {
                final PDShading pdShading = PdfBoxGraphics2D.this.applyPaint(paint, shapeToDraw);
                if (pdShading != null) {
                    PdfBoxGraphics2D.this.applyShadingAsColor(pdShading);
                }
            }
            
            @Override
            public FontRenderContext getFontRenderContext() {
                return PdfBoxGraphics2D.this.getFontRenderContext();
            }
            
            @Override
            public PDRectangle getGraphicsBBox() {
                return PdfBoxGraphics2D.this.bbox;
            }
            
            @Override
            public PDResources getResources() {
                return PdfBoxGraphics2D.this.xFormObject.getResources();
            }
            
            @Override
            public Graphics2D getCalculationGraphics() {
                return PdfBoxGraphics2D.this.calcGfx;
            }
            
            @Override
            public void applyStroke(final Stroke stroke) throws IOException {
                PdfBoxGraphics2D.this.applyStroke(stroke);
            }
            
            @Override
            public AffineTransform getCurrentEffectiveTransform() {
                return PdfBoxGraphics2D.this.getCurrentEffectiveTransform();
            }
        };
        this.paintEnv = new PaintEnvImpl();
        this.renderingHints = new HashMap<RenderingHints.Key, Object>();
        this.hasPathOnStream = false;
        final CopyInfo info = new CopyInfo();
        info.creatingContextInfo = this.gatherContext();
        info.copy = this;
        info.sourceGfx = gfx;
        gfx.copyList.add(info);
        this.copyInfo = info;
        this.hasPathOnStream = false;
        this.document = gfx.document;
        this.bbox = gfx.bbox;
        this.xFormObject = gfx.xFormObject;
        this.contentStream = gfx.contentStream;
        this.baseTransform = gfx.baseTransform;
        this.transform = (AffineTransform)gfx.transform.clone();
        this.calcGfx = gfx.calcGfx;
        this.calcImage = gfx.calcImage;
        this.font = gfx.font;
        this.stroke = gfx.stroke;
        this.paint = gfx.paint;
        this.clipShape = gfx.clipShape;
        this.backgroundColor = gfx.backgroundColor;
        this.colorMapper = gfx.colorMapper;
        this.fontTextDrawer = gfx.fontTextDrawer;
        this.imageEncoder = gfx.imageEncoder;
        this.paintApplier = gfx.paintApplier;
        this.drawControl = gfx.drawControl;
        this.composite = gfx.composite;
        this.renderingHints = new HashMap<RenderingHints.Key, Object>(gfx.renderingHints);
        this.xorColor = gfx.xorColor;
        this.saveCounter = 0;
        this.contentStreamSaveState();
    }
    
    private String gatherContext() {
        if (!PdfBoxGraphics2D.ENABLE_CHILD_CREATING_DEBUG) {
            return null;
        }
        final StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        final StringBuilder sb = new StringBuilder();
        for (final StackTraceElement stackTraceElement : stackTrace) {
            if (!stackTraceElement.getClassName().startsWith("de.rototor.pdfbox")) {
                if (!stackTraceElement.getClassName().startsWith("org.junit")) {
                    if (!stackTraceElement.getClassName().startsWith("com.intellij.rt")) {
                        if (!stackTraceElement.getClassName().startsWith("java.lang")) {
                            sb.append(" at ").append(stackTraceElement.getClassName()).append(".").append(stackTraceElement.getMethodName()).append("(").append(stackTraceElement.getFileName()).append(":").append(stackTraceElement.getLineNumber()).append(")").append("\n");
                        }
                    }
                }
            }
        }
        return sb.toString();
    }
    
    public void disposeDanglingChildGraphics() {
        if (this.copyInfo != null) {
            throw new IllegalStateException("Don't call disposeDanglingChildGraphics() on a child!");
        }
        disposeCopies(this.copyList);
    }
    
    private static void disposeCopies(final List<CopyInfo> cl) {
        while (cl.size() > 0) {
            final CopyInfo copyInfo = cl.get(0);
            disposeCopies(copyInfo.copy.copyList);
            copyInfo.copy.dispose();
        }
    }
    
    @Override
    public void dispose() {
        if (this.copyInfo != null) {
            this.copyInfo.sourceGfx.copyList.remove(this.copyInfo);
            try {
                this.contentStreamRestoreState();
            }
            catch (final IOException e) {
                this.throwException(e);
            }
            if (this.saveCounter != 0) {
                throw new IllegalStateException("Copy - SaveCounter should be 0, but is " + this.saveCounter);
            }
        }
        else {
            if (this.copyList.size() > 0) {
                throw new IllegalStateException("Not all PdfGraphics2D copies were destroyed! Please ensure that all create() calls get a matching dispose() on the returned copies. Also consider using disposeDanglingChildGraphics()");
            }
            try {
                this.contentStreamRestoreState();
                this.contentStream.close();
            }
            catch (final IOException e) {
                this.throwException(e);
            }
            if (this.saveCounter != 0) {
                throw new IllegalStateException("SaveCounter should be 0, but is " + this.saveCounter);
            }
            this.document = null;
            this.calcGfx.dispose();
            this.calcImage.flush();
            this.calcImage = null;
        }
    }
    
    @Override
    public void draw(final Shape s) {
        this.checkNoCopyActive();
        if (this.paint == null) {
            return;
        }
        try {
            this.contentStreamSaveState();
            final Shape shapeToDraw = this.drawControl.transformShapeBeforeDraw(s, this.drawControlEnv);
            if (shapeToDraw != null) {
                this.walkShape(shapeToDraw);
                final PDShading pdShading = this.applyPaint(shapeToDraw);
                if (pdShading != null) {
                    this.applyShadingAsColor(pdShading);
                }
                this.applyStroke(this.stroke);
                this.contentStream.stroke();
                this.hasPathOnStream = false;
            }
            this.drawControl.afterShapeDraw(s, this.drawControlEnv);
            this.contentStreamRestoreState();
        }
        catch (final IOException e) {
            this.throwException(e);
        }
    }
    
    private void applyStroke(final Stroke strokeToApply) throws IOException {
        if (strokeToApply instanceof BasicStroke) {
            final BasicStroke basicStroke = (BasicStroke)strokeToApply;
            this.contentStream.setLineCapStyle(basicStroke.getEndCap());
            this.contentStream.setLineJoinStyle(basicStroke.getLineJoin());
            final float miterLimit = basicStroke.getMiterLimit();
            if (miterLimit > 0.0f) {
                this.contentStream.setMiterLimit(Math.max(1.0f, miterLimit));
            }
            final AffineTransform tf = this.getCurrentEffectiveTransform();
            final double scaleX = tf.getScaleX();
            this.contentStream.setLineWidth((float)Math.abs(basicStroke.getLineWidth() * scaleX));
            final float[] dashArray = basicStroke.getDashArray();
            if (dashArray != null) {
                for (int i = 0; i < dashArray.length; ++i) {
                    dashArray[i] = (float)Math.abs(dashArray[i] * scaleX);
                }
                this.contentStream.setLineDashPattern(dashArray, (float)Math.abs(basicStroke.getDashPhase() * scaleX));
            }
        }
    }
    
    private AffineTransform getCurrentEffectiveTransform() {
        final AffineTransform tf = new AffineTransform();
        tf.concatenate(this.baseTransform);
        tf.concatenate(this.transform);
        return tf;
    }
    
    @Override
    public void drawImage(final BufferedImage img, final BufferedImageOp op, final int x, final int y) {
        final BufferedImage img2 = op.filter(img, null);
        this.drawImage(img2, new AffineTransform(1.0f, 0.0f, 0.0f, 1.0f, (float)x, (float)y), null);
    }
    
    @Override
    public void drawRenderedImage(final RenderedImage img, final AffineTransform xform) {
        final WritableRaster data = img.copyData(null);
        this.drawImage(new BufferedImage(img.getColorModel(), data, false, null), xform, null);
    }
    
    @Override
    public void drawRenderableImage(final RenderableImage img, final AffineTransform xform) {
        this.drawRenderedImage(img.createDefaultRendering(), xform);
    }
    
    @Override
    public void drawString(final String str, final int x, final int y) {
        this.drawString(str, (float)x, (float)y);
    }
    
    @Override
    public void drawString(final String str, final float x, final float y) {
        final AttributedString attributedString = new AttributedString(str);
        attributedString.addAttribute(TextAttribute.FONT, this.font);
        this.drawString(attributedString.getIterator(), x, y);
    }
    
    @Override
    public void drawString(final AttributedCharacterIterator iterator, final int x, final int y) {
        this.drawString(iterator, (float)x, (float)y);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final ImageObserver observer) {
        return this.drawImage(img, x, y, img.getWidth(observer), img.getHeight(observer), observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final int width, final int height, final ImageObserver observer) {
        final AffineTransform tf = new AffineTransform();
        tf.translate(x, y);
        tf.scale(width / (float)img.getWidth(null), height / (float)img.getHeight(null));
        return this.drawImage(img, tf, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final Color bgcolor, final ImageObserver observer) {
        return this.drawImage(img, x, y, img.getWidth(observer), img.getHeight(observer), bgcolor, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final int width, final int height, final Color bgcolor, final ImageObserver observer) {
        try {
            if (bgcolor != null) {
                this.contentStream.setNonStrokingColor(this.colorMapper.mapColor(this.contentStream, bgcolor));
                this.walkShape(new Rectangle(x, y, width, height));
                this.contentStream.fill();
            }
            return this.drawImage(img, x, y, img.getWidth(observer), img.getHeight(observer), observer);
        }
        catch (final IOException e) {
            this.throwException(e);
            return false;
        }
    }
    
    @Override
    public boolean drawImage(final Image img, final int dx1, final int dy1, final int dx2, final int dy2, final int sx1, final int sy1, final int sx2, final int sy2, final ImageObserver observer) {
        return this.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy2, sx2, sy2, null, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final AffineTransform xform, final ImageObserver obs) {
        this.checkNoCopyActive();
        final AffineTransform tf = this.getCurrentEffectiveTransform();
        if (xform != null) {
            tf.concatenate((AffineTransform)xform.clone());
        }
        final PDImageXObject pdImage = this.imageEncoder.encodeImage(this.document, this.contentStream, img);
        try {
            this.contentStreamSaveState();
            final int imgHeight = img.getHeight(obs);
            tf.translate(0.0, imgHeight);
            tf.scale(1.0, -1.0);
            this.contentStream.transform(new Matrix(tf));
            final Object keyInterpolation = this.renderingHints.get(RenderingHints.KEY_INTERPOLATION);
            if (RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR.equals(keyInterpolation)) {
                pdImage.setInterpolate(false);
            }
            if (this.composite != null) {
                this.applyPaint(Color.WHITE, null);
            }
            this.contentStream.drawImage(pdImage, 0.0f, 0.0f, (float)img.getWidth(obs), (float)imgHeight);
            this.contentStreamRestoreState();
        }
        catch (final IOException e) {
            this.throwException(e);
        }
        return true;
    }
    
    @Override
    public boolean drawImage(final Image img, final int dx1, final int dy1, final int dx2, final int dy2, final int sx1, final int sy1, final int sx2, final int sy2, final Color bgcolor, final ImageObserver observer) {
        try {
            this.contentStreamSaveState();
            final int width = dx2 - dx1;
            final int height = dy2 - dy1;
            this.walkShape(new Rectangle2D.Double(dx1, dy1, width, height));
            this.contentStream.clip();
            if (bgcolor != null) {
                this.contentStream.setNonStrokingColor(this.colorMapper.mapColor(this.contentStream, bgcolor));
                this.walkShape(new Rectangle(dx1, dy1, width, height));
                this.contentStream.fill();
            }
            final AffineTransform tf = new AffineTransform();
            tf.translate(dx1, dy1);
            final float imgWidth = (float)img.getWidth(observer);
            final float imgHeight = (float)img.getHeight(observer);
            tf.scale(width / imgWidth, height / imgHeight);
            tf.translate(-sx1, -sy1);
            tf.scale((sx2 - sx1) / imgWidth, (sy2 - sy1) / imgHeight);
            this.drawImage(img, tf, observer);
            this.contentStreamRestoreState();
            return true;
        }
        catch (final IOException e) {
            this.throwException(e);
            return false;
        }
    }
    
    private void drawStringUsingShapes(final AttributedCharacterIterator iterator, final float x, final float y) {
        final Stroke originalStroke = this.stroke;
        final Paint originalPaint = this.paint;
        final TextLayout textLayout = new TextLayout(iterator, this.getFontRenderContext());
        textLayout.draw(this, x, y);
        this.paint = originalPaint;
        this.stroke = originalStroke;
    }
    
    @Override
    public void drawString(final AttributedCharacterIterator iterator, final float x, final float y) {
        if (this.paint == null) {
            return;
        }
        try {
            this.contentStreamSaveState();
            if (this.fontTextDrawer.canDrawText((AttributedCharacterIterator)iterator.clone(), this.fontDrawerEnv)) {
                this.drawStringUsingText(iterator, x, y);
            }
            else {
                this.drawStringUsingShapes(iterator, x, y);
            }
            this.contentStreamRestoreState();
        }
        catch (final IOException e) {
            this.throwException(e);
        }
        catch (final FontFormatException e2) {
            this.throwException(e2);
        }
    }
    
    private void drawStringUsingText(final AttributedCharacterIterator iterator, final float x, final float y) throws IOException, FontFormatException {
        this.contentStreamSaveState();
        final AffineTransform tf = new AffineTransform(this.baseTransform);
        tf.concatenate(this.transform);
        tf.translate(x, y);
        this.contentStream.transform(new Matrix(tf));
        this.fontTextDrawer.drawText(iterator, this.fontDrawerEnv);
        this.contentStreamRestoreState();
    }
    
    private void contentStreamSaveState() throws IOException {
        ++this.saveCounter;
        this.contentStream.saveGraphicsState();
    }
    
    private void contentStreamRestoreState() throws IOException {
        if (this.saveCounter == 0) {
            throw new IllegalStateException("Internal save/restore state error. Should never happen.");
        }
        --this.saveCounter;
        this.contentStream.restoreGraphicsState();
    }
    
    @Override
    public void drawGlyphVector(final GlyphVector g, final float x, final float y) {
        this.checkNoCopyActive();
        final AffineTransform transformOrig = (AffineTransform)this.transform.clone();
        this.transform.translate(x, y);
        this.fill(g.getOutline());
        this.transform = transformOrig;
    }
    
    @Override
    public void fill(final Shape s) {
        this.checkNoCopyActive();
        if (this.paint == null) {
            return;
        }
        try {
            this.contentStreamSaveState();
            final Shape shapeToFill = this.drawControl.transformShapeBeforeFill(s, this.drawControlEnv);
            if (shapeToFill != null) {
                final boolean useEvenOdd = this.walkShape(shapeToFill);
                final PDShading shading = this.applyPaint(shapeToFill);
                if (shading != null) {
                    final Rectangle2D r2d = s.getBounds2D();
                    if (r2d.getWidth() <= 0.0 || r2d.getHeight() <= 0.0) {
                        this.applyShadingAsColor(shading);
                        this.fill(useEvenOdd);
                    }
                    else {
                        this.internalClip(useEvenOdd);
                        this.contentStream.shadingFill(shading);
                    }
                }
                else {
                    this.fill(useEvenOdd);
                }
                this.hasPathOnStream = false;
            }
            this.drawControl.afterShapeFill(s, this.drawControlEnv);
            this.contentStreamRestoreState();
        }
        catch (final IOException e) {
            this.throwException(e);
        }
    }
    
    private void fill(final boolean useEvenOdd) throws IOException {
        if (useEvenOdd) {
            this.contentStream.fillEvenOdd();
        }
        else {
            this.contentStream.fill();
        }
    }
    
    private void applyShadingAsColor(final PDShading shading) throws IOException {
        final PDTilingPattern pattern = new PDTilingPattern();
        pattern.setPaintType(1);
        pattern.setTilingType(3);
        final PDRectangle anchorRect = this.bbox;
        pattern.setBBox(anchorRect);
        pattern.setXStep(anchorRect.getWidth());
        pattern.setYStep(anchorRect.getHeight());
        final PDAppearanceStream appearance = new PDAppearanceStream(this.document);
        appearance.setResources(pattern.getResources());
        appearance.setBBox(pattern.getBBox());
        final PDPageContentStream imageContentStream = new PDPageContentStream(this.document, appearance, ((COSStream)pattern.getCOSObject()).createOutputStream());
        imageContentStream.addRect(0.0f, 0.0f, anchorRect.getWidth(), anchorRect.getHeight());
        imageContentStream.clip();
        imageContentStream.shadingFill(shading);
        imageContentStream.close();
        final PDColorSpace patternCS1 = new PDPattern(null);
        final COSName tilingPatternName = this.xFormObject.getResources().add(pattern);
        final PDColor patternColor = new PDColor(tilingPatternName, patternCS1);
        this.contentStream.setNonStrokingColor(patternColor);
        this.contentStream.setStrokingColor(patternColor);
    }
    
    private PDShading applyPaint(final Shape shapeToDraw) throws IOException {
        return this.applyPaint(this.paint, shapeToDraw);
    }
    
    private PDShading applyPaint(final Paint paintToApply, final Shape shapeToDraw) throws IOException {
        final AffineTransform tf = new AffineTransform(this.baseTransform);
        tf.concatenate(this.transform);
        this.paintEnv.shapeToDraw = shapeToDraw;
        return this.paintApplier.applyPaint(paintToApply, this.contentStream, tf, this.paintEnv);
    }
    
    @Override
    public boolean hit(final Rectangle rect, final Shape s, final boolean onStroke) {
        return false;
    }
    
    @Override
    public GraphicsConfiguration getDeviceConfiguration() {
        return null;
    }
    
    @Override
    public void setComposite(final Composite comp) {
        this.composite = comp;
    }
    
    @Override
    public void setPaint(final Paint paint) {
        this.paint = paint;
    }
    
    @Override
    public void setStroke(final Stroke stroke) {
        this.stroke = stroke;
    }
    
    @Override
    public void setRenderingHint(final RenderingHints.Key hintKey, final Object hintValue) {
        this.renderingHints.put(hintKey, hintValue);
    }
    
    @Override
    public Object getRenderingHint(final RenderingHints.Key hintKey) {
        return this.renderingHints.get(hintKey);
    }
    
    @Override
    public void setRenderingHints(final Map<?, ?> hints) {
        hints.clear();
        this.addRenderingHints(hints);
    }
    
    @Override
    public void addRenderingHints(final Map<?, ?> hints) {
        this.renderingHints.putAll((Map<? extends RenderingHints.Key, ?>)hints);
    }
    
    @Override
    public RenderingHints getRenderingHints() {
        return new RenderingHints(this.renderingHints);
    }
    
    @Override
    public PdfBoxGraphics2D create() {
        try {
            return new PdfBoxGraphics2D(this);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public PdfBoxGraphics2D create(final int x, final int y, final int width, final int height) {
        return (PdfBoxGraphics2D)super.create(x, y, width, height);
    }
    
    @Override
    public void translate(final int x, final int y) {
        this.transform.translate(x, y);
    }
    
    @Override
    public Color getColor() {
        if (this.paint instanceof Color) {
            return (Color)this.paint;
        }
        return null;
    }
    
    @Override
    public void setColor(final Color color) {
        this.paint = color;
    }
    
    @Override
    public void setPaintMode() {
        this.xorColor = null;
    }
    
    @Override
    public void setXORMode(final Color c1) {
        this.xorColor = c1;
    }
    
    @Override
    public Font getFont() {
        return this.font;
    }
    
    @Override
    public void setFont(final Font font) {
        this.font = font;
    }
    
    @Override
    public FontMetrics getFontMetrics(final Font f) {
        try {
            return this.fontTextDrawer.getFontMetrics(f, this.fontDrawerEnv);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        catch (final FontFormatException e2) {
            throw new RuntimeException(e2);
        }
    }
    
    @Override
    public Rectangle getClipBounds() {
        final Shape clip = this.getClip();
        if (clip != null) {
            return clip.getBounds();
        }
        return null;
    }
    
    @Override
    public void clipRect(final int x, final int y, final int width, final int height) {
        final Rectangle2D rect = new Rectangle2D.Double(x, y, width, height);
        this.clip(rect);
    }
    
    @Override
    public void setClip(final int x, final int y, final int width, final int height) {
        this.setClip(new Rectangle(x, y, width, height));
    }
    
    @Override
    public Shape getClip() {
        try {
            return this.transform.createInverse().createTransformedShape(this.clipShape);
        }
        catch (final NoninvertibleTransformException e) {
            return null;
        }
    }
    
    @Override
    public void setClip(final Shape clip) {
        this.checkNoCopyActive();
        this.clipShape = this.transform.createTransformedShape(clip);
        try {
            this.contentStreamRestoreState();
            this.contentStreamSaveState();
            if (clip != null) {
                this.internalClip(this.walkShape(clip));
            }
        }
        catch (final IOException e) {
            this.throwException(e);
        }
    }
    
    void internalClip(final boolean useEvenOdd) throws IOException {
        if (this.hasPathOnStream) {
            if (useEvenOdd) {
                this.contentStream.clipEvenOdd();
            }
            else {
                this.contentStream.clip();
            }
            this.hasPathOnStream = false;
        }
    }
    
    private static boolean isFinite(final float f) {
        return Math.abs(f) <= Float.MAX_VALUE;
    }
    
    private static boolean isFinite(final float[] coords, final int count) {
        for (int i = 0; i < count; ++i) {
            if (!isFinite(coords[i])) {
                return false;
            }
        }
        return true;
    }
    
    void markPathIsOnStream() {
        this.hasPathOnStream = true;
    }
    
    private boolean walkShape(final Shape clip) throws IOException {
        this.checkNoCopyActive();
        final AffineTransform tf = new AffineTransform(this.baseTransform);
        tf.concatenate(this.transform);
        final PathIterator pi = clip.getPathIterator(tf);
        final float[] coords = new float[6];
        while (!pi.isDone()) {
            final int segment = pi.currentSegment(coords);
            switch (segment) {
                case 0: {
                    if (isFinite(coords, 2)) {
                        this.contentStream.moveTo(coords[0], coords[1]);
                        break;
                    }
                    break;
                }
                case 1: {
                    if (isFinite(coords, 2)) {
                        this.contentStream.lineTo(coords[0], coords[1]);
                        break;
                    }
                    break;
                }
                case 2: {
                    if (isFinite(coords, 4)) {
                        this.contentStream.curveTo1(coords[0], coords[1], coords[2], coords[3]);
                        break;
                    }
                    break;
                }
                case 3: {
                    if (isFinite(coords, 6)) {
                        this.contentStream.curveTo(coords[0], coords[1], coords[2], coords[3], coords[4], coords[5]);
                        break;
                    }
                    break;
                }
                case 4: {
                    this.contentStream.closePath();
                    break;
                }
            }
            pi.next();
        }
        this.markPathIsOnStream();
        return pi.getWindingRule() == 0;
    }
    
    private void checkNoCopyActive() {
        if (this.copyList.size() > 0) {
            throw new IllegalStateException("Don't use the main context as long as a copy is active! Child context is missing a .dispose() call. \n" + gatherDebugCopyInfo(this));
        }
    }
    
    private static String gatherDebugCopyInfo(PdfBoxGraphics2D gfx) {
        final StringBuilder sb = new StringBuilder();
        if (!gfx.copyList.isEmpty()) {
            for (final CopyInfo copyInfo : gfx.copyList) {
                sb.append("# Dangling Child").append(copyInfo.toString()).append("\n");
            }
        }
        while (gfx != null) {
            if (gfx.copyList.isEmpty()) {
                sb.append("* Last Child\n");
            }
            else {
                sb.append("- Parent with ").append(gfx.copyList.size()).append(" childs.\n");
            }
            if (gfx.copyInfo == null) {
                break;
            }
            gfx = gfx.copyInfo.sourceGfx;
        }
        return sb.toString();
    }
    
    private void throwException(final Exception e) {
        throw new RuntimeException(e);
    }
    
    @Override
    public void copyArea(final int x, final int y, final int width, final int height, final int dx, final int dy) {
        throw new IllegalStateException("copyArea() not possible!");
    }
    
    @Override
    public void drawLine(final int x1, final int y1, final int x2, final int y2) {
        this.draw(new Line2D.Double(x1, y1, x2, y2));
    }
    
    @Override
    public void fillRect(final int x, final int y, final int width, final int height) {
        this.fill(new Rectangle(x, y, width, height));
    }
    
    @Override
    public void clearRect(final int x, final int y, final int width, final int height) {
        final Paint p = this.paint;
        this.paint = this.backgroundColor;
        this.fillRect(x, y, width, height);
        this.paint = p;
    }
    
    @Override
    public void drawRoundRect(final int x, final int y, final int width, final int height, final int arcWidth, final int arcHeight) {
        this.draw(new RoundRectangle2D.Double(x, y, width, height, arcWidth, arcHeight));
    }
    
    @Override
    public void fillRoundRect(final int x, final int y, final int width, final int height, final int arcWidth, final int arcHeight) {
        this.fill(new RoundRectangle2D.Double(x, y, width, height, arcWidth, arcHeight));
    }
    
    @Override
    public void drawOval(final int x, final int y, final int width, final int height) {
        this.draw(new Ellipse2D.Double(x, y, width, height));
    }
    
    @Override
    public void fillOval(final int x, final int y, final int width, final int height) {
        this.fill(new Ellipse2D.Double(x, y, width, height));
    }
    
    @Override
    public void drawArc(final int x, final int y, final int width, final int height, final int startAngle, final int arcAngle) {
        this.draw(new Arc2D.Double(x, y, width, height, startAngle, arcAngle, 0));
    }
    
    @Override
    public void fillArc(final int x, final int y, final int width, final int height, final int startAngle, final int arcAngle) {
        this.fill(new Arc2D.Double(x, y, width, height, startAngle, arcAngle, 2));
    }
    
    @Override
    public void drawPolyline(final int[] xPoints, final int[] yPoints, final int nPoints) {
        final Path2D.Double path = new Path2D.Double();
        path.moveTo(xPoints[0], yPoints[0]);
        for (int i = 1; i < nPoints; ++i) {
            path.lineTo(xPoints[i], yPoints[i]);
        }
        this.draw(path);
    }
    
    @Override
    public void drawPolygon(final int[] xPoints, final int[] yPoints, final int nPoints) {
        this.draw(new Polygon(xPoints, yPoints, nPoints));
    }
    
    @Override
    public void fillPolygon(final int[] xPoints, final int[] yPoints, final int nPoints) {
        this.fill(new Polygon(xPoints, yPoints, nPoints));
    }
    
    @Override
    public void translate(final double tx, final double ty) {
        this.checkNoCopyActive();
        this.transform.translate(tx, ty);
    }
    
    @Override
    public void rotate(final double theta) {
        this.checkNoCopyActive();
        this.transform.rotate(theta);
    }
    
    @Override
    public void rotate(final double theta, final double x, final double y) {
        this.checkNoCopyActive();
        this.transform.rotate(theta, x, y);
    }
    
    @Override
    public void scale(final double sx, final double sy) {
        this.checkNoCopyActive();
        this.transform.scale(sx, sy);
    }
    
    @Override
    public void shear(final double shx, final double shy) {
        this.checkNoCopyActive();
        this.transform.shear(shx, shy);
    }
    
    @Override
    public void transform(final AffineTransform Tx) {
        this.checkNoCopyActive();
        this.transform.concatenate(Tx);
    }
    
    @Override
    public void setTransform(final AffineTransform Tx) {
        this.checkNoCopyActive();
        (this.transform = new AffineTransform()).concatenate(Tx);
    }
    
    @Override
    public AffineTransform getTransform() {
        return (AffineTransform)this.transform.clone();
    }
    
    @Override
    public Paint getPaint() {
        return this.paint;
    }
    
    @Override
    public Composite getComposite() {
        return this.composite;
    }
    
    @Override
    public void setBackground(final Color color) {
        this.backgroundColor = color;
    }
    
    @Override
    public Color getBackground() {
        return this.backgroundColor;
    }
    
    @Override
    public Stroke getStroke() {
        return this.stroke;
    }
    
    @Override
    public void clip(final Shape shape) {
        final Shape clip = this.getClip();
        if (clip == null) {
            this.setClip(shape);
        }
        else {
            final Area area = new Area(clip);
            area.intersect(new Area(shape));
            this.setClip(area);
        }
    }
    
    @Override
    public FontRenderContext getFontRenderContext() {
        this.calcGfx.addRenderingHints(this.renderingHints);
        return this.calcGfx.getFontRenderContext();
    }
    
    static {
        PdfBoxGraphics2D.ENABLE_CHILD_CREATING_DEBUG = false;
    }
    
    private static class CopyInfo
    {
        PdfBoxGraphics2D sourceGfx;
        PdfBoxGraphics2D copy;
        String creatingContextInfo;
        
        @Override
        public String toString() {
            return "CopyInfo{creatingContextInfo='" + this.creatingContextInfo + '\'' + '}';
        }
    }
    
    private class PaintEnvImpl implements IPdfBoxGraphics2DPaintApplier.IPaintEnv
    {
        public Shape shapeToDraw;
        
        @Override
        public Shape getShapeToDraw() {
            return this.shapeToDraw;
        }
        
        @Override
        public IPdfBoxGraphics2DColorMapper getColorMapper() {
            return PdfBoxGraphics2D.this.colorMapper;
        }
        
        @Override
        public IPdfBoxGraphics2DImageEncoder getImageEncoder() {
            return PdfBoxGraphics2D.this.imageEncoder;
        }
        
        @Override
        public PDDocument getDocument() {
            return PdfBoxGraphics2D.this.document;
        }
        
        @Override
        public PDResources getResources() {
            return PdfBoxGraphics2D.this.xFormObject.getResources();
        }
        
        @Override
        public Composite getComposite() {
            return PdfBoxGraphics2D.this.getComposite();
        }
        
        @Override
        public PdfBoxGraphics2D getGraphics2D() {
            return PdfBoxGraphics2D.this;
        }
        
        @Override
        public Color getXORMode() {
            return PdfBoxGraphics2D.this.xorColor;
        }
    }
}
