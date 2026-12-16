// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Component;
import com.twelvemonkeys.lang.Validate;
import java.awt.image.BufferedImage;
import javax.swing.Icon;

public class BufferedImageIcon implements Icon
{
    private final BufferedImage image;
    private final int width;
    private final int height;
    private final boolean fast;
    
    public BufferedImageIcon(final BufferedImage bufferedImage) {
        this(bufferedImage, (bufferedImage != null) ? bufferedImage.getWidth() : 0, (bufferedImage != null) ? bufferedImage.getHeight() : 0);
    }
    
    public BufferedImageIcon(final BufferedImage bufferedImage, final int n, final int n2) {
        this(bufferedImage, n, n2, bufferedImage.getWidth() == n && bufferedImage.getHeight() == n2);
    }
    
    public BufferedImageIcon(final BufferedImage bufferedImage, final int i, final int j, final boolean fast) {
        this.image = Validate.notNull(bufferedImage, "image");
        this.width = Validate.isTrue(i > 0, i, "width must be positive: %d");
        this.height = Validate.isTrue(j > 0, j, "height must be positive: %d");
        this.fast = fast;
    }
    
    @Override
    public int getIconHeight() {
        return this.height;
    }
    
    @Override
    public int getIconWidth() {
        return this.width;
    }
    
    @Override
    public void paintIcon(final Component component, final Graphics graphics, final int n, final int n2) {
        if (this.fast || !(graphics instanceof Graphics2D)) {
            graphics.drawImage(this.image, n, n2, this.width, this.height, null);
        }
        else {
            final Graphics2D graphics2D = (Graphics2D)graphics;
            final AffineTransform translateInstance = AffineTransform.getTranslateInstance(n, n2);
            translateInstance.scale(this.width / (double)this.image.getWidth(), this.height / (double)this.image.getHeight());
            graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            graphics2D.drawImage(this.image, translateInstance, null);
        }
    }
}
