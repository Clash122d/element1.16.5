// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.vp8;

import java.io.IOException;

final class MacroBlock
{
    private int filterLevel;
    private final boolean keepDebugInfo;
    private int segmentId;
    private int skipCoeff;
    private boolean skipInnerLoopFilter;
    final SubBlock[][] uSubBlocks;
    private int uVFilterLevel;
    private int uvMode;
    final SubBlock[][] vSubBlocks;
    private final int x;
    private final int y;
    final SubBlock y2SubBlock;
    private int yMode;
    final SubBlock[][] ySubBlocks;
    
    MacroBlock(final int n, final int n2, final boolean keepDebugInfo) {
        this.x = n - 1;
        this.y = n2 - 1;
        this.keepDebugInfo = keepDebugInfo;
        this.ySubBlocks = new SubBlock[4][4];
        this.uSubBlocks = new SubBlock[2][2];
        this.vSubBlocks = new SubBlock[2][2];
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                SubBlock subBlock = null;
                SubBlock subBlock2 = null;
                if (j > 0) {
                    subBlock = this.ySubBlocks[j - 1][i];
                }
                if (i > 0) {
                    subBlock2 = this.ySubBlocks[j][i - 1];
                }
                this.ySubBlocks[j][i] = new SubBlock(this, subBlock2, subBlock, SubBlock.Plane.Y1);
            }
        }
        for (int k = 0; k < 2; ++k) {
            for (int l = 0; l < 2; ++l) {
                SubBlock subBlock3 = null;
                SubBlock subBlock4 = null;
                if (l > 0) {
                    subBlock3 = this.uSubBlocks[l - 1][k];
                }
                if (k > 0) {
                    subBlock4 = this.uSubBlocks[l][k - 1];
                }
                this.uSubBlocks[l][k] = new SubBlock(this, subBlock4, subBlock3, SubBlock.Plane.U);
            }
        }
        for (int n3 = 0; n3 < 2; ++n3) {
            for (int n4 = 0; n4 < 2; ++n4) {
                SubBlock subBlock5 = null;
                SubBlock subBlock6 = null;
                if (n4 > 0) {
                    subBlock5 = this.vSubBlocks[n4 - 1][n3];
                }
                if (n3 > 0) {
                    subBlock6 = this.vSubBlocks[n4][n3 - 1];
                }
                this.vSubBlocks[n4][n3] = new SubBlock(this, subBlock6, subBlock5, SubBlock.Plane.V);
            }
        }
        this.y2SubBlock = new SubBlock(this, null, null, SubBlock.Plane.Y2);
    }
    
    public void decodeMacroBlock(final VP8Frame vp8Frame) throws IOException {
        if (this.getSkipCoeff() > 0) {
            if (this.getYMode() != 4) {
                this.skipInnerLoopFilter = true;
            }
        }
        else {
            this.decodeMacroBlockTokens(vp8Frame, this.getYMode() != 4);
        }
    }
    
    private void decodeMacroBlockTokens(final VP8Frame vp8Frame, final boolean b) throws IOException {
        if (b) {
            this.skipInnerLoopFilter = this.decodePlaneTokens(vp8Frame, 1, SubBlock.Plane.Y2, false);
        }
        this.skipInnerLoopFilter |= this.decodePlaneTokens(vp8Frame, 4, SubBlock.Plane.Y1, b);
        this.skipInnerLoopFilter |= this.decodePlaneTokens(vp8Frame, 2, SubBlock.Plane.U, false);
        this.skipInnerLoopFilter |= this.decodePlaneTokens(vp8Frame, 2, SubBlock.Plane.V, false);
        this.skipInnerLoopFilter = !this.skipInnerLoopFilter;
    }
    
    private boolean decodePlaneTokens(final VP8Frame vp8Frame, final int n, final SubBlock.Plane plane, final boolean b) throws IOException {
        boolean b2 = false;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                int n2 = 0;
                int n3 = 0;
                final int n4 = 0;
                final SubBlock subBlock = this.getSubBlock(plane, j, i);
                final SubBlock leftSubBlock = vp8Frame.getLeftSubBlock(subBlock, plane);
                final SubBlock aboveSubBlock = vp8Frame.getAboveSubBlock(subBlock, plane);
                if (leftSubBlock.hasNoZeroToken()) {
                    n2 = 1;
                }
                final int n5 = n4 + n2;
                if (aboveSubBlock.hasNoZeroToken()) {
                    n3 = 1;
                }
                subBlock.decodeSubBlock(vp8Frame.getTokenBoolDecoder(), vp8Frame.getCoefProbs(), n5 + n3, SubBlock.planeToType(plane, b), b);
                b2 |= subBlock.hasNoZeroToken();
            }
        }
        return b2;
    }
    
    public void dequantMacroBlock(final VP8Frame vp8Frame) {
        if (this.getYMode() != 4) {
            final SubBlock y2SubBlock = this.getY2SubBlock();
            final int y2ac_delta_q = vp8Frame.getSegmentQuants().getSegQuants()[this.getSegmentId()].getY2ac_delta_q();
            final int y2dc = vp8Frame.getSegmentQuants().getSegQuants()[this.getSegmentId()].getY2dc();
            final int[] array = new int[16];
            array[0] = y2SubBlock.getTokens()[0] * y2dc;
            for (int i = 1; i < 16; ++i) {
                array[i] = y2SubBlock.getTokens()[i] * y2ac_delta_q;
            }
            y2SubBlock.setDiff(IDCT.iwalsh4x4(array));
            for (int j = 0; j < 4; ++j) {
                for (int k = 0; k < 4; ++k) {
                    this.getYSubBlock(k, j).dequantSubBlock(vp8Frame, y2SubBlock.getDiff()[k][j]);
                }
            }
            this.predictY(vp8Frame);
            this.predictUV(vp8Frame);
            for (int l = 0; l < 2; ++l) {
                for (int n = 0; n < 2; ++n) {
                    this.getUSubBlock(n, l).dequantSubBlock(vp8Frame, null);
                    this.getVSubBlock(l, n).dequantSubBlock(vp8Frame, null);
                }
            }
            this.recon_mb();
        }
        else {
            for (int n2 = 0; n2 < 4; ++n2) {
                for (int n3 = 0; n3 < 4; ++n3) {
                    final SubBlock ySubBlock = this.getYSubBlock(n3, n2);
                    ySubBlock.dequantSubBlock(vp8Frame, null);
                    ySubBlock.predict(vp8Frame);
                    ySubBlock.reconstruct();
                }
            }
            this.predictUV(vp8Frame);
            for (int n4 = 0; n4 < 2; ++n4) {
                for (int n5 = 0; n5 < 2; ++n5) {
                    final SubBlock uSubBlock = this.getUSubBlock(n5, n4);
                    uSubBlock.dequantSubBlock(vp8Frame, null);
                    uSubBlock.reconstruct();
                }
            }
            for (int n6 = 0; n6 < 2; ++n6) {
                for (int n7 = 0; n7 < 2; ++n7) {
                    final SubBlock vSubBlock = this.getVSubBlock(n7, n6);
                    vSubBlock.dequantSubBlock(vp8Frame, null);
                    vSubBlock.reconstruct();
                }
            }
        }
    }
    
    public void drawDebug() {
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                this.ySubBlocks[j][0].drawDebugH();
                this.ySubBlocks[0][i].drawDebugV();
            }
        }
    }
    
    public String getDebugString() {
        return " YMode: " + Globals.getModeAsString(this.yMode) + "\n UVMode: " + Globals.getModeAsString(this.uvMode) + "\n SegmentID: " + this.segmentId + "\n Filter Level: " + this.filterLevel + "\n UV Filter Level: " + this.uVFilterLevel + "\n Skip Coeff: " + this.skipCoeff;
    }
    
    public int getFilterLevel() {
        return this.filterLevel;
    }
    
    public SubBlock getBottomSubBlock(final int n, final SubBlock.Plane obj) {
        switch (obj) {
            case Y1: {
                return this.ySubBlocks[n][3];
            }
            case U: {
                return this.uSubBlocks[n][1];
            }
            case V: {
                return this.vSubBlocks[n][1];
            }
            case Y2: {
                return this.y2SubBlock;
            }
            default: {
                throw new IllegalArgumentException("Bad plane: " + obj);
            }
        }
    }
    
    public SubBlock getLeftSubBlock(final int n, final SubBlock.Plane obj) {
        switch (obj) {
            case Y1: {
                return this.ySubBlocks[0][n];
            }
            case U: {
                return this.uSubBlocks[0][n];
            }
            case V: {
                return this.vSubBlocks[0][n];
            }
            case Y2: {
                return this.y2SubBlock;
            }
            default: {
                throw new IllegalArgumentException("Bad plane: " + obj);
            }
        }
    }
    
    public SubBlock getRightSubBlock(final int n, final SubBlock.Plane obj) {
        switch (obj) {
            case Y1: {
                return this.ySubBlocks[3][n];
            }
            case U: {
                return this.uSubBlocks[1][n];
            }
            case V: {
                return this.vSubBlocks[1][n];
            }
            case Y2: {
                return this.y2SubBlock;
            }
            default: {
                throw new IllegalArgumentException("Bad plane: " + obj);
            }
        }
    }
    
    public int getSkipCoeff() {
        return this.skipCoeff;
    }
    
    public SubBlock getSubBlock(final SubBlock.Plane obj, final int n, final int n2) {
        switch (obj) {
            case Y1: {
                return this.getYSubBlock(n, n2);
            }
            case U: {
                return this.getUSubBlock(n, n2);
            }
            case V: {
                return this.getVSubBlock(n, n2);
            }
            case Y2: {
                return this.getY2SubBlock();
            }
            default: {
                throw new IllegalArgumentException("Bad plane: " + obj);
            }
        }
    }
    
    public int getSubblockX(final SubBlock subBlock) {
        if (subBlock.getPlane() == SubBlock.Plane.Y1) {
            for (int i = 0; i < 4; ++i) {
                for (int j = 0; j < 4; ++j) {
                    if (this.ySubBlocks[j][i] == subBlock) {
                        return j;
                    }
                }
            }
        }
        else if (subBlock.getPlane() == SubBlock.Plane.U) {
            for (int k = 0; k < 2; ++k) {
                for (int l = 0; l < 2; ++l) {
                    if (this.uSubBlocks[l][k] == subBlock) {
                        return l;
                    }
                }
            }
        }
        else if (subBlock.getPlane() == SubBlock.Plane.V) {
            for (int n = 0; n < 2; ++n) {
                for (int n2 = 0; n2 < 2; ++n2) {
                    if (this.vSubBlocks[n2][n] == subBlock) {
                        return n2;
                    }
                }
            }
        }
        else if (subBlock.getPlane() == SubBlock.Plane.Y2) {
            return 0;
        }
        return -100;
    }
    
    public int getSubblockY(final SubBlock subBlock) {
        if (subBlock.getPlane() == SubBlock.Plane.Y1) {
            for (int i = 0; i < 4; ++i) {
                for (int j = 0; j < 4; ++j) {
                    if (this.ySubBlocks[j][i] == subBlock) {
                        return i;
                    }
                }
            }
        }
        else if (subBlock.getPlane() == SubBlock.Plane.U) {
            for (int k = 0; k < 2; ++k) {
                for (int l = 0; l < 2; ++l) {
                    if (this.uSubBlocks[l][k] == subBlock) {
                        return k;
                    }
                }
            }
        }
        else if (subBlock.getPlane() == SubBlock.Plane.V) {
            for (int n = 0; n < 2; ++n) {
                for (int n2 = 0; n2 < 2; ++n2) {
                    if (this.vSubBlocks[n2][n] == subBlock) {
                        return n;
                    }
                }
            }
        }
        else if (subBlock.getPlane() == SubBlock.Plane.Y2) {
            return 0;
        }
        return -100;
    }
    
    public SubBlock getUSubBlock(final int n, final int n2) {
        return this.uSubBlocks[n][n2];
    }
    
    public int getUVFilterLevel() {
        return this.uVFilterLevel;
    }
    
    public int getUvMode() {
        return this.uvMode;
    }
    
    public SubBlock getVSubBlock(final int n, final int n2) {
        return this.vSubBlocks[n][n2];
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public SubBlock getY2SubBlock() {
        return this.y2SubBlock;
    }
    
    public int getYMode() {
        return this.yMode;
    }
    
    public SubBlock getYSubBlock(final int n, final int n2) {
        return this.ySubBlocks[n][n2];
    }
    
    public boolean isKeepDebugInfo() {
        return this.keepDebugInfo;
    }
    
    public boolean isSkip_inner_lf() {
        return this.skipInnerLoopFilter;
    }
    
    public void predictUV(final VP8Frame vp8Frame) {
        final MacroBlock macroBlock = vp8Frame.getMacroBlock(this.x, this.y - 1);
        final MacroBlock macroBlock2 = vp8Frame.getMacroBlock(this.x - 1, this.y);
        switch (this.uvMode) {
            case 0: {
                boolean b = false;
                boolean b2 = false;
                int n = 0;
                int n2 = 0;
                if (this.x > 0) {
                    b2 = true;
                }
                if (this.y > 0) {
                    b = true;
                }
                int n4;
                int n5;
                if (b || b2) {
                    if (b) {
                        for (int i = 0; i < 2; ++i) {
                            final SubBlock uSubBlock = macroBlock.getUSubBlock(i, 1);
                            final SubBlock vSubBlock = macroBlock.getVSubBlock(i, 1);
                            for (int j = 0; j < 4; ++j) {
                                n += uSubBlock.getDest()[j][3];
                                n2 += vSubBlock.getDest()[j][3];
                            }
                        }
                    }
                    if (b2) {
                        for (int k = 0; k < 2; ++k) {
                            final SubBlock uSubBlock2 = macroBlock2.getUSubBlock(1, k);
                            final SubBlock vSubBlock2 = macroBlock2.getVSubBlock(1, k);
                            for (int l = 0; l < 4; ++l) {
                                n += uSubBlock2.getDest()[3][l];
                                n2 += vSubBlock2.getDest()[3][l];
                            }
                        }
                    }
                    int n3 = 2;
                    if (b) {
                        ++n3;
                    }
                    if (b2) {
                        ++n3;
                    }
                    n4 = n + (1 << n3 - 1) >> n3;
                    n5 = n2 + (1 << n3 - 1) >> n3;
                }
                else {
                    n4 = 128;
                    n5 = 128;
                }
                final int[][] predict = new int[4][4];
                for (int n6 = 0; n6 < 4; ++n6) {
                    for (int n7 = 0; n7 < 4; ++n7) {
                        predict[n7][n6] = n4;
                    }
                }
                final int[][] predict2 = new int[4][4];
                for (int n8 = 0; n8 < 4; ++n8) {
                    for (int n9 = 0; n9 < 4; ++n9) {
                        predict2[n9][n8] = n5;
                    }
                }
                for (int n10 = 0; n10 < 2; ++n10) {
                    for (int n11 = 0; n11 < 2; ++n11) {
                        final SubBlock subBlock = this.uSubBlocks[n11][n10];
                        final SubBlock subBlock2 = this.vSubBlocks[n11][n10];
                        subBlock.setPredict(predict);
                        subBlock2.setPredict(predict2);
                    }
                }
                break;
            }
            case 1: {
                final SubBlock[] array = new SubBlock[2];
                final SubBlock[] array2 = new SubBlock[2];
                for (int n12 = 0; n12 < 2; ++n12) {
                    array[n12] = macroBlock.getUSubBlock(n12, 1);
                    array2[n12] = macroBlock.getVSubBlock(n12, 1);
                }
                for (int n13 = 0; n13 < 2; ++n13) {
                    for (int n14 = 0; n14 < 2; ++n14) {
                        final SubBlock subBlock3 = this.uSubBlocks[n13][n14];
                        final SubBlock subBlock4 = this.vSubBlocks[n13][n14];
                        final int[][] predict3 = new int[4][4];
                        final int[][] predict4 = new int[4][4];
                        for (int n15 = 0; n15 < 4; ++n15) {
                            for (int n16 = 0; n16 < 4; ++n16) {
                                predict3[n15][n16] = array[n13].getMacroBlockPredict(1)[n15][3];
                                predict4[n15][n16] = array2[n13].getMacroBlockPredict(1)[n15][3];
                            }
                        }
                        subBlock3.setPredict(predict3);
                        subBlock4.setPredict(predict4);
                    }
                }
                break;
            }
            case 2: {
                final SubBlock[] array3 = new SubBlock[2];
                final SubBlock[] array4 = new SubBlock[2];
                for (int n17 = 0; n17 < 2; ++n17) {
                    array3[n17] = macroBlock2.getUSubBlock(1, n17);
                    array4[n17] = macroBlock2.getVSubBlock(1, n17);
                }
                for (int n18 = 0; n18 < 2; ++n18) {
                    for (int n19 = 0; n19 < 2; ++n19) {
                        final SubBlock subBlock5 = this.uSubBlocks[n19][n18];
                        final SubBlock subBlock6 = this.vSubBlocks[n19][n18];
                        final int[][] predict5 = new int[4][4];
                        final int[][] predict6 = new int[4][4];
                        for (int n20 = 0; n20 < 4; ++n20) {
                            for (int n21 = 0; n21 < 4; ++n21) {
                                predict5[n21][n20] = array3[n18].getMacroBlockPredict(2)[3][n20];
                                predict6[n21][n20] = array4[n18].getMacroBlockPredict(2)[3][n20];
                            }
                        }
                        subBlock5.setPredict(predict5);
                        subBlock6.setPredict(predict6);
                    }
                }
                break;
            }
            case 3: {
                final MacroBlock macroBlock3 = vp8Frame.getMacroBlock(this.x - 1, this.y - 1);
                final int n22 = macroBlock3.getUSubBlock(1, 1).getDest()[3][3];
                final int n23 = macroBlock3.getVSubBlock(1, 1).getDest()[3][3];
                final SubBlock[] array5 = new SubBlock[2];
                final SubBlock[] array6 = new SubBlock[2];
                final SubBlock[] array7 = new SubBlock[2];
                final SubBlock[] array8 = new SubBlock[2];
                for (int n24 = 0; n24 < 2; ++n24) {
                    array5[n24] = macroBlock.getUSubBlock(n24, 1);
                    array6[n24] = macroBlock2.getUSubBlock(1, n24);
                    array7[n24] = macroBlock.getVSubBlock(n24, 1);
                    array8[n24] = macroBlock2.getVSubBlock(1, n24);
                }
                for (int n25 = 0; n25 < 2; ++n25) {
                    for (int n26 = 0; n26 < 4; ++n26) {
                        for (int n27 = 0; n27 < 2; ++n27) {
                            for (int n28 = 0; n28 < 4; ++n28) {
                                this.uSubBlocks[n27][n25].setPixel(n28, n26, Globals.clamp(array6[n25].getDest()[3][n26] + array5[n27].getDest()[n28][3] - n22, 255));
                                this.vSubBlocks[n27][n25].setPixel(n28, n26, Globals.clamp(array8[n25].getDest()[3][n26] + array7[n27].getDest()[n28][3] - n23, 255));
                            }
                        }
                    }
                }
                break;
            }
            default: {
                throw new AssertionError((Object)("TODO predict_mb_uv: " + this.yMode));
            }
        }
    }
    
    public void predictY(final VP8Frame vp8Frame) {
        final MacroBlock macroBlock = vp8Frame.getMacroBlock(this.x, this.y - 1);
        final MacroBlock macroBlock2 = vp8Frame.getMacroBlock(this.x - 1, this.y);
        switch (this.yMode) {
            case 0: {
                boolean b = false;
                boolean b2 = false;
                int n = 0;
                if (this.x > 0) {
                    b2 = true;
                }
                if (this.y > 0) {
                    b = true;
                }
                int n3;
                if (b || b2) {
                    if (b) {
                        for (int i = 0; i < 4; ++i) {
                            final SubBlock ySubBlock = macroBlock.getYSubBlock(i, 3);
                            for (int j = 0; j < 4; ++j) {
                                n += ySubBlock.getDest()[j][3];
                            }
                        }
                    }
                    if (b2) {
                        for (int k = 0; k < 4; ++k) {
                            final SubBlock ySubBlock2 = macroBlock2.getYSubBlock(3, k);
                            for (int l = 0; l < 4; ++l) {
                                n += ySubBlock2.getDest()[3][l];
                            }
                        }
                    }
                    int n2 = 3;
                    if (b) {
                        ++n2;
                    }
                    if (b2) {
                        ++n2;
                    }
                    n3 = n + (1 << n2 - 1) >> n2;
                }
                else {
                    n3 = 128;
                }
                final int[][] predict = new int[4][4];
                for (int n4 = 0; n4 < 4; ++n4) {
                    for (int n5 = 0; n5 < 4; ++n5) {
                        predict[n5][n4] = n3;
                    }
                }
                for (int n6 = 0; n6 < 4; ++n6) {
                    for (int n7 = 0; n7 < 4; ++n7) {
                        this.ySubBlocks[n7][n6].setPredict(predict);
                    }
                }
                break;
            }
            case 1: {
                final SubBlock[] array = new SubBlock[4];
                for (int n8 = 0; n8 < 4; ++n8) {
                    array[n8] = macroBlock.getYSubBlock(n8, 3);
                }
                for (int n9 = 0; n9 < 4; ++n9) {
                    for (int n10 = 0; n10 < 4; ++n10) {
                        final SubBlock subBlock = this.ySubBlocks[n10][n9];
                        final int[][] predict2 = new int[4][4];
                        for (int n11 = 0; n11 < 4; ++n11) {
                            for (int n12 = 0; n12 < 4; ++n12) {
                                predict2[n12][n11] = array[n10].getPredict(2, false)[n12][3];
                            }
                        }
                        subBlock.setPredict(predict2);
                    }
                }
                break;
            }
            case 2: {
                final SubBlock[] array2 = new SubBlock[4];
                for (int n13 = 0; n13 < 4; ++n13) {
                    array2[n13] = macroBlock2.getYSubBlock(3, n13);
                }
                for (int n14 = 0; n14 < 4; ++n14) {
                    for (int n15 = 0; n15 < 4; ++n15) {
                        final SubBlock subBlock2 = this.ySubBlocks[n15][n14];
                        final int[][] predict3 = new int[4][4];
                        for (int n16 = 0; n16 < 4; ++n16) {
                            for (int n17 = 0; n17 < 4; ++n17) {
                                predict3[n17][n16] = array2[n14].getPredict(0, true)[3][n16];
                            }
                        }
                        subBlock2.setPredict(predict3);
                    }
                }
                break;
            }
            case 3: {
                final int n18 = vp8Frame.getMacroBlock(this.x - 1, this.y - 1).getYSubBlock(3, 3).getDest()[3][3];
                final SubBlock[] array3 = new SubBlock[4];
                final SubBlock[] array4 = new SubBlock[4];
                for (int n19 = 0; n19 < 4; ++n19) {
                    array3[n19] = macroBlock.getYSubBlock(n19, 3);
                }
                for (int n20 = 0; n20 < 4; ++n20) {
                    array4[n20] = macroBlock2.getYSubBlock(3, n20);
                }
                for (int n21 = 0; n21 < 4; ++n21) {
                    for (int n22 = 0; n22 < 4; ++n22) {
                        for (int n23 = 0; n23 < 4; ++n23) {
                            for (int n24 = 0; n24 < 4; ++n24) {
                                this.ySubBlocks[n23][n21].setPixel(n24, n22, Globals.clamp(array4[n21].getDest()[3][n22] + array3[n23].getDest()[n24][3] - n18, 255));
                            }
                        }
                    }
                }
                break;
            }
            default: {
                System.out.println("TODO predict_mb_y: " + this.yMode);
                System.exit(0);
                break;
            }
        }
    }
    
    public void recon_mb() {
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                this.ySubBlocks[j][i].reconstruct();
            }
        }
        for (int k = 0; k < 2; ++k) {
            for (int l = 0; l < 2; ++l) {
                this.uSubBlocks[l][k].reconstruct();
            }
        }
        for (int n = 0; n < 2; ++n) {
            for (int n2 = 0; n2 < 2; ++n2) {
                this.vSubBlocks[n2][n].reconstruct();
            }
        }
    }
    
    public void setFilterLevel(final int filterLevel) {
        this.filterLevel = filterLevel;
    }
    
    public void setSegmentId(final int segmentId) {
        this.segmentId = segmentId;
    }
    
    public void setSkipCoeff(final int skipCoeff) {
        this.skipCoeff = skipCoeff;
    }
    
    public void setUVFilterLevel(final int uvFilterLevel) {
        this.uVFilterLevel = uvFilterLevel;
    }
    
    public void setUvMode(final int uvMode) {
        this.uvMode = uvMode;
    }
    
    public void setYMode(final int yMode) {
        this.yMode = yMode;
    }
    
    @Override
    public String toString() {
        return "x: " + this.x + "y: " + this.y;
    }
    
    public int getSegmentId() {
        return this.segmentId;
    }
}
