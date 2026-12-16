// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.vp8;

final class LoopFilter
{
    private static int clamp(final int a) {
        return Math.max(Math.min(a, 127), -128);
    }
    
    private static int common_adjust(final boolean b, final Segment segment) {
        final int u2s = u2s(segment.P1);
        final int u2s2 = u2s(segment.P0);
        final int u2s3 = u2s(segment.Q0);
        final int u2s4 = u2s(segment.Q1);
        final int clamp = clamp((b ? clamp(u2s - u2s4) : 0) + 3 * (u2s3 - u2s2));
        final int n = clamp(clamp + 3) >> 3;
        final int n2 = clamp(clamp + 4) >> 3;
        segment.Q0 = s2u(u2s3 - n2);
        segment.P0 = s2u(u2s2 + n);
        return n2;
    }
    
    private static boolean filter_yes(final int n, final int n2, final int n3, final int n4, final int n5, final int n6, final int n7, final int n8, final int n9, final int n10) {
        return Math.abs(n6 - n7) * 2 + Math.abs(n5 - n8) / 2 <= n2 && Math.abs(n3 - n4) <= n && Math.abs(n4 - n5) <= n && Math.abs(n5 - n6) <= n && Math.abs(n10 - n9) <= n && Math.abs(n9 - n8) <= n && Math.abs(n8 - n7) <= n;
    }
    
    private static Segment getSegH(final SubBlock subBlock, final SubBlock subBlock2, final int n) {
        final Segment segment = new Segment();
        final int[][] dest = subBlock.getDest();
        final int[][] dest2 = subBlock2.getDest();
        segment.P0 = dest2[3][n];
        segment.P1 = dest2[2][n];
        segment.P2 = dest2[1][n];
        segment.P3 = dest2[0][n];
        segment.Q0 = dest[0][n];
        segment.Q1 = dest[1][n];
        segment.Q2 = dest[2][n];
        segment.Q3 = dest[3][n];
        return segment;
    }
    
    private static Segment getSegV(final SubBlock subBlock, final SubBlock subBlock2, final int n) {
        final Segment segment = new Segment();
        final int[][] dest = subBlock.getDest();
        final int[][] dest2 = subBlock2.getDest();
        segment.P0 = dest2[n][3];
        segment.P1 = dest2[n][2];
        segment.P2 = dest2[n][1];
        segment.P3 = dest2[n][0];
        segment.Q0 = dest[n][0];
        segment.Q1 = dest[n][1];
        segment.Q2 = dest[n][2];
        segment.Q3 = dest[n][3];
        return segment;
    }
    
    private static boolean hev(final int n, final int n2, final int n3, final int n4, final int n5) {
        return Math.abs(n2 - n3) > n || Math.abs(n5 - n4) > n;
    }
    
    static void loopFilterBlock(final MacroBlock macroBlock, final MacroBlock macroBlock2, final MacroBlock macroBlock3, final int n, final boolean b, final int n2) {
        if (b) {
            loopFilterSimpleBlock(macroBlock, macroBlock2, macroBlock3, n2);
        }
        else {
            loopFilterUVBlock(macroBlock, macroBlock2, macroBlock3, n2, n);
            loopFilterYBlock(macroBlock, macroBlock2, macroBlock3, n2, n);
        }
    }
    
    static void loopFilterSimpleBlock(final MacroBlock macroBlock, final MacroBlock macroBlock2, final MacroBlock macroBlock3, final int n) {
        final int filterLevel = macroBlock.getFilterLevel();
        if (filterLevel != 0) {
            int filterLevel2 = macroBlock.getFilterLevel();
            if (n > 0) {
                filterLevel2 >>= ((n > 4) ? 2 : 1);
                if (filterLevel2 > 9 - n) {
                    filterLevel2 = 9 - n;
                }
            }
            if (filterLevel2 == 0) {
                filterLevel2 = 1;
            }
            int n2 = filterLevel * 2 + filterLevel2;
            if (n2 < 1) {
                n2 = 1;
            }
            final int n3 = n2 + 4;
            if (macroBlock2 != null) {
                for (int i = 0; i < 4; ++i) {
                    final SubBlock subBlock = macroBlock.getSubBlock(SubBlock.Plane.Y1, 0, i);
                    final SubBlock subBlock2 = macroBlock2.getSubBlock(SubBlock.Plane.Y1, 3, i);
                    for (int j = 0; j < 4; ++j) {
                        final Segment segH = getSegH(subBlock, subBlock2, j);
                        simple_segment(n3, segH);
                        setSegH(subBlock, subBlock2, segH, j);
                    }
                }
            }
            if (!macroBlock.isSkip_inner_lf()) {
                for (int k = 1; k < 4; ++k) {
                    for (int l = 0; l < 4; ++l) {
                        final SubBlock subBlock3 = macroBlock.getSubBlock(SubBlock.Plane.Y1, k - 1, l);
                        final SubBlock subBlock4 = macroBlock.getSubBlock(SubBlock.Plane.Y1, k, l);
                        for (int n4 = 0; n4 < 4; ++n4) {
                            final Segment segH2 = getSegH(subBlock4, subBlock3, n4);
                            simple_segment(n2, segH2);
                            setSegH(subBlock4, subBlock3, segH2, n4);
                        }
                    }
                }
            }
            if (macroBlock3 != null) {
                for (int n5 = 0; n5 < 4; ++n5) {
                    final SubBlock subBlock5 = macroBlock3.getSubBlock(SubBlock.Plane.Y1, n5, 3);
                    final SubBlock subBlock6 = macroBlock.getSubBlock(SubBlock.Plane.Y1, n5, 0);
                    for (int n6 = 0; n6 < 4; ++n6) {
                        final Segment segV = getSegV(subBlock6, subBlock5, n6);
                        simple_segment(n3, segV);
                        setSegV(subBlock6, subBlock5, segV, n6);
                    }
                }
            }
            if (!macroBlock.isSkip_inner_lf()) {
                for (int n7 = 1; n7 < 4; ++n7) {
                    for (int n8 = 0; n8 < 4; ++n8) {
                        final SubBlock subBlock7 = macroBlock.getSubBlock(SubBlock.Plane.Y1, n8, n7 - 1);
                        final SubBlock subBlock8 = macroBlock.getSubBlock(SubBlock.Plane.Y1, n8, n7);
                        for (int n9 = 0; n9 < 4; ++n9) {
                            final Segment segV2 = getSegV(subBlock8, subBlock7, n9);
                            simple_segment(n2, segV2);
                            setSegV(subBlock8, subBlock7, segV2, n9);
                        }
                    }
                }
            }
        }
    }
    
    static void loopFilterUVBlock(final MacroBlock macroBlock, final MacroBlock macroBlock2, final MacroBlock macroBlock3, final int n, final int n2) {
        final int filterLevel = macroBlock.getFilterLevel();
        if (filterLevel != 0) {
            int filterLevel2 = macroBlock.getFilterLevel();
            if (n > 0) {
                filterLevel2 >>= ((n > 4) ? 2 : 1);
                if (filterLevel2 > 9 - n) {
                    filterLevel2 = 9 - n;
                }
            }
            if (filterLevel2 == 0) {
                filterLevel2 = 1;
            }
            int n3 = 0;
            if (n2 == 0) {
                if (filterLevel >= 40) {
                    n3 = 2;
                }
                else if (filterLevel >= 15) {
                    n3 = 1;
                }
            }
            else if (filterLevel >= 40) {
                n3 = 3;
            }
            else if (filterLevel >= 20) {
                n3 = 2;
            }
            else if (filterLevel >= 15) {
                n3 = 1;
            }
            final int n4 = (filterLevel + 2) * 2 + filterLevel2;
            final int n5 = filterLevel * 2 + filterLevel2;
            if (macroBlock2 != null) {
                for (int i = 0; i < 2; ++i) {
                    final SubBlock subBlock = macroBlock.getSubBlock(SubBlock.Plane.U, 0, i);
                    final SubBlock subBlock2 = macroBlock2.getSubBlock(SubBlock.Plane.U, 1, i);
                    final SubBlock subBlock3 = macroBlock.getSubBlock(SubBlock.Plane.V, 0, i);
                    final SubBlock subBlock4 = macroBlock2.getSubBlock(SubBlock.Plane.V, 1, i);
                    for (int j = 0; j < 4; ++j) {
                        final Segment segH = getSegH(subBlock, subBlock2, j);
                        MBfilter(n3, filterLevel2, n4, segH);
                        setSegH(subBlock, subBlock2, segH, j);
                        final Segment segH2 = getSegH(subBlock3, subBlock4, j);
                        MBfilter(n3, filterLevel2, n4, segH2);
                        setSegH(subBlock3, subBlock4, segH2, j);
                    }
                }
            }
            if (!macroBlock.isSkip_inner_lf()) {
                for (int k = 1; k < 2; ++k) {
                    for (int l = 0; l < 2; ++l) {
                        final SubBlock subBlock5 = macroBlock.getSubBlock(SubBlock.Plane.U, k - 1, l);
                        final SubBlock subBlock6 = macroBlock.getSubBlock(SubBlock.Plane.U, k, l);
                        final SubBlock subBlock7 = macroBlock.getSubBlock(SubBlock.Plane.V, k - 1, l);
                        final SubBlock subBlock8 = macroBlock.getSubBlock(SubBlock.Plane.V, k, l);
                        for (int n6 = 0; n6 < 4; ++n6) {
                            final Segment segH3 = getSegH(subBlock6, subBlock5, n6);
                            subblock_filter(n3, filterLevel2, n5, segH3);
                            setSegH(subBlock6, subBlock5, segH3, n6);
                            final Segment segH4 = getSegH(subBlock8, subBlock7, n6);
                            subblock_filter(n3, filterLevel2, n5, segH4);
                            setSegH(subBlock8, subBlock7, segH4, n6);
                        }
                    }
                }
            }
            if (macroBlock3 != null) {
                for (int n7 = 0; n7 < 2; ++n7) {
                    final SubBlock subBlock9 = macroBlock3.getSubBlock(SubBlock.Plane.U, n7, 1);
                    final SubBlock subBlock10 = macroBlock.getSubBlock(SubBlock.Plane.U, n7, 0);
                    final SubBlock subBlock11 = macroBlock3.getSubBlock(SubBlock.Plane.V, n7, 1);
                    final SubBlock subBlock12 = macroBlock.getSubBlock(SubBlock.Plane.V, n7, 0);
                    for (int n8 = 0; n8 < 4; ++n8) {
                        final Segment segV = getSegV(subBlock10, subBlock9, n8);
                        MBfilter(n3, filterLevel2, n4, segV);
                        setSegV(subBlock10, subBlock9, segV, n8);
                        final Segment segV2 = getSegV(subBlock12, subBlock11, n8);
                        MBfilter(n3, filterLevel2, n4, segV2);
                        setSegV(subBlock12, subBlock11, segV2, n8);
                    }
                }
            }
            if (!macroBlock.isSkip_inner_lf()) {
                for (int n9 = 1; n9 < 2; ++n9) {
                    for (int n10 = 0; n10 < 2; ++n10) {
                        final SubBlock subBlock13 = macroBlock.getSubBlock(SubBlock.Plane.U, n10, n9 - 1);
                        final SubBlock subBlock14 = macroBlock.getSubBlock(SubBlock.Plane.U, n10, n9);
                        final SubBlock subBlock15 = macroBlock.getSubBlock(SubBlock.Plane.V, n10, n9 - 1);
                        final SubBlock subBlock16 = macroBlock.getSubBlock(SubBlock.Plane.V, n10, n9);
                        for (int n11 = 0; n11 < 4; ++n11) {
                            final Segment segV3 = getSegV(subBlock14, subBlock13, n11);
                            subblock_filter(n3, filterLevel2, n5, segV3);
                            setSegV(subBlock14, subBlock13, segV3, n11);
                            final Segment segV4 = getSegV(subBlock16, subBlock15, n11);
                            subblock_filter(n3, filterLevel2, n5, segV4);
                            setSegV(subBlock16, subBlock15, segV4, n11);
                        }
                    }
                }
            }
        }
    }
    
    static void loopFilterYBlock(final MacroBlock macroBlock, final MacroBlock macroBlock2, final MacroBlock macroBlock3, final int n, final int n2) {
        final int filterLevel = macroBlock.getFilterLevel();
        if (filterLevel != 0) {
            int filterLevel2 = macroBlock.getFilterLevel();
            if (n > 0) {
                filterLevel2 >>= ((n > 4) ? 2 : 1);
                if (filterLevel2 > 9 - n) {
                    filterLevel2 = 9 - n;
                }
            }
            if (filterLevel2 == 0) {
                filterLevel2 = 1;
            }
            int n3 = 0;
            if (n2 == 0) {
                if (filterLevel >= 40) {
                    n3 = 2;
                }
                else if (filterLevel >= 15) {
                    n3 = 1;
                }
            }
            else if (filterLevel >= 40) {
                n3 = 3;
            }
            else if (filterLevel >= 20) {
                n3 = 2;
            }
            else if (filterLevel >= 15) {
                n3 = 1;
            }
            final int n4 = (filterLevel + 2) * 2 + filterLevel2;
            final int n5 = filterLevel * 2 + filterLevel2;
            if (macroBlock2 != null) {
                for (int i = 0; i < 4; ++i) {
                    final SubBlock subBlock = macroBlock.getSubBlock(SubBlock.Plane.Y1, 0, i);
                    final SubBlock subBlock2 = macroBlock2.getSubBlock(SubBlock.Plane.Y1, 3, i);
                    for (int j = 0; j < 4; ++j) {
                        final Segment segH = getSegH(subBlock, subBlock2, j);
                        MBfilter(n3, filterLevel2, n4, segH);
                        setSegH(subBlock, subBlock2, segH, j);
                    }
                }
            }
            if (!macroBlock.isSkip_inner_lf()) {
                for (int k = 1; k < 4; ++k) {
                    for (int l = 0; l < 4; ++l) {
                        final SubBlock subBlock3 = macroBlock.getSubBlock(SubBlock.Plane.Y1, k - 1, l);
                        final SubBlock subBlock4 = macroBlock.getSubBlock(SubBlock.Plane.Y1, k, l);
                        for (int n6 = 0; n6 < 4; ++n6) {
                            final Segment segH2 = getSegH(subBlock4, subBlock3, n6);
                            subblock_filter(n3, filterLevel2, n5, segH2);
                            setSegH(subBlock4, subBlock3, segH2, n6);
                        }
                    }
                }
            }
            if (macroBlock3 != null) {
                for (int n7 = 0; n7 < 4; ++n7) {
                    final SubBlock subBlock5 = macroBlock3.getSubBlock(SubBlock.Plane.Y1, n7, 3);
                    final SubBlock subBlock6 = macroBlock.getSubBlock(SubBlock.Plane.Y1, n7, 0);
                    for (int n8 = 0; n8 < 4; ++n8) {
                        final Segment segV = getSegV(subBlock6, subBlock5, n8);
                        MBfilter(n3, filterLevel2, n4, segV);
                        setSegV(subBlock6, subBlock5, segV, n8);
                    }
                }
            }
            if (!macroBlock.isSkip_inner_lf()) {
                for (int n9 = 1; n9 < 4; ++n9) {
                    for (int n10 = 0; n10 < 4; ++n10) {
                        final SubBlock subBlock7 = macroBlock.getSubBlock(SubBlock.Plane.Y1, n10, n9 - 1);
                        final SubBlock subBlock8 = macroBlock.getSubBlock(SubBlock.Plane.Y1, n10, n9);
                        for (int n11 = 0; n11 < 4; ++n11) {
                            final Segment segV2 = getSegV(subBlock8, subBlock7, n11);
                            subblock_filter(n3, filterLevel2, n5, segV2);
                            setSegV(subBlock8, subBlock7, segV2, n11);
                        }
                    }
                }
            }
        }
    }
    
    private static void MBfilter(final int n, final int n2, final int n3, final Segment segment) {
        final int u2s = u2s(segment.P3);
        final int u2s2 = u2s(segment.P2);
        final int u2s3 = u2s(segment.P1);
        final int u2s4 = u2s(segment.P0);
        final int u2s5 = u2s(segment.Q0);
        final int u2s6 = u2s(segment.Q1);
        final int u2s7 = u2s(segment.Q2);
        if (filter_yes(n2, n3, u2s(segment.Q3), u2s7, u2s6, u2s5, u2s4, u2s3, u2s2, u2s)) {
            if (!hev(n, u2s3, u2s4, u2s5, u2s6)) {
                final int clamp = clamp(clamp(u2s3 - u2s6) + 3 * (u2s5 - u2s4));
                final int n4 = 27 * clamp + 63 >> 7;
                segment.Q0 = s2u(u2s5 - n4);
                segment.P0 = s2u(u2s4 + n4);
                final int n5 = 18 * clamp + 63 >> 7;
                segment.Q1 = s2u(u2s6 - n5);
                segment.P1 = s2u(u2s3 + n5);
                final int n6 = 9 * clamp + 63 >> 7;
                segment.Q2 = s2u(u2s7 - n6);
                segment.P2 = s2u(u2s2 + n6);
            }
            else {
                common_adjust(true, segment);
            }
        }
    }
    
    private static int s2u(final int n) {
        return clamp(n) + 128;
    }
    
    private static void setSegH(final SubBlock subBlock, final SubBlock subBlock2, final Segment segment, final int n) {
        final int[][] dest = subBlock.getDest();
        final int[][] dest2 = subBlock2.getDest();
        dest2[3][n] = segment.P0;
        dest2[2][n] = segment.P1;
        dest2[1][n] = segment.P2;
        dest2[0][n] = segment.P3;
        dest[0][n] = segment.Q0;
        dest[1][n] = segment.Q1;
        dest[2][n] = segment.Q2;
        dest[3][n] = segment.Q3;
    }
    
    private static void setSegV(final SubBlock subBlock, final SubBlock subBlock2, final Segment segment, final int n) {
        final int[][] dest = subBlock.getDest();
        final int[][] dest2 = subBlock2.getDest();
        dest2[n][3] = segment.P0;
        dest2[n][2] = segment.P1;
        dest2[n][1] = segment.P2;
        dest2[n][0] = segment.P3;
        dest[n][0] = segment.Q0;
        dest[n][1] = segment.Q1;
        dest[n][2] = segment.Q2;
        dest[n][3] = segment.Q3;
    }
    
    private static void simple_segment(final int n, final Segment segment) {
        if (Math.abs(segment.P0 - segment.Q0) * 2 + Math.abs(segment.P1 - segment.Q1) / 2 <= n) {
            common_adjust(true, segment);
        }
    }
    
    private static void subblock_filter(final int n, final int n2, final int n3, final Segment segment) {
        final int u2s = u2s(segment.P3);
        final int u2s2 = u2s(segment.P2);
        final int u2s3 = u2s(segment.P1);
        final int u2s4 = u2s(segment.P0);
        final int u2s5 = u2s(segment.Q0);
        final int u2s6 = u2s(segment.Q1);
        if (filter_yes(n2, n3, u2s(segment.Q3), u2s(segment.Q2), u2s6, u2s5, u2s4, u2s3, u2s2, u2s)) {
            final boolean hev = hev(n, u2s3, u2s4, u2s5, u2s6);
            final int n4 = common_adjust(hev, segment) + 1 >> 1;
            if (!hev) {
                segment.Q1 = s2u(u2s6 - n4);
                segment.P1 = s2u(u2s3 + n4);
            }
        }
    }
    
    private static int u2s(final int n) {
        return n - 128;
    }
}
