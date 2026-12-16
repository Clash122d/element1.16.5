// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.vp8;

final class IDCT
{
    private static final int cospi8sqrt2minus1 = 20091;
    private static final int sinpi8sqrt2 = 35468;
    
    public static int[][] idct4x4llm(final int[] array) {
        final int[] array2 = new int[16];
        int i = 0;
        int n = 0;
        while (i < 4) {
            final int n2 = array[n] + array[n + 8];
            final int n3 = array[n] - array[n + 8];
            final int n4 = (array[n + 4] * 35468 >> 16) - (array[n + 12] + (array[n + 12] * 20091 >> 16));
            final int n5 = array[n + 4] + (array[n + 4] * 20091 >> 16) + (array[n + 12] * 35468 >> 16);
            array2[n] = n2 + n5;
            array2[n + 12] = n2 - n5;
            array2[n + 4] = n3 + n4;
            array2[n + 8] = n3 - n4;
            ++n;
            ++i;
        }
        int n6 = 0;
        final int[][] array3 = new int[4][4];
        int j = 0;
        int n7 = 0;
        while (j < 4) {
            final int n8 = array2[n7 * 4] + array2[n7 * 4 + 2];
            final int n9 = array2[n7 * 4] - array2[n7 * 4 + 2];
            final int n10 = (array2[n7 * 4 + 1] * 35468 >> 16) - (array2[n7 * 4 + 3] + (array2[n7 * 4 + 3] * 20091 >> 16));
            final int n11 = array2[n7 * 4 + 1] + (array2[n7 * 4 + 1] * 20091 >> 16) + (array2[n7 * 4 + 3] * 35468 >> 16);
            array2[n7 * 4] = n8 + n11 + 4 >> 3;
            array2[n7 * 4 + 3] = n8 - n11 + 4 >> 3;
            array2[n7 * 4 + 1] = n9 + n10 + 4 >> 3;
            array2[n7 * 4 + 2] = n9 - n10 + 4 >> 3;
            array3[0][n6] = n8 + n11 + 4 >> 3;
            array3[3][n6] = n8 - n11 + 4 >> 3;
            array3[1][n6] = n9 + n10 + 4 >> 3;
            array3[2][n6] = n9 - n10 + 4 >> 3;
            ++n7;
            ++n6;
            ++j;
        }
        return array3;
    }
    
    public static int[][] iwalsh4x4(final int[] array) {
        final int[] array2 = new int[16];
        final int[][] array3 = new int[4][4];
        int i = 0;
        int n = 0;
        while (i < 4) {
            final int n2 = array[n] + array[n + 12];
            final int n3 = array[n + 4] + array[n + 8];
            final int n4 = array[n + 4] - array[n + 8];
            final int n5 = array[n] - array[n + 12];
            array2[n] = n2 + n3;
            array2[n + 4] = n4 + n5;
            array2[n + 8] = n2 - n3;
            array2[n + 12] = n5 - n4;
            ++n;
            ++i;
        }
        int j = 0;
        int n6 = 0;
        while (j < 4) {
            final int n7 = array2[n6] + array2[n6 + 3];
            final int n8 = array2[n6 + 1] + array2[n6 + 2];
            final int n9 = array2[n6 + 1] - array2[n6 + 2];
            final int n10 = array2[n6] - array2[n6 + 3];
            final int n11 = n7 + n8;
            final int n12 = n9 + n10;
            final int n13 = n7 - n8;
            final int n14 = n10 - n9;
            array2[n6] = n11 + 3 >> 3;
            array2[n6 + 1] = n12 + 3 >> 3;
            array2[n6 + 2] = n13 + 3 >> 3;
            array2[n6 + 3] = n14 + 3 >> 3;
            array3[0][j] = n11 + 3 >> 3;
            array3[1][j] = n12 + 3 >> 3;
            array3[2][j] = n13 + 3 >> 3;
            array3[3][j] = n14 + 3 >> 3;
            n6 += 4;
            ++j;
        }
        return array3;
    }
}
