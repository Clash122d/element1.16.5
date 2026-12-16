// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.convolution;

public class GaussianKernel extends Kernel
{
    public GaussianKernel(final int radius, final double sigma) {
        super(radius * 2 + 1, radius * 2 + 1, createKernel(radius, sigma));
    }
    
    private static float[] createKernel(final int radius, final double sigma) {
        final int diameter = radius * 2 + 1;
        final float[] data = new float[diameter * diameter];
        final double sigma2 = 2.0 * sigma * sigma;
        final double constant = 3.141592653589793 * sigma2;
        for (int y = -radius; y <= radius; ++y) {
            for (int x = -radius; x <= radius; ++x) {
                data[(y + radius) * diameter + x + radius] = (float)(Math.exp(-(x * x + y * y) / sigma2) / constant);
            }
        }
        return data;
    }
}
