// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import com.twelvemonkeys.lang.Validate;
import java.awt.image.SampleModel;
import java.awt.Point;
import java.awt.image.DataBuffer;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.DataBufferInt;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;

public final class RasterUtils
{
    private RasterUtils() {
    }
    
    public static Raster asByteRaster(final Raster raster) {
        return asByteRaster0(raster);
    }
    
    public static WritableRaster asByteRaster(final WritableRaster writableRaster) {
        return (WritableRaster)asByteRaster0(writableRaster);
    }
    
    private static Raster asByteRaster0(final Raster raster) {
        switch (raster.getTransferType()) {
            case 0: {
                return raster;
            }
            case 3: {
                final SampleModel sampleModel = raster.getSampleModel();
                if (!(sampleModel instanceof SinglePixelPackedSampleModel)) {
                    throw new IllegalArgumentException(String.format("Requires SinglePixelPackedSampleModel, %s not supported", ((SinglePixelPackedSampleModel)sampleModel).getClass().getSimpleName()));
                }
                final DataBufferInt dataBufferInt = (DataBufferInt)raster.getDataBuffer();
                final int width = raster.getWidth();
                return new WritableRaster(new PixelInterleavedSampleModel(0, width, raster.getHeight(), 4, width * 4, createBandOffsets((SinglePixelPackedSampleModel)sampleModel)), new DataBuffer(0, dataBufferInt.getSize() * 4) {
                    final int[] MASKS = { -256, -65281, -16711681, 16777215 };
                    
                    @Override
                    public int getElem(final int n, final int n2) {
                        return dataBufferInt.getElem(n2 / 4) >>> n2 % 4 * 8 & 0xFF;
                    }
                    
                    @Override
                    public void setElem(final int n, final int n2, final int n3) {
                        final int n4 = n2 / 4;
                        final int n5 = n2 % 4;
                        dataBufferInt.setElem(n4, (dataBufferInt.getElem(n4) & this.MASKS[n5]) | (n3 & 0xFF) << n5 * 8);
                    }
                }, new Point()) {};
            }
            default: {
                throw new IllegalArgumentException(String.format("Raster type %d not supported", raster.getTransferType()));
            }
        }
    }
    
    private static int[] createBandOffsets(final SinglePixelPackedSampleModel singlePixelPackedSampleModel) {
        Validate.notNull(singlePixelPackedSampleModel, "sampleModel");
        final int[] bitMasks = singlePixelPackedSampleModel.getBitMasks();
        final int[] array = new int[bitMasks.length];
        for (int i = 0; i < bitMasks.length; ++i) {
            int n = bitMasks[i];
            int n2 = 0;
            if (n != 0) {
                while ((n & 0xFF) == 0x0) {
                    n >>>= 8;
                    ++n2;
                }
            }
            array[i] = n2;
        }
        return array;
    }
}
