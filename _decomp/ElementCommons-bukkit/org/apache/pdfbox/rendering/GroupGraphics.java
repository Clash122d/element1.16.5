// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import java.awt.image.DataBuffer;
import java.awt.image.DataBufferInt;
import java.awt.Stroke;
import java.awt.RenderingHints;
import java.awt.Paint;
import java.awt.font.FontRenderContext;
import java.awt.GraphicsConfiguration;
import java.awt.Composite;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImageOp;
import java.awt.font.GlyphVector;
import java.util.Map;
import java.awt.FontMetrics;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.Shape;
import java.text.AttributedCharacterIterator;
import java.awt.image.ImageObserver;
import java.awt.Color;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

class GroupGraphics extends Graphics2D
{
    private final BufferedImage groupImage;
    private final BufferedImage groupAlphaImage;
    private final Graphics2D groupG2D;
    private final Graphics2D alphaG2D;
    
    GroupGraphics(final BufferedImage groupImage, final Graphics2D groupGraphics) {
        this.groupImage = groupImage;
        this.groupG2D = groupGraphics;
        this.groupAlphaImage = new BufferedImage(groupImage.getWidth(), groupImage.getHeight(), 2);
        this.alphaG2D = this.groupAlphaImage.createGraphics();
    }
    
    private GroupGraphics(final BufferedImage groupImage, final Graphics2D groupGraphics, final BufferedImage groupAlphaImage, final Graphics2D alphaGraphics) {
        this.groupImage = groupImage;
        this.groupG2D = groupGraphics;
        this.groupAlphaImage = groupAlphaImage;
        this.alphaG2D = alphaGraphics;
    }
    
    @Override
    public void clearRect(final int x, final int y, final int width, final int height) {
        this.groupG2D.clearRect(x, y, width, height);
        this.alphaG2D.clearRect(x, y, width, height);
    }
    
    @Override
    public void clipRect(final int x, final int y, final int width, final int height) {
        this.groupG2D.clipRect(x, y, width, height);
        this.alphaG2D.clipRect(x, y, width, height);
    }
    
    @Override
    public void copyArea(final int x, final int y, final int width, final int height, final int dx, final int dy) {
        this.groupG2D.copyArea(x, y, width, height, dx, dy);
        this.alphaG2D.copyArea(x, y, width, height, dx, dy);
    }
    
    @Override
    public Graphics create() {
        final Graphics g = this.groupG2D.create();
        final Graphics a = this.alphaG2D.create();
        if (g instanceof Graphics2D && a instanceof Graphics2D) {
            return new GroupGraphics(this.groupImage, (Graphics2D)g, this.groupAlphaImage, (Graphics2D)a);
        }
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void dispose() {
        this.groupG2D.dispose();
        this.alphaG2D.dispose();
    }
    
    @Override
    public void drawArc(final int x, final int y, final int width, final int height, final int startAngle, final int arcAngle) {
        this.groupG2D.drawArc(x, y, width, height, startAngle, arcAngle);
        this.alphaG2D.drawArc(x, y, width, height, startAngle, arcAngle);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final Color bgcolor, final ImageObserver observer) {
        this.groupG2D.drawImage(img, x, y, bgcolor, observer);
        return this.alphaG2D.drawImage(img, x, y, bgcolor, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final ImageObserver observer) {
        this.groupG2D.drawImage(img, x, y, observer);
        return this.alphaG2D.drawImage(img, x, y, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final int width, final int height, final Color bgcolor, final ImageObserver observer) {
        this.groupG2D.drawImage(img, x, y, width, height, bgcolor, observer);
        return this.alphaG2D.drawImage(img, x, y, width, height, bgcolor, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int x, final int y, final int width, final int height, final ImageObserver observer) {
        this.groupG2D.drawImage(img, x, y, width, height, observer);
        return this.alphaG2D.drawImage(img, x, y, width, height, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int dx1, final int dy1, final int dx2, final int dy2, final int sx1, final int sy1, final int sx2, final int sy2, final Color bgcolor, final ImageObserver observer) {
        this.groupG2D.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, bgcolor, observer);
        return this.alphaG2D.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, bgcolor, observer);
    }
    
    @Override
    public boolean drawImage(final Image img, final int dx1, final int dy1, final int dx2, final int dy2, final int sx1, final int sy1, final int sx2, final int sy2, final ImageObserver observer) {
        this.groupG2D.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, observer);
        return this.alphaG2D.drawImage(img, dx1, dy1, dx2, dy2, sx1, sy1, sx2, sy2, observer);
    }
    
    @Override
    public void drawLine(final int x1, final int y1, final int x2, final int y2) {
        this.groupG2D.drawLine(x1, y1, x2, y2);
        this.alphaG2D.drawLine(x1, y1, x2, y2);
    }
    
    @Override
    public void drawOval(final int x, final int y, final int width, final int height) {
        this.groupG2D.drawOval(x, y, width, height);
        this.alphaG2D.drawOval(x, y, width, height);
    }
    
    @Override
    public void drawPolygon(final int[] xPoints, final int[] yPoints, final int nPoints) {
        this.groupG2D.drawPolygon(xPoints, yPoints, nPoints);
        this.alphaG2D.drawPolygon(xPoints, yPoints, nPoints);
    }
    
    @Override
    public void drawPolyline(final int[] xPoints, final int[] yPoints, final int nPoints) {
        this.groupG2D.drawPolyline(xPoints, yPoints, nPoints);
        this.alphaG2D.drawPolyline(xPoints, yPoints, nPoints);
    }
    
    @Override
    public void drawRoundRect(final int x, final int y, final int width, final int height, final int arcWidth, final int arcHeight) {
        this.groupG2D.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
        this.alphaG2D.drawRoundRect(x, y, width, height, arcWidth, arcHeight);
    }
    
    @Override
    public void drawString(final AttributedCharacterIterator iterator, final int x, final int y) {
        this.groupG2D.drawString(iterator, x, y);
        this.alphaG2D.drawString(iterator, x, y);
    }
    
    @Override
    public void drawString(final String str, final int x, final int y) {
        this.groupG2D.drawString(str, x, y);
        this.alphaG2D.drawString(str, x, y);
    }
    
    @Override
    public void fillArc(final int x, final int y, final int width, final int height, final int startAngle, final int arcAngle) {
        this.groupG2D.fillArc(x, y, width, height, startAngle, arcAngle);
        this.alphaG2D.fillArc(x, y, width, height, startAngle, arcAngle);
    }
    
    @Override
    public void fillOval(final int x, final int y, final int width, final int height) {
        this.groupG2D.fillOval(x, y, width, height);
        this.alphaG2D.fillOval(x, y, width, height);
    }
    
    @Override
    public void fillPolygon(final int[] xPoints, final int[] yPoints, final int nPoints) {
        this.groupG2D.fillPolygon(xPoints, yPoints, nPoints);
        this.alphaG2D.fillPolygon(xPoints, yPoints, nPoints);
    }
    
    @Override
    public void fillRect(final int x, final int y, final int width, final int height) {
        this.groupG2D.fillRect(x, y, width, height);
        this.alphaG2D.fillRect(x, y, width, height);
    }
    
    @Override
    public void fillRoundRect(final int x, final int y, final int width, final int height, final int arcWidth, final int arcHeight) {
        this.groupG2D.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
        this.alphaG2D.fillRoundRect(x, y, width, height, arcWidth, arcHeight);
    }
    
    @Override
    public Shape getClip() {
        return this.groupG2D.getClip();
    }
    
    @Override
    public Rectangle getClipBounds() {
        return this.groupG2D.getClipBounds();
    }
    
    @Override
    public Color getColor() {
        return this.groupG2D.getColor();
    }
    
    @Override
    public Font getFont() {
        return this.groupG2D.getFont();
    }
    
    @Override
    public FontMetrics getFontMetrics(final Font f) {
        return this.groupG2D.getFontMetrics(f);
    }
    
    @Override
    public void setClip(final int x, final int y, final int width, final int height) {
        this.groupG2D.setClip(x, y, width, height);
        this.alphaG2D.setClip(x, y, width, height);
    }
    
    @Override
    public void setClip(final Shape clip) {
        this.groupG2D.setClip(clip);
        this.alphaG2D.setClip(clip);
    }
    
    @Override
    public void setColor(final Color c) {
        this.groupG2D.setColor(c);
        this.alphaG2D.setColor(c);
    }
    
    @Override
    public void setFont(final Font font) {
        this.groupG2D.setFont(font);
        this.alphaG2D.setFont(font);
    }
    
    @Override
    public void setPaintMode() {
        this.groupG2D.setPaintMode();
        this.alphaG2D.setPaintMode();
    }
    
    @Override
    public void setXORMode(final Color c1) {
        this.groupG2D.setXORMode(c1);
        this.alphaG2D.setXORMode(c1);
    }
    
    @Override
    public void translate(final int x, final int y) {
        this.groupG2D.translate(x, y);
        this.alphaG2D.translate(x, y);
    }
    
    @Override
    public void addRenderingHints(final Map<?, ?> hints) {
        this.groupG2D.addRenderingHints(hints);
        this.alphaG2D.addRenderingHints(hints);
    }
    
    @Override
    public void clip(final Shape s) {
        this.groupG2D.clip(s);
        this.alphaG2D.clip(s);
    }
    
    @Override
    public void draw(final Shape s) {
        this.groupG2D.draw(s);
        this.alphaG2D.draw(s);
    }
    
    @Override
    public void drawGlyphVector(final GlyphVector g, final float x, final float y) {
        this.groupG2D.drawGlyphVector(g, x, y);
        this.alphaG2D.drawGlyphVector(g, x, y);
    }
    
    @Override
    public void drawImage(final BufferedImage img, final BufferedImageOp op, final int x, final int y) {
        this.groupG2D.drawImage(img, op, x, y);
        this.alphaG2D.drawImage(img, op, x, y);
    }
    
    @Override
    public boolean drawImage(final Image img, final AffineTransform xform, final ImageObserver obs) {
        this.groupG2D.drawImage(img, xform, obs);
        return this.alphaG2D.drawImage(img, xform, obs);
    }
    
    @Override
    public void drawRenderableImage(final RenderableImage img, final AffineTransform xform) {
        this.groupG2D.drawRenderableImage(img, xform);
        this.alphaG2D.drawRenderableImage(img, xform);
    }
    
    @Override
    public void drawRenderedImage(final RenderedImage img, final AffineTransform xform) {
        this.groupG2D.drawRenderedImage(img, xform);
        this.alphaG2D.drawRenderedImage(img, xform);
    }
    
    @Override
    public void drawString(final AttributedCharacterIterator iterator, final float x, final float y) {
        this.groupG2D.drawString(iterator, x, y);
        this.alphaG2D.drawString(iterator, x, y);
    }
    
    @Override
    public void drawString(final String str, final float x, final float y) {
        this.groupG2D.drawString(str, x, y);
        this.alphaG2D.drawString(str, x, y);
    }
    
    @Override
    public void fill(final Shape s) {
        this.groupG2D.fill(s);
        this.alphaG2D.fill(s);
    }
    
    @Override
    public Color getBackground() {
        return this.groupG2D.getBackground();
    }
    
    @Override
    public Composite getComposite() {
        return this.groupG2D.getComposite();
    }
    
    @Override
    public GraphicsConfiguration getDeviceConfiguration() {
        return this.groupG2D.getDeviceConfiguration();
    }
    
    @Override
    public FontRenderContext getFontRenderContext() {
        return this.groupG2D.getFontRenderContext();
    }
    
    @Override
    public Paint getPaint() {
        return this.groupG2D.getPaint();
    }
    
    @Override
    public Object getRenderingHint(final RenderingHints.Key hintKey) {
        return this.groupG2D.getRenderingHint(hintKey);
    }
    
    @Override
    public RenderingHints getRenderingHints() {
        return this.groupG2D.getRenderingHints();
    }
    
    @Override
    public Stroke getStroke() {
        return this.groupG2D.getStroke();
    }
    
    @Override
    public AffineTransform getTransform() {
        return this.groupG2D.getTransform();
    }
    
    @Override
    public boolean hit(final Rectangle rect, final Shape s, final boolean onStroke) {
        return this.groupG2D.hit(rect, s, onStroke);
    }
    
    @Override
    public void rotate(final double theta) {
        this.groupG2D.rotate(theta);
        this.alphaG2D.rotate(theta);
    }
    
    @Override
    public void rotate(final double theta, final double x, final double y) {
        this.groupG2D.rotate(theta, x, y);
        this.alphaG2D.rotate(theta, x, y);
    }
    
    @Override
    public void scale(final double sx, final double sy) {
        this.groupG2D.scale(sx, sy);
        this.alphaG2D.scale(sx, sy);
    }
    
    @Override
    public void setBackground(final Color color) {
        this.groupG2D.setBackground(color);
        this.alphaG2D.setBackground(color);
    }
    
    @Override
    public void setComposite(final Composite comp) {
        this.groupG2D.setComposite(comp);
        this.alphaG2D.setComposite(comp);
    }
    
    @Override
    public void setPaint(final Paint paint) {
        this.groupG2D.setPaint(paint);
        this.alphaG2D.setPaint(paint);
    }
    
    @Override
    public void setRenderingHint(final RenderingHints.Key hintKey, final Object hintValue) {
        this.groupG2D.setRenderingHint(hintKey, hintValue);
        this.alphaG2D.setRenderingHint(hintKey, hintValue);
    }
    
    @Override
    public void setRenderingHints(final Map<?, ?> hints) {
        this.groupG2D.setRenderingHints(hints);
        this.alphaG2D.setRenderingHints(hints);
    }
    
    @Override
    public void setStroke(final Stroke s) {
        this.groupG2D.setStroke(s);
        this.alphaG2D.setStroke(s);
    }
    
    @Override
    public void setTransform(final AffineTransform tx) {
        this.groupG2D.setTransform(tx);
        this.alphaG2D.setTransform(tx);
    }
    
    @Override
    public void shear(final double shx, final double shy) {
        this.groupG2D.shear(shx, shy);
        this.alphaG2D.shear(shx, shy);
    }
    
    @Override
    public void transform(final AffineTransform tx) {
        this.groupG2D.transform(tx);
        this.alphaG2D.transform(tx);
    }
    
    @Override
    public void translate(final double tx, final double ty) {
        this.groupG2D.translate(tx, ty);
        this.alphaG2D.translate(tx, ty);
    }
    
    void removeBackdrop(final BufferedImage backdrop, final int offsetX, final int offsetY) {
        final int groupWidth = this.groupImage.getWidth();
        final int groupHeight = this.groupImage.getHeight();
        final int backdropWidth = backdrop.getWidth();
        final int backdropHeight = backdrop.getHeight();
        final int groupType = this.groupImage.getType();
        final int groupAlphaType = this.groupAlphaImage.getType();
        final int backdropType = backdrop.getType();
        final DataBuffer groupDataBuffer = this.groupImage.getRaster().getDataBuffer();
        final DataBuffer groupAlphaDataBuffer = this.groupAlphaImage.getRaster().getDataBuffer();
        final DataBuffer backdropDataBuffer = backdrop.getRaster().getDataBuffer();
        if (groupType == 2 && groupAlphaType == 2 && (backdropType == 2 || backdropType == 1) && groupDataBuffer instanceof DataBufferInt && groupAlphaDataBuffer instanceof DataBufferInt && backdropDataBuffer instanceof DataBufferInt) {
            final int[] groupData = ((DataBufferInt)groupDataBuffer).getData();
            final int[] groupAlphaData = ((DataBufferInt)groupAlphaDataBuffer).getData();
            final int[] backdropData = ((DataBufferInt)backdropDataBuffer).getData();
            final boolean backdropHasAlpha = backdropType == 2;
            for (int y = 0; y < groupHeight; ++y) {
                for (int x = 0; x < groupWidth; ++x) {
                    final int index = x + y * groupWidth;
                    final int alphagn = groupAlphaData[index] >> 24 & 0xFF;
                    if (alphagn == 0) {
                        groupData[index] = 0;
                    }
                    else {
                        final int backdropX = x + offsetX;
                        final int backdropY = y + offsetY;
                        int backdropRGB;
                        float alpha0;
                        if (backdropX >= 0 && backdropX < backdropWidth && backdropY >= 0 && backdropY < backdropHeight) {
                            backdropRGB = backdropData[backdropX + backdropY * backdropWidth];
                            alpha0 = (backdropHasAlpha ? ((float)(backdropRGB >> 24 & 0xFF)) : 255.0f);
                        }
                        else {
                            backdropRGB = 0;
                            alpha0 = 0.0f;
                        }
                        final float alphaFactor = alpha0 / alphagn - alpha0 / 255.0f;
                        final int groupRGB = groupData[index];
                        final int r = this.backdropRemoval(groupRGB, backdropRGB, 16, alphaFactor);
                        final int g = this.backdropRemoval(groupRGB, backdropRGB, 8, alphaFactor);
                        final int b = this.backdropRemoval(groupRGB, backdropRGB, 0, alphaFactor);
                        groupData[index] = (alphagn << 24 | r << 16 | g << 8 | b);
                    }
                }
            }
        }
        else {
            for (int y2 = 0; y2 < groupHeight; ++y2) {
                for (int x2 = 0; x2 < groupWidth; ++x2) {
                    final int alphagn2 = this.groupAlphaImage.getRGB(x2, y2) >> 24 & 0xFF;
                    if (alphagn2 == 0) {
                        this.groupImage.setRGB(x2, y2, 0);
                    }
                    else {
                        final int backdropX2 = x2 + offsetX;
                        final int backdropY2 = y2 + offsetY;
                        int backdropRGB2;
                        float alpha2;
                        if (backdropX2 >= 0 && backdropX2 < backdropWidth && backdropY2 >= 0 && backdropY2 < backdropHeight) {
                            backdropRGB2 = backdrop.getRGB(backdropX2, backdropY2);
                            alpha2 = (float)(backdropRGB2 >> 24 & 0xFF);
                        }
                        else {
                            backdropRGB2 = 0;
                            alpha2 = 0.0f;
                        }
                        final int groupRGB2 = this.groupImage.getRGB(x2, y2);
                        final float alphaFactor2 = alpha2 / alphagn2 - alpha2 / 255.0f;
                        final int r2 = this.backdropRemoval(groupRGB2, backdropRGB2, 16, alphaFactor2);
                        final int g2 = this.backdropRemoval(groupRGB2, backdropRGB2, 8, alphaFactor2);
                        final int b2 = this.backdropRemoval(groupRGB2, backdropRGB2, 0, alphaFactor2);
                        this.groupImage.setRGB(x2, y2, alphagn2 << 24 | r2 << 16 | g2 << 8 | b2);
                    }
                }
            }
        }
    }
    
    private int backdropRemoval(final int groupRGB, final int backdropRGB, final int shift, final float alphaFactor) {
        final float cn = (float)(groupRGB >> shift & 0xFF);
        final float c0 = (float)(backdropRGB >> shift & 0xFF);
        final int c2 = Math.round(cn + (cn - c0) * alphaFactor);
        return (c2 < 0) ? 0 : ((c2 > 255) ? 255 : c2);
    }
}
