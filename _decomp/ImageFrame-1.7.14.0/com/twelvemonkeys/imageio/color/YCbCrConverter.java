// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

public final class YCbCrConverter
{
    private static final int SCALEBITS = 16;
    private static final int MAXJSAMPLE = 255;
    private static final int CENTERJSAMPLE = 128;
    private static final int ONE_HALF = 32768;
    
    public static void convertYCbCr2RGB(final byte[] array, final byte[] array2, final double[] array3, final double[] array4, final int n) {
        double n2;
        double n3;
        double n4;
        if (array4 == null) {
            n2 = (array[n] & 0xFF);
            n3 = (array[n + 1] & 0xFF) - 128;
            n4 = (array[n + 2] & 0xFF) - 128;
        }
        else {
            n2 = ((array[n] & 0xFF) - array4[0]) * 255.0 / (array4[1] - array4[0]);
            n3 = ((array[n + 1] & 0xFF) - array4[2]) * 127.0 / (array4[3] - array4[2]);
            n4 = ((array[n + 2] & 0xFF) - array4[4]) * 127.0 / (array4[5] - array4[4]);
        }
        final double n5 = array3[0];
        final double n6 = array3[1];
        final double n7 = array3[2];
        final int n8 = (int)Math.round(n4 * (2.0 - 2.0 * n5) + n2);
        final int n9 = (int)Math.round(n3 * (2.0 - 2.0 * n7) + n2);
        final int n10 = (int)Math.round((n2 - n5 * n8 - n7 * n9) / n6);
        array2[n] = clamp(n8);
        array2[n + 2] = clamp(n9);
        array2[n + 1] = clamp(n10);
    }
    
    public static void convertJPEGYCbCr2RGB(final byte[] array, final byte[] array2, final int n) {
        final int n2 = array[n] & 0xFF;
        final int n3 = array[n + 1] & 0xFF;
        final int n4 = array[n + 2] & 0xFF;
        array2[n] = clamp(n2 + JPEG.Cr_R_LUT[n4]);
        array2[n + 1] = clamp(n2 + (JPEG.Cb_G_LUT[n3] + JPEG.Cr_G_LUT[n4] >> 16));
        array2[n + 2] = clamp(n2 + JPEG.Cb_B_LUT[n3]);
    }
    
    public static void convertRec601YCbCr2RGB(final byte[] array, final byte[] array2, final int n) {
        final int n2 = array[n] & 0xFF;
        final int n3 = array[n + 1] & 0xFF;
        final int n4 = array[n + 2] & 0xFF;
        array2[n] = clamp(ITU_R_601.Y_LUT[n2] + ITU_R_601.Cr_R_LUT[n4]);
        array2[n + 1] = clamp(ITU_R_601.Y_LUT[n2] + (ITU_R_601.Cr_G_LUT[n4] + ITU_R_601.Cb_G_LUT[n3] >> 16));
        array2[n + 2] = clamp(ITU_R_601.Y_LUT[n2] + ITU_R_601.Cb_B_LUT[n3]);
    }
    
    private static byte clamp(final int b) {
        return (byte)Math.max(0, Math.min(255, b));
    }
    
    private static final class JPEG
    {
        private static final int[] Cr_R_LUT;
        private static final int[] Cb_B_LUT;
        private static final int[] Cr_G_LUT;
        private static final int[] Cb_G_LUT;
        
        private static void buildYCCtoRGBtable() {
            if (ColorSpaces.DEBUG) {
                System.err.println("Building JPEG YCbCr conversion table");
            }
            for (int i = 0, n = -128; i <= 255; ++i, ++n) {
                JPEG.Cr_R_LUT[i] = (int)(91881.972 * n + 32768.0) >> 16;
                JPEG.Cb_B_LUT[i] = (int)(116130.292 * n + 32768.0) >> 16;
                JPEG.Cr_G_LUT[i] = -46802 * n;
                JPEG.Cb_G_LUT[i] = -22554 * n + 32768;
            }
        }
        
        static {
            Cr_R_LUT = new int[256];
            Cb_B_LUT = new int[256];
            Cr_G_LUT = new int[256];
            Cb_G_LUT = new int[256];
            buildYCCtoRGBtable();
        }
    }
    
    private static final class ITU_R_601
    {
        private static final int[] Cr_R_LUT;
        private static final int[] Cb_B_LUT;
        private static final int[] Cr_G_LUT;
        private static final int[] Cb_G_LUT;
        private static final int[] Y_LUT;
        
        private static void buildYCCtoRGBtable() {
            if (ColorSpaces.DEBUG) {
                System.err.println("Building ITU-R REC.601 YCbCr conversion table");
            }
            for (int i = 0, n = -128; i <= 255; ++i, ++n) {
                ITU_R_601.Cr_R_LUT[i] = 104597 * n + 32768 >> 16;
                ITU_R_601.Cb_B_LUT[i] = 132201 * n + 32768 >> 16;
                ITU_R_601.Cr_G_LUT[i] = -53279 * n;
                ITU_R_601.Cb_G_LUT[i] = -25674 * n + 32768;
                ITU_R_601.Y_LUT[i] = 76309 * (i - 16) + 32768 >> 16;
            }
        }
        
        static {
            Cr_R_LUT = new int[256];
            Cb_B_LUT = new int[256];
            Cr_G_LUT = new int[256];
            Cb_G_LUT = new int[256];
            Y_LUT = new int[256];
            buildYCCtoRGBtable();
        }
    }
}
