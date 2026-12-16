// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.math.fast;

final class JafamaFastMath
{
    private static final boolean USE_TWO_POW_TAB = false;
    public static final double PI_SUP;
    private static final double ONE_DIV_F2 = 0.5;
    private static final double ONE_DIV_F3 = 0.16666666666666666;
    private static final double ONE_DIV_F4 = 0.041666666666666664;
    private static final double TWO_POW_24;
    private static final double TWO_POW_N24;
    private static final double TWO_POW_66;
    private static final double TWO_POW_450;
    private static final double TWO_POW_N450;
    private static final double TWO_POW_750;
    private static final double TWO_POW_N750;
    private static final int MIN_DOUBLE_EXPONENT = -1074;
    private static final int MAX_DOUBLE_EXPONENT = 1023;
    private static final double[] ONE_OVER_TWOPI_TAB;
    private static final double TWOPI_TAB0;
    private static final double TWOPI_TAB1;
    private static final double TWOPI_TAB2;
    private static final double TWOPI_TAB3;
    private static final double TWOPI_TAB4;
    private static final double INVPIO2;
    private static final double PIO2_HI;
    private static final double PIO2_LO;
    private static final double INVTWOPI;
    private static final double TWOPI_HI;
    private static final double TWOPI_LO;
    private static final double NORMALIZE_ANGLE_MAX_MEDIUM_DOUBLE;
    private static final int SIN_COS_TABS_SIZE;
    private static final double SIN_COS_DELTA_HI;
    private static final double SIN_COS_DELTA_LO;
    private static final double SIN_COS_INDEXER;
    private static final double[] sinTab;
    private static final double[] cosTab;
    private static final double SIN_COS_MAX_VALUE_FOR_INT_MODULO;
    private static final double ASIN_MAX_VALUE_FOR_TABS;
    private static final int ASIN_TABS_SIZE;
    private static final double ASIN_DELTA;
    private static final double ASIN_INDEXER;
    private static final double[] asinTab;
    private static final double[] asinDer1DivF1Tab;
    private static final double[] asinDer2DivF2Tab;
    private static final double[] asinDer3DivF3Tab;
    private static final double[] asinDer4DivF4Tab;
    private static final double ASIN_PIO2_HI;
    private static final double ASIN_PIO2_LO;
    private static final double ASIN_PS0;
    private static final double ASIN_PS1;
    private static final double ASIN_PS2;
    private static final double ASIN_PS3;
    private static final double ASIN_PS4;
    private static final double ASIN_PS5;
    private static final double ASIN_QS1;
    private static final double ASIN_QS2;
    private static final double ASIN_QS3;
    private static final double ASIN_QS4;
    private static final double ATAN_MAX_VALUE_FOR_TABS;
    private static final int ATAN_TABS_SIZE;
    private static final double ATAN_DELTA;
    private static final double ATAN_INDEXER;
    private static final double[] atanTab;
    private static final double[] atanDer1DivF1Tab;
    private static final double[] atanDer2DivF2Tab;
    private static final double[] atanDer3DivF3Tab;
    private static final double[] atanDer4DivF4Tab;
    private static final double ATAN_HI3;
    private static final double ATAN_LO3;
    private static final double ATAN_AT0;
    private static final double ATAN_AT1;
    private static final double ATAN_AT2;
    private static final double ATAN_AT3;
    private static final double ATAN_AT4;
    private static final double ATAN_AT5;
    private static final double ATAN_AT6;
    private static final double ATAN_AT7;
    private static final double ATAN_AT8;
    private static final double ATAN_AT9;
    private static final double ATAN_AT10;
    private static final double[] twoPowTab;
    
    static double cos(double a) {
        a = Math.abs(a);
        if (a > JafamaFastMath.SIN_COS_MAX_VALUE_FOR_INT_MODULO) {
            a = remainderTwoPi(a);
            if (a < 0.0) {
                a += 6.283185307179586;
            }
        }
        final int n = (int)(a * JafamaFastMath.SIN_COS_INDEXER + 0.5);
        final double n2 = a - n * JafamaFastMath.SIN_COS_DELTA_HI - n * JafamaFastMath.SIN_COS_DELTA_LO;
        final int n3 = n & JafamaFastMath.SIN_COS_TABS_SIZE - 2;
        final double n4 = JafamaFastMath.cosTab[n3];
        final double n5 = JafamaFastMath.sinTab[n3];
        return n4 + n2 * (-n5 + n2 * (-n4 * 0.5 + n2 * (n5 * 0.16666666666666666 + n2 * n4 * 0.041666666666666664)));
    }
    
    static double asin(double n) {
        boolean b;
        if (n < 0.0) {
            n = -n;
            b = true;
        }
        else {
            b = false;
        }
        if (n <= JafamaFastMath.ASIN_MAX_VALUE_FOR_TABS) {
            final int n2 = (int)(n * JafamaFastMath.ASIN_INDEXER + 0.5);
            final double n3 = n - n2 * JafamaFastMath.ASIN_DELTA;
            final double n4 = JafamaFastMath.asinTab[n2] + n3 * (JafamaFastMath.asinDer1DivF1Tab[n2] + n3 * (JafamaFastMath.asinDer2DivF2Tab[n2] + n3 * (JafamaFastMath.asinDer3DivF3Tab[n2] + n3 * JafamaFastMath.asinDer4DivF4Tab[n2])));
            return b ? (-n4) : n4;
        }
        if (n < 1.0) {
            final double a = (1.0 - n) * 0.5;
            final double n5 = a * (JafamaFastMath.ASIN_PS0 + a * (JafamaFastMath.ASIN_PS1 + a * (JafamaFastMath.ASIN_PS2 + a * (JafamaFastMath.ASIN_PS3 + a * (JafamaFastMath.ASIN_PS4 + a * JafamaFastMath.ASIN_PS5)))));
            final double n6 = 1.0 + a * (JafamaFastMath.ASIN_QS1 + a * (JafamaFastMath.ASIN_QS2 + a * (JafamaFastMath.ASIN_QS3 + a * JafamaFastMath.ASIN_QS4)));
            final double sqrt = Math.sqrt(a);
            final double n7 = sqrt + sqrt * (n5 / n6);
            final double n8 = JafamaFastMath.ASIN_PIO2_HI - (n7 + n7 - JafamaFastMath.ASIN_PIO2_LO);
            return b ? (-n8) : n8;
        }
        if (n == 1.0) {
            return b ? -1.5707963267948966 : 1.5707963267948966;
        }
        return Double.NaN;
    }
    
    static double acos(final double n) {
        return 1.5707963267948966 - asin(n);
    }
    
    static double atan(double v) {
        boolean b;
        if (v < 0.0) {
            v = -v;
            b = true;
        }
        else {
            b = false;
        }
        if (v == 1.0) {
            return b ? -0.7853981633974483 : 0.7853981633974483;
        }
        if (v <= JafamaFastMath.ATAN_MAX_VALUE_FOR_TABS) {
            final int n = (int)(v * JafamaFastMath.ATAN_INDEXER + 0.5);
            final double n2 = v - n * JafamaFastMath.ATAN_DELTA;
            final double n3 = JafamaFastMath.atanTab[n] + n2 * (JafamaFastMath.atanDer1DivF1Tab[n] + n2 * (JafamaFastMath.atanDer2DivF2Tab[n] + n2 * (JafamaFastMath.atanDer3DivF3Tab[n] + n2 * JafamaFastMath.atanDer4DivF4Tab[n])));
            return b ? (-n3) : n3;
        }
        if (v < JafamaFastMath.TWO_POW_66) {
            final double n4 = -1.0 / v;
            final double n5 = n4 * n4;
            final double n6 = n5 * n5;
            final double n7 = JafamaFastMath.ATAN_HI3 - (n4 * (n5 * (JafamaFastMath.ATAN_AT0 + n6 * (JafamaFastMath.ATAN_AT2 + n6 * (JafamaFastMath.ATAN_AT4 + n6 * (JafamaFastMath.ATAN_AT6 + n6 * (JafamaFastMath.ATAN_AT8 + n6 * JafamaFastMath.ATAN_AT10))))) + n6 * (JafamaFastMath.ATAN_AT1 + n6 * (JafamaFastMath.ATAN_AT3 + n6 * (JafamaFastMath.ATAN_AT5 + n6 * (JafamaFastMath.ATAN_AT7 + n6 * JafamaFastMath.ATAN_AT9))))) - JafamaFastMath.ATAN_LO3 - n4);
            return b ? (-n7) : n7;
        }
        if (Double.isNaN(v)) {
            return Double.NaN;
        }
        return b ? -1.5707963267948966 : 1.5707963267948966;
    }
    
    static double atan2(final double n, final double n2) {
        if (n2 > 0.0) {
            if (n == 0.0) {
                return n;
            }
            if (n2 == Double.POSITIVE_INFINITY) {
                return atan2_pinf_yyy(n);
            }
            return atan(n / n2);
        }
        else {
            if (n2 >= 0.0) {
                return atan2_zeroOrNaN_yyy(n2, n);
            }
            if (n == 0.0) {
                return signFromBit(n) * 3.141592653589793;
            }
            if (n2 == Double.NEGATIVE_INFINITY) {
                return atan2_ninf_yyy(n);
            }
            if (n > 0.0) {
                return 1.5707963267948966 + atan(-n2 / n);
            }
            if (n < 0.0) {
                return -1.5707963267948966 - atan(n2 / n);
            }
            return Double.NaN;
        }
    }
    
    static double hypot(double abs, double abs2) {
        abs = Math.abs(abs);
        abs2 = Math.abs(abs2);
        if (abs2 < abs) {
            final double n = abs;
            abs = abs2;
            abs2 = n;
        }
        else if (abs2 < abs) {
            if (abs == Double.POSITIVE_INFINITY || abs2 == Double.POSITIVE_INFINITY) {
                return Double.POSITIVE_INFINITY;
            }
            return Double.NaN;
        }
        if (abs2 - abs == abs2) {
            return abs2;
        }
        double n2;
        if (abs > JafamaFastMath.TWO_POW_450) {
            abs *= JafamaFastMath.TWO_POW_N750;
            abs2 *= JafamaFastMath.TWO_POW_N750;
            n2 = JafamaFastMath.TWO_POW_750;
        }
        else if (abs2 < JafamaFastMath.TWO_POW_N450) {
            abs *= JafamaFastMath.TWO_POW_750;
            abs2 *= JafamaFastMath.TWO_POW_750;
            n2 = JafamaFastMath.TWO_POW_N750;
        }
        else {
            n2 = 1.0;
        }
        return n2 * Math.sqrt(abs * abs + abs2 * abs2);
    }
    
    private JafamaFastMath() {
    }
    
    private static int getTabSizePower(final int n) {
        return n;
    }
    
    private static long signFromBit(final double n) {
        return Double.doubleToRawLongBits(n) >> 62 | 0x1L;
    }
    
    private static double twoPow(final int n) {
        if (n <= -1023) {
            if (n >= -1074) {
                return Double.longBitsToDouble(2251799813685248L >> -(n + 1023));
            }
            return 0.0;
        }
        else {
            if (n > 1023) {
                return Double.POSITIVE_INFINITY;
            }
            return Double.longBitsToDouble((long)(n + 1023) << 52);
        }
    }
    
    private static double twoPowNormal(final int n) {
        return Double.longBitsToDouble((long)(n + 1023) << 52);
    }
    
    private static double atan2_pinf_yyy(final double n) {
        if (n == Double.POSITIVE_INFINITY) {
            return 0.7853981633974483;
        }
        if (n == Double.NEGATIVE_INFINITY) {
            return -0.7853981633974483;
        }
        if (n > 0.0) {
            return 0.0;
        }
        if (n < 0.0) {
            return -0.0;
        }
        return Double.NaN;
    }
    
    private static double atan2_ninf_yyy(final double n) {
        if (n == Double.POSITIVE_INFINITY) {
            return 2.356194490192345;
        }
        if (n == Double.NEGATIVE_INFINITY) {
            return -2.356194490192345;
        }
        if (n > 0.0) {
            return 3.141592653589793;
        }
        if (n < 0.0) {
            return -3.141592653589793;
        }
        return Double.NaN;
    }
    
    private static double atan2_zeroOrNaN_yyy(final double n, final double n2) {
        if (n != 0.0) {
            return Double.NaN;
        }
        if (n2 == 0.0) {
            if (signFromBit(n) < 0L) {
                return signFromBit(n2) * 3.141592653589793;
            }
            return n2;
        }
        else {
            if (n2 > 0.0) {
                return 1.5707963267948966;
            }
            if (n2 < 0.0) {
                return -1.5707963267948966;
            }
            return Double.NaN;
        }
    }
    
    private static double remainderTwoPi(double n) {
        boolean b;
        if (n < 0.0) {
            b = true;
            n = -n;
        }
        else {
            b = false;
        }
        if (n <= JafamaFastMath.NORMALIZE_ANGLE_MAX_MEDIUM_DOUBLE) {
            final double n2 = (int)(n * JafamaFastMath.INVTWOPI + 0.5);
            final double n3 = n - n2 * JafamaFastMath.TWOPI_HI - n2 * JafamaFastMath.TWOPI_LO;
            return b ? (-n3) : n3;
        }
        if (n < Double.POSITIVE_INFINITY) {
            final long doubleToRawLongBits = Double.doubleToRawLongBits(n);
            final long n4 = (doubleToRawLongBits >> 52 & 0x7FFL) - 1046L;
            final double longBitsToDouble = Double.longBitsToDouble(doubleToRawLongBits - (n4 << 52));
            final double n5 = (int)longBitsToDouble;
            final double n6 = (longBitsToDouble - n5) * JafamaFastMath.TWO_POW_24;
            final double n7 = (int)n6;
            final double n8 = (n6 - n7) * JafamaFastMath.TWO_POW_24;
            final double subRemainderTwoPi = subRemainderTwoPi(n5, n7, n8, (int)n4, (n8 == 0.0) ? 2 : 3);
            return b ? (-subRemainderTwoPi) : subRemainderTwoPi;
        }
        return Double.NaN;
    }
    
    private static double subRemainderTwoPi(final double n, final double n2, final double n3, final int n4, final int n5) {
        double n6 = 0.0;
        final int n7 = n5 - 1;
        final int n8 = (n4 - 3) / 24;
        final int n9 = n4 - ((n8 << 4) + (n8 << 3)) - 24;
        final int n10 = n8 + 4;
        double n11;
        double n16;
        double n17;
        double n18;
        double n19;
        double n20;
        if (n7 == 1) {
            n11 = ((n10 >= 0) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10] : 0.0);
            final double n12 = (n10 >= 1) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 1] : 0.0;
            final double n13 = (n10 >= 2) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 2] : 0.0;
            final double n14 = (n10 >= 3) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 3] : 0.0;
            final double n15 = (n10 >= 4) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 4] : 0.0;
            n16 = n * n15 + n2 * ((n10 >= 5) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 5] : 0.0);
            n17 = n * n14 + n2 * n15;
            n18 = n * n13 + n2 * n14;
            n19 = n * n12 + n2 * n13;
            n20 = n * n11 + n2 * n12;
        }
        else {
            n6 = ((n10 >= 0) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10] : 0.0);
            n11 = ((n10 >= 1) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 1] : 0.0);
            final double n21 = (n10 >= 2) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 2] : 0.0;
            final double n22 = (n10 >= 3) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 3] : 0.0;
            final double n23 = (n10 >= 4) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 4] : 0.0;
            final double n24 = (n10 >= 5) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 5] : 0.0;
            n16 = n * n23 + n2 * n24 + n3 * ((n10 >= 6) ? JafamaFastMath.ONE_OVER_TWOPI_TAB[n10 - 6] : 0.0);
            n17 = n * n22 + n2 * n23 + n3 * n24;
            n18 = n * n21 + n2 * n22 + n3 * n23;
            n19 = n * n11 + n2 * n21 + n3 * n22;
            n20 = n * n6 + n2 * n11 + n3 * n21;
        }
        final double n25 = n20;
        final double n26 = (int)(JafamaFastMath.TWO_POW_N24 * n25);
        int n27 = (int)(n25 - JafamaFastMath.TWO_POW_24 * n26);
        final double n28 = n19 + n26;
        final double n29 = (int)(JafamaFastMath.TWO_POW_N24 * n28);
        int n30 = (int)(n28 - JafamaFastMath.TWO_POW_24 * n29);
        final double n31 = n18 + n29;
        final double n32 = (int)(JafamaFastMath.TWO_POW_N24 * n31);
        int n33 = (int)(n31 - JafamaFastMath.TWO_POW_24 * n32);
        final double n34 = n17 + n32;
        final double n35 = (int)(JafamaFastMath.TWO_POW_N24 * n34);
        int n36 = (int)(n34 - JafamaFastMath.TWO_POW_24 * n35);
        final double n37 = n16 + n35;
        final double twoPowNormal = twoPowNormal(n9);
        final double n38 = n37 * twoPowNormal % 8.0;
        double n39 = n38 - (int)n38;
        int n40;
        if (n9 > 0) {
            n36 &= 16777215 >> n9;
            n40 = n36 >> 23 - n9;
        }
        else if (n9 == 0) {
            n40 = n36 >> 23;
        }
        else if (n39 >= 0.5) {
            n40 = 2;
        }
        else {
            n40 = 0;
        }
        if (n40 > 0) {
            boolean b;
            if (n27 != 0) {
                b = true;
                n27 = 16777216 - n27;
                n30 = 16777215 - n30;
                n33 = 16777215 - n33;
                n36 = 16777215 - n36;
            }
            else if (n30 != 0) {
                b = true;
                n30 = 16777216 - n30;
                n33 = 16777215 - n33;
                n36 = 16777215 - n36;
            }
            else if (n33 != 0) {
                b = true;
                n33 = 16777216 - n33;
                n36 = 16777215 - n36;
            }
            else if (n36 != 0) {
                b = true;
                n36 = 16777216 - n36;
            }
            else {
                b = false;
            }
            if (n9 > 0) {
                switch (n9) {
                    case 1: {
                        n36 &= 0x7FFFFF;
                        break;
                    }
                    case 2: {
                        n36 &= 0x3FFFFF;
                        break;
                    }
                }
            }
            if (n40 == 2) {
                n39 = 1.0 - n39;
                if (b) {
                    n39 -= twoPowNormal;
                }
            }
        }
        int n52;
        double n55;
        if (n39 == 0.0) {
            double n41;
            if (n7 == 1) {
                n41 = n * JafamaFastMath.ONE_OVER_TWOPI_TAB[n8 + 5] + n2 * n11;
            }
            else {
                n41 = n * JafamaFastMath.ONE_OVER_TWOPI_TAB[n8 + 5] + n2 * n6 + n3 * n11;
            }
            final double n42 = n41;
            final double n43 = (int)(JafamaFastMath.TWO_POW_N24 * n42);
            n27 = (int)(n42 - JafamaFastMath.TWO_POW_24 * n43);
            final double n44 = n20 + n43;
            final double n45 = (int)(JafamaFastMath.TWO_POW_N24 * n44);
            n30 = (int)(n44 - JafamaFastMath.TWO_POW_24 * n45);
            final double n46 = n19 + n45;
            final double n47 = (int)(JafamaFastMath.TWO_POW_N24 * n46);
            n33 = (int)(n46 - JafamaFastMath.TWO_POW_24 * n47);
            final double n48 = n18 + n47;
            final double n49 = (int)(JafamaFastMath.TWO_POW_N24 * n48);
            n36 = (int)(n48 - JafamaFastMath.TWO_POW_24 * n49);
            final double n50 = n17 + n49;
            final double n51 = (int)(JafamaFastMath.TWO_POW_N24 * n50);
            n52 = (int)(n50 - JafamaFastMath.TWO_POW_24 * n51);
            final double n53 = (n16 + n51) * twoPowNormal % 8.0;
            final double n54 = n53 - (int)n53;
            if (n9 > 0) {
                n52 &= 16777215 >> n9;
                n40 = n52 >> 23 - n9;
            }
            else if (n9 == 0) {
                n40 = n52 >> 23;
            }
            else if (n54 >= 0.5) {
                n40 = 2;
            }
            else {
                n40 = 0;
            }
            if (n40 > 0) {
                if (n27 != 0) {
                    n27 = 16777216 - n27;
                    n30 = 16777215 - n30;
                    n33 = 16777215 - n33;
                    n36 = 16777215 - n36;
                    n52 = 16777215 - n52;
                }
                else if (n30 != 0) {
                    n30 = 16777216 - n30;
                    n33 = 16777215 - n33;
                    n36 = 16777215 - n36;
                    n52 = 16777215 - n52;
                }
                else if (n33 != 0) {
                    n33 = 16777216 - n33;
                    n36 = 16777215 - n36;
                    n52 = 16777215 - n52;
                }
                else if (n36 != 0) {
                    n36 = 16777216 - n36;
                    n52 = 16777215 - n52;
                }
                else if (n52 != 0) {
                    n52 = 16777216 - n52;
                }
                if (n9 > 0) {
                    switch (n9) {
                        case 1: {
                            n52 &= 0x7FFFFF;
                            break;
                        }
                        case 2: {
                            n52 &= 0x3FFFFF;
                            break;
                        }
                    }
                }
            }
            n55 = twoPowNormal * JafamaFastMath.TWO_POW_N24;
        }
        else {
            n52 = (int)(n39 / twoPowNormal);
            n55 = twoPowNormal;
        }
        final double n56 = n55 * n52;
        final double n57 = n55 * JafamaFastMath.TWO_POW_N24;
        final double n58 = n57 * n36;
        final double n59 = n57 * JafamaFastMath.TWO_POW_N24;
        final double n60 = n59 * n33;
        final double n61 = n59 * JafamaFastMath.TWO_POW_N24;
        final double n62 = n61 * n30;
        final double n63 = n61 * JafamaFastMath.TWO_POW_N24;
        final double n64 = n63 * n27;
        final double n65 = n63 * JafamaFastMath.TWO_POW_N24;
        final double n66 = JafamaFastMath.TWOPI_TAB0 * n56 + (JafamaFastMath.TWOPI_TAB0 * n58 + JafamaFastMath.TWOPI_TAB1 * n56) + (JafamaFastMath.TWOPI_TAB0 * n60 + JafamaFastMath.TWOPI_TAB1 * n58 + JafamaFastMath.TWOPI_TAB2 * n56) + (JafamaFastMath.TWOPI_TAB0 * n62 + JafamaFastMath.TWOPI_TAB1 * n60 + JafamaFastMath.TWOPI_TAB2 * n58 + JafamaFastMath.TWOPI_TAB3 * n56) + (JafamaFastMath.TWOPI_TAB0 * n64 + JafamaFastMath.TWOPI_TAB1 * n62 + JafamaFastMath.TWOPI_TAB2 * n60 + JafamaFastMath.TWOPI_TAB3 * n58 + JafamaFastMath.TWOPI_TAB4 * n56);
        return (n40 == 0) ? n66 : (-n66);
    }
    
    private static void init() {
        final int n = (JafamaFastMath.SIN_COS_TABS_SIZE - 1) / 2;
        final int n2 = 2 * n;
        final int n3 = n / 2;
        final int n4 = 3 * n / 2;
        for (int i = 0; i < JafamaFastMath.SIN_COS_TABS_SIZE; ++i) {
            final double n5 = i * JafamaFastMath.SIN_COS_DELTA_HI + i * JafamaFastMath.SIN_COS_DELTA_LO;
            double sin = Math.sin(n5);
            double cos = Math.cos(n5);
            if (i == n) {
                sin = 0.0;
            }
            else if (i == n2) {
                sin = 0.0;
            }
            else if (i == n3) {
                cos = 0.0;
            }
            else if (i == n4) {
                cos = 0.0;
            }
            JafamaFastMath.sinTab[i] = sin;
            JafamaFastMath.cosTab[i] = cos;
        }
        for (int j = 0; j < JafamaFastMath.ASIN_TABS_SIZE; ++j) {
            final double a = j * JafamaFastMath.ASIN_DELTA;
            final double a2 = 1.0 / (1.0 - a * a);
            final double sqrt = Math.sqrt(a2);
            final double n6 = sqrt * a2;
            final double n7 = n6 * a2;
            final double n8 = n7 * a2;
            JafamaFastMath.asinTab[j] = Math.asin(a);
            JafamaFastMath.asinDer1DivF1Tab[j] = sqrt;
            JafamaFastMath.asinDer2DivF2Tab[j] = a * n6 * 0.5;
            JafamaFastMath.asinDer3DivF3Tab[j] = (1.0 + 2.0 * a * a) * n7 * 0.16666666666666666;
            JafamaFastMath.asinDer4DivF4Tab[j] = (5.0 + 2.0 * a * (2.0 + a * (5.0 - 2.0 * a))) * n8 * 0.041666666666666664;
        }
        for (int k = 0; k < JafamaFastMath.ATAN_TABS_SIZE; ++k) {
            final double a3 = k * JafamaFastMath.ATAN_DELTA;
            final double n9 = 1.0 / (1.0 + a3 * a3);
            final double n10 = n9 * n9;
            final double n11 = n10 * n9;
            final double n12 = n10 * n10;
            JafamaFastMath.atanTab[k] = Math.atan(a3);
            JafamaFastMath.atanDer1DivF1Tab[k] = n9;
            JafamaFastMath.atanDer2DivF2Tab[k] = -2.0 * a3 * n10 * 0.5;
            JafamaFastMath.atanDer3DivF3Tab[k] = (-2.0 + 6.0 * a3 * a3) * n11 * 0.16666666666666666;
            JafamaFastMath.atanDer4DivF4Tab[k] = 24.0 * a3 * (1.0 - a3 * a3) * n12 * 0.041666666666666664;
        }
    }
    
    static {
        PI_SUP = Double.longBitsToDouble(Double.doubleToRawLongBits(3.141592653589793) + 1L);
        TWO_POW_24 = twoPow(24);
        TWO_POW_N24 = twoPow(-24);
        TWO_POW_66 = twoPow(66);
        TWO_POW_450 = twoPow(450);
        TWO_POW_N450 = twoPow(-450);
        TWO_POW_750 = twoPow(750);
        TWO_POW_N750 = twoPow(-750);
        ONE_OVER_TWOPI_TAB = new double[] { 2670176.0, 1.4390161E7, 346751.0, 644596.0, 8211767.0, 7354072.0, 1.0839631E7, 1106960.0, 8361048.0, 1.539883E7, 1.5816813E7, 1.317979E7, 9474932.0, 1.2059026E7, 4962946.0, 7627911.0, 4163450.0, 1.3053002E7, 6934458.0, 2133373.0, 4959953.0, 2177639.0, 1837485.0, 1564560.0, 5137525.0, 9330900.0, 1.3532455E7, 2168802.0, 1.5695434E7, 968702.0, 2490359.0, 8480259.0, 1.65017E7, 6477442.0, 1.0176475E7, 5087155.0, 1.3234882E7, 7197649.0, 9427367.0, 9960075.0, 6113774.0, 1.1664121E7, 8150735.0, 4312701.0, 1.4849188E7, 1.2229374E7, 1.4150727E7 };
        TWOPI_TAB0 = Double.longBitsToDouble(4618760255839404032L);
        TWOPI_TAB1 = Double.longBitsToDouble(4509304086968926208L);
        TWOPI_TAB2 = Double.longBitsToDouble(4402346256551116800L);
        TWOPI_TAB3 = Double.longBitsToDouble(4294406894572797952L);
        TWOPI_TAB4 = Double.longBitsToDouble(4183874305429340160L);
        INVPIO2 = Double.longBitsToDouble(4603909380684499075L);
        PIO2_HI = Double.longBitsToDouble(4609753056924401664L);
        PIO2_LO = Double.longBitsToDouble(4454258360616903473L);
        INVTWOPI = JafamaFastMath.INVPIO2 / 4.0;
        TWOPI_HI = 4.0 * JafamaFastMath.PIO2_HI;
        TWOPI_LO = 4.0 * JafamaFastMath.PIO2_LO;
        NORMALIZE_ANGLE_MAX_MEDIUM_DOUBLE = StrictMath.pow(2.0, 20.0) * 6.283185307179586;
        SIN_COS_TABS_SIZE = (1 << getTabSizePower(11)) + 1;
        SIN_COS_DELTA_HI = JafamaFastMath.TWOPI_HI / (JafamaFastMath.SIN_COS_TABS_SIZE - 1);
        SIN_COS_DELTA_LO = JafamaFastMath.TWOPI_LO / (JafamaFastMath.SIN_COS_TABS_SIZE - 1);
        SIN_COS_INDEXER = 1.0 / (JafamaFastMath.SIN_COS_DELTA_HI + JafamaFastMath.SIN_COS_DELTA_LO);
        sinTab = new double[JafamaFastMath.SIN_COS_TABS_SIZE];
        cosTab = new double[JafamaFastMath.SIN_COS_TABS_SIZE];
        SIN_COS_MAX_VALUE_FOR_INT_MODULO = 4194303.0 / JafamaFastMath.SIN_COS_INDEXER * 0.99;
        ASIN_MAX_VALUE_FOR_TABS = StrictMath.sin(Math.toRadians(73.0));
        ASIN_TABS_SIZE = (1 << getTabSizePower(13)) + 1;
        ASIN_DELTA = JafamaFastMath.ASIN_MAX_VALUE_FOR_TABS / (JafamaFastMath.ASIN_TABS_SIZE - 1);
        ASIN_INDEXER = 1.0 / JafamaFastMath.ASIN_DELTA;
        asinTab = new double[JafamaFastMath.ASIN_TABS_SIZE];
        asinDer1DivF1Tab = new double[JafamaFastMath.ASIN_TABS_SIZE];
        asinDer2DivF2Tab = new double[JafamaFastMath.ASIN_TABS_SIZE];
        asinDer3DivF3Tab = new double[JafamaFastMath.ASIN_TABS_SIZE];
        asinDer4DivF4Tab = new double[JafamaFastMath.ASIN_TABS_SIZE];
        ASIN_PIO2_HI = Double.longBitsToDouble(4609753056924675352L);
        ASIN_PIO2_LO = Double.longBitsToDouble(4364452196894661639L);
        ASIN_PS0 = Double.longBitsToDouble(4595172819793696085L);
        ASIN_PS1 = Double.longBitsToDouble(-4623835544539140227L);
        ASIN_PS2 = Double.longBitsToDouble(4596417465768494165L);
        ASIN_PS3 = Double.longBitsToDouble(-4637438604930937029L);
        ASIN_PS4 = Double.longBitsToDouble(4560439845004096136L);
        ASIN_PS5 = Double.longBitsToDouble(4540259411154564873L);
        ASIN_QS1 = Double.longBitsToDouble(-4610777653840302773L);
        ASIN_QS2 = Double.longBitsToDouble(4611733184086379208L);
        ASIN_QS3 = Double.longBitsToDouble(-4618997306433404583L);
        ASIN_QS4 = Double.longBitsToDouble(4590215604441354882L);
        ATAN_MAX_VALUE_FOR_TABS = StrictMath.tan(Math.toRadians(74.0));
        ATAN_TABS_SIZE = (1 << getTabSizePower(12)) + 1;
        ATAN_DELTA = JafamaFastMath.ATAN_MAX_VALUE_FOR_TABS / (JafamaFastMath.ATAN_TABS_SIZE - 1);
        ATAN_INDEXER = 1.0 / JafamaFastMath.ATAN_DELTA;
        atanTab = new double[JafamaFastMath.ATAN_TABS_SIZE];
        atanDer1DivF1Tab = new double[JafamaFastMath.ATAN_TABS_SIZE];
        atanDer2DivF2Tab = new double[JafamaFastMath.ATAN_TABS_SIZE];
        atanDer3DivF3Tab = new double[JafamaFastMath.ATAN_TABS_SIZE];
        atanDer4DivF4Tab = new double[JafamaFastMath.ATAN_TABS_SIZE];
        ATAN_HI3 = Double.longBitsToDouble(4609753056924675352L);
        ATAN_LO3 = Double.longBitsToDouble(4364452196894661639L);
        ATAN_AT0 = Double.longBitsToDouble(4599676419421066509L);
        ATAN_AT1 = Double.longBitsToDouble(-4626998257160492092L);
        ATAN_AT2 = Double.longBitsToDouble(4594314991288484863L);
        ATAN_AT3 = Double.longBitsToDouble(-4630701217362536847L);
        ATAN_AT4 = Double.longBitsToDouble(4591215095208222830L);
        ATAN_AT5 = Double.longBitsToDouble(-4633165035261879699L);
        ATAN_AT6 = Double.longBitsToDouble(4589464229703073105L);
        ATAN_AT7 = Double.longBitsToDouble(-4634804155249132134L);
        ATAN_AT8 = Double.longBitsToDouble(4587333258118041067L);
        ATAN_AT9 = Double.longBitsToDouble(-4637946461342241745L);
        ATAN_AT10 = Double.longBitsToDouble(4580351289466214929L);
        twoPowTab = null;
        init();
    }
}
