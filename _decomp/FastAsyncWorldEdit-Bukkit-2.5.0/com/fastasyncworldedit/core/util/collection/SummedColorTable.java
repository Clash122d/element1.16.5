// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import com.fastasyncworldedit.core.util.MathMan;
import java.awt.image.DataBufferInt;
import java.awt.image.BufferedImage;

public class SummedColorTable
{
    private final long[] reds;
    private final long[] greens;
    private final long[] blues;
    private final long[] alpha;
    private final int[] hasAlpha;
    private final int length;
    private final int width;
    private final float[] areaInverses;
    private final float[] alphaInverse;
    
    public SummedColorTable(final BufferedImage image, final boolean calculateAlpha) {
        final int[] raw = ((DataBufferInt)image.getRaster().getDataBuffer()).getData();
        this.width = image.getWidth();
        this.length = image.getHeight();
        this.reds = new long[raw.length];
        this.greens = new long[raw.length];
        this.blues = new long[raw.length];
        this.hasAlpha = new int[raw.length];
        this.alpha = (long[])(calculateAlpha ? new long[raw.length] : null);
        this.alphaInverse = (float[])(calculateAlpha ? new float[256] : null);
        this.areaInverses = new float[1048576];
        for (int i = 0; i < this.areaInverses.length; ++i) {
            this.areaInverses[i] = 1.0f / (i + 1);
        }
        int index = 0;
        if (calculateAlpha) {
            for (int j = 0; j < this.length; ++j) {
                for (int k = 0; k < this.width; ++k, ++index) {
                    final int color = raw[index];
                    final int alpha = color >> 24 & 0xFF;
                    int blue = 0;
                    int red = 0;
                    int green = 0;
                    switch (alpha) {
                        case 0: {
                            green = (red = (blue = 0));
                            break;
                        }
                        case 255: {
                            red = (color >> 16 & 0xFF);
                            green = (color >> 8 & 0xFF);
                            blue = (color >> 0 & 0xFF);
                            break;
                        }
                        default: {
                            red = (color >> 16 & 0xFF) * alpha >> 8;
                            green = (color >> 8 & 0xFF) * alpha >> 8;
                            blue = (color >> 0 & 0xFF) * alpha >> 8;
                            break;
                        }
                    }
                    this.reds[index] = this.getVal(j, k, index, red, this.reds);
                    this.greens[index] = this.getVal(j, k, index, green, this.greens);
                    this.blues[index] = this.getVal(j, k, index, blue, this.blues);
                    this.alpha[index] = this.getVal(j, k, index, alpha, this.alpha);
                    this.hasAlpha[index] = this.getVal(j, k, index, (alpha > 0) ? 1 : 0, this.hasAlpha);
                }
            }
            for (int j = 1; j < this.alphaInverse.length; ++j) {
                this.alphaInverse[j] = 256.0f / j;
            }
        }
        else {
            for (int j = 0; j < this.length; ++j) {
                for (int k = 0; k < this.width; ++k, ++index) {
                    final int color = raw[index];
                    int alpha2;
                    int red2;
                    int green2;
                    int blue2;
                    if (color >> 24 != 0) {
                        alpha2 = 1;
                        red2 = (color >> 16 & 0xFF);
                        green2 = (color >> 8 & 0xFF);
                        blue2 = (color >> 0 & 0xFF);
                    }
                    else {
                        red2 = (alpha2 = (green2 = (blue2 = 0)));
                    }
                    this.reds[index] = this.getVal(j, k, index, red2, this.reds);
                    this.greens[index] = this.getVal(j, k, index, green2, this.greens);
                    this.blues[index] = this.getVal(j, k, index, blue2, this.blues);
                    this.hasAlpha[index] = this.getVal(j, k, index, alpha2, this.hasAlpha);
                }
            }
        }
    }
    
    public int averageRGB(final int x1, final int z1, final int x2, final int z2) {
        final int minX = Math.max(0, x1);
        final int minZ = Math.max(0, z1);
        final int maxX = Math.min(this.width - 1, x2);
        final int maxZ = Math.min(this.length - 1, z2);
        final int XZ = maxZ * this.width + maxX;
        long totRed = this.reds[XZ];
        long totGreen = this.greens[XZ];
        long totBlue = this.blues[XZ];
        int area = this.hasAlpha[XZ];
        if (minX > 0) {
            final int pos = maxZ * this.width + minX - 1;
            totRed -= this.reds[pos];
            totGreen -= this.greens[pos];
            totBlue -= this.blues[pos];
            area -= this.hasAlpha[pos];
        }
        if (minZ > 0) {
            final int pos = minZ * this.width - this.width + maxX;
            totRed -= this.reds[pos];
            totGreen -= this.greens[pos];
            totBlue -= this.blues[pos];
            area -= this.hasAlpha[pos];
        }
        if (minZ > 0 && minX > 0) {
            final int pos = minZ * this.width - this.width + minX - 1;
            totRed += this.reds[pos];
            totGreen += this.greens[pos];
            totBlue += this.blues[pos];
            area += this.hasAlpha[pos];
        }
        if (area == 0) {
            return 0;
        }
        final float factor = this.areaInverses[area - 1];
        return -16777216 + ((int)(totRed * factor) << 16) + ((int)(totGreen * factor) << 8) + ((int)(totBlue * factor) << 0);
    }
    
    public int averageRGBA(final int x1, final int z1, final int x2, final int z2) {
        final int minX = Math.max(0, x1);
        final int minZ = Math.max(0, z1);
        final int maxX = Math.min(this.width - 1, x2);
        final int maxZ = Math.min(this.length - 1, z2);
        final int XZ = maxZ * this.width + maxX;
        long totRed = this.reds[XZ];
        long totGreen = this.greens[XZ];
        long totBlue = this.blues[XZ];
        long totAlpha = this.alpha[XZ];
        int area = this.hasAlpha[XZ];
        if (minX > 0) {
            final int pos = maxZ * this.width + minX - 1;
            totRed -= this.reds[pos];
            totGreen -= this.greens[pos];
            totBlue -= this.blues[pos];
            totAlpha -= this.alpha[pos];
            area -= this.hasAlpha[pos];
        }
        if (minZ > 0) {
            final int pos = minZ * this.width - this.width + maxX;
            totRed -= this.reds[pos];
            totGreen -= this.greens[pos];
            totBlue -= this.blues[pos];
            totAlpha -= this.alpha[pos];
            area -= this.hasAlpha[pos];
        }
        if (minZ > 0 && minX > 0) {
            final int pos = minZ * this.width - this.width + minX - 1;
            totRed += this.reds[pos];
            totGreen += this.greens[pos];
            totBlue += this.blues[pos];
            totAlpha += this.alpha[pos];
            area += this.hasAlpha[pos];
        }
        if (totAlpha == 0L) {
            return 0;
        }
        float factor = this.areaInverses[area - 1];
        final float alpha = totAlpha * factor;
        factor = factor * 256.0f / alpha;
        return (MathMan.clamp((int)alpha, 0, 255) << 24) + ((int)(totRed * factor) << 16) + ((int)(totGreen * factor) << 8) + ((int)(totBlue * factor) << 0);
    }
    
    private long getVal(final int row, final int col, final int index, final long curr, final long[] summed) {
        if (index == 0) {
            return curr;
        }
        if (row == 0 && col != 0) {
            final long leftSum = summed[index - 1];
            return curr + leftSum;
        }
        if (row != 0 && col == 0) {
            final long topSum = summed[index - this.width];
            return curr + topSum;
        }
        final long leftSum = summed[index - 1];
        final long topSum = summed[index - this.width];
        final long topLeftSum = summed[index - this.width - 1];
        return curr + leftSum + topSum - topLeftSum;
    }
    
    private int getVal(final int row, final int col, final int index, final int curr, final int[] summed) {
        if (index == 0) {
            return curr;
        }
        if (row == 0 && col != 0) {
            final int leftSum = summed[index - 1];
            return curr + leftSum;
        }
        if (row != 0 && col == 0) {
            final int topSum = summed[index - this.width];
            return curr + topSum;
        }
        final int leftSum = summed[index - 1];
        final int topSum = summed[index - this.width];
        final int topLeftSum = summed[index - this.width - 1];
        return curr + leftSum + topSum - topLeftSum;
    }
}
