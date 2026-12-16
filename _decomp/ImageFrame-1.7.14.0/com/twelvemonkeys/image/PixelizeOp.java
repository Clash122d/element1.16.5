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
import java.awt.RenderingHints;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.image.ColorModel;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.awt.image.RasterOp;
import java.awt.image.BufferedImageOp;

public class PixelizeOp implements BufferedImageOp, RasterOp
{
    private final int pixelSizeX;
    private final int pixelSizeY;
    private Rectangle sourceRegion;
    
    public PixelizeOp(final int n) {
        this(n, n);
    }
    
    public PixelizeOp(final int pixelSizeX, final int pixelSizeY) {
        this.pixelSizeX = pixelSizeX;
        this.pixelSizeY = pixelSizeY;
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
        this.filterImpl(bufferedImage.getRaster(), bufferedImage3.getRaster());
        return bufferedImage3;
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
        final int n = (width2 + this.pixelSizeX - 1) / this.pixelSizeX;
        final int n2 = (height2 + this.pixelSizeY - 1) / this.pixelSizeY;
        final boolean b2 = width2 % n != 0;
        final boolean b3 = height2 % n2 != 0;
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
        for (int i = 0; i < n2; ++i) {
            int pixelSizeY;
            if (!b3 || i + 1 < n2) {
                pixelSizeY = this.pixelSizeY;
            }
            else {
                pixelSizeY = height2 - i * this.pixelSizeY;
            }
            for (int j = 0; j < n; ++j) {
                int pixelSizeX;
                if (!b2 || j + 1 < n) {
                    pixelSizeX = this.pixelSizeX;
                }
                else {
                    pixelSizeX = width2 - j * this.pixelSizeX;
                }
                final int n3 = pixelSizeX * pixelSizeY;
                final int n4 = n3 * numDataElements;
                dataElements = raster.getDataElements(j * this.pixelSizeX, i * this.pixelSizeY, pixelSizeX, pixelSizeY, dataElements);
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
                        for (int l = 0; l < n4; l += numDataElements) {
                            array[l] = (byte)clamp((int)n9);
                            if (numBands > 1) {
                                array[l + 1] = (byte)clamp((int)n6);
                                array[l + 2] = (byte)clamp((int)n7);
                                if (numBands > 3) {
                                    array[l + 3] = (byte)clamp((int)n8);
                                }
                            }
                        }
                        break;
                    }
                    case 3: {
                        final int[] array2 = (int[])dataElements;
                        for (int n10 = 0; n10 < n4; n10 += numDataElements) {
                            n5 += (array2[n10] & 0xFF000000) >> 24;
                            n6 += (array2[n10] & 0xFF0000) >> 16;
                            n7 += (array2[n10] & 0xFF00) >> 8;
                            n8 += (array2[n10] & 0xFF);
                        }
                        final double n11 = n5 / n3;
                        final double n12 = n6 / n3;
                        final double n13 = n7 / n3;
                        final double n14 = n8 / n3;
                        for (int n15 = 0; n15 < n4; n15 += numDataElements) {
                            array2[n15] = clamp((int)n11) << 24;
                            final int[] array3 = array2;
                            final int n16 = n15;
                            array3[n16] |= clamp((int)n12) << 16;
                            final int[] array4 = array2;
                            final int n17 = n15;
                            array4[n17] |= clamp((int)n13) << 8;
                            final int[] array5 = array2;
                            final int n18 = n15;
                            array5[n18] |= clamp((int)n14);
                        }
                        break;
                    }
                    case 1: {
                        if (bitMasks != null) {
                            final short[] array6 = (short[])dataElements;
                            for (int n19 = 0; n19 < n4; n19 += numDataElements) {
                                n5 += (array6[n19] & bitMasks[0]) >> bitOffsets[0];
                                if (bitMasks.length > 1) {
                                    n6 += (array6[n19] & bitMasks[1]) >> bitOffsets[1];
                                    n7 += (array6[n19] & bitMasks[2]) >> bitOffsets[2];
                                    if (bitMasks.length > 3) {
                                        n8 += (array6[n19] & bitMasks[3]) >> bitOffsets[3];
                                    }
                                }
                            }
                            final double n20 = n5 / n3;
                            final double n21 = n6 / n3;
                            final double n22 = n7 / n3;
                            final double n23 = n8 / n3;
                            for (int n24 = 0; n24 < n4; n24 += numDataElements) {
                                array6[n24] = (short)((int)n20 << bitOffsets[0] & bitMasks[0]);
                                if (bitMasks.length > 1) {
                                    final short[] array7 = array6;
                                    final int n25 = n24;
                                    array7[n25] |= (short)((int)n21 << bitOffsets[1] & bitMasks[1]);
                                    final short[] array8 = array6;
                                    final int n26 = n24;
                                    array8[n26] |= (short)((int)n22 << bitOffsets[2] & bitMasks[2]);
                                    if (bitMasks.length > 3) {
                                        final short[] array9 = array6;
                                        final int n27 = n24;
                                        array9[n27] |= (short)((int)n23 << bitOffsets[3] & bitMasks[3]);
                                    }
                                }
                            }
                            break;
                        }
                        throw new IllegalArgumentException("TransferType not supported: " + transferType);
                    }
                }
                writableChild.setDataElements(j * this.pixelSizeX, i * this.pixelSizeY, pixelSizeX, pixelSizeY, dataElements);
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
        return new BufferedImage(cm, ImageUtil.createCompatibleWritableRaster(bufferedImage, cm, bufferedImage.getWidth(), bufferedImage.getHeight()), cm.isAlphaPremultiplied(), null);
    }
    
    @Override
    public WritableRaster createCompatibleDestRaster(final Raster raster) {
        return raster.createCompatibleWritableRaster();
    }
    
    @Override
    public Rectangle2D getBounds2D(final Raster raster) {
        return new Rectangle(raster.getWidth(), raster.getHeight());
    }
    
    @Override
    public Rectangle2D getBounds2D(final BufferedImage bufferedImage) {
        return new Rectangle(bufferedImage.getWidth(), bufferedImage.getHeight());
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
        for (int i = 0; i < 10; ++i) {
            new ResampleOp(read.getWidth() / 10, read.getHeight() / 10, 9).filter(read, null);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final BufferedImage filter = new ResampleOp(read.getWidth() / 4, read.getHeight() / 4, 9).filter(read, null);
        System.out.println("time: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
        final JFrame frame = new JFrame("Test");
        frame.setDefaultCloseOperation(3);
        frame.setContentPane(new JScrollPane(new JLabel(new BufferedImageIcon(filter))));
        frame.pack();
        frame.setVisible(true);
    }
}
