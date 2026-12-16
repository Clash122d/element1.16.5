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
import java.awt.image.RasterOp;
import java.awt.image.BufferedImageOp;

public class CopyDither implements BufferedImageOp, RasterOp
{
    protected IndexColorModel indexColorModel;
    
    public CopyDither(final IndexColorModel indexColorModel) {
        this.indexColorModel = null;
        this.indexColorModel = indexColorModel;
    }
    
    public CopyDither() {
        this.indexColorModel = null;
    }
    
    @Override
    public final BufferedImage createCompatibleDestImage(final BufferedImage bufferedImage, final ColorModel colorModel) {
        if (colorModel == null) {
            return new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), 13, this.indexColorModel);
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
        return (this.indexColorModel != null) ? this.indexColorModel : IndexImage.getIndexColorModel(bufferedImage, 256, 131584);
    }
    
    private IndexColorModel getICM(final Raster raster) {
        return (this.indexColorModel != null) ? this.indexColorModel : this.createIndexColorModel(raster);
    }
    
    private IndexColorModel createIndexColorModel(final Raster data) {
        final BufferedImage bufferedImage = new BufferedImage(data.getWidth(), data.getHeight(), 2);
        bufferedImage.setData(data);
        return IndexImage.getIndexColorModel(bufferedImage, 256, 131584);
    }
    
    public final WritableRaster filter(final Raster raster, WritableRaster compatibleDestRaster, final IndexColorModel indexColorModel) {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        if (compatibleDestRaster == null) {
            compatibleDestRaster = this.createCompatibleDestRaster(raster, indexColorModel);
        }
        final int[] iArray = new int[4];
        Object dataElements = null;
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                raster.getPixel(j, i, iArray);
                dataElements = indexColorModel.getDataElements(toIntARGB(iArray), dataElements);
                compatibleDestRaster.setDataElements(j, i, dataElements);
            }
        }
        return compatibleDestRaster;
    }
}
