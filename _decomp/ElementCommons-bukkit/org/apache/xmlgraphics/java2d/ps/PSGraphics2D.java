// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.ps;

import java.awt.FontMetrics;
import java.awt.Font;
import org.apache.xmlgraphics.java2d.GraphicsConfigurationWithoutTransparency;
import java.awt.GraphicsConfiguration;
import java.awt.image.renderable.RenderableImage;
import java.awt.BasicStroke;
import java.awt.Stroke;
import java.awt.TexturePaint;
import java.awt.GradientPaint;
import java.awt.Paint;
import java.awt.geom.Area;
import java.awt.geom.Line2D;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.ps.PSImageUtils;
import java.awt.Shape;
import java.awt.Rectangle;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.awt.Dimension;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.io.IOException;
import java.awt.Graphics;
import org.apache.xmlgraphics.java2d.GraphicContext;
import java.awt.image.BufferedImage;
import org.apache.xmlgraphics.java2d.StrokingTextHandler;
import java.util.ArrayList;
import java.awt.Graphics2D;
import java.awt.Color;
import org.apache.xmlgraphics.java2d.TextHandler;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.List;
import java.awt.geom.AffineTransform;
import org.apache.xmlgraphics.java2d.AbstractGraphics2D;

public class PSGraphics2D extends AbstractGraphics2D
{
    private static final AffineTransform IDENTITY_TRANSFORM;
    private static final boolean DEBUG = false;
    protected List<Integer> pathHashCache;
    protected boolean startCache;
    protected PSGraphics2D rootG2D;
    protected PSGenerator gen;
    protected boolean clippingDisabled;
    protected TextHandler fallbackTextHandler;
    protected TextHandler customTextHandler;
    protected Color currentColour;
    private Graphics2D fmg;
    
    public PSGraphics2D(final boolean textAsShapes) {
        super(textAsShapes);
        this.pathHashCache = new ArrayList<Integer>();
        this.fallbackTextHandler = new StrokingTextHandler();
        this.currentColour = new Color(0, 0, 0);
        final BufferedImage bi = new BufferedImage(1, 1, 2);
        this.fmg = bi.createGraphics();
    }
    
    public PSGraphics2D(final boolean textAsShapes, final PSGenerator gen) {
        this(textAsShapes);
        this.setPSGenerator(gen);
    }
    
    public PSGraphics2D(final PSGraphics2D g) {
        super(g);
        this.pathHashCache = new ArrayList<Integer>();
        this.fallbackTextHandler = new StrokingTextHandler();
        this.currentColour = new Color(0, 0, 0);
        final BufferedImage bi = new BufferedImage(1, 1, 2);
        this.fmg = bi.createGraphics();
        this.rootG2D = ((g.rootG2D != null) ? g.rootG2D : g);
        this.setPSGenerator(g.gen);
        this.clippingDisabled = g.clippingDisabled;
        this.customTextHandler = g.customTextHandler;
        this.currentColour = g.currentColour;
    }
    
    public void setPSGenerator(final PSGenerator gen) {
        this.gen = gen;
    }
    
    public PSGenerator getPSGenerator() {
        return this.gen;
    }
    
    public void setGraphicContext(final GraphicContext c) {
        this.gc = c;
    }
    
    public TextHandler getFallbackTextHandler() {
        return this.fallbackTextHandler;
    }
    
    public TextHandler getCustomTextHandler() {
        return this.customTextHandler;
    }
    
    public void setCustomTextHandler(final TextHandler handler) {
        this.customTextHandler = handler;
    }
    
    public void disableClipping(final boolean b) {
        this.clippingDisabled = b;
    }
    
    @Override
    public Graphics create() {
        this.preparePainting();
        return new PSGraphics2D(this);
    }
    
    public void handleIOException(final IOException ioe) {
        ioe.printStackTrace();
    }
    
    public void preparePainting() {
        if (this.rootG2D != null) {
            this.rootG2D.preparePainting();
        }
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final ImageObserver observer) {
        return this.drawImage(img, x, y, observer, null);
    }
    
    public boolean drawImage(final Image img, final int x, final int y, final ImageObserver observer, final Color mask) {
        this.preparePainting();
        final int width = img.getWidth(observer);
        final int height = img.getHeight(observer);
        if (width == -1 || height == -1) {
            return false;
        }
        final Dimension size = new Dimension(width, height);
        final BufferedImage buf = this.buildBufferedImage(size);
        final Graphics2D g = buf.createGraphics();
        g.setComposite(AlphaComposite.SrcOver);
        g.setBackground(new Color(1, 1, 1, 0));
        g.fillRect(0, 0, width, height);
        g.clip(new Rectangle(0, 0, buf.getWidth(), buf.getHeight()));
        if (!g.drawImage(img, 0, 0, observer)) {
            return false;
        }
        g.dispose();
        try {
            final AffineTransform at = this.getTransform();
            this.gen.saveGraphicsState();
            this.gen.concatMatrix(at);
            final Shape imclip = this.getClip();
            this.writeClip(imclip);
            PSImageUtils.renderBitmapImage(buf, (float)x, (float)y, (float)width, (float)height, this.gen, mask);
            this.gen.restoreGraphicsState();
        }
        catch (final IOException ioe) {
            this.handleIOException(ioe);
        }
        return true;
    }
    
    public BufferedImage buildBufferedImage(final Dimension size) {
        return new BufferedImage(size.width, size.height, 2);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final int width, final int height, final ImageObserver observer) {
        this.preparePainting();
        System.err.println("NYI: drawImage");
        return true;
    }
    
    @Override
    public void dispose() {
        this.gen = null;
        this.fallbackTextHandler = null;
        this.customTextHandler = null;
        this.currentColour = null;
    }
    
    public int processShape(final Shape s, final boolean cached) throws IOException {
        if (s instanceof Rectangle2D) {
            final Rectangle2D r = (Rectangle2D)s;
            this.gen.defineRect(r.getX(), r.getY(), r.getWidth(), r.getHeight());
            return 1;
        }
        final PathIterator iter = s.getPathIterator(PSGraphics2D.IDENTITY_TRANSFORM);
        if (cached) {
            this.processPathIteratorCached(s);
        }
        else {
            this.processPathIterator(iter);
        }
        return iter.getWindingRule();
    }
    
    protected String processPathIteratorToString(final PathIterator iter) throws IOException {
        final StringBuilder cmd = new StringBuilder();
        final double[] vals = new double[6];
        while (!iter.isDone()) {
            final int type = iter.currentSegment(vals);
            switch (type) {
                case 3: {
                    cmd.append(this.gen.formatDouble(vals[0])).append(" ").append(this.gen.formatDouble(vals[1])).append(" ").append(this.gen.formatDouble(vals[2])).append(" ").append(this.gen.formatDouble(vals[3])).append(" ").append(this.gen.formatDouble(vals[4])).append(" ").append(this.gen.formatDouble(vals[5])).append(" ").append(this.gen.mapCommand("curveto")).append("\n");
                    break;
                }
                case 1: {
                    cmd.append(this.gen.formatDouble(vals[0])).append(" ").append(this.gen.formatDouble(vals[1])).append(" ").append(this.gen.mapCommand("lineto")).append("\n");
                    break;
                }
                case 0: {
                    cmd.append(this.gen.formatDouble(vals[0])).append(" ").append(this.gen.formatDouble(vals[1])).append(" ").append(this.gen.mapCommand("moveto")).append("\n");
                    break;
                }
                case 2: {
                    cmd.append(this.gen.formatDouble(vals[0])).append(" ").append(this.gen.formatDouble(vals[1])).append(" ").append(this.gen.formatDouble(vals[2])).append(" ").append(this.gen.formatDouble(vals[3])).append(" QT").append("\n");
                    break;
                }
                case 4: {
                    cmd.append(this.gen.mapCommand("closepath")).append("\n");
                    break;
                }
            }
            iter.next();
        }
        return cmd.toString().trim();
    }
    
    protected void processPathIteratorCached(final Shape s) throws IOException {
        final String cmd = this.processPathIteratorToString(s.getPathIterator(PSGraphics2D.IDENTITY_TRANSFORM));
        final int hash = cmd.hashCode();
        if (!this.startCache) {
            if (this.pathHashCache.contains(hash)) {
                this.startCache = true;
                this.pathHashCache.clear();
            }
            else {
                this.gen.writeln(cmd);
                this.pathHashCache.add(hash);
            }
        }
        if (this.startCache) {
            if (!this.pathHashCache.contains(hash)) {
                this.gen.writeln("/f" + hash + "{" + cmd + "}def");
                this.pathHashCache.add(hash);
            }
            this.gen.writeln("f" + hash);
        }
    }
    
    public void processPathIterator(final PathIterator iter) throws IOException {
        this.gen.writeln(this.processPathIteratorToString(iter));
    }
    
    @Override
    public void draw(final Shape s) {
        this.preparePainting();
        try {
            this.gen.saveGraphicsState();
            final AffineTransform trans = this.getTransform();
            final boolean newTransform = !trans.isIdentity();
            if (newTransform) {
                this.gen.concatMatrix(trans);
            }
            final Shape imclip = this.getClip();
            if (this.shouldBeClipped(imclip, s)) {
                this.writeClip(imclip);
            }
            this.establishColor(this.getColor());
            this.applyPaint(this.getPaint(), false);
            this.applyStroke(this.getStroke());
            this.gen.writeln(this.gen.mapCommand("newpath"));
            this.processShape(s, false);
            this.doDrawing(false, true, false);
            this.gen.restoreGraphicsState();
        }
        catch (final IOException ioe) {
            this.handleIOException(ioe);
        }
    }
    
    public boolean shouldBeClipped(final Shape clip, final Shape s) {
        if (clip == null || s == null) {
            return false;
        }
        if (s instanceof Line2D) {
            return true;
        }
        final Area as = new Area(s);
        final Area imclip = new Area(clip);
        imclip.intersect(as);
        return !imclip.equals(as);
    }
    
    public void writeClip(final Shape s) {
        if (s == null) {
            return;
        }
        if (!this.clippingDisabled) {
            this.preparePainting();
            try {
                this.gen.writeln(this.gen.mapCommand("newpath"));
                this.processShape(s, false);
                this.gen.writeln(this.gen.mapCommand("clip"));
            }
            catch (final IOException ioe) {
                this.handleIOException(ioe);
            }
        }
    }
    
    protected void applyPaint(final Paint paint, final boolean fill) {
        this.preparePainting();
        if (paint instanceof GradientPaint) {
            System.err.println("NYI: Gradient paint");
        }
        else if (paint instanceof TexturePaint && fill) {
            try {
                final PSTilingPattern psTilingPattern = new PSTilingPattern("Pattern1", (TexturePaint)paint, 0.0, 0.0, 3, null);
                this.gen.write(psTilingPattern.toString(this.gen.isAcrobatDownsample()));
                this.gen.writeln("/Pattern " + this.gen.mapCommand("setcolorspace"));
                this.gen.writeln(psTilingPattern.getName() + " " + this.gen.mapCommand("setcolor"));
            }
            catch (final IOException ioe) {
                this.handleIOException(ioe);
            }
        }
    }
    
    protected void applyStroke(final Stroke stroke) {
        this.preparePainting();
        try {
            applyStroke(stroke, this.gen);
        }
        catch (final IOException ioe) {
            this.handleIOException(ioe);
        }
    }
    
    public static void applyStroke(final Stroke stroke, final PSGenerator gen) throws IOException {
        if (stroke instanceof BasicStroke) {
            final BasicStroke basicStroke = (BasicStroke)stroke;
            final float[] da = basicStroke.getDashArray();
            if (da != null) {
                final StringBuffer sb = new StringBuffer("[");
                for (int count = 0; count < da.length; ++count) {
                    sb.append(gen.formatDouble(da[count]));
                    if (count < da.length - 1) {
                        sb.append(" ");
                    }
                }
                sb.append("] ");
                final float offset = basicStroke.getDashPhase();
                sb.append(gen.formatDouble(offset));
                gen.useDash(sb.toString());
            }
            else {
                gen.useDash(null);
            }
            final int ec = basicStroke.getEndCap();
            switch (ec) {
                case 0: {
                    gen.useLineCap(0);
                    break;
                }
                case 1: {
                    gen.useLineCap(1);
                    break;
                }
                case 2: {
                    gen.useLineCap(2);
                    break;
                }
                default: {
                    System.err.println("Unsupported line cap: " + ec);
                    break;
                }
            }
            final int lj = basicStroke.getLineJoin();
            switch (lj) {
                case 0: {
                    gen.useLineJoin(0);
                    final float ml = basicStroke.getMiterLimit();
                    gen.useMiterLimit((ml >= -1.0f) ? ml : 1.0f);
                    break;
                }
                case 1: {
                    gen.useLineJoin(1);
                    break;
                }
                case 2: {
                    gen.useLineJoin(2);
                    break;
                }
                default: {
                    System.err.println("Unsupported line join: " + lj);
                    break;
                }
            }
            final float lw = basicStroke.getLineWidth();
            gen.useLineWidth(lw);
        }
        else {
            System.err.println("Stroke not supported: " + stroke.toString());
        }
    }
    
    @Override
    public void drawRenderedImage(final RenderedImage img, final AffineTransform xform) {
        this.preparePainting();
        try {
            final AffineTransform at = this.getTransform();
            this.gen.saveGraphicsState();
            this.gen.concatMatrix(at);
            this.gen.concatMatrix(xform);
            final Shape imclip = this.getClip();
            this.writeClip(imclip);
            PSImageUtils.renderBitmapImage(img, 0.0f, 0.0f, (float)img.getWidth(), (float)img.getHeight(), this.gen, null);
            this.gen.restoreGraphicsState();
        }
        catch (final IOException ioe) {
            this.handleIOException(ioe);
        }
    }
    
    @Override
    public void drawRenderableImage(final RenderableImage img, final AffineTransform xform) {
        this.preparePainting();
        System.err.println("NYI: drawRenderableImage");
    }
    
    public void establishColor(final Color c) throws IOException {
        this.gen.useColor(c);
    }
    
    @Override
    public void drawString(final String s, final float x, final float y) {
        try {
            if (this.customTextHandler != null && !this.textAsShapes) {
                this.customTextHandler.drawString(this, s, x, y);
            }
            else {
                this.fallbackTextHandler.drawString(this, s, x, y);
            }
        }
        catch (final IOException ioe) {
            this.handleIOException(ioe);
        }
    }
    
    @Override
    public void fill(final Shape s) {
        if (!this.hasAlpha()) {
            this.preparePainting();
            try {
                this.gen.saveGraphicsState();
                final AffineTransform trans = this.getTransform();
                final boolean newTransform = !trans.isIdentity();
                if (newTransform) {
                    this.gen.concatMatrix(trans);
                }
                final Shape imclip = this.getClip();
                if (this.shouldBeClipped(imclip, s)) {
                    this.writeClip(imclip);
                }
                this.establishColor(this.getColor());
                this.applyPaint(this.getPaint(), true);
                this.gen.writeln(this.gen.mapCommand("newpath"));
                final int windingRule = this.processShape(s, true);
                this.doDrawing(true, false, windingRule == 0);
                this.gen.restoreGraphicsState();
            }
            catch (final IOException ioe) {
                this.handleIOException(ioe);
            }
        }
    }
    
    private boolean hasAlpha() {
        final Composite composite = this.getComposite();
        return composite instanceof AlphaComposite && ((AlphaComposite)composite).getAlpha() == 0.0f;
    }
    
    protected void doDrawing(final boolean fill, final boolean stroke, final boolean nonzero) throws IOException {
        this.preparePainting();
        if (fill) {
            if (stroke) {
                if (!nonzero) {
                    this.gen.writeln(this.gen.mapCommand("gsave") + " " + this.gen.mapCommand("fill") + " " + this.gen.mapCommand("grestore") + " " + this.gen.mapCommand("stroke"));
                }
                else {
                    this.gen.writeln(this.gen.mapCommand("gsave") + " " + this.gen.mapCommand("eofill") + " " + this.gen.mapCommand("grestore") + " " + this.gen.mapCommand("stroke"));
                }
            }
            else if (!nonzero) {
                this.gen.writeln(this.gen.mapCommand("fill"));
            }
            else {
                this.gen.writeln(this.gen.mapCommand("eofill"));
            }
        }
        else {
            this.gen.writeln(this.gen.mapCommand("stroke"));
        }
    }
    
    @Override
    public GraphicsConfiguration getDeviceConfiguration() {
        return new GraphicsConfigurationWithoutTransparency();
    }
    
    @Override
    public FontMetrics getFontMetrics(final Font f) {
        return this.fmg.getFontMetrics(f);
    }
    
    @Override
    public void setXORMode(final Color c1) {
        System.err.println("NYI: setXORMode");
    }
    
    @Override
    public void copyArea(final int x, final int y, final int width, final int height, final int dx, final int dy) {
        System.err.println("NYI: copyArea");
    }
    
    static {
        IDENTITY_TRANSFORM = new AffineTransform();
    }
}
