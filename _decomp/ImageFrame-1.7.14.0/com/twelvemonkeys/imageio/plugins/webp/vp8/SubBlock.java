// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.vp8;

import java.io.IOException;

final class SubBlock
{
    private final SubBlock above;
    private int[][] dest;
    private int[][] diff;
    private boolean hasNoZeroToken;
    private final SubBlock left;
    private final MacroBlock macroBlock;
    private int mode;
    private final Plane plane;
    private int[][] predict;
    private int[] tokens;
    
    SubBlock(final MacroBlock macroBlock, final SubBlock above, final SubBlock left, final Plane plane) {
        this.tokens = new int[16];
        this.macroBlock = macroBlock;
        this.plane = plane;
        this.above = above;
        this.left = left;
        this.mode = 0;
        for (int i = 0; i < 16; ++i) {
            this.tokens[i] = 0;
        }
    }
    
    public static int planeToType(final Plane plane, final boolean b) {
        switch (plane) {
            case Y2: {
                return 1;
            }
            case Y1: {
                return b ? 0 : 3;
            }
            case U:
            case V: {
                return 2;
            }
            default: {
                return -1;
            }
        }
    }
    
    private int DCTextra(final BoolDecoder boolDecoder, final int[] array) throws IOException {
        int n = 0;
        int n2 = 0;
        do {
            n += n + boolDecoder.readBool(array[n2]);
            ++n2;
        } while (array[n2] > 0);
        return n;
    }
    
    public void decodeSubBlock(final BoolDecoder boolDecoder, final int[][][][] array, final int n, final int n2, final boolean b) throws IOException {
        int n3 = 0;
        if (b) {
            n3 = 1;
        }
        int n4 = n;
        int n5 = 0;
        int tree = 1;
        int n6 = 0;
        while (tree != 11 && n5 + n3 < 16) {
            tree = boolDecoder.readTree(Globals.vp8CoefTree, array[n2][Globals.vp8CoefBands[n5 + n3]][n4], (n6 != 0) ? 1 : 0);
            final int decodeToken = this.decodeToken(boolDecoder, tree);
            n4 = 0;
            n6 = 0;
            if (decodeToken == 1 || decodeToken == -1) {
                n4 = 1;
            }
            else if (decodeToken > 1 || decodeToken < -1) {
                n4 = 2;
            }
            else if (decodeToken == 0) {
                n6 = 1;
            }
            final int[] tokens = this.getTokens();
            if (tree != 11) {
                tokens[Globals.vp8defaultZigZag1d[n5 + n3]] = decodeToken;
            }
            ++n5;
        }
        this.hasNoZeroToken = false;
        for (int i = 0; i < 16; ++i) {
            if (this.tokens[i] != 0) {
                this.hasNoZeroToken = true;
            }
        }
    }
    
    private int decodeToken(final BoolDecoder boolDecoder, final int n) throws IOException {
        int n2 = n;
        if (n == 5) {
            n2 = 5 + this.DCTextra(boolDecoder, Globals.Pcat1);
        }
        if (n == 6) {
            n2 = 7 + this.DCTextra(boolDecoder, Globals.Pcat2);
        }
        if (n == 7) {
            n2 = 11 + this.DCTextra(boolDecoder, Globals.Pcat3);
        }
        if (n == 8) {
            n2 = 19 + this.DCTextra(boolDecoder, Globals.Pcat4);
        }
        if (n == 9) {
            n2 = 35 + this.DCTextra(boolDecoder, Globals.Pcat5);
        }
        if (n == 10) {
            n2 = 67 + this.DCTextra(boolDecoder, Globals.Pcat6);
        }
        if (n != 0 && n != 11 && boolDecoder.readBit() > 0) {
            n2 = -n2;
        }
        return n2;
    }
    
    public void dequantSubBlock(final VP8Frame vp8Frame, final Integer n) {
        final int[] array = new int[16];
        for (int i = 0; i < 16; ++i) {
            int n2;
            if (this.plane == Plane.U || this.plane == Plane.V) {
                n2 = vp8Frame.getSegmentQuants().getSegQuants()[this.getMacroBlock().getSegmentId()].getUvac_delta_q();
                if (i == 0) {
                    n2 = vp8Frame.getSegmentQuants().getSegQuants()[this.getMacroBlock().getSegmentId()].getUvdc_delta_q();
                }
            }
            else {
                n2 = vp8Frame.getSegmentQuants().getSegQuants()[this.getMacroBlock().getSegmentId()].getY1ac();
                if (i == 0) {
                    n2 = vp8Frame.getSegmentQuants().getSegQuants()[this.getMacroBlock().getSegmentId()].getY1dc();
                }
            }
            array[i] = this.getTokens()[i] * n2;
        }
        if (n != null) {
            array[0] = n;
        }
        this.setDiff(IDCT.idct4x4llm(array));
    }
    
    public void drawDebug() {
        if (this.dest != null) {
            this.dest[0][0] = 128;
            this.dest[1][0] = 128;
            this.dest[2][0] = 128;
            this.dest[3][0] = 128;
            this.dest[0][0] = 128;
            this.dest[0][1] = 128;
            this.dest[0][2] = 128;
            this.dest[0][3] = 128;
        }
    }
    
    public void drawDebugH() {
        if (this.dest != null) {
            this.dest[0][0] = 0;
            this.dest[1][0] = 0;
            this.dest[2][0] = 0;
            this.dest[3][0] = 0;
        }
    }
    
    public void drawDebugV() {
        if (this.dest != null) {
            this.dest[0][0] = 0;
            this.dest[0][1] = 0;
            this.dest[0][2] = 0;
            this.dest[0][3] = 0;
        }
    }
    
    public SubBlock getAbove() {
        return this.above;
    }
    
    public String getDebugString() {
        String str = "" + "  " + this.plane;
        if (this.getMacroBlock().getYMode() == 4 && this.plane == Plane.Y1) {
            str = str + "\n  " + Globals.getSubBlockModeAsString(this.mode);
        }
        return str;
    }
    
    public int[][] getDest() {
        if (this.dest != null) {
            return this.dest;
        }
        return new int[4][4];
    }
    
    public int[][] getDiff() {
        return this.diff;
    }
    
    public SubBlock getLeft() {
        return this.left;
    }
    
    public MacroBlock getMacroBlock() {
        return this.macroBlock;
    }
    
    public int[][] getMacroBlockPredict(final int n) {
        if (this.dest != null) {
            return this.dest;
        }
        int n2 = 127;
        if (n == 2) {
            n2 = 129;
        }
        final int[][] array = new int[4][4];
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                array[j][i] = n2;
            }
        }
        return array;
    }
    
    public int getMode() {
        return this.mode;
    }
    
    public Plane getPlane() {
        return this.plane;
    }
    
    public int[][] getPredict() {
        if (this.predict != null) {
            return this.predict;
        }
        return this.getPredict(0, false);
    }
    
    public int[][] getPredict(final int n, final boolean b) {
        if (this.dest != null) {
            return this.dest;
        }
        if (this.predict != null) {
            return this.predict;
        }
        int n2 = 127;
        if ((n == 1 || n == 0 || n == 2 || n == 3 || n == 6 || n == 5 || n == 8) && b) {
            n2 = 129;
        }
        final int[][] array = new int[4][4];
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                array[j][i] = n2;
            }
        }
        return array;
    }
    
    int[] getTokens() {
        return this.tokens;
    }
    
    public boolean hasNoZeroToken() {
        return this.hasNoZeroToken;
    }
    
    public boolean isDest() {
        return this.dest != null;
    }
    
    public void predict(final VP8Frame vp8Frame) {
        final SubBlock aboveSubBlock = vp8Frame.getAboveSubBlock(this, this.getPlane());
        final SubBlock leftSubBlock = vp8Frame.getLeftSubBlock(this, this.getPlane());
        final int[] array = new int[4];
        final int[] array2 = new int[4];
        array[0] = aboveSubBlock.getPredict(this.getMode(), false)[0][3];
        array[1] = aboveSubBlock.getPredict(this.getMode(), false)[1][3];
        array[2] = aboveSubBlock.getPredict(this.getMode(), false)[2][3];
        array[3] = aboveSubBlock.getPredict(this.getMode(), false)[3][3];
        array2[0] = leftSubBlock.getPredict(this.getMode(), true)[3][0];
        array2[1] = leftSubBlock.getPredict(this.getMode(), true)[3][1];
        array2[2] = leftSubBlock.getPredict(this.getMode(), true)[3][2];
        array2[3] = leftSubBlock.getPredict(this.getMode(), true)[3][3];
        final SubBlock leftSubBlock2 = vp8Frame.getLeftSubBlock(aboveSubBlock, this.getPlane());
        int n;
        if (!leftSubBlock.isDest() && !aboveSubBlock.isDest()) {
            n = leftSubBlock2.getPredict(this.getMode(), false)[3][3];
        }
        else if (!aboveSubBlock.isDest()) {
            n = leftSubBlock2.getPredict(this.getMode(), false)[3][3];
        }
        else {
            n = leftSubBlock2.getPredict(this.getMode(), true)[3][3];
        }
        final SubBlock aboveRightSubBlock = vp8Frame.getAboveRightSubBlock(this, this.plane);
        final int[] array3 = { aboveRightSubBlock.getPredict(this.getMode(), false)[0][3], aboveRightSubBlock.getPredict(this.getMode(), false)[1][3], aboveRightSubBlock.getPredict(this.getMode(), false)[2][3], aboveRightSubBlock.getPredict(this.getMode(), false)[3][3] };
        final int[][] predict = new int[4][4];
        switch (this.getMode()) {
            case 0: {
                int n2 = 0;
                for (int i = 0; i < 4; ++i) {
                    n2 = n2 + array[i] + array2[i];
                }
                final int n3 = n2 + 4 >> 3;
                for (int j = 0; j < 4; ++j) {
                    for (int k = 0; k < 4; ++k) {
                        predict[k][j] = n3;
                    }
                }
                break;
            }
            case 1: {
                for (int l = 0; l < 4; ++l) {
                    for (int n4 = 0; n4 < 4; ++n4) {
                        int n5 = array[n4] - n + array2[l];
                        if (n5 < 0) {
                            n5 = 0;
                        }
                        if (n5 > 255) {
                            n5 = 255;
                        }
                        predict[n4][l] = n5;
                    }
                }
                break;
            }
            case 2: {
                final int[] array4 = { n + 2 * array[0] + array[1] + 2 >> 2, array[0] + 2 * array[1] + array[2] + 2 >> 2, array[1] + 2 * array[2] + array[3] + 2 >> 2, array[2] + 2 * array[3] + array3[0] + 2 >> 2 };
                for (int n6 = 0; n6 < 4; ++n6) {
                    for (int n7 = 0; n7 < 4; ++n7) {
                        predict[n7][n6] = array4[n7];
                    }
                }
                break;
            }
            case 3: {
                final int[] array5 = { n + 2 * array2[0] + array2[1] + 2 >> 2, array2[0] + 2 * array2[1] + array2[2] + 2 >> 2, array2[1] + 2 * array2[2] + array2[3] + 2 >> 2, array2[2] + 2 * array2[3] + array2[3] + 2 >> 2 };
                for (int n8 = 0; n8 < 4; ++n8) {
                    for (int n9 = 0; n9 < 4; ++n9) {
                        predict[n9][n8] = array5[n8];
                    }
                }
                break;
            }
            case 4: {
                predict[0][0] = array[0] + array[1] * 2 + array[2] + 2 >> 2;
                predict[1][0] = (predict[0][1] = array[1] + array[2] * 2 + array[3] + 2 >> 2);
                final int[] array6 = predict[2];
                final int n10 = 0;
                final int[] array7 = predict[1];
                final int n11 = 1;
                final int[] array8 = predict[0];
                final int n12 = 2;
                final int n13 = array[2] + array[3] * 2 + array3[0] + 2 >> 2;
                array8[n12] = n13;
                array6[n10] = (array7[n11] = n13);
                final int[] array9 = predict[3];
                final int n14 = 0;
                final int[] array10 = predict[2];
                final int n15 = 1;
                final int[] array11 = predict[1];
                final int n16 = 2;
                final int[] array12 = predict[0];
                final int n17 = 3;
                final int n18 = array[3] + array3[0] * 2 + array3[1] + 2 >> 2;
                array11[n16] = (array12[n17] = n18);
                array9[n14] = (array10[n15] = n18);
                final int[] array13 = predict[3];
                final int n19 = 1;
                final int[] array14 = predict[2];
                final int n20 = 2;
                final int[] array15 = predict[1];
                final int n21 = 3;
                final int n22 = array3[0] + array3[1] * 2 + array3[2] + 2 >> 2;
                array15[n21] = n22;
                array13[n19] = (array14[n20] = n22);
                predict[3][2] = (predict[2][3] = array3[1] + array3[2] * 2 + array3[3] + 2 >> 2);
                predict[3][3] = array3[2] + array3[3] * 2 + array3[3] + 2 >> 2;
                break;
            }
            case 5: {
                final int[] array16 = { array2[3], array2[2], array2[1], array2[0], n, array[0], array[1], array[2], array[3] };
                predict[0][3] = array16[0] + array16[1] * 2 + array16[2] + 2 >> 2;
                predict[1][3] = (predict[0][2] = array16[1] + array16[2] * 2 + array16[3] + 2 >> 2);
                final int[] array17 = predict[2];
                final int n23 = 3;
                final int[] array18 = predict[1];
                final int n24 = 2;
                final int[] array19 = predict[0];
                final int n25 = 1;
                final int n26 = array16[2] + array16[3] * 2 + array16[4] + 2 >> 2;
                array19[n25] = n26;
                array17[n23] = (array18[n24] = n26);
                final int[] array20 = predict[3];
                final int n27 = 3;
                final int[] array21 = predict[2];
                final int n28 = 2;
                final int[] array22 = predict[1];
                final int n29 = 1;
                final int[] array23 = predict[0];
                final int n30 = 0;
                final int n31 = array16[3] + array16[4] * 2 + array16[5] + 2 >> 2;
                array22[n29] = (array23[n30] = n31);
                array20[n27] = (array21[n28] = n31);
                final int[] array24 = predict[3];
                final int n32 = 2;
                final int[] array25 = predict[2];
                final int n33 = 1;
                final int[] array26 = predict[1];
                final int n34 = 0;
                final int n35 = array16[4] + array16[5] * 2 + array16[6] + 2 >> 2;
                array26[n34] = n35;
                array24[n32] = (array25[n33] = n35);
                predict[3][1] = (predict[2][0] = array16[5] + array16[6] * 2 + array16[7] + 2 >> 2);
                predict[3][0] = array16[6] + array16[7] * 2 + array16[8] + 2 >> 2;
                break;
            }
            case 6: {
                final int[] array27 = { array2[3], array2[2], array2[1], array2[0], n, array[0], array[1], array[2], array[3] };
                predict[0][3] = array27[1] + array27[2] * 2 + array27[3] + 2 >> 2;
                predict[0][2] = array27[2] + array27[3] * 2 + array27[4] + 2 >> 2;
                predict[1][3] = (predict[0][1] = array27[3] + array27[4] * 2 + array27[5] + 2 >> 2);
                predict[1][2] = (predict[0][0] = array27[4] + array27[5] + 1 >> 1);
                predict[2][3] = (predict[1][1] = array27[4] + array27[5] * 2 + array27[6] + 2 >> 2);
                predict[2][2] = (predict[1][0] = array27[5] + array27[6] + 1 >> 1);
                predict[3][3] = (predict[2][1] = array27[5] + array27[6] * 2 + array27[7] + 2 >> 2);
                predict[3][2] = (predict[2][0] = array27[6] + array27[7] + 1 >> 1);
                predict[3][1] = array27[6] + array27[7] * 2 + array27[8] + 2 >> 2;
                predict[3][0] = array27[7] + array27[8] + 1 >> 1;
                break;
            }
            case 7: {
                predict[0][0] = array[0] + array[1] + 1 >> 1;
                predict[0][1] = array[0] + array[1] * 2 + array[2] + 2 >> 2;
                predict[0][2] = (predict[1][0] = array[1] + array[2] + 1 >> 1);
                predict[1][1] = (predict[0][3] = array[1] + array[2] * 2 + array[3] + 2 >> 2);
                predict[1][2] = (predict[2][0] = array[2] + array[3] + 1 >> 1);
                predict[1][3] = (predict[2][1] = array[2] + array[3] * 2 + array3[0] + 2 >> 2);
                predict[3][0] = (predict[2][2] = array[3] + array3[0] + 1 >> 1);
                predict[3][1] = (predict[2][3] = array[3] + array3[0] * 2 + array3[1] + 2 >> 2);
                predict[3][2] = array3[0] + array3[1] * 2 + array3[2] + 2 >> 2;
                predict[3][3] = array3[1] + array3[2] * 2 + array3[3] + 2 >> 2;
                break;
            }
            case 8: {
                final int[] array28 = { array2[3], array2[2], array2[1], array2[0], n, array[0], array[1], array[2], array[3] };
                predict[0][3] = array28[0] + array28[1] + 1 >> 1;
                predict[1][3] = array28[0] + array28[1] * 2 + array28[2] + 2 >> 2;
                predict[0][2] = (predict[2][3] = array28[1] + array28[2] + 1 >> 1);
                predict[1][2] = (predict[3][3] = array28[1] + array28[2] * 2 + array28[3] + 2 >> 2);
                predict[2][2] = (predict[0][1] = array28[2] + array28[3] + 1 >> 1);
                predict[3][2] = (predict[1][1] = array28[2] + array28[3] * 2 + array28[4] + 2 >> 2);
                predict[2][1] = (predict[0][0] = array28[3] + array28[4] + 1 >> 1);
                predict[3][1] = (predict[1][0] = array28[3] + array28[4] * 2 + array28[5] + 2 >> 2);
                predict[2][0] = array28[4] + array28[5] * 2 + array28[6] + 2 >> 2;
                predict[3][0] = array28[5] + array28[6] * 2 + array28[7] + 2 >> 2;
                break;
            }
            case 9: {
                predict[0][0] = array2[0] + array2[1] + 1 >> 1;
                predict[1][0] = array2[0] + array2[1] * 2 + array2[2] + 2 >> 2;
                predict[2][0] = (predict[0][1] = array2[1] + array2[2] + 1 >> 1);
                predict[3][0] = (predict[1][1] = array2[1] + array2[2] * 2 + array2[3] + 2 >> 2);
                predict[2][1] = (predict[0][2] = array2[2] + array2[3] + 1 >> 1);
                predict[3][1] = (predict[1][2] = array2[2] + array2[3] * 2 + array2[3] + 2 >> 2);
                final int[] array29 = predict[2];
                final int n36 = 2;
                final int[] array30 = predict[3];
                final int n37 = 2;
                final int[] array31 = predict[0];
                final int n38 = 3;
                final int[] array32 = predict[1];
                final int n39 = 3;
                final int[] array33 = predict[2];
                final int n40 = 3;
                final int[] array34 = predict[3];
                final int n41 = 3;
                final int n42 = array2[3];
                array33[n40] = (array34[n41] = n42);
                array31[n38] = (array32[n39] = n42);
                array29[n36] = (array30[n37] = n42);
                break;
            }
            default: {
                throw new AssertionError((Object)("TODO mode: " + this.getMode()));
            }
        }
        this.setPredict(predict);
    }
    
    public void reconstruct() {
        final int[][] predict = this.getPredict(1, false);
        final int[][] dest = new int[4][4];
        final int[][] diff = this.getDiff();
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                int n = diff[i][j] + predict[i][j];
                if (n < 0) {
                    n = 0;
                }
                if (n > 255) {
                    n = 255;
                }
                dest[i][j] = n;
            }
        }
        this.setDest(dest);
        if (!this.getMacroBlock().isKeepDebugInfo()) {
            this.diff = null;
            this.predict = null;
            this.tokens = null;
        }
    }
    
    public void setDest(final int[][] dest) {
        this.dest = dest;
    }
    
    public void setDiff(final int[][] diff) {
        this.diff = diff;
    }
    
    public void setMode(final int mode) {
        this.mode = mode;
    }
    
    public void setPixel(final int n, final int n2, final int n3) {
        if (this.dest == null) {
            this.dest = new int[4][4];
        }
        this.dest[n][n2] = n3;
    }
    
    public void setPredict(final int[][] predict) {
        this.predict = predict;
    }
    
    @Override
    public String toString() {
        String string = "[";
        for (int i = 0; i < 16; ++i) {
            string = string + this.tokens[i] + " ";
        }
        return string + "]";
    }
    
    public enum Plane
    {
        U, 
        V, 
        Y1, 
        Y2;
    }
}
