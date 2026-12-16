// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.io.FileNotFoundException;
import java.util.Arrays;

public class CleanTextureUtil extends TextureUtil
{
    private final int min;
    private final int max;
    
    public CleanTextureUtil(final TextureUtil parent, final int minPercent, final int maxPercent) throws FileNotFoundException {
        super(parent.getFolder());
        this.min = minPercent;
        this.max = maxPercent;
        int minIndex = (parent.distances.length - 1) * minPercent / 100;
        int maxIndex = (parent.distances.length - 1) * maxPercent / 100;
        final long min = parent.distances[minIndex];
        final long max = parent.distances[maxIndex];
        while (minIndex > 0 && parent.distances[minIndex - 1] == min) {
            --minIndex;
        }
        while (maxIndex < parent.distances.length - 1 && parent.distances[maxIndex + 1] == max) {
            ++maxIndex;
        }
        final int num = maxIndex - minIndex + 1;
        this.validMixBiomeColors = parent.validMixBiomeColors;
        this.validMixBiomeIds = parent.validMixBiomeIds;
        this.validBiomes = parent.validBiomes;
        this.blockColors = parent.blockColors;
        this.blockDistance = parent.blockDistance;
        this.distances = Arrays.copyOfRange(parent.blockDistance, minIndex, maxIndex + 1);
        this.validColors = new int[this.distances.length];
        this.validBlockIds = new int[this.distances.length];
        int i = 0;
        int j = 0;
        while (i < parent.validBlockIds.length) {
            final int combined = parent.validBlockIds[i];
            final long distance = parent.blockDistance[combined];
            if (distance >= min && distance <= max) {
                final int color = parent.validColors[i];
                this.validColors[j] = color;
                this.validBlockIds[j++] = combined;
            }
            ++i;
        }
        this.calculateLayerArrays();
    }
    
    public int getMin() {
        return this.min;
    }
    
    public int getMax() {
        return this.max;
    }
}
