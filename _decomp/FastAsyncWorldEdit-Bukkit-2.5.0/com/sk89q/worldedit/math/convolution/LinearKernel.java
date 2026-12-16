// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.convolution;

import java.util.Arrays;

public class LinearKernel extends Kernel
{
    public LinearKernel(final int radius) {
        super(radius * 2 + 1, radius * 2 + 1, createKernel(radius));
    }
    
    private static float[] createKernel(final int radius) {
        final int diameter = radius * 2 + 1;
        final float[] data = new float[diameter * diameter];
        Arrays.fill(data, 1.0f / data.length);
        return data;
    }
}
