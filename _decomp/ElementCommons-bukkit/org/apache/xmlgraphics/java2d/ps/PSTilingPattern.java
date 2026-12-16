// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d.ps;

import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.awt.image.BufferedImage;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.TexturePaint;
import java.awt.geom.Rectangle2D;
import java.util.List;

public class PSTilingPattern
{
    public static final int PATTERN_TYPE_TILING = 1;
    public static final int PATTERN_TYPE_SHADING = 2;
    protected int patternType;
    protected String patternName;
    protected List xUID;
    protected StringBuffer paintProc;
    protected Rectangle2D bBox;
    protected double xStep;
    protected double yStep;
    protected int paintType;
    protected int tilingType;
    protected TexturePaint texture;
    
    public PSTilingPattern(final String patternName, final StringBuffer paintProc, final Rectangle bBox, final double xStep, final double yStep, final int paintType, final int tilingType, final List xUID) {
        this.patternType = 1;
        this.paintType = 2;
        this.tilingType = 1;
        this.patternName = patternName;
        this.paintProc = paintProc;
        this.setBoundingBox(bBox);
        this.setXStep(xStep);
        this.setYStep(yStep);
        this.setPaintType(paintType);
        this.setTilingType(tilingType);
        this.xUID = xUID;
    }
    
    public PSTilingPattern(final String patternName, final TexturePaint texture, final double xStep, final double yStep, final int tilingType, final List xUID) {
        this(patternName, null, new Rectangle(), 1.0, 1.0, 1, tilingType, xUID);
        this.texture = texture;
        final Rectangle2D anchor = texture.getAnchorRect();
        this.bBox = new Rectangle2D.Double(anchor.getX(), anchor.getY(), anchor.getX() + anchor.getWidth(), anchor.getY() + anchor.getHeight());
        this.xStep = ((xStep == 0.0) ? anchor.getWidth() : xStep);
        this.yStep = ((yStep == 0.0) ? anchor.getHeight() : yStep);
    }
    
    public String getName() {
        return this.patternName;
    }
    
    public void setName(final String name) {
        if (name == null) {
            throw new NullPointerException("Parameter patternName must not be null");
        }
        if (name.length() == 0) {
            throw new IllegalArgumentException("Parameter patternName must not be empty");
        }
        if (name.indexOf(" ") >= 0) {
            throw new IllegalArgumentException("Pattern name must not contain any spaces");
        }
        this.patternName = name;
    }
    
    public Rectangle2D getBoundingBox() {
        return this.bBox;
    }
    
    public void setBoundingBox(final Rectangle2D bBox) {
        if (bBox == null) {
            throw new NullPointerException("Parameter bBox must not be null");
        }
        this.bBox = bBox;
    }
    
    public StringBuffer getPaintProc() {
        return this.paintProc;
    }
    
    public void setPaintProc(final StringBuffer paintProc) {
        this.paintProc = paintProc;
    }
    
    public double getXStep() {
        return this.xStep;
    }
    
    public void setXStep(final double xStep) {
        if (xStep == 0.0) {
            throw new IllegalArgumentException("Parameter xStep must not be 0");
        }
        this.xStep = xStep;
    }
    
    public double getYStep() {
        return this.yStep;
    }
    
    public void setYStep(final double yStep) {
        if (yStep == 0.0) {
            throw new IllegalArgumentException("Parameter yStep must not be 0");
        }
        this.yStep = yStep;
    }
    
    public int getPaintType() {
        return this.paintType;
    }
    
    public void setPaintType(final int paintType) {
        if (paintType != 1 && paintType != 2) {
            throw new IllegalArgumentException("Parameter paintType must not be " + paintType + " (only 1 or 2)");
        }
        this.paintType = paintType;
    }
    
    public int getTilingType() {
        return this.tilingType;
    }
    
    public void setTilingType(final int tilingType) {
        if (tilingType > 3 || tilingType < 1) {
            throw new IllegalArgumentException("Parameter tilingType must not be " + tilingType + " (only 1, 2 or 3)");
        }
        this.tilingType = tilingType;
    }
    
    public TexturePaint getTexturePaint() {
        return this.texture;
    }
    
    public void setTexturePaint(final TexturePaint texturePaint) {
        this.texture = texturePaint;
    }
    
    public List getXUID() {
        return this.xUID;
    }
    
    public void setXUID(final List xUID) {
        this.xUID = xUID;
    }
    
    public String toString(final boolean acrobatDownsample) {
        final StringBuffer sb = new StringBuffer("<<\n");
        sb.append("/PatternType " + this.patternType + "\n");
        sb.append("/PaintType " + this.paintType + "\n");
        sb.append("/TilingType " + this.tilingType + "\n");
        sb.append("/XStep " + this.xStep + "\n");
        sb.append("/YStep " + this.yStep + "\n");
        sb.append("/BBox [" + this.bBox.getX() + " " + this.bBox.getY() + " " + this.bBox.getWidth() + " " + this.bBox.getHeight() + "]\n");
        sb.append("/PaintProc\n{\n");
        if (this.paintProc == null || this.paintProc.indexOf("pop") != 0) {
            sb.append("pop\n");
        }
        if (this.texture != null) {
            final int width = this.texture.getImage().getWidth();
            final int height = this.texture.getImage().getHeight();
            final Rectangle2D anchor = this.texture.getAnchorRect();
            if (anchor.getX() != 0.0 || anchor.getY() != 0.0) {
                sb.append(anchor.getX() + " " + anchor.getY() + " translate\n");
            }
            final double scaleX = anchor.getWidth() / width;
            final double scaleY = anchor.getHeight() / height;
            if (scaleX != 1.0 || scaleY != 1.0) {
                sb.append(scaleX + " " + scaleY + " scale\n");
            }
            int bits = 8;
            if (acrobatDownsample) {
                bits = 4;
            }
            sb.append(width).append(" ").append(height).append(" ").append(bits).append(" ").append("matrix\n");
            final int[] argb = new int[width * height];
            this.getAsRGB().getRGB(0, 0, width, height, argb, 0, width);
            this.writeImage(sb, argb, width, bits);
            sb.append(" false 3 colorimage");
        }
        else {
            sb.append(this.paintProc);
        }
        sb.append("\n} bind \n");
        sb.append(">>\n");
        sb.append("matrix\n");
        sb.append("makepattern\n");
        sb.append("/" + this.patternName + " exch def\n");
        return sb.toString();
    }
    
    private void writeImage(final StringBuffer sb, final int[] argb, final int width, final int bits) {
        int count = 0;
        sb.append("{<");
        for (int i = 0; i < argb.length; ++i) {
            if (i % width == 0 || count > 249) {
                sb.append('\n');
                count = 0;
            }
            if (bits == 4) {
                final Color c = new Color(argb[i]);
                int v = c.getRed() / 16;
                String s = Integer.toHexString(v);
                sb.append(s);
                v = c.getGreen() / 16;
                s = Integer.toHexString(v);
                sb.append(s);
                v = c.getBlue() / 16;
                s = Integer.toHexString(v);
                sb.append(s);
                count += 3;
            }
            else {
                StringBuffer sRGB = new StringBuffer(Integer.toHexString(argb[i] & 0xFFFFFF));
                if (sRGB.length() != 6) {
                    sRGB.insert(0, "000000");
                    sRGB = new StringBuffer(sRGB.substring(sRGB.length() - 6));
                }
                sb.append(sRGB);
                count += 6;
            }
        }
        sb.append("\n>}");
    }
    
    private BufferedImage getAsRGB() {
        final BufferedImage img = this.texture.getImage();
        if (img.getType() != 1) {
            final BufferedImage buf = new BufferedImage(img.getWidth(), img.getHeight(), 1);
            final Graphics2D g = buf.createGraphics();
            g.setComposite(AlphaComposite.SrcOver);
            g.setBackground(Color.white);
            g.fillRect(0, 0, img.getWidth(), img.getHeight());
            g.drawImage(img, 0, 0, null);
            g.dispose();
            return buf;
        }
        return img;
    }
    
    @Override
    public int hashCode() {
        return 0x0 ^ this.patternType ^ ((this.xUID != null) ? this.xUID.hashCode() : 0) ^ ((this.paintProc != null) ? this.paintProc.hashCode() : 0) ^ ((this.bBox != null) ? this.bBox.hashCode() : 0) ^ Double.valueOf(this.xStep).hashCode() ^ Double.valueOf(this.yStep).hashCode() ^ this.paintType ^ this.tilingType ^ ((this.texture != null) ? this.texture.hashCode() : 0);
    }
    
    @Override
    public boolean equals(final Object pattern) {
        if (pattern == null) {
            return false;
        }
        if (!(pattern instanceof PSTilingPattern)) {
            return false;
        }
        if (this == pattern) {
            return true;
        }
        final PSTilingPattern patternObj = (PSTilingPattern)pattern;
        if (this.patternType != patternObj.patternType) {
            return false;
        }
        final TexturePaint patternTexture = patternObj.getTexturePaint();
        if ((patternTexture == null && this.texture != null) || (patternTexture != null && this.texture == null)) {
            return false;
        }
        if (patternTexture != null && this.texture != null) {
            final int width = this.texture.getImage().getWidth();
            final int height = this.texture.getImage().getHeight();
            final int widthPattern = patternTexture.getImage().getWidth();
            final int heightPattern = patternTexture.getImage().getHeight();
            if (width != widthPattern) {
                return false;
            }
            if (height != heightPattern) {
                return false;
            }
            final int[] rgbData = new int[width * height];
            final int[] rgbDataPattern = new int[widthPattern * heightPattern];
            this.texture.getImage().getRGB(0, 0, width, height, rgbData, 0, width);
            patternTexture.getImage().getRGB(0, 0, widthPattern, heightPattern, rgbDataPattern, 0, widthPattern);
            for (int i = 0; i < rgbData.length; ++i) {
                if (rgbData[i] != rgbDataPattern[i]) {
                    return false;
                }
            }
        }
        else if (!this.paintProc.toString().equals(patternObj.getPaintProc().toString())) {
            return false;
        }
        return this.xStep == patternObj.getXStep() && this.yStep == patternObj.getYStep() && this.paintType == patternObj.getPaintType() && this.tilingType == patternObj.getTilingType() && this.bBox.equals(patternObj.getBoundingBox()) && (this.xUID == null || patternObj.getXUID() == null || this.xUID.equals(patternObj.getXUID()));
    }
}
