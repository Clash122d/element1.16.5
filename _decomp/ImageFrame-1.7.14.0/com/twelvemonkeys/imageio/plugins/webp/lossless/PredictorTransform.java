// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import java.awt.image.WritableRaster;
import java.awt.image.Raster;

final class PredictorTransform implements Transform
{
    private final Raster data;
    private final byte bits;
    
    public PredictorTransform(final Raster data, final byte bits) {
        this.data = data;
        this.bits = bits;
    }
    
    @Override
    public void applyInverse(final WritableRaster writableRaster) {
        final int width = writableRaster.getWidth();
        final int height = writableRaster.getHeight();
        final byte[] array = new byte[4];
        writableRaster.getDataElements(0, 0, array);
        final byte[] array2 = array;
        final int n = 3;
        --array2[n];
        writableRaster.setDataElements(0, 0, array);
        final byte[] outData = new byte[4];
        final byte[] array3 = new byte[4];
        final byte[] outData2 = new byte[4];
        for (int i = 1; i < width; ++i) {
            writableRaster.getDataElements(i, 0, array);
            writableRaster.getDataElements(i - 1, 0, outData);
            addPixels(array, outData);
            writableRaster.setDataElements(i, 0, array);
        }
        for (int j = 1; j < height; ++j) {
            writableRaster.getDataElements(0, j, array);
            writableRaster.getDataElements(0, j - 1, outData);
            addPixels(array, outData);
            writableRaster.setDataElements(0, j, array);
        }
        for (int k = 1; k < height; ++k) {
            for (int l = 1; l < width; ++l) {
                final int sample = this.data.getSample(l >> this.bits, k >> this.bits, 1);
                writableRaster.getDataElements(l, k, array);
                final int x = l - 1;
                final int n2 = k - 1;
                final int n3 = (l == width - 1) ? 0 : (l + 1);
                final int n4 = (l == width - 1) ? k : n2;
                switch (sample) {
                    case 0: {
                        final byte[] array4 = array;
                        final int n5 = 3;
                        --array4[n5];
                        break;
                    }
                    case 1: {
                        writableRaster.getDataElements(x, k, outData);
                        addPixels(array, outData);
                        break;
                    }
                    case 2: {
                        writableRaster.getDataElements(l, n2, outData);
                        addPixels(array, outData);
                        break;
                    }
                    case 3: {
                        writableRaster.getDataElements(n3, n4, outData);
                        addPixels(array, outData);
                        break;
                    }
                    case 4: {
                        writableRaster.getDataElements(x, n2, outData);
                        addPixels(array, outData);
                        break;
                    }
                    case 5: {
                        writableRaster.getDataElements(x, k, outData);
                        writableRaster.getDataElements(n3, n4, array3);
                        average2(outData, array3);
                        writableRaster.getDataElements(l, n2, array3);
                        average2(outData, array3);
                        addPixels(array, outData);
                        break;
                    }
                    case 6: {
                        writableRaster.getDataElements(x, k, outData);
                        writableRaster.getDataElements(x, n2, array3);
                        average2(outData, array3);
                        addPixels(array, outData);
                        break;
                    }
                    case 7: {
                        writableRaster.getDataElements(x, k, outData);
                        writableRaster.getDataElements(l, n2, array3);
                        average2(outData, array3);
                        addPixels(array, outData);
                        break;
                    }
                    case 8: {
                        writableRaster.getDataElements(x, n2, outData);
                        writableRaster.getDataElements(l, n2, array3);
                        average2(outData, array3);
                        addPixels(array, outData);
                        break;
                    }
                    case 9: {
                        writableRaster.getDataElements(l, n2, outData);
                        writableRaster.getDataElements(n3, n4, array3);
                        average2(outData, array3);
                        addPixels(array, outData);
                        break;
                    }
                    case 10: {
                        writableRaster.getDataElements(x, k, outData);
                        writableRaster.getDataElements(x, n2, array3);
                        average2(outData, array3);
                        writableRaster.getDataElements(l, n2, array3);
                        writableRaster.getDataElements(n3, n4, outData2);
                        average2(array3, outData2);
                        average2(outData, array3);
                        addPixels(array, outData);
                        break;
                    }
                    case 11: {
                        writableRaster.getDataElements(x, k, outData);
                        writableRaster.getDataElements(l, n2, array3);
                        writableRaster.getDataElements(x, n2, outData2);
                        addPixels(array, select(outData, array3, outData2));
                        break;
                    }
                    case 12: {
                        writableRaster.getDataElements(x, k, outData);
                        writableRaster.getDataElements(l, n2, array3);
                        writableRaster.getDataElements(x, n2, outData2);
                        clampAddSubtractFull(outData, array3, outData2);
                        addPixels(array, outData);
                        break;
                    }
                    case 13: {
                        writableRaster.getDataElements(x, k, outData);
                        writableRaster.getDataElements(l, n2, array3);
                        average2(outData, array3);
                        writableRaster.getDataElements(x, n2, array3);
                        clampAddSubtractHalf(outData, array3);
                        addPixels(array, outData);
                        break;
                    }
                }
                writableRaster.setDataElements(l, k, array);
            }
        }
    }
    
    private static byte[] select(final byte[] array, final byte[] array2, final byte[] array3) {
        final int addSubtractFull = addSubtractFull(array[3], array2[3], array3[3]);
        final int addSubtractFull2 = addSubtractFull(array[0], array2[0], array3[0]);
        final int addSubtractFull3 = addSubtractFull(array[1], array2[1], array3[1]);
        final int addSubtractFull4 = addSubtractFull(array[2], array2[2], array3[2]);
        return (manhattanDistance(array, addSubtractFull, addSubtractFull2, addSubtractFull3, addSubtractFull4) < manhattanDistance(array2, addSubtractFull, addSubtractFull2, addSubtractFull3, addSubtractFull4)) ? array : array2;
    }
    
    private static int manhattanDistance(final byte[] array, final int n, final int n2, final int n3, final int n4) {
        return Math.abs(n - (array[3] & 0xFF)) + Math.abs(n2 - (array[0] & 0xFF)) + Math.abs(n3 - (array[1] & 0xFF)) + Math.abs(n4 - (array[2] & 0xFF));
    }
    
    private static void average2(final byte[] array, final byte[] array2) {
        array[0] = (byte)(((array[0] & 0xFF) + (array2[0] & 0xFF)) / 2);
        array[1] = (byte)(((array[1] & 0xFF) + (array2[1] & 0xFF)) / 2);
        array[2] = (byte)(((array[2] & 0xFF) + (array2[2] & 0xFF)) / 2);
        array[3] = (byte)(((array[3] & 0xFF) + (array2[3] & 0xFF)) / 2);
    }
    
    private static int clamp(final int a) {
        return Math.max(0, Math.min(a, 255));
    }
    
    private static void clampAddSubtractFull(final byte[] array, final byte[] array2, final byte[] array3) {
        array[0] = (byte)clamp(addSubtractFull(array[0], array2[0], array3[0]));
        array[1] = (byte)clamp(addSubtractFull(array[1], array2[1], array3[1]));
        array[2] = (byte)clamp(addSubtractFull(array[2], array2[2], array3[2]));
        array[3] = (byte)clamp(addSubtractFull(array[3], array2[3], array3[3]));
    }
    
    private static void clampAddSubtractHalf(final byte[] array, final byte[] array2) {
        array[0] = (byte)clamp(addSubtractHalf(array[0], array2[0]));
        array[1] = (byte)clamp(addSubtractHalf(array[1], array2[1]));
        array[2] = (byte)clamp(addSubtractHalf(array[2], array2[2]));
        array[3] = (byte)clamp(addSubtractHalf(array[3], array2[3]));
    }
    
    private static int addSubtractFull(final byte b, final byte b2, final byte b3) {
        return (b & 0xFF) + (b2 & 0xFF) - (b3 & 0xFF);
    }
    
    private static int addSubtractHalf(final byte b, final byte b2) {
        return (b & 0xFF) + ((b & 0xFF) - (b2 & 0xFF)) / 2;
    }
    
    private static void addPixels(final byte[] array, final byte[] array2) {
        final int n = 0;
        array[n] += array2[0];
        final int n2 = 1;
        array[n2] += array2[1];
        final int n3 = 2;
        array[n3] += array2[2];
        final int n4 = 3;
        array[n4] += array2[3];
    }
}
