// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.convolution;

import com.google.common.base.Preconditions;

public class HeightMapFilter
{
    private Kernel kernel;
    
    public HeightMapFilter(final Kernel kernel) {
        Preconditions.checkNotNull((Object)kernel);
        this.kernel = kernel;
    }
    
    public HeightMapFilter(final int kernelWidth, final int kernelHeight, final float[] kernelData) {
        Preconditions.checkNotNull((Object)kernelData);
        this.kernel = new Kernel(kernelWidth, kernelHeight, kernelData);
    }
    
    public Kernel getKernel() {
        return this.kernel;
    }
    
    public void setKernel(final Kernel kernel) {
        Preconditions.checkNotNull((Object)kernel);
        this.kernel = kernel;
    }
    
    public int[] filter(final int[] inData, final int width, final int height) {
        return this.filter(inData, width, height, 0.5f);
    }
    
    public int[] filter(final int[] inData, final int width, final int height, final float offset) {
        Preconditions.checkNotNull((Object)inData);
        final float[] inDataFloat = new float[inData.length];
        for (int i = 0; i < inData.length; ++i) {
            inDataFloat[i] = (float)inData[i];
        }
        int index = 0;
        final float[] matrix = this.kernel.getKernelData(null);
        final int[] outData = new int[inData.length];
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                outData[index++] = (int)Math.floor(this.calculateHeight(inDataFloat, width, height, offset, matrix, x, y));
            }
        }
        return outData;
    }
    
    public float[] filter(final float[] inData, final int width, final int height, final float offset) {
        Preconditions.checkNotNull((Object)inData);
        int index = 0;
        final float[] matrix = this.kernel.getKernelData(null);
        final float[] outData = new float[inData.length];
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                outData[index++] = this.calculateHeight(inData, width, height, offset, matrix, x, y);
            }
        }
        return outData;
    }
    
    private float calculateHeight(final float[] inData, final int width, final int height, final float offset, final float[] matrix, final int x, final int y) {
        final int kh = this.kernel.getHeight();
        final int kw = this.kernel.getWidth();
        final int kox = this.kernel.getXOrigin();
        final int koy = this.kernel.getYOrigin();
        float z = 0.0f;
        for (int ky = 0; ky < kh; ++ky) {
            int offsetY = y + ky - koy;
            if (offsetY < 0 || offsetY >= height) {
                offsetY = y;
            }
            offsetY *= width;
            final int matrixOffset = ky * kw;
            for (int kx = 0; kx < kw; ++kx) {
                final float f = matrix[matrixOffset + kx];
                if (f != 0.0f) {
                    int offsetX = x + kx - kox;
                    if (offsetX < 0 || offsetX >= width) {
                        offsetX = x;
                    }
                    z += f * inData[offsetY + offsetX];
                }
            }
        }
        return z + offset;
    }
}
