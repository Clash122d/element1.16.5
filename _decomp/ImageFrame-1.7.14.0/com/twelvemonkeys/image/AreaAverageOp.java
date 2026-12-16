// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.io.IOException;
import java.awt.Container;
import java.awt.Component;
import javax.swing.JScrollPane;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.imageio.ImageIO;
import java.io.File;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.Hashtable;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.WritableRaster;
import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.Raster;
import java.awt.image.ColorModel;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.awt.image.RasterOp;
import java.awt.image.BufferedImageOp;

public class AreaAverageOp implements BufferedImageOp, RasterOp
{
    private final int width;
    private final int height;
    private Rectangle sourceRegion;
    
    public AreaAverageOp(final int width, final int height) {
        this.width = width;
        this.height = height;
    }
    
    public Rectangle getSourceRegion() {
        if (this.sourceRegion == null) {
            return null;
        }
        return new Rectangle(this.sourceRegion);
    }
    
    public void setSourceRegion(final Rectangle rectangle) {
        if (rectangle == null) {
            this.sourceRegion = null;
        }
        else if (this.sourceRegion == null) {
            this.sourceRegion = new Rectangle(rectangle);
        }
        else {
            this.sourceRegion.setBounds(rectangle);
        }
    }
    
    @Override
    public BufferedImage filter(final BufferedImage bufferedImage, final BufferedImage bufferedImage2) {
        final BufferedImage bufferedImage3 = (bufferedImage2 != null) ? bufferedImage2 : this.createCompatibleDestImage(bufferedImage, null);
        final long currentTimeMillis = System.currentTimeMillis();
        this.filterImpl(bufferedImage.getRaster(), bufferedImage3.getRaster());
        System.out.println("time: " + (System.currentTimeMillis() - currentTimeMillis));
        return bufferedImage3;
    }
    
    private void resample(final BufferedImage bufferedImage, final BufferedImage bufferedImage2, final AffineTransform affineTransform) {
        final Graphics2D graphics = bufferedImage2.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        try {
            graphics.drawImage(bufferedImage, affineTransform, null);
        }
        finally {
            graphics.dispose();
        }
    }
    
    @Override
    public WritableRaster filter(final Raster raster, final WritableRaster writableRaster) {
        return this.filterImpl(raster, (writableRaster != null) ? writableRaster : this.createCompatibleDestRaster(raster));
    }
    
    private WritableRaster filterImpl(Raster raster, WritableRaster writableChild) {
        if (this.sourceRegion != null) {
            final int x = this.sourceRegion.x;
            final int y = this.sourceRegion.y;
            final int width = this.sourceRegion.width;
            final int height = this.sourceRegion.height;
            final boolean b = raster == writableChild;
            writableChild = writableChild.createWritableChild(x, y, width, height, 0, 0, null);
            raster = (b ? writableChild : raster.createChild(x, y, width, height, 0, 0, null));
        }
        final int width2 = raster.getWidth();
        final int height2 = raster.getHeight();
        final int n = (width2 + this.width - 1) / this.width;
        final int n2 = (height2 + this.height - 1) / this.height;
        final boolean b2 = width2 % this.width != 0;
        final boolean b3 = height2 % this.height != 0;
        final int numDataElements = raster.getNumDataElements();
        final int numBands = raster.getNumBands();
        final int transferType = raster.getTransferType();
        Object dataElements = null;
        int[] bitMasks = null;
        int[] bitOffsets = null;
        if (raster.getTransferType() == 1) {
            if (raster.getSampleModel() instanceof SinglePixelPackedSampleModel) {
                final SinglePixelPackedSampleModel singlePixelPackedSampleModel = (SinglePixelPackedSampleModel)raster.getSampleModel();
                bitMasks = singlePixelPackedSampleModel.getBitMasks();
                bitOffsets = singlePixelPackedSampleModel.getBitOffsets();
            }
            else {
                bitMasks = new int[] { 65535 };
                bitOffsets = new int[] { 0 };
            }
        }
        for (int i = 0; i < this.height; ++i) {
            int h;
            if (!b3 || i < this.height) {
                h = n2;
            }
            else {
                h = height2 - i * n2;
            }
            for (int j = 0; j < this.width; ++j) {
                int w;
                if (!b2 || j < this.width) {
                    w = n;
                }
                else {
                    w = width2 - j * n;
                }
                final int n3 = w * h;
                final int n4 = n3 * numDataElements;
                try {
                    dataElements = raster.getDataElements(j * n, i * n2, w, h, dataElements);
                }
                catch (final IndexOutOfBoundsException ex) {
                    continue;
                }
                double n5 = 0.0;
                double n6 = 0.0;
                double n7 = 0.0;
                double n8 = 0.0;
                switch (transferType) {
                    case 0: {
                        final byte[] array = (byte[])dataElements;
                        for (int k = 0; k < n4; k += numDataElements) {
                            n5 += (array[k] & 0xFF);
                            if (numBands > 1) {
                                n6 += (array[k + 1] & 0xFF);
                                n7 += (array[k + 2] & 0xFF);
                                if (numBands > 3) {
                                    n8 += (array[k + 3] & 0xFF);
                                }
                            }
                        }
                        final double n9 = n5 / n3;
                        if (numBands > 1) {
                            n6 /= n3;
                            n7 /= n3;
                            if (numBands > 3) {
                                n8 /= n3;
                            }
                        }
                        array[0] = (byte)clamp((int)n9);
                        if (numBands <= 1) {
                            break;
                        }
                        array[1] = (byte)clamp((int)n6);
                        array[2] = (byte)clamp((int)n7);
                        if (numBands > 3) {
                            array[3] = (byte)clamp((int)n8);
                            break;
                        }
                        break;
                    }
                    case 3: {
                        final int[] array2 = (int[])dataElements;
                        for (int l = 0; l < n4; l += numDataElements) {
                            n5 += (array2[l] & 0xFF000000) >> 24;
                            n6 += (array2[l] & 0xFF0000) >> 16;
                            n7 += (array2[l] & 0xFF00) >> 8;
                            n8 += (array2[l] & 0xFF);
                        }
                        final double n10 = n5 / n3;
                        final double n11 = n6 / n3;
                        final double n12 = n7 / n3;
                        final double n13 = n8 / n3;
                        array2[0] = clamp((int)n10) << 24;
                        final int[] array3 = array2;
                        final int n14 = 0;
                        array3[n14] |= clamp((int)n11) << 16;
                        final int[] array4 = array2;
                        final int n15 = 0;
                        array4[n15] |= clamp((int)n12) << 8;
                        final int[] array5 = array2;
                        final int n16 = 0;
                        array5[n16] |= clamp((int)n13);
                        break;
                    }
                    case 1: {
                        if (bitMasks == null) {
                            throw new IllegalArgumentException("TransferType not supported: " + transferType);
                        }
                        final short[] array6 = (short[])dataElements;
                        for (int n17 = 0; n17 < n4; n17 += numDataElements) {
                            n5 += (array6[n17] & bitMasks[0]) >> bitOffsets[0];
                            if (bitMasks.length > 1) {
                                n6 += (array6[n17] & bitMasks[1]) >> bitOffsets[1];
                                n7 += (array6[n17] & bitMasks[2]) >> bitOffsets[2];
                                if (bitMasks.length > 3) {
                                    n8 += (array6[n17] & bitMasks[3]) >> bitOffsets[3];
                                }
                            }
                        }
                        final double n18 = n5 / n3;
                        final double n19 = n6 / n3;
                        final double n20 = n7 / n3;
                        final double n21 = n8 / n3;
                        array6[0] = (short)((int)n18 << bitOffsets[0] & bitMasks[0]);
                        if (bitMasks.length <= 1) {
                            break;
                        }
                        final short[] array7 = array6;
                        final int n22 = 0;
                        array7[n22] |= (short)((int)n19 << bitOffsets[1] & bitMasks[1]);
                        final short[] array8 = array6;
                        final int n23 = 0;
                        array8[n23] |= (short)((int)n20 << bitOffsets[2] & bitMasks[2]);
                        if (bitMasks.length > 3) {
                            final short[] array9 = array6;
                            final int n24 = 0;
                            array9[n24] |= (short)((int)n21 << bitOffsets[3] & bitMasks[3]);
                            break;
                        }
                        break;
                    }
                }
                writableChild.setDataElements(j, i, 1, 1, dataElements);
            }
        }
        return writableChild;
    }
    
    private static int clamp(final int n) {
        return (n > 255) ? 255 : n;
    }
    
    @Override
    public RenderingHints getRenderingHints() {
        return null;
    }
    
    @Override
    public BufferedImage createCompatibleDestImage(final BufferedImage bufferedImage, final ColorModel colorModel) {
        final ColorModel cm = (colorModel != null) ? colorModel : bufferedImage.getColorModel();
        return new BufferedImage(cm, ImageUtil.createCompatibleWritableRaster(bufferedImage, cm, this.width, this.height), cm.isAlphaPremultiplied(), null);
    }
    
    @Override
    public WritableRaster createCompatibleDestRaster(final Raster raster) {
        return raster.createCompatibleWritableRaster(this.width, this.height);
    }
    
    @Override
    public Rectangle2D getBounds2D(final Raster raster) {
        return new Rectangle(this.width, this.height);
    }
    
    @Override
    public Rectangle2D getBounds2D(final BufferedImage bufferedImage) {
        return new Rectangle(this.width, this.height);
    }
    
    @Override
    public Point2D getPoint2D(final Point2D location, Point2D point2D) {
        if (point2D == null) {
            if (location instanceof Point2D.Double) {
                point2D = new Point2D.Double();
            }
            else {
                point2D = new Point2D.Float();
            }
        }
        point2D.setLocation(location);
        return point2D;
    }
    
    public static void main(final String[] array) throws IOException {
        final BufferedImage read = ImageIO.read(new File("2006-Lamborghini-Gallardo-Spyder-Y-T-1600x1200.png"));
        for (int i = 0; i < 100; ++i) {}
        final long currentTimeMillis = System.currentTimeMillis();
        final BufferedImage filter = new AreaAverageOp(500, 600).filter(read, null);
        System.out.println("time: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
        final JFrame frame = new JFrame("Test");
        frame.setDefaultCloseOperation(3);
        frame.setContentPane(new JScrollPane(new JLabel(new BufferedImageIcon(filter))));
        frame.pack();
        frame.setVisible(true);
    }
}
