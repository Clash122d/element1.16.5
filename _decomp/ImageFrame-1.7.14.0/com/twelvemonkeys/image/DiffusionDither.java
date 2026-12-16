// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.image.ColorModel;
import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.util.Random;
import java.awt.image.RasterOp;
import java.awt.image.BufferedImageOp;

public class DiffusionDither implements BufferedImageOp, RasterOp
{
    private static final int FS_SCALE = 256;
    private static final Random RANDOM;
    protected final IndexColorModel indexColorModel;
    private boolean alternateScans;
    
    public DiffusionDither(final IndexColorModel indexColorModel) {
        this.alternateScans = true;
        this.indexColorModel = indexColorModel;
    }
    
    public DiffusionDither() {
        this(null);
    }
    
    public void setAlternateScans(final boolean alternateScans) {
        this.alternateScans = alternateScans;
    }
    
    @Override
    public final BufferedImage createCompatibleDestImage(final BufferedImage bufferedImage, final ColorModel colorModel) {
        if (colorModel == null) {
            return new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), 13, this.getICM(bufferedImage));
        }
        if (colorModel instanceof IndexColorModel) {
            return new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), 13, (IndexColorModel)colorModel);
        }
        throw new ImageFilterException("Only IndexColorModel allowed.");
    }
    
    @Override
    public final WritableRaster createCompatibleDestRaster(final Raster raster) {
        return this.createCompatibleDestRaster(raster, this.getICM(raster));
    }
    
    public final WritableRaster createCompatibleDestRaster(final Raster raster, final IndexColorModel indexColorModel) {
        return indexColorModel.createCompatibleWritableRaster(raster.getWidth(), raster.getHeight());
    }
    
    @Override
    public final Rectangle2D getBounds2D(final BufferedImage bufferedImage) {
        return this.getBounds2D(bufferedImage.getRaster());
    }
    
    @Override
    public final Rectangle2D getBounds2D(final Raster raster) {
        return raster.getBounds();
    }
    
    @Override
    public final Point2D getPoint2D(final Point2D point2D, Point2D point2D2) {
        if (point2D2 == null) {
            point2D2 = new Point2D.Float();
        }
        point2D2.setLocation(point2D.getX(), point2D.getY());
        return point2D2;
    }
    
    @Override
    public final RenderingHints getRenderingHints() {
        return null;
    }
    
    private static int[] toRGBArray(final int n, final int[] array) {
        array[0] = (n & 0xFF0000) >> 16;
        array[1] = (n & 0xFF00) >> 8;
        array[2] = (n & 0xFF);
        return array;
    }
    
    private static int toIntARGB(final int[] array) {
        return 0xFF000000 | array[0] << 16 | array[1] << 8 | array[2];
    }
    
    @Override
    public final BufferedImage filter(final BufferedImage bufferedImage, BufferedImage compatibleDestImage) {
        if (compatibleDestImage == null) {
            compatibleDestImage = this.createCompatibleDestImage(bufferedImage, this.getICM(bufferedImage));
        }
        else if (!(compatibleDestImage.getColorModel() instanceof IndexColorModel)) {
            throw new ImageFilterException("Only IndexColorModel allowed.");
        }
        this.filter(bufferedImage.getRaster(), compatibleDestImage.getRaster(), (IndexColorModel)compatibleDestImage.getColorModel());
        return compatibleDestImage;
    }
    
    @Override
    public final WritableRaster filter(final Raster raster, final WritableRaster writableRaster) {
        return this.filter(raster, writableRaster, this.getICM(raster));
    }
    
    private IndexColorModel getICM(final BufferedImage bufferedImage) {
        return (this.indexColorModel != null) ? this.indexColorModel : IndexImage.getIndexColorModel(bufferedImage, 256, 131072);
    }
    
    private IndexColorModel getICM(final Raster raster) {
        return (this.indexColorModel != null) ? this.indexColorModel : this.createIndexColorModel(raster);
    }
    
    private IndexColorModel createIndexColorModel(final Raster data) {
        final BufferedImage bufferedImage = new BufferedImage(data.getWidth(), data.getHeight(), 2);
        bufferedImage.setData(data);
        return IndexImage.getIndexColorModel(bufferedImage, 256, 131072);
    }
    
    public final WritableRaster filter(final Raster raster, WritableRaster compatibleDestRaster, final IndexColorModel indexColorModel) {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        if (compatibleDestRaster == null) {
            compatibleDestRaster = this.createCompatibleDestRaster(raster, indexColorModel);
        }
        int[][] array = new int[width + 2][3];
        int[][] array2 = new int[width + 2][3];
        for (int i = 0; i < width + 2; ++i) {
            array[i][0] = DiffusionDither.RANDOM.nextInt(512) - 256;
            array[i][1] = DiffusionDither.RANDOM.nextInt(512) - 256;
            array[i][2] = DiffusionDither.RANDOM.nextInt(512) - 256;
        }
        final int[] array3 = new int[3];
        final int[] iArray = new int[4];
        final int[] iArray2 = new int[4];
        Object dataElements = null;
        boolean b = true;
        for (int j = 0; j < height; ++j) {
            int length = array2.length;
            while (--length >= 0) {
                array2[length][0] = 0;
                array2[length][1] = 0;
                array2[length][2] = 0;
            }
            int x;
            int n;
            if (b) {
                x = 0;
                n = width;
            }
            else {
                x = width - 1;
                n = -1;
            }
            while (true) {
                raster.getPixel(x, j, iArray);
                for (int k = 0; k < 3; ++k) {
                    iArray[k] = (iArray[k] << 4) + array[x + 1][k] + 8 >> 4;
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                    else if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                }
                dataElements = indexColorModel.getDataElements(toIntARGB(iArray), dataElements);
                compatibleDestRaster.setDataElements(x, j, dataElements);
                compatibleDestRaster.getPixel(x, j, iArray2);
                toRGBArray(indexColorModel.getRGB(iArray2[0]), iArray2);
                array3[0] = iArray[0] - iArray2[0];
                array3[1] = iArray[1] - iArray2[1];
                array3[2] = iArray[2] - iArray2[2];
                if (b) {
                    final int[] array4 = array[x + 2];
                    final int n2 = 0;
                    array4[n2] += array3[0] * 7;
                    final int[] array5 = array[x + 2];
                    final int n3 = 1;
                    array5[n3] += array3[1] * 7;
                    final int[] array6 = array[x + 2];
                    final int n4 = 2;
                    array6[n4] += array3[2] * 7;
                    final int[] array7 = array2[x];
                    final int n5 = 0;
                    array7[n5] += array3[0] * 3;
                    final int[] array8 = array2[x];
                    final int n6 = 1;
                    array8[n6] += array3[1] * 3;
                    final int[] array9 = array2[x];
                    final int n7 = 2;
                    array9[n7] += array3[2] * 3;
                    final int[] array10 = array2[x + 1];
                    final int n8 = 0;
                    array10[n8] += array3[0] * 5;
                    final int[] array11 = array2[x + 1];
                    final int n9 = 1;
                    array11[n9] += array3[1] * 5;
                    final int[] array12 = array2[x + 1];
                    final int n10 = 2;
                    array12[n10] += array3[2] * 5;
                    final int[] array13 = array2[x + 2];
                    final int n11 = 0;
                    array13[n11] += array3[0];
                    final int[] array14 = array2[x + 2];
                    final int n12 = 1;
                    array14[n12] += array3[1];
                    final int[] array15 = array2[x + 2];
                    final int n13 = 2;
                    array15[n13] += array3[2];
                    if (++x >= n) {
                        break;
                    }
                    continue;
                }
                else {
                    final int[] array16 = array[x];
                    final int n14 = 0;
                    array16[n14] += array3[0] * 7;
                    final int[] array17 = array[x];
                    final int n15 = 1;
                    array17[n15] += array3[1] * 7;
                    final int[] array18 = array[x];
                    final int n16 = 2;
                    array18[n16] += array3[2] * 7;
                    final int[] array19 = array2[x + 2];
                    final int n17 = 0;
                    array19[n17] += array3[0] * 3;
                    final int[] array20 = array2[x + 2];
                    final int n18 = 1;
                    array20[n18] += array3[1] * 3;
                    final int[] array21 = array2[x + 2];
                    final int n19 = 2;
                    array21[n19] += array3[2] * 3;
                    final int[] array22 = array2[x + 1];
                    final int n20 = 0;
                    array22[n20] += array3[0] * 5;
                    final int[] array23 = array2[x + 1];
                    final int n21 = 1;
                    array23[n21] += array3[1] * 5;
                    final int[] array24 = array2[x + 1];
                    final int n22 = 2;
                    array24[n22] += array3[2] * 5;
                    final int[] array25 = array2[x];
                    final int n23 = 0;
                    array25[n23] += array3[0];
                    final int[] array26 = array2[x];
                    final int n24 = 1;
                    array26[n24] += array3[1];
                    final int[] array27 = array2[x];
                    final int n25 = 2;
                    array27[n25] += array3[2];
                    if (--x <= n) {
                        break;
                    }
                    continue;
                }
            }
            final int[][] array28 = array;
            array = array2;
            array2 = array28;
            if (this.alternateScans) {
                b = !b;
            }
        }
        return compatibleDestRaster;
    }
    
    static {
        RANDOM = new Random();
    }
}
