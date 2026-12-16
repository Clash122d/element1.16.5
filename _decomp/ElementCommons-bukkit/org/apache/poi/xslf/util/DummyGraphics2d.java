// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.util;

import java.awt.font.TextAttribute;
import java.awt.FontMetrics;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.text.AttributedCharacterIterator;
import java.awt.Font;
import java.awt.Polygon;
import java.awt.Graphics;
import java.util.Arrays;
import java.awt.BasicStroke;
import java.awt.AlphaComposite;
import java.util.Locale;
import java.awt.Rectangle;
import java.awt.Stroke;
import java.awt.RenderingHints;
import java.awt.Paint;
import java.awt.font.FontRenderContext;
import java.awt.GraphicsConfiguration;
import java.awt.Composite;
import java.awt.Color;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.image.BufferedImageOp;
import java.awt.font.GlyphVector;
import java.awt.geom.PathIterator;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.awt.Shape;
import java.util.Map;
import java.io.PrintStream;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

public class DummyGraphics2d extends Graphics2D
{
    private BufferedImage bufimg;
    private final Graphics2D g2D;
    private final PrintStream log;
    private static final String[] COMPOSITE_RULES;
    private static final Object[] HINTS;
    private static final Object[] ATTRS;
    
    public DummyGraphics2d() {
        this(System.out);
    }
    
    public DummyGraphics2d(final PrintStream log) {
        this.bufimg = new BufferedImage(1000, 1000, 2);
        this.g2D = (Graphics2D)this.bufimg.getGraphics();
        this.log = log;
    }
    
    public DummyGraphics2d(final PrintStream log, final Graphics2D g2D) {
        this.g2D = g2D;
        this.log = log;
    }
    
    @Override
    public void addRenderingHints(final Map<?, ?> hints) {
        final String l = "addRenderingHinds(Map):\n  hints = " + hints;
        this.log.println(l);
        this.g2D.addRenderingHints(hints);
    }
    
    @Override
    public void clip(final Shape s) {
        final String l = "clip(Shape):\n  s = " + s;
        this.log.println(l);
        this.g2D.clip(s);
    }
    
    private void pathToString(final StringBuilder sb, final Path2D p) {
        sb.append("Path2D p = new Path2D.Double(" + p.getWindingRule() + ");\n");
        final double[] coords = new double[6];
        final PathIterator pi = p.getPathIterator(null);
        while (!pi.isDone()) {
            switch (pi.currentSegment(coords)) {
                case 0: {
                    sb.append("p.moveTo(" + coords[0] + "," + coords[1] + ");\n");
                    break;
                }
                case 1: {
                    sb.append("p.lineTo(" + coords[0] + "," + coords[1] + ");\n");
                    break;
                }
                case 2: {
                    sb.append("p.quadTo(" + coords[0] + "," + coords[1] + "," + coords[2] + "," + coords[3] + ");\n");
                    break;
                }
                case 3: {
                    sb.append("p.curveTo(" + coords[0] + "," + coords[1] + "," + coords[2] + "," + coords[3] + "," + coords[4] + "," + coords[5] + ");\n");
                    break;
                }
                case 4: {
                    sb.append("p.closePath();\n");
                    break;
                }
            }
            pi.next();
        }
    }
    
    @Override
    public void draw(final Shape s) {
        if (s instanceof Path2D) {
            final StringBuilder sb = new StringBuilder();
            this.pathToString(sb, (Path2D)s);
            sb.append("g.draw(p);");
            this.log.println(sb.toString());
        }
        else {
            this.log.println("g.draw(" + s + ")");
        }
        this.g2D.draw(s);
    }
    
    @Override
    public void drawGlyphVector(final GlyphVector g, final float x, final float y) {
        final String l = "drawGlyphVector(GlyphVector, float, float):\n  g = " + g + "\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.drawGlyphVector(g, x, y);
    }
    
    @Override
    public void drawImage(final BufferedImage img, final BufferedImageOp op, final int x, final int y) {
        final String l = "drawImage(BufferedImage, BufferedImageOp, x, y):\n  img = " + img + "\n  op = " + op + "\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.drawImage(img, op, x, y);
    }
    
    @Override
    public boolean drawImage(final Image img, final AffineTransform xform, final ImageObserver obs) {
        final String l = "drawImage(Image,AfflineTransform,ImageObserver):\n  img = " + img + "\n  xform = " + xform + "\n  obs = " + obs;
        this.log.println(l);
        return this.g2D.drawImage(img, xform, obs);
    }
    
    @Override
    public void drawRenderableImage(final RenderableImage img, final AffineTransform xform) {
        final String l = "drawRenderableImage(RenderableImage, AfflineTransform):\n  img = " + img + "\n  xform = " + xform;
        this.log.println(l);
        this.g2D.drawRenderableImage(img, xform);
    }
    
    @Override
    public void drawRenderedImage(final RenderedImage img, final AffineTransform xform) {
        final String l = "drawRenderedImage(RenderedImage, AffineTransform):\n  img = " + img + "\n  xform = " + xform;
        this.log.println(l);
        this.g2D.drawRenderedImage(img, xform);
    }
    
    @Override
    public void drawString(final String s, final float x, final float y) {
        final String l = "drawString(s,x,y):\n  s = " + s + "\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.drawString(s, x, y);
    }
    
    @Override
    public void fill(final Shape s) {
        if (s instanceof Path2D) {
            final StringBuilder sb = new StringBuilder();
            this.pathToString(sb, (Path2D)s);
            sb.append("g.fill(p);");
            this.log.println(sb.toString());
        }
        else {
            this.log.println("g.fill(" + s + ")");
        }
        this.g2D.fill(s);
    }
    
    @Override
    public Color getBackground() {
        this.log.println("getBackground():");
        return this.g2D.getBackground();
    }
    
    @Override
    public Composite getComposite() {
        this.log.println("getComposite():");
        return this.g2D.getComposite();
    }
    
    @Override
    public GraphicsConfiguration getDeviceConfiguration() {
        this.log.println("getDeviceConfiguration():");
        return this.g2D.getDeviceConfiguration();
    }
    
    @Override
    public FontRenderContext getFontRenderContext() {
        this.log.println("getFontRenderContext():");
        return this.g2D.getFontRenderContext();
    }
    
    @Override
    public Paint getPaint() {
        this.log.println("getPaint():");
        return this.g2D.getPaint();
    }
    
    @Override
    public Object getRenderingHint(final RenderingHints.Key hintKey) {
        this.log.println("getRenderingHint(\"" + hintKey + "\")");
        return this.g2D.getRenderingHint(hintKey);
    }
    
    @Override
    public RenderingHints getRenderingHints() {
        this.log.println("getRenderingHints():");
        return this.g2D.getRenderingHints();
    }
    
    @Override
    public Stroke getStroke() {
        this.log.println("getStroke():");
        return this.g2D.getStroke();
    }
    
    @Override
    public AffineTransform getTransform() {
        this.log.println("getTransform():");
        return this.g2D.getTransform();
    }
    
    @Override
    public boolean hit(final Rectangle rect, final Shape s, final boolean onStroke) {
        final String l = "hit(Rectangle, Shape, onStroke):\n  rect = " + rect + "\n  s = " + s + "\n  onStroke = " + onStroke;
        this.log.println(l);
        return this.g2D.hit(rect, s, onStroke);
    }
    
    @Override
    public void rotate(final double theta) {
        final String l = "rotate(theta):\n  theta = " + theta;
        this.log.println(l);
        this.g2D.rotate(theta);
    }
    
    @Override
    public void rotate(final double theta, final double x, final double y) {
        final String l = "rotate(double,double,double):\n  theta = " + theta + "\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.rotate(theta, x, y);
    }
    
    @Override
    public void scale(final double sx, final double sy) {
        this.log.println("g.scale(" + sx + "," + sy + ");");
        this.g2D.scale(sx, sy);
    }
    
    @Override
    public void setBackground(final Color color) {
        this.log.println(String.format(Locale.ROOT, "setBackground(new Color(0x%08X))", color.getRGB()));
        this.g2D.setBackground(color);
    }
    
    @Override
    public void setComposite(final Composite comp) {
        String l = "g.setComposite(";
        if (comp instanceof AlphaComposite) {
            final AlphaComposite ac = (AlphaComposite)comp;
            l = l + "AlphaComposite.getInstance(AlphaComposite." + DummyGraphics2d.COMPOSITE_RULES[Math.max(0, Math.min(DummyGraphics2d.COMPOSITE_RULES.length - 1, ac.getRule()))] + ", " + ac.getAlpha() + "f));";
        }
        else {
            l = l + comp.toString() + ");";
        }
        this.log.println(l);
        this.g2D.setComposite(comp);
    }
    
    @Override
    public void setPaint(final Paint paint) {
        String l = "g.setPaint(";
        if (paint instanceof Color) {
            l += String.format(Locale.ROOT, "new Color(0x%08X));", ((Color)paint).getRGB());
        }
        else {
            l = l + paint.toString() + ");";
        }
        this.log.println(l);
        this.g2D.setPaint(paint);
    }
    
    @Override
    public void setRenderingHint(final RenderingHints.Key hintKey, final Object hintValue) {
        this.log.println("g.setRenderingHint(" + mapHint(hintKey) + ", " + mapHint(hintValue) + ");");
        this.g2D.setRenderingHint(hintKey, hintValue);
    }
    
    private static String mapHint(final Object hint) {
        if (hint == null) {
            return "null";
        }
        if (hint instanceof AffineTransform) {
            return mapTransform((AffineTransform)hint);
        }
        for (int i = 0; i < DummyGraphics2d.HINTS.length; i += 2) {
            if (hint == DummyGraphics2d.HINTS[i]) {
                return (String)DummyGraphics2d.HINTS[i + 1];
            }
        }
        return "\"" + hint.toString() + "\"";
    }
    
    @Override
    public void setRenderingHints(final Map<?, ?> hints) {
        final String l = "setRenderingHints(Map):\n  hints = " + hints;
        this.log.println(l);
        this.g2D.setRenderingHints(hints);
    }
    
    @Override
    public void setStroke(final Stroke s) {
        String l;
        if (s instanceof BasicStroke) {
            final BasicStroke bs = (BasicStroke)s;
            final String cap = (new String[] { "BUTT", "ROUND", "SQUARE" })[bs.getEndCap()];
            final String join = (new String[] { "MITER", "ROUND", "BEVEL" })[bs.getLineJoin()];
            l = "g.setStroke(new BasicStroke(" + bs.getLineWidth() + "f, BasicStroke.CAP_" + cap + ", BasicStroke.JOIN_" + join + ", " + bs.getMiterLimit() + "f, " + Arrays.toString(bs.getDashArray()) + ", " + bs.getDashPhase() + "f));";
        }
        else {
            l = "g.setStroke(" + s + ");";
        }
        this.log.println(l);
        this.g2D.setStroke(s);
    }
    
    private static String mapTransform(final AffineTransform tx) {
        return tx.isIdentity() ? "new AffineTransform()" : ("new AffineTransform(" + tx.getScaleX() + "f," + tx.getShearY() + "f," + tx.getShearX() + "f," + tx.getScaleY() + "f," + tx.getTranslateX() + "f," + tx.getTranslateY() + "f)");
    }
    
    @Override
    public void setTransform(final AffineTransform Tx) {
        this.log.println("g.setTransform(" + mapTransform(Tx) + ");");
        this.g2D.setTransform(Tx);
    }
    
    @Override
    public void shear(final double shx, final double shy) {
        final String l = "shear(shx, dhy):\n  shx = " + shx + "\n  shy = " + shy;
        this.log.println(l);
        this.g2D.shear(shx, shy);
    }
    
    @Override
    public void transform(final AffineTransform Tx) {
        final String l = "transform(AffineTransform):\n  Tx = " + Tx;
        this.log.println(l);
        this.g2D.transform(Tx);
    }
    
    @Override
    public void translate(final double tx, final double ty) {
        final String l = "translate(double, double):\n  tx = " + tx + "\n  ty = " + ty;
        this.log.println(l);
        this.g2D.translate(tx, ty);
    }
    
    @Override
    public void clearRect(final int x, final int y, final int width, final int height) {
        final String l = "clearRect(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        this.g2D.clearRect(x, y, width, height);
    }
    
    @Override
    public void clipRect(final int x, final int y, final int width, final int height) {
        final String l = "clipRect(int, int, int, int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "height = " + height;
        this.log.println(l);
        this.g2D.clipRect(x, y, width, height);
    }
    
    @Override
    public void copyArea(final int x, final int y, final int width, final int height, final int dx, final int dy) {
        final String l = "copyArea(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        this.g2D.copyArea(x, y, width, height, dx, dy);
    }
    
    @Override
    public Graphics create() {
        this.log.println("create():");
        return this.g2D.create();
    }
    
    @Override
    public Graphics create(final int x, final int y, final int width, final int height) {
        final String l = "create(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        return this.g2D.create(x, y, width, height);
    }
    
    @Override
    public void dispose() {
        this.log.println("dispose():");
        this.g2D.dispose();
    }
    
    @Override
    public void draw3DRect(final int x, final int y, final int width, final int height, final boolean raised) {
        final String l = "draw3DRect(int,int,int,int,boolean):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height + "\n  raised = " + raised;
        this.log.println(l);
        this.g2D.draw3DRect(x, y, width, height, raised);
    }
    
    @Override
    public void drawArc(final int x, final int y, final int width, final int height, final int startAngle, final int arcAngle) {
        final String l = "drawArc(int,int,int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height + "\n  startAngle = " + startAngle + "\n  arcAngle = " + arcAngle;
        this.log.println(l);
        this.g2D.drawArc(x, y, width, height, startAngle, arcAngle);
    }
    
    @Override
    public void drawBytes(final byte[] data, final int offset, final int length, final int x, final int y) {
        final String l = "drawBytes(byte[],int,int,int,int):\n  data = " + Arrays.toString(data) + "\n  offset = " + offset + "\n  length = " + length + "\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.drawBytes(data, offset, length, x, y);
    }
    
    @Override
    public void drawChars(final char[] data, final int offset, final int length, final int x, final int y) {
        final String l = "drawChars(data,int,int,int,int):\n  data = " + Arrays.toString(data) + "\n  offset = " + offset + "\n  length = " + length + "\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.drawChars(data, offset, length, x, y);
    }
    
    @Override
    public boolean drawImage(final Image img, final int dx1, final int dy1, final int dx2, final int dy2, final int sx1, final int sy1, final int sx2, final int sy2, final ImageObserver observer) {
        final String l = "drawImage(Image,int,int,int,int,int,int,int,int,ImageObserver):\n  img = " + img + "\n  dx1 = " + dx1 + "\n  dy1 = " + dy1 + "\n  dx2 = " + dx2 + "\n  dy2 = " + dy2 + "\n  sx1 = " + sx1 + "\n  sy1 = " + sy1 + "\n  sx2 = " + sx2 + "\n  sy2 = " + sy2 + "\n  observer = " + observer;
        this.log.println(l);
        return this.g2D.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int dx1, final int dy1, final int dx2, final int dy2, final int sx1, final int sy1, final int sx2, final int sy2, final Color bgcolor, final ImageObserver observer) {
        final String l = "drawImage(Image,int,int,int,int,int,int,int,int,Color,ImageObserver):\n  img = " + img + "\n  dx1 = " + dx1 + "\n  dy1 = " + dy1 + "\n  dx2 = " + dx2 + "\n  dy2 = " + dy2 + "\n  sx1 = " + sx1 + "\n  sy1 = " + sy1 + "\n  sx2 = " + sx2 + "\n  sy2 = " + sy2 + "\n  bgcolor = " + bgcolor + "\n  observer = " + observer;
        this.log.println(l);
        return this.g2D.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, bgcolor, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final Color bgcolor, final ImageObserver observer) {
        final String l = "drawImage(Image,int,int,Color,ImageObserver):\n  img = " + img + "\n  x = " + x + "\n  y = " + y + "\n  bgcolor = " + bgcolor + "\n  observer = " + observer;
        this.log.println(l);
        return this.g2D.drawImage(img, x, y, bgcolor, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final ImageObserver observer) {
        final String l = "drawImage(Image,int,int,observer):\n  img = " + img + "\n  x = " + x + "\n  y = " + y + "\n  observer = " + observer;
        this.log.println(l);
        return this.g2D.drawImage(img, x, y, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final int width, final int height, final Color bgcolor, final ImageObserver observer) {
        final String l = "drawImage(Image,int,int,int,int,Color,ImageObserver):\n  img = " + img + "\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height + "\n  bgcolor = " + bgcolor + "\n  observer = " + observer;
        this.log.println(l);
        return this.g2D.drawImage(img, x, y, width, height, bgcolor, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final int width, final int height, final ImageObserver observer) {
        final String l = "drawImage(Image,int,int,width,height,observer):\n  img = " + img + "\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height + "\n  observer = " + observer;
        this.log.println(l);
        return this.g2D.drawImage(img, x, y, width, height, observer);
    }
    
    @Override
    public void drawLine(final int x1, final int y1, final int x2, final int y2) {
        final String l = "drawLine(int,int,int,int):\n  x1 = " + x1 + "\n  y1 = " + y1 + "\n  x2 = " + x2 + "\n  y2 = " + y2;
        this.log.println(l);
        this.g2D.drawLine(x1, y1, x2, y2);
    }
    
    @Override
    public void drawOval(final int x, final int y, final int width, final int height) {
        final String l = "drawOval(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        this.g2D.drawOval(x, y, width, height);
    }
    
    @Override
    public void drawPolygon(final Polygon p) {
        final String l = "drawPolygon(Polygon):\n  p = " + p;
        this.log.println(l);
        this.g2D.drawPolygon(p);
    }
    
    @Override
    public void drawPolygon(final int[] xPoints, final int[] yPoints, final int nPoints) {
        final String l = "drawPolygon(int[],int[],int):\n  xPoints = " + Arrays.toString(xPoints) + "\n  yPoints = " + Arrays.toString(yPoints) + "\n  nPoints = " + nPoints;
        this.log.println(l);
        this.g2D.drawPolygon(xPoints, yPoints, nPoints);
    }
    
    @Override
    public void drawPolyline(final int[] xPoints, final int[] yPoints, final int nPoints) {
        final String l = "drawPolyline(int[],int[],int):\n  xPoints = " + Arrays.toString(xPoints) + "\n  yPoints = " + Arrays.toString(yPoints) + "\n  nPoints = " + nPoints;
        this.log.println(l);
        this.g2D.drawPolyline(xPoints, yPoints, nPoints);
    }
    
    @Override
    public void drawRect(final int x, final int y, final int width, final int height) {
        final String l = "drawRect(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        this.g2D.drawRect(x, y, width, height);
    }
    
    @Override
    public void drawRoundRect(final int x, final int y, final int width, final int height, final int arcWidth, final int arcHeight) {
        final String l = "drawRoundRect(int,int,int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height + "\n  arcWidth = " + arcWidth + "\n  arcHeight = " + arcHeight;
        this.log.println(l);
        this.g2D.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
    }
    
    private static String mapAttribute(final Object attr) {
        if (attr == null) {
            return "null";
        }
        if (attr instanceof Font) {
            final Font f = (Font)attr;
            final String[] STYLE = { "Font.PLAIN", "Font.BOLD", "Font.ITALIC", "Font.BOLD | Font.ITALIC" };
            return "new Font(\"" + f.getFamily(Locale.ROOT) + "\"," + STYLE[f.getStyle()] + "," + f.getSize() + ")";
        }
        if (attr instanceof Color) {
            return String.format(Locale.ROOT, "new Color(0x%08X)", ((Color)attr).getRGB());
        }
        for (int i = 0; i < DummyGraphics2d.ATTRS.length; i += 2) {
            if (attr == DummyGraphics2d.ATTRS[i]) {
                return (String)DummyGraphics2d.ATTRS[i + 1];
            }
        }
        return "\"" + attr.toString() + "\"";
    }
    
    @Override
    public void drawString(final AttributedCharacterIterator iterator, final float x, final float y) {
        final int startIdx = iterator.getIndex();
        final Map<AttributedCharacterIterator.Attribute, Map<Integer, Object>> attMap = new HashMap<AttributedCharacterIterator.Attribute, Map<Integer, Object>>();
        final StringBuilder sb = new StringBuilder();
        for (char ch = iterator.current(); ch != '\uffff'; ch = iterator.next()) {
            sb.append(ch);
            iterator.getAttributes().forEach((k, v) -> attMap.computeIfAbsent(k, k2 -> new LinkedHashMap()).put(iterator.getIndex(), v));
        }
        final String l = "AttributedString as = new AttributedString(\"" + (Object)sb + "\");\n";
        sb.setLength();
        sb.append(l);
        for (final Map.Entry<AttributedCharacterIterator.Attribute, Map<Integer, Object>> me : attMap.entrySet()) {
            int startPos = -2;
            int lastPos = -2;
            Object lastObj = null;
            for (final Map.Entry<Integer, Object> mo : me.getValue().entrySet()) {
                final int pos = mo.getKey();
                final Object obj = mo.getValue();
                if (lastPos < pos - 1 || obj != lastObj) {
                    if (startPos >= 0) {
                        final AttributedCharacterIterator.Attribute at = me.getKey();
                        sb.append("as.addAttribute(" + mapAttribute(me.getKey()) + "," + mapAttribute(lastObj) + "," + startPos + "," + (lastPos + 1) + ");\n");
                    }
                    startPos = pos;
                }
                lastPos = pos;
                lastObj = obj;
            }
            if (lastObj != null) {
                sb.append("as.addAttribute(" + mapAttribute(me.getKey()) + "," + mapAttribute(lastObj) + "," + startPos + "," + (lastPos + 1) + ");\n");
            }
        }
        sb.append("g.drawString(as.getIterator()," + x + "f," + y + "f);");
        this.log.println(sb.toString());
        iterator.setIndex(startIdx);
        this.g2D.drawString(iterator, x, y);
    }
    
    @Override
    public void drawString(final AttributedCharacterIterator iterator, final int x, final int y) {
        this.drawString(iterator, (float)x, (float)y);
    }
    
    @Override
    public void drawString(final String str, final int x, final int y) {
        final String l = "drawString(str,int,int):\n  str = " + str + "\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.drawString(str, x, y);
    }
    
    @Override
    public void fill3DRect(final int x, final int y, final int width, final int height, final boolean raised) {
        final String l = "fill3DRect(int,int,int,int,boolean):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height + "\n  raised = " + raised;
        this.log.println(l);
        this.g2D.fill3DRect(x, y, width, height, raised);
    }
    
    @Override
    public void fillArc(final int x, final int y, final int width, final int height, final int startAngle, final int arcAngle) {
        final String l = "fillArc(int,int,int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height + "\n  startAngle = " + startAngle + "\n  arcAngle = " + arcAngle;
        this.log.println(l);
        this.g2D.fillArc(x, y, width, height, startAngle, arcAngle);
    }
    
    @Override
    public void fillOval(final int x, final int y, final int width, final int height) {
        final String l = "fillOval(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        this.g2D.fillOval(x, y, width, height);
    }
    
    @Override
    public void fillPolygon(final Polygon p) {
        final String l = "fillPolygon(Polygon):\n  p = " + p;
        this.log.println(l);
        this.g2D.fillPolygon(p);
    }
    
    @Override
    public void fillPolygon(final int[] xPoints, final int[] yPoints, final int nPoints) {
        final String l = "fillPolygon(int[],int[],int):\n  xPoints = " + Arrays.toString(xPoints) + "\n  yPoints = " + Arrays.toString(yPoints) + "\n  nPoints = " + nPoints;
        this.log.println(l);
        this.g2D.fillPolygon(xPoints, yPoints, nPoints);
    }
    
    @Override
    public void fillRect(final int x, final int y, final int width, final int height) {
        this.log.println("g.fillRect(" + x + "," + y + "," + width + "," + height + ");");
        this.g2D.fillRect(x, y, width, height);
    }
    
    @Override
    public void fillRoundRect(final int x, final int y, final int width, final int height, final int arcWidth, final int arcHeight) {
        this.log.println("fillRoundRect(" + x + "," + y + "," + width + "," + height + "," + arcWidth + "," + arcHeight + ")");
        this.g2D.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
    }
    
    @Override
    public Shape getClip() {
        this.log.println("getClip():");
        return this.g2D.getClip();
    }
    
    @Override
    public Rectangle getClipBounds() {
        this.log.println("getClipBounds():");
        return this.g2D.getClipBounds();
    }
    
    @Override
    public Rectangle getClipBounds(final Rectangle r) {
        final String l = "getClipBounds(Rectangle):\n  r = " + r;
        this.log.println(l);
        return this.g2D.getClipBounds(r);
    }
    
    @Override
    public Color getColor() {
        this.log.println("getColor():");
        return this.g2D.getColor();
    }
    
    @Override
    public Font getFont() {
        this.log.println("getFont():");
        return this.g2D.getFont();
    }
    
    @Override
    public FontMetrics getFontMetrics() {
        this.log.println("getFontMetrics():");
        return this.g2D.getFontMetrics();
    }
    
    @Override
    public FontMetrics getFontMetrics(final Font f) {
        this.log.println("getFontMetrics():");
        return this.g2D.getFontMetrics(f);
    }
    
    @Override
    public boolean hitClip(final int x, final int y, final int width, final int height) {
        final String l = "hitClip(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        return this.g2D.hitClip(x, y, width, height);
    }
    
    @Override
    public void setClip(final Shape clip) {
        final String l = "setClip(Shape):\n  clip = " + clip;
        this.log.println(l);
        this.g2D.setClip(clip);
    }
    
    @Override
    public void setClip(final int x, final int y, final int width, final int height) {
        final String l = "setClip(int,int,int,int):\n  x = " + x + "\n  y = " + y + "\n  width = " + width + "\n  height = " + height;
        this.log.println(l);
        this.g2D.setClip(x, y, width, height);
    }
    
    @Override
    public void setColor(final Color c) {
        this.log.println(String.format(Locale.ROOT, "g.setColor(new Color(0x%08X));", c.getRGB()));
        this.g2D.setColor(c);
    }
    
    @Override
    public void setFont(final Font font) {
        final String l = "setFont(Font):\n  font = " + font;
        this.log.println(l);
        this.g2D.setFont(font);
    }
    
    @Override
    public void setPaintMode() {
        this.log.println("setPaintMode():");
        this.g2D.setPaintMode();
    }
    
    @Override
    public void setXORMode(final Color c1) {
        final String l = "setXORMode(Color):\n  c1 = " + c1;
        this.log.println(l);
        this.g2D.setXORMode(c1);
    }
    
    @Override
    public String toString() {
        this.log.println("toString():");
        return this.g2D.toString();
    }
    
    @Override
    public void translate(final int x, final int y) {
        final String l = "translate(int,int):\n  x = " + x + "\n  y = " + y;
        this.log.println(l);
        this.g2D.translate(x, y);
    }
    
    static {
        COMPOSITE_RULES = new String[] { "CLEAR", "SRC", "SRC_OVER", "DST_OVER", "SRC_IN", "DST_IN", "SRC_OUT", "DST_OUT", "DST", "SRC_ATOP", "DST_ATOP", "XOR" };
        HINTS = new Object[] { RenderingHints.KEY_ANTIALIASING, "RenderingHints.KEY_ANTIALIASING", RenderingHints.VALUE_ANTIALIAS_ON, "RenderingHints.VALUE_ANTIALIAS_ON", RenderingHints.VALUE_ANTIALIAS_OFF, "RenderingHints.VALUE_ANTIALIAS_OFF", RenderingHints.VALUE_ANTIALIAS_DEFAULT, "RenderingHints.VALUE_ANTIALIAS_DEFAULT", RenderingHints.KEY_RENDERING, "RenderingHints.KEY_RENDERING", RenderingHints.VALUE_RENDER_SPEED, "RenderingHints.VALUE_RENDER_SPEED", RenderingHints.VALUE_RENDER_QUALITY, "RenderingHints.VALUE_RENDER_QUALITY", RenderingHints.VALUE_RENDER_DEFAULT, "RenderingHints.VALUE_RENDER_DEFAULT", RenderingHints.KEY_DITHERING, "RenderingHints.KEY_DITHERING", RenderingHints.VALUE_DITHER_DISABLE, "RenderingHints.VALUE_DITHER_DISABLE", RenderingHints.VALUE_DITHER_ENABLE, "RenderingHints.VALUE_DITHER_ENABLE", RenderingHints.VALUE_DITHER_DEFAULT, "RenderingHints.VALUE_DITHER_DEFAULT", RenderingHints.KEY_TEXT_ANTIALIASING, "RenderingHints.KEY_TEXT_ANTIALIASING", RenderingHints.VALUE_TEXT_ANTIALIAS_ON, "RenderingHints.VALUE_TEXT_ANTIALIAS_ON", RenderingHints.VALUE_TEXT_ANTIALIAS_OFF, "RenderingHints.VALUE_TEXT_ANTIALIAS_OFF", RenderingHints.VALUE_TEXT_ANTIALIAS_DEFAULT, "RenderingHints.VALUE_TEXT_ANTIALIAS_DEFAULT", RenderingHints.VALUE_TEXT_ANTIALIAS_GASP, "RenderingHints.VALUE_TEXT_ANTIALIAS_GASP", RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB, "RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB", RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HBGR, "RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HBGR", RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_VRGB, "RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_VRGB", RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_VBGR, "RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_VBGR", RenderingHints.KEY_TEXT_LCD_CONTRAST, "RenderingHints.KEY_TEXT_LCD_CONTRAST", RenderingHints.KEY_FRACTIONALMETRICS, "RenderingHints.KEY_FRACTIONALMETRICS", RenderingHints.VALUE_FRACTIONALMETRICS_OFF, "RenderingHints.VALUE_FRACTIONALMETRICS_OFF", RenderingHints.VALUE_FRACTIONALMETRICS_ON, "RenderingHints.VALUE_FRACTIONALMETRICS_ON", RenderingHints.VALUE_FRACTIONALMETRICS_DEFAULT, "RenderingHints.VALUE_FRACTIONALMETRICS_DEFAULT", RenderingHints.KEY_INTERPOLATION, "RenderingHints.KEY_INTERPOLATION", RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR, "RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR", RenderingHints.VALUE_INTERPOLATION_BILINEAR, "RenderingHints.VALUE_INTERPOLATION_BILINEAR", RenderingHints.VALUE_INTERPOLATION_BICUBIC, "RenderingHints.VALUE_INTERPOLATION_BICUBIC", RenderingHints.KEY_ALPHA_INTERPOLATION, "RenderingHints.KEY_ALPHA_INTERPOLATION", RenderingHints.VALUE_ALPHA_INTERPOLATION_SPEED, "RenderingHints.VALUE_ALPHA_INTERPOLATION_SPEED", RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY, "RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY", RenderingHints.VALUE_ALPHA_INTERPOLATION_DEFAULT, "RenderingHints.VALUE_ALPHA_INTERPOLATION_DEFAULT", RenderingHints.KEY_COLOR_RENDERING, "RenderingHints.KEY_COLOR_RENDERING", RenderingHints.VALUE_COLOR_RENDER_SPEED, "RenderingHints.VALUE_COLOR_RENDER_SPEED", RenderingHints.VALUE_COLOR_RENDER_QUALITY, "RenderingHints.VALUE_COLOR_RENDER_QUALITY", RenderingHints.VALUE_COLOR_RENDER_DEFAULT, "RenderingHints.VALUE_COLOR_RENDER_DEFAULT", RenderingHints.KEY_STROKE_CONTROL, "RenderingHints.KEY_STROKE_CONTROL", RenderingHints.VALUE_STROKE_DEFAULT, "RenderingHints.VALUE_STROKE_DEFAULT", RenderingHints.VALUE_STROKE_NORMALIZE, "RenderingHints.VALUE_STROKE_NORMALIZE", RenderingHints.VALUE_STROKE_PURE, "RenderingHints.VALUE_STROKE_PURE" };
        ATTRS = new Object[] { TextAttribute.FAMILY, "TextAttribute.FAMILY", TextAttribute.WEIGHT, "TextAttribute.WEIGHT", TextAttribute.WEIGHT_EXTRA_LIGHT, "TextAttribute.WEIGHT_EXTRA_LIGHT", TextAttribute.WEIGHT_LIGHT, "TextAttribute.WEIGHT_LIGHT", TextAttribute.WEIGHT_DEMILIGHT, "TextAttribute.WEIGHT_DEMILIGHT", TextAttribute.WEIGHT_REGULAR, "TextAttribute.WEIGHT_REGULAR", TextAttribute.WEIGHT_SEMIBOLD, "TextAttribute.WEIGHT_SEMIBOLD", TextAttribute.WEIGHT_MEDIUM, "TextAttribute.WEIGHT_MEDIUM", TextAttribute.WEIGHT_DEMIBOLD, "TextAttribute.WEIGHT_DEMIBOLD", TextAttribute.WEIGHT_BOLD, "TextAttribute.WEIGHT_BOLD", TextAttribute.WEIGHT_HEAVY, "TextAttribute.WEIGHT_HEAVY", TextAttribute.WEIGHT_EXTRABOLD, "TextAttribute.WEIGHT_EXTRABOLD", TextAttribute.WEIGHT_ULTRABOLD, "TextAttribute.WEIGHT_ULTRABOLD", TextAttribute.WIDTH, "TextAttribute.WIDTH", TextAttribute.WIDTH_CONDENSED, "TextAttribute.WIDTH_CONDENSED", TextAttribute.WIDTH_SEMI_CONDENSED, "TextAttribute.WIDTH_SEMI_CONDENSED", TextAttribute.WIDTH_REGULAR, "TextAttribute.WIDTH_REGULAR", TextAttribute.WIDTH_SEMI_EXTENDED, "TextAttribute.WIDTH_SEMI_EXTENDED", TextAttribute.WIDTH_EXTENDED, "TextAttribute.WIDTH_EXTENDED", TextAttribute.POSTURE, "TextAttribute.POSTURE", TextAttribute.POSTURE_REGULAR, "TextAttribute.POSTURE_REGULAR", TextAttribute.POSTURE_OBLIQUE, "TextAttribute.POSTURE_OBLIQUE", TextAttribute.SIZE, "TextAttribute.SIZE", TextAttribute.TRANSFORM, "TextAttribute.TRANSFORM", TextAttribute.SUPERSCRIPT, "TextAttribute.SUPERSCRIPT", TextAttribute.SUPERSCRIPT_SUPER, "TextAttribute.SUPERSCRIPT_SUPER", TextAttribute.SUPERSCRIPT_SUB, "TextAttribute.SUPERSCRIPT_SUB", TextAttribute.FONT, "TextAttribute.FONT", TextAttribute.CHAR_REPLACEMENT, "TextAttribute.CHAR_REPLACEMENT", TextAttribute.FOREGROUND, "TextAttribute.FOREGROUND", TextAttribute.BACKGROUND, "TextAttribute.BACKGROUND", TextAttribute.UNDERLINE, "TextAttribute.UNDERLINE", TextAttribute.UNDERLINE_ON, "TextAttribute.UNDERLINE_ON", TextAttribute.STRIKETHROUGH, "TextAttribute.STRIKETHROUGH", TextAttribute.STRIKETHROUGH_ON, "TextAttribute.STRIKETHROUGH_ON", TextAttribute.RUN_DIRECTION, "TextAttribute.RUN_DIRECTION", TextAttribute.RUN_DIRECTION_LTR, "TextAttribute.RUN_DIRECTION_LTR", TextAttribute.RUN_DIRECTION_RTL, "TextAttribute.RUN_DIRECTION_RTL", TextAttribute.BIDI_EMBEDDING, "TextAttribute.BIDI_EMBEDDING", TextAttribute.JUSTIFICATION, "TextAttribute.JUSTIFICATION", TextAttribute.JUSTIFICATION_FULL, "TextAttribute.JUSTIFICATION_FULL", TextAttribute.JUSTIFICATION_NONE, "TextAttribute.JUSTIFICATION_NONE", TextAttribute.INPUT_METHOD_HIGHLIGHT, "TextAttribute.INPUT_METHOD_HIGHLIGHT", TextAttribute.INPUT_METHOD_UNDERLINE, "TextAttribute.INPUT_METHOD_UNDERLINE", TextAttribute.UNDERLINE_LOW_ONE_PIXEL, "TextAttribute.UNDERLINE_LOW_ONE_PIXEL", TextAttribute.UNDERLINE_LOW_TWO_PIXEL, "TextAttribute.UNDERLINE_LOW_TWO_PIXEL", TextAttribute.UNDERLINE_LOW_DOTTED, "TextAttribute.UNDERLINE_LOW_DOTTED", TextAttribute.UNDERLINE_LOW_GRAY, "TextAttribute.UNDERLINE_LOW_GRAY", TextAttribute.UNDERLINE_LOW_DASHED, "TextAttribute.UNDERLINE_LOW_DASHED", TextAttribute.SWAP_COLORS, "TextAttribute.SWAP_COLORS", TextAttribute.SWAP_COLORS_ON, "TextAttribute.SWAP_COLORS_ON", TextAttribute.NUMERIC_SHAPING, "TextAttribute.NUMERIC_SHAPING", TextAttribute.KERNING, "TextAttribute.KERNING", TextAttribute.KERNING_ON, "TextAttribute.KERNING_ON", TextAttribute.LIGATURES, "TextAttribute.LIGATURES", TextAttribute.LIGATURES_ON, "TextAttribute.LIGATURES_ON", TextAttribute.TRACKING, "TextAttribute.TRACKING", TextAttribute.TRACKING_TIGHT, "TextAttribute.TRACKING_TIGHT", TextAttribute.TRACKING_LOOSE, "TextAttribute.TRACKING_LOOSE" };
    }
}
