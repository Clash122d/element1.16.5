// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.io.PrintStream;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class FastMath
{
    public static final double PI = 3.141592653589793;
    public static final double E = 2.718281828459045;
    static final int EXP_INT_TABLE_MAX_INDEX = 750;
    static final int EXP_INT_TABLE_LEN = 1500;
    static final int LN_MANT_LEN = 1024;
    static final int EXP_FRAC_TABLE_LEN = 1025;
    private static final double LOG_MAX_VALUE;
    private static final boolean RECOMPUTE_TABLES_AT_RUNTIME = false;
    private static final double LN_2_A = 0.6931470632553101;
    private static final double LN_2_B = 1.1730463525082348E-7;
    private static final double[][] LN_QUICK_COEF;
    private static final double[][] LN_HI_PREC_COEF;
    private static final int SINE_TABLE_LEN = 14;
    private static final double[] SINE_TABLE_A;
    private static final double[] SINE_TABLE_B;
    private static final double[] COSINE_TABLE_A;
    private static final double[] COSINE_TABLE_B;
    private static final double[] TANGENT_TABLE_A;
    private static final double[] TANGENT_TABLE_B;
    private static final long[] RECIP_2PI;
    private static final long[] PI_O_4_BITS;
    private static final double[] EIGHTHS;
    private static final double[] CBRTTWO;
    private static final long HEX_40000000 = 1073741824L;
    private static final long MASK_30BITS = -1073741824L;
    private static final int MASK_NON_SIGN_INT = Integer.MAX_VALUE;
    private static final long MASK_NON_SIGN_LONG = Long.MAX_VALUE;
    private static final long MASK_DOUBLE_EXPONENT = 9218868437227405312L;
    private static final long MASK_DOUBLE_MANTISSA = 4503599627370495L;
    private static final long IMPLICIT_HIGH_BIT = 4503599627370496L;
    private static final double TWO_POWER_52 = 4.503599627370496E15;
    private static final double F_1_3 = 0.3333333333333333;
    private static final double F_1_5 = 0.2;
    private static final double F_1_7 = 0.14285714285714285;
    private static final double F_1_9 = 0.1111111111111111;
    private static final double F_1_11 = 0.09090909090909091;
    private static final double F_1_13 = 0.07692307692307693;
    private static final double F_1_15 = 0.06666666666666667;
    private static final double F_1_17 = 0.058823529411764705;
    private static final double F_3_4 = 0.75;
    private static final double F_15_16 = 0.9375;
    private static final double F_13_14 = 0.9285714285714286;
    private static final double F_11_12 = 0.9166666666666666;
    private static final double F_9_10 = 0.9;
    private static final double F_7_8 = 0.875;
    private static final double F_5_6 = 0.8333333333333334;
    private static final double F_1_2 = 0.5;
    private static final double F_1_4 = 0.25;
    
    private FastMath() {
    }
    
    private static double doubleHighPart(final double n) {
        if (n > -Precision.SAFE_MIN && n < Precision.SAFE_MIN) {
            return n;
        }
        return Double.longBitsToDouble(Double.doubleToRawLongBits(n) & 0xFFFFFFFFC0000000L);
    }
    
    public static double sqrt(final double a) {
        return Math.sqrt(a);
    }
    
    public static double cosh(double n) {
        if (n != n) {
            return n;
        }
        if (n > 20.0) {
            if (n >= FastMath.LOG_MAX_VALUE) {
                final double exp = exp(0.5 * n);
                return 0.5 * exp * exp;
            }
            return 0.5 * exp(n);
        }
        else {
            if (n >= -20.0) {
                final double[] array = new double[2];
                if (n < 0.0) {
                    n = -n;
                }
                exp(n, 0.0, array);
                final double n2 = array[0] + array[1];
                final double n3 = -(n2 - array[0] - array[1]);
                final double n4 = n2 * 1.073741824E9;
                final double n5 = n2 + n4 - n4;
                final double n6 = n2 - n5;
                final double n7 = 1.0 / n2;
                final double n8 = n7 * 1.073741824E9;
                final double n9 = n7 + n8 - n8;
                final double n10 = n7 - n9;
                final double n11 = n10 + (1.0 - n5 * n9 - n5 * n10 - n6 * n9 - n6 * n10) * n7 + -n3 * n7 * n7;
                final double n12 = n2 + n9;
                final double n13 = n3 + -(n12 - n2 - n9);
                final double n14 = n12;
                final double n15 = n14 + n11;
                return (n15 + (n13 + -(n15 - n14 - n11))) * 0.5;
            }
            if (n <= -FastMath.LOG_MAX_VALUE) {
                final double exp2 = exp(-0.5 * n);
                return 0.5 * exp2 * exp2;
            }
            return 0.5 * exp(-n);
        }
    }
    
    public static double sinh(double n) {
        boolean b = false;
        if (n != n) {
            return n;
        }
        if (n > 20.0) {
            if (n >= FastMath.LOG_MAX_VALUE) {
                final double exp = exp(0.5 * n);
                return 0.5 * exp * exp;
            }
            return 0.5 * exp(n);
        }
        else if (n < -20.0) {
            if (n <= -FastMath.LOG_MAX_VALUE) {
                final double exp2 = exp(-0.5 * n);
                return -0.5 * exp2 * exp2;
            }
            return -0.5 * exp(-n);
        }
        else {
            if (n == 0.0) {
                return n;
            }
            if (n < 0.0) {
                n = -n;
                b = true;
            }
            double n18;
            if (n > 0.25) {
                final double[] array = new double[2];
                exp(n, 0.0, array);
                final double n2 = array[0] + array[1];
                final double n3 = -(n2 - array[0] - array[1]);
                final double n4 = n2 * 1.073741824E9;
                final double n5 = n2 + n4 - n4;
                final double n6 = n2 - n5;
                final double n7 = 1.0 / n2;
                final double n8 = n7 * 1.073741824E9;
                final double n9 = n7 + n8 - n8;
                final double n10 = n7 - n9;
                final double n11 = n10 + (1.0 - n5 * n9 - n5 * n10 - n6 * n9 - n6 * n10) * n7 + -n3 * n7 * n7;
                final double n12 = -n9;
                final double n13 = -n11;
                final double n14 = n2 + n12;
                final double n15 = n3 + -(n14 - n2 - n12);
                final double n16 = n14;
                final double n17 = n16 + n13;
                n18 = (n17 + (n15 + -(n17 - n16 - n13))) * 0.5;
            }
            else {
                final double[] array2 = new double[2];
                expm1(n, array2);
                final double n19 = array2[0] + array2[1];
                final double n20 = -(n19 - array2[0] - array2[1]);
                final double n21 = 1.0 + n19;
                final double n22 = 1.0 / n21;
                final double n23 = -(n21 - 1.0 - n19) + n20;
                final double n24 = n19 * n22;
                final double n25 = n24 * 1.073741824E9;
                final double n26 = n24 + n25 - n25;
                final double n27 = n24 - n26;
                final double n28 = n21 * 1.073741824E9;
                final double n29 = n21 + n28 - n28;
                final double n30 = n21 - n29;
                final double n31 = n27 + (n19 - n29 * n26 - n29 * n27 - n30 * n26 - n30 * n27) * n22 + n20 * n22 + -n19 * n23 * n22 * n22;
                final double n32 = n19 + n26;
                final double n33 = n20 + -(n32 - n19 - n26);
                final double n34 = n32;
                final double n35 = n34 + n31;
                n18 = (n35 + (n33 + -(n35 - n34 - n31))) * 0.5;
            }
            if (b) {
                n18 = -n18;
            }
            return n18;
        }
    }
    
    public static double tanh(double n) {
        boolean b = false;
        if (n != n) {
            return n;
        }
        if (n > 20.0) {
            return 1.0;
        }
        if (n < -20.0) {
            return -1.0;
        }
        if (n == 0.0) {
            return n;
        }
        if (n < 0.0) {
            n = -n;
            b = true;
        }
        double n21;
        if (n >= 0.5) {
            final double[] array = new double[2];
            exp(n * 2.0, 0.0, array);
            final double n2 = array[0] + array[1];
            final double n3 = -(n2 - array[0] - array[1]);
            final double n4 = -1.0 + n2;
            final double n5 = -(n4 + 1.0 - n2);
            final double n6 = n4 + n3;
            final double n7 = n5 + -(n6 - n4 - n3);
            final double n8 = n6;
            final double n9 = 1.0 + n2;
            final double n10 = -(n9 - 1.0 - n2);
            final double n11 = n9 + n3;
            final double n12 = n10 + -(n11 - n9 - n3);
            final double n13 = n11;
            final double n14 = n13 * 1.073741824E9;
            final double n15 = n13 + n14 - n14;
            final double n16 = n13 - n15;
            final double n17 = n8 / n13;
            final double n18 = n17 * 1.073741824E9;
            final double n19 = n17 + n18 - n18;
            final double n20 = n17 - n19;
            n21 = n19 + (n20 + (n8 - n15 * n19 - n15 * n20 - n16 * n19 - n16 * n20) / n13 + n7 / n13 + -n12 * n8 / n13 / n13);
        }
        else {
            final double[] array2 = new double[2];
            expm1(n * 2.0, array2);
            final double n22 = array2[0] + array2[1];
            final double n23 = -(n22 - array2[0] - array2[1]);
            final double n24 = n22;
            final double n25 = n23;
            final double n26 = 2.0 + n22;
            final double n27 = -(n26 - 2.0 - n22);
            final double n28 = n26 + n23;
            final double n29 = n27 + -(n28 - n26 - n23);
            final double n30 = n28;
            final double n31 = n30 * 1.073741824E9;
            final double n32 = n30 + n31 - n31;
            final double n33 = n30 - n32;
            final double n34 = n24 / n30;
            final double n35 = n34 * 1.073741824E9;
            final double n36 = n34 + n35 - n35;
            final double n37 = n34 - n36;
            n21 = n36 + (n37 + (n24 - n32 * n36 - n32 * n37 - n33 * n36 - n33 * n37) / n30 + n25 / n30 + -n29 * n24 / n30 / n30);
        }
        if (b) {
            n21 = -n21;
        }
        return n21;
    }
    
    public static double acosh(final double n) {
        return log(n + sqrt(n * n - 1.0));
    }
    
    public static double asinh(double n) {
        boolean b = false;
        if (n < 0.0) {
            b = true;
            n = -n;
        }
        double log;
        if (n > 0.167) {
            log = log(sqrt(n * n + 1.0) + n);
        }
        else {
            final double n2 = n * n;
            if (n > 0.097) {
                log = n * (1.0 - n2 * (0.3333333333333333 - n2 * (0.2 - n2 * (0.14285714285714285 - n2 * (0.1111111111111111 - n2 * (0.09090909090909091 - n2 * (0.07692307692307693 - n2 * (0.06666666666666667 - n2 * 0.058823529411764705 * 0.9375) * 0.9285714285714286) * 0.9166666666666666) * 0.9) * 0.875) * 0.8333333333333334) * 0.75) * 0.5);
            }
            else if (n > 0.036) {
                log = n * (1.0 - n2 * (0.3333333333333333 - n2 * (0.2 - n2 * (0.14285714285714285 - n2 * (0.1111111111111111 - n2 * (0.09090909090909091 - n2 * 0.07692307692307693 * 0.9166666666666666) * 0.9) * 0.875) * 0.8333333333333334) * 0.75) * 0.5);
            }
            else if (n > 0.0036) {
                log = n * (1.0 - n2 * (0.3333333333333333 - n2 * (0.2 - n2 * (0.14285714285714285 - n2 * 0.1111111111111111 * 0.875) * 0.8333333333333334) * 0.75) * 0.5);
            }
            else {
                log = n * (1.0 - n2 * (0.3333333333333333 - n2 * 0.2 * 0.75) * 0.5);
            }
        }
        return b ? (-log) : log;
    }
    
    public static double atanh(double n) {
        boolean b = false;
        if (n < 0.0) {
            b = true;
            n = -n;
        }
        double n2;
        if (n > 0.15) {
            n2 = 0.5 * log((1.0 + n) / (1.0 - n));
        }
        else {
            final double n3 = n * n;
            if (n > 0.087) {
                n2 = n * (1.0 + n3 * (0.3333333333333333 + n3 * (0.2 + n3 * (0.14285714285714285 + n3 * (0.1111111111111111 + n3 * (0.09090909090909091 + n3 * (0.07692307692307693 + n3 * (0.06666666666666667 + n3 * 0.058823529411764705))))))));
            }
            else if (n > 0.031) {
                n2 = n * (1.0 + n3 * (0.3333333333333333 + n3 * (0.2 + n3 * (0.14285714285714285 + n3 * (0.1111111111111111 + n3 * (0.09090909090909091 + n3 * 0.07692307692307693))))));
            }
            else if (n > 0.003) {
                n2 = n * (1.0 + n3 * (0.3333333333333333 + n3 * (0.2 + n3 * (0.14285714285714285 + n3 * 0.1111111111111111))));
            }
            else {
                n2 = n * (1.0 + n3 * (0.3333333333333333 + n3 * 0.2));
            }
        }
        return b ? (-n2) : n2;
    }
    
    public static double signum(final double n) {
        return (n < 0.0) ? -1.0 : ((n > 0.0) ? 1.0 : n);
    }
    
    public static float signum(final float n) {
        return (n < 0.0f) ? -1.0f : ((n > 0.0f) ? 1.0f : n);
    }
    
    public static double nextUp(final double n) {
        return nextAfter(n, Double.POSITIVE_INFINITY);
    }
    
    public static float nextUp(final float n) {
        return nextAfter(n, Double.POSITIVE_INFINITY);
    }
    
    public static double nextDown(final double n) {
        return nextAfter(n, Double.NEGATIVE_INFINITY);
    }
    
    public static float nextDown(final float n) {
        return nextAfter(n, Double.NEGATIVE_INFINITY);
    }
    
    public static double random() {
        return Math.random();
    }
    
    public static double exp(final double n) {
        return exp(n, 0.0, null);
    }
    
    private static double exp(final double n, final double n2, final double[] array) {
        int n3 = (int)n;
        if (n < 0.0) {
            if (n < -746.0) {
                if (array != null) {
                    array[1] = (array[0] = 0.0);
                }
                return 0.0;
            }
            if (n3 < -709) {
                final double n4 = exp(n + 40.19140625, n2, array) / 2.8504009514401178E17;
                if (array != null) {
                    final int n5 = 0;
                    array[n5] /= 2.8504009514401178E17;
                    final int n6 = 1;
                    array[n6] /= 2.8504009514401178E17;
                }
                return n4;
            }
            if (n3 == -709) {
                final double n7 = exp(n + 1.494140625, n2, array) / 4.455505956692757;
                if (array != null) {
                    final int n8 = 0;
                    array[n8] /= 4.455505956692757;
                    final int n9 = 1;
                    array[n9] /= 4.455505956692757;
                }
                return n7;
            }
            --n3;
        }
        else if (n3 > 709) {
            if (array != null) {
                array[0] = Double.POSITIVE_INFINITY;
                array[1] = 0.0;
            }
            return Double.POSITIVE_INFINITY;
        }
        final double n10 = FastMath$ExpIntTable.EXP_INT_TABLE_A[750 + n3];
        final double n11 = FastMath$ExpIntTable.EXP_INT_TABLE_B[750 + n3];
        final int n12 = (int)((n - n3) * 1024.0);
        final double n13 = FastMath$ExpFracTable.EXP_FRAC_TABLE_A[n12];
        final double n14 = FastMath$ExpFracTable.EXP_FRAC_TABLE_B[n12];
        final double n15 = n - (n3 + n12 / 1024.0);
        final double n16 = (((0.04168701738764507 * n15 + 0.1666666505023083) * n15 + 0.5000000000042687) * n15 + 1.0) * n15 - 3.940510424527919E-20;
        final double n17 = n10 * n13;
        final double n18 = n10 * n14 + n11 * n13 + n11 * n14;
        final double n19 = n18 + n17;
        if (n19 == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        }
        double n20;
        if (n2 != 0.0) {
            n20 = n19 * n2 * n16 + n19 * n2 + n19 * n16 + n18 + n17;
        }
        else {
            n20 = n19 * n16 + n18 + n17;
        }
        if (array != null) {
            array[0] = n17;
            array[1] = n19 * n2 * n16 + n19 * n2 + n19 * n16 + n18;
        }
        return n20;
    }
    
    public static double expm1(final double n) {
        return expm1(n, null);
    }
    
    private static double expm1(double n, final double[] array) {
        if (n != n || n == 0.0) {
            return n;
        }
        if (n > -1.0 && n < 1.0) {
            boolean b = false;
            if (n < 0.0) {
                n = -n;
                b = true;
            }
            final int n2 = (int)(n * 1024.0);
            final double n3 = FastMath$ExpFracTable.EXP_FRAC_TABLE_A[n2] - 1.0;
            final double n4 = FastMath$ExpFracTable.EXP_FRAC_TABLE_B[n2];
            final double n5 = n3 + n4;
            final double n6 = -(n5 - n3 - n4);
            final double n7 = n5;
            final double n8 = n7 * 1.073741824E9;
            final double n9 = n7 + n8 - n8;
            final double n10 = n6 + (n7 - n9);
            final double n11 = n - n2 / 1024.0;
            final double n12 = (((0.008336750013465571 * n11 + 0.041666663879186654) * n11 + 0.16666666666745392) * n11 + 0.49999999999999994) * n11 * n11;
            final double n13 = n11;
            final double n14 = n13 + n12;
            final double n15 = -(n14 - n13 - n12);
            final double n16 = n14;
            final double n17 = n16 * 1.073741824E9;
            final double n18 = n16 + n17 - n17;
            final double n19 = n15 + (n16 - n18);
            final double n20 = n18;
            final double n21 = n20 * n9;
            final double n22 = n21 + n20 * n10;
            final double n23 = -(n22 - n21 - n20 * n10);
            final double n24 = n22;
            final double n25 = n24 + n19 * n9;
            final double n26 = n23 + -(n25 - n24 - n19 * n9);
            final double n27 = n25;
            final double n28 = n27 + n19 * n10;
            final double n29 = n26 + -(n28 - n27 - n19 * n10);
            final double n30 = n28;
            final double n31 = n30 + n9;
            final double n32 = n29 + -(n31 - n9 - n30);
            final double n33 = n31;
            final double n34 = n33 + n20;
            final double n35 = n32 + -(n34 - n33 - n20);
            final double n36 = n34;
            final double n37 = n36 + n10;
            final double n38 = n35 + -(n37 - n36 - n10);
            final double n39 = n37;
            final double n40 = n39 + n19;
            double n41 = n38 + -(n40 - n39 - n19);
            double n42 = n40;
            if (b) {
                final double n43 = 1.0 + n42;
                final double n44 = 1.0 / n43;
                final double n45 = -(n43 - 1.0 - n42) + n41;
                final double n46 = n42 * n44;
                final double n47 = n46 * 1.073741824E9;
                final double n48 = n46 + n47 - n47;
                final double n49 = n46 - n48;
                final double n50 = n43 * 1.073741824E9;
                final double n51 = n43 + n50 - n50;
                final double n52 = n43 - n51;
                final double n53 = n49 + (n42 - n51 * n48 - n51 * n49 - n52 * n48 - n52 * n49) * n44 + n41 * n44 + -n42 * n45 * n44 * n44;
                n42 = -n48;
                n41 = -n53;
            }
            if (array != null) {
                array[0] = n42;
                array[1] = n41;
            }
            return n42 + n41;
        }
        final double[] array2 = new double[2];
        exp(n, 0.0, array2);
        if (n > 0.0) {
            return -1.0 + array2[0] + array2[1];
        }
        final double n54 = -1.0 + array2[0];
        return n54 + (-(n54 + 1.0 - array2[0]) + array2[1]);
    }
    
    public static double log(final double n) {
        return log(n, null);
    }
    
    private static double log(final double n, final double[] array) {
        if (n == 0.0) {
            return Double.NEGATIVE_INFINITY;
        }
        long doubleToRawLongBits = Double.doubleToRawLongBits(n);
        if (((doubleToRawLongBits & Long.MIN_VALUE) != 0x0L || n != n) && n != 0.0) {
            if (array != null) {
                array[0] = Double.NaN;
            }
            return Double.NaN;
        }
        if (n == Double.POSITIVE_INFINITY) {
            if (array != null) {
                array[0] = Double.POSITIVE_INFINITY;
            }
            return Double.POSITIVE_INFINITY;
        }
        int n2 = (int)(doubleToRawLongBits >> 52) - 1023;
        if ((doubleToRawLongBits & 0x7FF0000000000000L) == 0x0L) {
            if (n == 0.0) {
                if (array != null) {
                    array[0] = Double.NEGATIVE_INFINITY;
                }
                return Double.NEGATIVE_INFINITY;
            }
            for (doubleToRawLongBits <<= 1; (doubleToRawLongBits & 0x10000000000000L) == 0x0L; doubleToRawLongBits <<= 1) {
                --n2;
            }
        }
        if ((n2 == -1 || n2 == 0) && n < 1.01 && n > 0.99 && array == null) {
            final double n3 = n - 1.0;
            final double n4 = n3 * 1.073741824E9;
            final double n5 = n3 + n4 - n4;
            final double n6 = n3 - n5;
            final double n7 = n5;
            final double n8 = n6;
            final double[] array2 = FastMath.LN_QUICK_COEF[FastMath.LN_QUICK_COEF.length - 1];
            double n9 = array2[0];
            double n10 = array2[1];
            for (int i = FastMath.LN_QUICK_COEF.length - 2; i >= 0; --i) {
                final double n11 = n9 * n7;
                final double n12 = n9 * n8 + n10 * n7 + n10 * n8;
                final double n13 = n11 * 1.073741824E9;
                final double n14 = n11 + n13 - n13;
                final double n15 = n11 - n14 + n12;
                final double[] array3 = FastMath.LN_QUICK_COEF[i];
                final double n16 = n14 + array3[0];
                final double n17 = n15 + array3[1];
                final double n18 = n16 * 1.073741824E9;
                n9 = n16 + n18 - n18;
                n10 = n16 - n9 + n17;
            }
            final double n19 = n9 * n7;
            final double n20 = n9 * n8 + n10 * n7 + n10 * n8;
            final double n21 = n19 * 1.073741824E9;
            final double n22 = n19 + n21 - n21;
            return n22 + (n19 - n22 + n20);
        }
        final double[] array4 = FastMath$lnMant.LN_MANT[(int)((doubleToRawLongBits & 0xFFC0000000000L) >> 42)];
        final double n23 = (doubleToRawLongBits & 0x3FFFFFFFFFFL) / (4.503599627370496E15 + (doubleToRawLongBits & 0xFFC0000000000L));
        double n24 = 0.0;
        double n45;
        if (array != null) {
            final double n25 = n23 * 1.073741824E9;
            final double n26 = n23 + n25 - n25;
            final double n27 = n23 - n26;
            final double n28 = n26;
            final double n29 = n27;
            final double n30 = (double)(doubleToRawLongBits & 0x3FFFFFFFFFFL);
            final double n31 = 4.503599627370496E15 + (doubleToRawLongBits & 0xFFC0000000000L);
            final double n32 = n29 + (n30 - n28 * n31 - n29 * n31) / n31;
            final double[] array5 = FastMath.LN_HI_PREC_COEF[FastMath.LN_HI_PREC_COEF.length - 1];
            double n33 = array5[0];
            double n34 = array5[1];
            for (int j = FastMath.LN_HI_PREC_COEF.length - 2; j >= 0; --j) {
                final double n35 = n33 * n28;
                final double n36 = n33 * n32 + n34 * n28 + n34 * n32;
                final double n37 = n35 * 1.073741824E9;
                final double n38 = n35 + n37 - n37;
                final double n39 = n35 - n38 + n36;
                final double[] array6 = FastMath.LN_HI_PREC_COEF[j];
                final double n40 = n38 + array6[0];
                final double n41 = n39 + array6[1];
                final double n42 = n40 * 1.073741824E9;
                n33 = n40 + n42 - n42;
                n34 = n40 - n33 + n41;
            }
            final double n43 = n33 * n28;
            final double n44 = n33 * n32 + n34 * n28 + n34 * n32;
            n45 = n43 + n44;
            n24 = -(n45 - n43 - n44);
        }
        else {
            n45 = (((((-0.16624882440418567 * n23 + 0.19999954120254515) * n23 - 0.2499999997677497) * n23 + 0.3333333333332802) * n23 - 0.5) * n23 + 1.0) * n23;
        }
        final double n46 = 0.6931470632553101 * n2;
        final double n47 = 0.0;
        final double n48 = n46 + array4[0];
        final double n49 = -(n48 - n46 - array4[0]);
        final double n50 = n48;
        final double n51 = n47 + n49;
        final double n52 = n50 + n45;
        final double n53 = -(n52 - n50 - n45);
        final double n54 = n52;
        final double n55 = n51 + n53;
        final double n56 = n54 + 1.1730463525082348E-7 * n2;
        final double n57 = -(n56 - n54 - 1.1730463525082348E-7 * n2);
        final double n58 = n56;
        final double n59 = n55 + n57;
        final double n60 = n58 + array4[1];
        final double n61 = -(n60 - n58 - array4[1]);
        final double n62 = n60;
        final double n63 = n59 + n61;
        final double n64 = n62 + n24;
        final double n65 = -(n64 - n62 - n24);
        final double n66 = n64;
        final double n67 = n63 + n65;
        if (array != null) {
            array[0] = n66;
            array[1] = n67;
        }
        return n66 + n67;
    }
    
    public static double log1p(final double n) {
        if (n == -1.0) {
            return Double.NEGATIVE_INFINITY;
        }
        if (n == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        }
        if (n <= 1.0E-6 && n >= -1.0E-6) {
            return ((n * 0.3333333333333333 - 0.5) * n + 1.0) * n;
        }
        final double n2 = 1.0 + n;
        final double n3 = -(n2 - 1.0 - n);
        final double[] array = new double[2];
        final double log = log(n2, array);
        if (Double.isInfinite(log)) {
            return log;
        }
        final double n4 = n3 / n2;
        return (0.5 * n4 + 1.0) * n4 + array[1] + array[0];
    }
    
    public static double log10(final double n) {
        final double[] array = new double[2];
        final double log = log(n, array);
        if (Double.isInfinite(log)) {
            return log;
        }
        final double n2 = array[0] * 1.073741824E9;
        final double n3 = array[0] + n2 - n2;
        final double n4 = array[0] - n3 + array[1];
        return 1.9699272335463627E-8 * n4 + 1.9699272335463627E-8 * n3 + 0.4342944622039795 * n4 + 0.4342944622039795 * n3;
    }
    
    public static double log(final double n, final double n2) {
        return log(n2) / log(n);
    }
    
    public static double pow(final double n, final double n2) {
        if (n2 == 0.0) {
            return 1.0;
        }
        final long doubleToRawLongBits = Double.doubleToRawLongBits(n2);
        final int n3 = (int)((doubleToRawLongBits & 0x7FF0000000000000L) >> 52);
        final long n4 = doubleToRawLongBits & 0xFFFFFFFFFFFFFL;
        final long doubleToRawLongBits2 = Double.doubleToRawLongBits(n);
        final int n5 = (int)((doubleToRawLongBits2 & 0x7FF0000000000000L) >> 52);
        final long n6 = doubleToRawLongBits2 & 0xFFFFFFFFFFFFFL;
        if (n3 > 1085) {
            if ((n3 == 2047 && n4 != 0L) || (n5 == 2047 && n6 != 0L)) {
                return Double.NaN;
            }
            if (n5 == 1023 && n6 == 0L) {
                if (n3 == 2047) {
                    return Double.NaN;
                }
                return 1.0;
            }
            else {
                if (n2 > 0.0 ^ n5 < 1023) {
                    return Double.POSITIVE_INFINITY;
                }
                return 0.0;
            }
        }
        else {
            if (n3 >= 1023) {
                final long n7 = 0x10000000000000L | n4;
                if (n3 >= 1075) {
                    final long n8 = n7 << n3 - 1075;
                    return pow(n, (n2 < 0.0) ? (-n8) : n8);
                }
                if ((n7 & -1L << 1075 - n3) == n7) {
                    final long n9 = n7 >> 1075 - n3;
                    return pow(n, (n2 < 0.0) ? (-n9) : n9);
                }
            }
            if (n == 0.0) {
                return (n2 < 0.0) ? Double.POSITIVE_INFINITY : 0.0;
            }
            if (n5 == 2047) {
                if (n6 == 0L) {
                    return (n2 < 0.0) ? 0.0 : Double.POSITIVE_INFINITY;
                }
                return Double.NaN;
            }
            else {
                if (n < 0.0) {
                    return Double.NaN;
                }
                final double n10 = n2 * 1.073741824E9;
                final double n11 = n2 + n10 - n10;
                final double n12 = n2 - n11;
                final double[] array = new double[2];
                final double log = log(n, array);
                if (Double.isInfinite(log)) {
                    return log;
                }
                final double n13 = array[0];
                final double n14 = array[1];
                final double n15 = n13 * 1.073741824E9;
                final double n16 = n13 + n15 - n15;
                final double n17 = n14 + (n13 - n16);
                final double n18 = n16;
                final double n19 = n18 * n11;
                final double n20 = n18 * n12 + n17 * n11 + n17 * n12;
                final double n21 = n19 + n20;
                final double n22 = -(n21 - n19 - n20);
                return exp(n21, ((((0.008333333333333333 * n22 + 0.041666666666666664) * n22 + 0.16666666666666666) * n22 + 0.5) * n22 + 1.0) * n22, null);
            }
        }
    }
    
    public static double pow(final double n, final int n2) {
        return pow(n, (long)n2);
    }
    
    public static double pow(final double n, final long n2) {
        if (n2 == 0L) {
            return 1.0;
        }
        if (n2 > 0L) {
            return new FastMath$Split(n).pow(n2).full;
        }
        return new FastMath$Split(n).reciprocal().pow(-n2).full;
    }
    
    private static double polySine(final double n) {
        final double n2 = n * n;
        return (((2.7553817452272217E-6 * n2 - 1.9841269659586505E-4) * n2 + 0.008333333333329196) * n2 - 0.16666666666666666) * n2 * n;
    }
    
    private static double polyCosine(final double n) {
        final double n2 = n * n;
        return (((2.479773539153719E-5 * n2 - 0.0013888888689039883) * n2 + 0.041666666666621166) * n2 - 0.49999999999999994) * n2;
    }
    
    private static double sinQ(final double n, final double n2) {
        final int n3 = (int)(n * 8.0 + 0.5);
        final double n4 = n - FastMath.EIGHTHS[n3];
        final double n5 = FastMath.SINE_TABLE_A[n3];
        final double n6 = FastMath.SINE_TABLE_B[n3];
        final double n7 = FastMath.COSINE_TABLE_A[n3];
        final double n8 = FastMath.COSINE_TABLE_B[n3];
        final double n9 = n4;
        final double polySine = polySine(n4);
        final double polyCosine = polyCosine(n4);
        final double n10 = n9 * 1.073741824E9;
        final double n11 = n9 + n10 - n10;
        final double n12 = polySine + (n9 - n11);
        final double n13 = n11;
        final double n14 = 0.0;
        final double n15 = 0.0;
        final double n16 = n5;
        final double n17 = n14 + n16;
        final double n18 = -(n17 - n14 - n16);
        final double n19 = n17;
        final double n20 = n15 + n18;
        final double n21 = n7 * n13;
        final double n22 = n19 + n21;
        final double n23 = -(n22 - n19 - n21);
        double n24 = n22;
        double n25 = n20 + n23 + n5 * polyCosine + n7 * n12 + n6 + n8 * n13 + n6 * polyCosine + n8 * n12;
        if (n2 != 0.0) {
            final double n26 = ((n7 + n8) * (1.0 + polyCosine) - (n5 + n6) * (n13 + n12)) * n2;
            final double n27 = n24 + n26;
            final double n28 = -(n27 - n24 - n26);
            n24 = n27;
            n25 += n28;
        }
        return n24 + n25;
    }
    
    private static double cosQ(final double n, final double n2) {
        final double n3 = 1.5707963267948966 - n;
        return sinQ(n3, -(n3 - 1.5707963267948966 + n) + (6.123233995736766E-17 - n2));
    }
    
    private static double tanQ(final double n, final double n2, final boolean b) {
        final int n3 = (int)(n * 8.0 + 0.5);
        final double n4 = n - FastMath.EIGHTHS[n3];
        final double n5 = FastMath.SINE_TABLE_A[n3];
        final double n6 = FastMath.SINE_TABLE_B[n3];
        final double n7 = FastMath.COSINE_TABLE_A[n3];
        final double n8 = FastMath.COSINE_TABLE_B[n3];
        final double n9 = n4;
        final double polySine = polySine(n4);
        final double polyCosine = polyCosine(n4);
        final double n10 = n9 * 1.073741824E9;
        final double n11 = n9 + n10 - n10;
        final double n12 = polySine + (n9 - n11);
        final double n13 = n11;
        final double n14 = 0.0;
        final double n15 = 0.0;
        final double n16 = n5;
        final double n17 = n14 + n16;
        final double n18 = -(n17 - n14 - n16);
        final double n19 = n17;
        final double n20 = n15 + n18;
        final double n21 = n7 * n13;
        final double n22 = n19 + n21;
        final double n23 = -(n22 - n19 - n21);
        final double n24 = n22;
        final double n25 = n20 + n23 + (n5 * polyCosine + n7 * n12) + (n6 + n8 * n13 + n6 * polyCosine + n8 * n12);
        double n26 = n24 + n25;
        double n27 = -(n26 - n24 - n25);
        final double n29;
        final double n28 = n29 = 0.0;
        final double n30 = n7 * 1.0;
        final double n31 = n29 + n30;
        final double n32 = -(n31 - n29 - n30);
        final double n33 = n31;
        final double n34 = n28 + n32;
        final double n35 = -n5 * n13;
        final double n36 = n33 + n35;
        final double n37 = -(n36 - n33 - n35);
        final double n38 = n36;
        final double n39 = n34 + n37 + (n8 * 1.0 + n7 * polyCosine + n8 * polyCosine) - (n6 * n13 + n5 * n12 + n6 * n12);
        double n40 = n38 + n39;
        double n41 = -(n40 - n38 - n39);
        if (b) {
            final double n42 = n40;
            n40 = n26;
            n26 = n42;
            final double n43 = n41;
            n41 = n27;
            n27 = n43;
        }
        final double n44 = n26 / n40;
        final double n45 = n44 * 1.073741824E9;
        final double n46 = n44 + n45 - n45;
        final double n47 = n44 - n46;
        final double n48 = n40 * 1.073741824E9;
        final double n49 = n40 + n48 - n48;
        final double n50 = n40 - n49;
        double n51 = (n26 - n46 * n49 - n46 * n50 - n47 * n49 - n47 * n50) / n40 + n27 / n40 + -n26 * n41 / n40 / n40;
        if (n2 != 0.0) {
            double n52 = n2 + n44 * n44 * n2;
            if (b) {
                n52 = -n52;
            }
            n51 += n52;
        }
        return n44 + n51;
    }
    
    private static void reducePayneHanek(final double n, final double[] array) {
        final long doubleToRawLongBits = Double.doubleToRawLongBits(n);
        int n2 = (int)(doubleToRawLongBits >> 52 & 0x7FFL) - 1023;
        final long n3 = (doubleToRawLongBits & 0xFFFFFFFFFFFFFL) | 0x10000000000000L;
        ++n2;
        final long n4 = n3 << 11;
        final int n5 = n2 >> 6;
        final int n6 = n2 - (n5 << 6);
        long n7;
        long n8;
        long n9;
        if (n6 != 0) {
            n7 = (((n5 == 0) ? 0L : (FastMath.RECIP_2PI[n5 - 1] << n6)) | FastMath.RECIP_2PI[n5] >>> 64 - n6);
            n8 = (FastMath.RECIP_2PI[n5] << n6 | FastMath.RECIP_2PI[n5 + 1] >>> 64 - n6);
            n9 = (FastMath.RECIP_2PI[n5 + 1] << n6 | FastMath.RECIP_2PI[n5 + 2] >>> 64 - n6);
        }
        else {
            n7 = ((n5 == 0) ? 0L : FastMath.RECIP_2PI[n5 - 1]);
            n8 = FastMath.RECIP_2PI[n5];
            n9 = FastMath.RECIP_2PI[n5 + 1];
        }
        final long n10 = n4 >>> 32;
        final long n11 = n4 & 0xFFFFFFFFL;
        final long n12 = n8 >>> 32;
        final long n13 = n8 & 0xFFFFFFFFL;
        final long n14 = n10 * n12;
        final long n15 = n11 * n13;
        final long n16 = n11 * n12;
        final long n17 = n10 * n13;
        final long n18 = n15 + (n17 << 32);
        long n19 = n14 + (n17 >>> 32);
        final boolean b = (n15 & Long.MIN_VALUE) != 0x0L;
        final boolean b2 = (n17 & 0x80000000L) != 0x0L;
        final boolean b3 = (n18 & Long.MIN_VALUE) != 0x0L;
        if ((b && b2) || ((b || b2) && !b3)) {
            ++n19;
        }
        final boolean b4 = (n18 & Long.MIN_VALUE) != 0x0L;
        final boolean b5 = (n16 & 0x80000000L) != 0x0L;
        final long n20 = n18 + (n16 << 32);
        long n21 = n19 + (n16 >>> 32);
        final boolean b6 = (n20 & Long.MIN_VALUE) != 0x0L;
        if ((b4 && b5) || ((b4 || b5) && !b6)) {
            ++n21;
        }
        final long n22 = n9 >>> 32;
        final long n23 = n10 * n22 + (n11 * n22 + n10 * (n9 & 0xFFFFFFFFL) >>> 32);
        final boolean b7 = (n20 & Long.MIN_VALUE) != 0x0L;
        final boolean b8 = (n23 & Long.MIN_VALUE) != 0x0L;
        final long n24 = n20 + n23;
        final boolean b9 = (n24 & Long.MIN_VALUE) != 0x0L;
        if ((b7 && b8) || ((b7 || b8) && !b9)) {
            ++n21;
        }
        final long n25 = n7 >>> 32;
        final long n26 = n7 & 0xFFFFFFFFL;
        final long n27 = n21 + (n11 * n26 + (n11 * n25 + n10 * n26 << 32));
        final int n28 = (int)(n27 >>> 62);
        final long n29 = n27 << 2 | n24 >>> 62;
        final long n30 = n24 << 2;
        final long n31 = n29 >>> 32;
        final long n32 = n29 & 0xFFFFFFFFL;
        final long n33 = FastMath.PI_O_4_BITS[0] >>> 32;
        final long n34 = FastMath.PI_O_4_BITS[0] & 0xFFFFFFFFL;
        final long n35 = n31 * n33;
        final long n36 = n32 * n34;
        final long n37 = n32 * n33;
        final long n38 = n31 * n34;
        final long n39 = n36 + (n38 << 32);
        long n40 = n35 + (n38 >>> 32);
        final boolean b10 = (n36 & Long.MIN_VALUE) != 0x0L;
        final boolean b11 = (n38 & 0x80000000L) != 0x0L;
        final boolean b12 = (n39 & Long.MIN_VALUE) != 0x0L;
        if ((b10 && b11) || ((b10 || b11) && !b12)) {
            ++n40;
        }
        final boolean b13 = (n39 & Long.MIN_VALUE) != 0x0L;
        final boolean b14 = (n37 & 0x80000000L) != 0x0L;
        final long n41 = n39 + (n37 << 32);
        long n42 = n40 + (n37 >>> 32);
        final boolean b15 = (n41 & Long.MIN_VALUE) != 0x0L;
        if ((b13 && b14) || ((b13 || b14) && !b15)) {
            ++n42;
        }
        final long n43 = FastMath.PI_O_4_BITS[1] >>> 32;
        final long n44 = n31 * n43 + (n32 * n43 + n31 * (FastMath.PI_O_4_BITS[1] & 0xFFFFFFFFL) >>> 32);
        final boolean b16 = (n41 & Long.MIN_VALUE) != 0x0L;
        final boolean b17 = (n44 & Long.MIN_VALUE) != 0x0L;
        final long n45 = n41 + n44;
        final boolean b18 = (n45 & Long.MIN_VALUE) != 0x0L;
        if ((b16 && b17) || ((b16 || b17) && !b18)) {
            ++n42;
        }
        final long n46 = n30 >>> 32;
        final long n47 = n30 & 0xFFFFFFFFL;
        final long n48 = FastMath.PI_O_4_BITS[0] >>> 32;
        final long n49 = n46 * n48 + (n47 * n48 + n46 * (FastMath.PI_O_4_BITS[0] & 0xFFFFFFFFL) >>> 32);
        final boolean b19 = (n45 & Long.MIN_VALUE) != 0x0L;
        final boolean b20 = (n49 & Long.MIN_VALUE) != 0x0L;
        final long n50 = n45 + n49;
        final boolean b21 = (n50 & Long.MIN_VALUE) != 0x0L;
        if ((b19 && b20) || ((b19 || b20) && !b21)) {
            ++n42;
        }
        final double n51 = (n42 >>> 12) / 4.503599627370496E15;
        final double n52 = (((n42 & 0xFFFL) << 40) + (n50 >>> 24)) / 4.503599627370496E15 / 4.503599627370496E15;
        final double n53 = n51 + n52;
        final double n54 = -(n53 - n51 - n52);
        array[0] = n28;
        array[1] = n53 * 2.0;
        array[2] = n54 * 2.0;
    }
    
    public static double sin(final double n) {
        boolean b = false;
        int n2 = 0;
        double remB = 0.0;
        double remA = n;
        if (n < 0.0) {
            b = true;
            remA = -remA;
        }
        if (remA == 0.0) {
            if (Double.doubleToRawLongBits(n) < 0L) {
                return -0.0;
            }
            return 0.0;
        }
        else {
            if (remA != remA || remA == Double.POSITIVE_INFINITY) {
                return Double.NaN;
            }
            if (remA > 3294198.0) {
                final double[] array = new double[3];
                reducePayneHanek(remA, array);
                n2 = ((int)array[0] & 0x3);
                remA = array[1];
                remB = array[2];
            }
            else if (remA > 1.5707963267948966) {
                final FastMath$CodyWaite fastMath$CodyWaite = new FastMath$CodyWaite(remA);
                n2 = (fastMath$CodyWaite.getK() & 0x3);
                remA = fastMath$CodyWaite.getRemA();
                remB = fastMath$CodyWaite.getRemB();
            }
            if (b) {
                n2 ^= 0x2;
            }
            switch (n2) {
                case 0: {
                    return sinQ(remA, remB);
                }
                case 1: {
                    return cosQ(remA, remB);
                }
                case 2: {
                    return -sinQ(remA, remB);
                }
                case 3: {
                    return -cosQ(remA, remB);
                }
                default: {
                    return Double.NaN;
                }
            }
        }
    }
    
    public static double cos(final double n) {
        int n2 = 0;
        double remA = n;
        if (n < 0.0) {
            remA = -remA;
        }
        if (remA != remA || remA == Double.POSITIVE_INFINITY) {
            return Double.NaN;
        }
        double remB = 0.0;
        if (remA > 3294198.0) {
            final double[] array = new double[3];
            reducePayneHanek(remA, array);
            n2 = ((int)array[0] & 0x3);
            remA = array[1];
            remB = array[2];
        }
        else if (remA > 1.5707963267948966) {
            final FastMath$CodyWaite fastMath$CodyWaite = new FastMath$CodyWaite(remA);
            n2 = (fastMath$CodyWaite.getK() & 0x3);
            remA = fastMath$CodyWaite.getRemA();
            remB = fastMath$CodyWaite.getRemB();
        }
        switch (n2) {
            case 0: {
                return cosQ(remA, remB);
            }
            case 1: {
                return -sinQ(remA, remB);
            }
            case 2: {
                return -cosQ(remA, remB);
            }
            case 3: {
                return sinQ(remA, remB);
            }
            default: {
                return Double.NaN;
            }
        }
    }
    
    public static double tan(final double n) {
        int n2 = 0;
        int n3 = 0;
        double remA = n;
        if (n < 0.0) {
            n2 = 1;
            remA = -remA;
        }
        if (remA == 0.0) {
            if (Double.doubleToRawLongBits(n) < 0L) {
                return -0.0;
            }
            return 0.0;
        }
        else {
            if (remA != remA || remA == Double.POSITIVE_INFINITY) {
                return Double.NaN;
            }
            double remB = 0.0;
            if (remA > 3294198.0) {
                final double[] array = new double[3];
                reducePayneHanek(remA, array);
                n3 = ((int)array[0] & 0x3);
                remA = array[1];
                remB = array[2];
            }
            else if (remA > 1.5707963267948966) {
                final FastMath$CodyWaite fastMath$CodyWaite = new FastMath$CodyWaite(remA);
                n3 = (fastMath$CodyWaite.getK() & 0x3);
                remA = fastMath$CodyWaite.getRemA();
                remB = fastMath$CodyWaite.getRemB();
            }
            if (remA > 1.5) {
                final double n4 = 1.5707963267948966 - remA;
                final double n5 = -(n4 - 1.5707963267948966 + remA) + (6.123233995736766E-17 - remB);
                remA = n4 + n5;
                remB = -(remA - n4 - n5);
                n3 ^= 0x1;
                n2 ^= 0x1;
            }
            double tanQ;
            if ((n3 & 0x1) == 0x0) {
                tanQ = tanQ(remA, remB, false);
            }
            else {
                tanQ = -tanQ(remA, remB, true);
            }
            if (n2 != 0) {
                tanQ = -tanQ;
            }
            return tanQ;
        }
    }
    
    public static double atan(final double n) {
        return atan(n, 0.0, false);
    }
    
    private static double atan(double n, double n2, final boolean b) {
        if (n == 0.0) {
            return b ? copySign(3.141592653589793, n) : n;
        }
        boolean b2;
        if (n < 0.0) {
            n = -n;
            n2 = -n2;
            b2 = true;
        }
        else {
            b2 = false;
        }
        if (n > 1.633123935319537E16) {
            return (b2 ^ b) ? -1.5707963267948966 : 1.5707963267948966;
        }
        int n3;
        if (n < 1.0) {
            n3 = (int)((-1.7168146928204135 * n * n + 8.0) * n + 0.5);
        }
        else {
            final double n4 = 1.0 / n;
            n3 = (int)(-((-1.7168146928204135 * n4 * n4 + 8.0) * n4) + 13.07);
        }
        final double n5 = FastMath.TANGENT_TABLE_A[n3];
        final double n6 = FastMath.TANGENT_TABLE_B[n3];
        final double n7 = n - n5;
        final double n8 = -(n7 - n + n5) + (n2 - n6);
        final double n9 = n7 + n8;
        final double n10 = -(n9 - n7 - n8);
        final double n11 = n9;
        final double n12 = n * 1.073741824E9;
        final double n13 = n + n12 - n12;
        final double n14 = n2 + n - n13;
        n = n13;
        n2 += n14;
        double n16;
        double n17;
        if (n3 == 0) {
            final double n15 = 1.0 / (1.0 + (n + n2) * (n5 + n6));
            n16 = n11 * n15;
            n17 = n10 * n15;
        }
        else {
            final double n18 = n * n5;
            final double n19 = 1.0 + n18;
            final double n20 = -(n19 - 1.0 - n18);
            final double n21 = n2 * n5 + n * n6;
            final double n22 = n19 + n21;
            final double n23 = n20 + -(n22 - n19 - n21);
            final double n24 = n22;
            final double n25 = n23 + n2 * n6;
            n16 = n11 / n24;
            final double n26 = n16 * 1.073741824E9;
            final double n27 = n16 + n26 - n26;
            final double n28 = n16 - n27;
            final double n29 = n24 * 1.073741824E9;
            final double n30 = n24 + n29 - n29;
            final double n31 = n24 - n30;
            n17 = (n11 - n27 * n30 - n27 * n31 - n28 * n30 - n28 * n31) / n24 + -n11 * n25 / n24 / n24 + n10 / n24;
        }
        final double n32 = n16;
        final double n33 = n17;
        final double n34 = n32 * n32;
        final double n35 = (((((0.07490822288864472 * n34 - 0.09088450866185192) * n34 + 0.11111095942313305) * n34 - 0.1428571423679182) * n34 + 0.19999999999923582) * n34 - 0.33333333333333287) * n34 * n32;
        final double n36 = n32;
        final double n37 = n36 + n35;
        final double n38 = -(n37 - n36 - n35);
        final double n39 = n37;
        final double n40 = n38 + n33 / (1.0 + n32 * n32);
        final double n41 = FastMath.EIGHTHS[n3];
        final double n42 = n41 + n39;
        final double n43 = -(n42 - n41 - n39);
        final double n44 = n42 + n40;
        final double n45 = n43 + -(n44 - n42 - n40);
        final double n46 = n44;
        double n47 = n46 + n45;
        if (b) {
            final double n48 = -(n47 - n46 - n45);
            final double n49 = 3.141592653589793 - n47;
            n47 = n49 + (-(n49 - 3.141592653589793 + n47) + (1.2246467991473532E-16 - n48));
        }
        if (b2 ^ b) {
            n47 = -n47;
        }
        return n47;
    }
    
    public static double atan2(final double n, final double n2) {
        if (n2 != n2 || n != n) {
            return Double.NaN;
        }
        if (n == 0.0) {
            final double n3 = n2 * n;
            final double n4 = 1.0 / n2;
            final double n5 = 1.0 / n;
            if (n4 == 0.0) {
                if (n2 > 0.0) {
                    return n;
                }
                return copySign(3.141592653589793, n);
            }
            else {
                if (n2 >= 0.0 && n4 >= 0.0) {
                    return n3;
                }
                if (n < 0.0 || n5 < 0.0) {
                    return -3.141592653589793;
                }
                return 3.141592653589793;
            }
        }
        else if (n == Double.POSITIVE_INFINITY) {
            if (n2 == Double.POSITIVE_INFINITY) {
                return 0.7853981633974483;
            }
            if (n2 == Double.NEGATIVE_INFINITY) {
                return 2.356194490192345;
            }
            return 1.5707963267948966;
        }
        else if (n == Double.NEGATIVE_INFINITY) {
            if (n2 == Double.POSITIVE_INFINITY) {
                return -0.7853981633974483;
            }
            if (n2 == Double.NEGATIVE_INFINITY) {
                return -2.356194490192345;
            }
            return -1.5707963267948966;
        }
        else {
            if (n2 == Double.POSITIVE_INFINITY) {
                if (n > 0.0 || 1.0 / n > 0.0) {
                    return 0.0;
                }
                if (n < 0.0 || 1.0 / n < 0.0) {
                    return -0.0;
                }
            }
            if (n2 == Double.NEGATIVE_INFINITY) {
                if (n > 0.0 || 1.0 / n > 0.0) {
                    return 3.141592653589793;
                }
                if (n < 0.0 || 1.0 / n < 0.0) {
                    return -3.141592653589793;
                }
            }
            if (n2 == 0.0) {
                if (n > 0.0 || 1.0 / n > 0.0) {
                    return 1.5707963267948966;
                }
                if (n < 0.0 || 1.0 / n < 0.0) {
                    return -1.5707963267948966;
                }
            }
            final double v = n / n2;
            if (Double.isInfinite(v)) {
                return atan(v, 0.0, n2 < 0.0);
            }
            final double doubleHighPart = doubleHighPart(v);
            final double n6 = v - doubleHighPart;
            final double doubleHighPart2 = doubleHighPart(n2);
            final double n7 = n2 - doubleHighPart2;
            final double n8 = n6 + (n - doubleHighPart * doubleHighPart2 - doubleHighPart * n7 - n6 * doubleHighPart2 - n6 * n7) / n2;
            final double n9 = doubleHighPart + n8;
            final double n10 = -(n9 - doubleHighPart - n8);
            double copySign = n9;
            if (copySign == 0.0) {
                copySign = copySign(0.0, n);
            }
            return atan(copySign, n10, n2 < 0.0);
        }
    }
    
    public static double asin(final double n) {
        if (n != n) {
            return Double.NaN;
        }
        if (n > 1.0 || n < -1.0) {
            return Double.NaN;
        }
        if (n == 1.0) {
            return 1.5707963267948966;
        }
        if (n == -1.0) {
            return -1.5707963267948966;
        }
        if (n == 0.0) {
            return n;
        }
        final double n2 = n * 1.073741824E9;
        final double n3 = n + n2 - n2;
        final double n4 = n - n3;
        final double n5 = n3 * n3;
        final double n6 = n3 * n4 * 2.0 + n4 * n4;
        final double n7 = -n5;
        final double n8 = -n6;
        final double n9 = 1.0 + n7;
        final double n10 = -(n9 - 1.0 - n7);
        final double n11 = n9 + n8;
        final double n12 = n10 + -(n11 - n9 - n8);
        final double n13 = n11;
        final double sqrt = sqrt(n13);
        final double n14 = sqrt * 1.073741824E9;
        final double n15 = sqrt + n14 - n14;
        final double n16 = sqrt - n15;
        final double n17 = n16 + (n13 - n15 * n15 - 2.0 * n15 * n16 - n16 * n16) / (2.0 * sqrt);
        final double n18 = n12 / (2.0 * sqrt);
        final double n19 = n / sqrt;
        final double n20 = n19 * 1.073741824E9;
        final double n21 = n19 + n20 - n20;
        final double n22 = n19 - n21;
        final double n23 = n22 + (n - n21 * n15 - n21 * n17 - n22 * n15 - n22 * n17) / sqrt + -n * n18 / sqrt / sqrt;
        final double n24 = n21 + n23;
        return atan(n24, -(n24 - n21 - n23), false);
    }
    
    public static double acos(final double n) {
        if (n != n) {
            return Double.NaN;
        }
        if (n > 1.0 || n < -1.0) {
            return Double.NaN;
        }
        if (n == -1.0) {
            return 3.141592653589793;
        }
        if (n == 1.0) {
            return 0.0;
        }
        if (n == 0.0) {
            return 1.5707963267948966;
        }
        final double n2 = n * 1.073741824E9;
        final double n3 = n + n2 - n2;
        final double n4 = n - n3;
        final double n5 = n3 * n3;
        final double n6 = n3 * n4 * 2.0 + n4 * n4;
        final double n7 = -n5;
        final double n8 = -n6;
        final double n9 = 1.0 + n7;
        final double n10 = -(n9 - 1.0 - n7);
        final double n11 = n9 + n8;
        final double n12 = n10 + -(n11 - n9 - n8);
        final double n13 = n11;
        final double sqrt = sqrt(n13);
        final double n14 = sqrt * 1.073741824E9;
        final double n15 = sqrt + n14 - n14;
        final double n16 = sqrt - n15;
        final double n17 = n16 + (n13 - n15 * n15 - 2.0 * n15 * n16 - n16 * n16) / (2.0 * sqrt) + n12 / (2.0 * sqrt);
        final double n18 = n15 + n17;
        final double n19 = -(n18 - n15 - n17);
        final double v = n18 / n;
        if (Double.isInfinite(v)) {
            return 1.5707963267948966;
        }
        final double doubleHighPart = doubleHighPart(v);
        final double n20 = v - doubleHighPart;
        final double n21 = n20 + (n18 - doubleHighPart * n3 - doubleHighPart * n4 - n20 * n3 - n20 * n4) / n + n19 / n;
        final double n22 = doubleHighPart + n21;
        return atan(n22, -(n22 - doubleHighPart - n21), n < 0.0);
    }
    
    public static double cbrt(double n) {
        long n2 = Double.doubleToRawLongBits(n);
        int n3 = (int)(n2 >> 52 & 0x7FFL) - 1023;
        boolean b = false;
        if (n3 == -1023) {
            if (n == 0.0) {
                return n;
            }
            b = true;
            n *= 1.8014398509481984E16;
            n2 = Double.doubleToRawLongBits(n);
            n3 = (int)(n2 >> 52 & 0x7FFL) - 1023;
        }
        if (n3 == 1024) {
            return n;
        }
        final double longBitsToDouble = Double.longBitsToDouble((n2 & Long.MIN_VALUE) | (long)(n3 / 3 + 1023 & 0x7FF) << 52);
        final double longBitsToDouble2 = Double.longBitsToDouble((n2 & 0xFFFFFFFFFFFFFL) | 0x3FF0000000000000L);
        final double n4 = ((((-0.010714690733195933 * longBitsToDouble2 + 0.0875862700108075) * longBitsToDouble2 - 0.3058015757857271) * longBitsToDouble2 + 0.7249995199969751) * longBitsToDouble2 + 0.5039018405998233) * FastMath.CBRTTWO[n3 % 3 + 2];
        final double n5 = n / (longBitsToDouble * longBitsToDouble * longBitsToDouble);
        final double n6 = n4 + (n5 - n4 * n4 * n4) / (3.0 * n4 * n4);
        final double n7 = n6 + (n5 - n6 * n6 * n6) / (3.0 * n6 * n6);
        final double n8 = n7 * 1.073741824E9;
        final double n9 = n7 + n8 - n8;
        final double n10 = n7 - n9;
        final double n11 = n9 * n9;
        final double n12 = n9 * n10 * 2.0 + n10 * n10;
        final double n13 = n11 * 1.073741824E9;
        final double n14 = n11 + n13 - n13;
        final double n15 = n12 + (n11 - n14);
        final double n16 = n14;
        final double n17 = n16 * n10 + n9 * n15 + n15 * n10;
        final double n18 = n16 * n9;
        final double n19 = n5 - n18;
        double n20 = (n7 + (n19 + (-(n19 - n5 + n18) - n17)) / (3.0 * n7 * n7)) * longBitsToDouble;
        if (b) {
            n20 *= 3.814697265625E-6;
        }
        return n20;
    }
    
    public static double toRadians(final double v) {
        if (Double.isInfinite(v) || v == 0.0) {
            return v;
        }
        final double doubleHighPart = doubleHighPart(v);
        final double n = v - doubleHighPart;
        double n2 = n * 1.997844754509471E-9 + n * 0.01745329052209854 + doubleHighPart * 1.997844754509471E-9 + doubleHighPart * 0.01745329052209854;
        if (n2 == 0.0) {
            n2 *= v;
        }
        return n2;
    }
    
    public static double toDegrees(final double v) {
        if (Double.isInfinite(v) || v == 0.0) {
            return v;
        }
        final double doubleHighPart = doubleHighPart(v);
        final double n = v - doubleHighPart;
        return n * 3.145894820876798E-6 + n * 57.2957763671875 + doubleHighPart * 3.145894820876798E-6 + doubleHighPart * 57.2957763671875;
    }
    
    public static int abs(final int n) {
        final int n2 = n >>> 31;
        return (n ^ ~n2 + 1) + n2;
    }
    
    public static long abs(final long n) {
        final long n2 = n >>> 63;
        return (n ^ ~n2 + 1L) + n2;
    }
    
    public static float abs(final float n) {
        return Float.intBitsToFloat(Integer.MAX_VALUE & Float.floatToRawIntBits(n));
    }
    
    public static double abs(final double n) {
        return Double.longBitsToDouble(Long.MAX_VALUE & Double.doubleToRawLongBits(n));
    }
    
    public static double ulp(final double v) {
        if (Double.isInfinite(v)) {
            return Double.POSITIVE_INFINITY;
        }
        return abs(v - Double.longBitsToDouble(Double.doubleToRawLongBits(v) ^ 0x1L));
    }
    
    public static float ulp(final float n) {
        if (Float.isInfinite(n)) {
            return Float.POSITIVE_INFINITY;
        }
        return abs(n - Float.intBitsToFloat(Float.floatToIntBits(n) ^ 0x1));
    }
    
    public static double scalb(final double n, final int n2) {
        if (n2 > -1023 && n2 < 1024) {
            return n * Double.longBitsToDouble((long)(n2 + 1023) << 52);
        }
        if (Double.isNaN(n) || Double.isInfinite(n) || n == 0.0) {
            return n;
        }
        if (n2 < -2098) {
            return (n > 0.0) ? 0.0 : -0.0;
        }
        if (n2 > 2097) {
            return (n > 0.0) ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
        }
        final long doubleToRawLongBits = Double.doubleToRawLongBits(n);
        final long n3 = doubleToRawLongBits & Long.MIN_VALUE;
        final int n4 = (int)(doubleToRawLongBits >>> 52) & 0x7FF;
        long n5 = doubleToRawLongBits & 0xFFFFFFFFFFFFFL;
        int n6 = n4 + n2;
        if (n2 < 0) {
            if (n6 > 0) {
                return Double.longBitsToDouble(n3 | (long)n6 << 52 | n5);
            }
            if (n6 > -53) {
                final long n7 = n5 | 0x10000000000000L;
                final long n8 = n7 & 1L << -n6;
                long n9 = n7 >>> 1 - n6;
                if (n8 != 0L) {
                    ++n9;
                }
                return Double.longBitsToDouble(n3 | n9);
            }
            return (n3 == 0L) ? 0.0 : -0.0;
        }
        else if (n4 == 0) {
            while (n5 >>> 52 != 1L) {
                n5 <<= 1;
                --n6;
            }
            ++n6;
            final long n10 = n5 & 0xFFFFFFFFFFFFFL;
            if (n6 < 2047) {
                return Double.longBitsToDouble(n3 | (long)n6 << 52 | n10);
            }
            return (n3 == 0L) ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
        }
        else {
            if (n6 < 2047) {
                return Double.longBitsToDouble(n3 | (long)n6 << 52 | n5);
            }
            return (n3 == 0L) ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
        }
    }
    
    public static float scalb(final float value, final int n) {
        if (n > -127 && n < 128) {
            return value * Float.intBitsToFloat(n + 127 << 23);
        }
        if (Float.isNaN(value) || Float.isInfinite(value) || value == 0.0f) {
            return value;
        }
        if (n < -277) {
            return (value > 0.0f) ? 0.0f : -0.0f;
        }
        if (n > 276) {
            return (value > 0.0f) ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
        final int floatToIntBits = Float.floatToIntBits(value);
        final int n2 = floatToIntBits & Integer.MIN_VALUE;
        final int n3 = floatToIntBits >>> 23 & 0xFF;
        int n4 = floatToIntBits & 0x7FFFFF;
        int n5 = n3 + n;
        if (n < 0) {
            if (n5 > 0) {
                return Float.intBitsToFloat(n2 | n5 << 23 | n4);
            }
            if (n5 > -24) {
                final int n6 = n4 | 0x800000;
                final int n7 = n6 & 1 << -n5;
                int n8 = n6 >>> 1 - n5;
                if (n7 != 0) {
                    ++n8;
                }
                return Float.intBitsToFloat(n2 | n8);
            }
            return (n2 == 0) ? 0.0f : -0.0f;
        }
        else if (n3 == 0) {
            while (n4 >>> 23 != 1) {
                n4 <<= 1;
                --n5;
            }
            ++n5;
            final int n9 = n4 & 0x7FFFFF;
            if (n5 < 255) {
                return Float.intBitsToFloat(n2 | n5 << 23 | n9);
            }
            return (n2 == 0) ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
        else {
            if (n5 < 255) {
                return Float.intBitsToFloat(n2 | n5 << 23 | n4);
            }
            return (n2 == 0) ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
    }
    
    public static double nextAfter(final double n, final double v) {
        if (Double.isNaN(n) || Double.isNaN(v)) {
            return Double.NaN;
        }
        if (n == v) {
            return v;
        }
        if (Double.isInfinite(n)) {
            return (n < 0.0) ? -1.7976931348623157E308 : Double.MAX_VALUE;
        }
        if (n == 0.0) {
            return (v < 0.0) ? -4.9E-324 : Double.MIN_VALUE;
        }
        final long doubleToRawLongBits = Double.doubleToRawLongBits(n);
        final long n2 = doubleToRawLongBits & Long.MIN_VALUE;
        if (v < n ^ n2 == 0L) {
            return Double.longBitsToDouble(n2 | (doubleToRawLongBits & Long.MAX_VALUE) + 1L);
        }
        return Double.longBitsToDouble(n2 | (doubleToRawLongBits & Long.MAX_VALUE) - 1L);
    }
    
    public static float nextAfter(final float n, final double v) {
        if (Double.isNaN(n) || Double.isNaN(v)) {
            return Float.NaN;
        }
        if (n == v) {
            return (float)v;
        }
        if (Float.isInfinite(n)) {
            return (n < 0.0f) ? -3.4028235E38f : Float.MAX_VALUE;
        }
        if (n == 0.0f) {
            return (v < 0.0) ? -1.4E-45f : Float.MIN_VALUE;
        }
        final int floatToIntBits = Float.floatToIntBits(n);
        final int n2 = floatToIntBits & Integer.MIN_VALUE;
        if (v < n ^ n2 == 0) {
            return Float.intBitsToFloat(n2 | (floatToIntBits & Integer.MAX_VALUE) + 1);
        }
        return Float.intBitsToFloat(n2 | (floatToIntBits & Integer.MAX_VALUE) - 1);
    }
    
    public static double floor(final double n) {
        if (n != n) {
            return n;
        }
        if (n >= 4.503599627370496E15 || n <= -4.503599627370496E15) {
            return n;
        }
        long n2 = (long)n;
        if (n < 0.0 && n2 != n) {
            --n2;
        }
        if (n2 == 0L) {
            return n * n2;
        }
        return (double)n2;
    }
    
    public static double ceil(final double n) {
        if (n != n) {
            return n;
        }
        final double floor = floor(n);
        if (floor == n) {
            return floor;
        }
        final double n2 = floor + 1.0;
        if (n2 == 0.0) {
            return n * n2;
        }
        return n2;
    }
    
    public static double rint(final double n) {
        final double floor = floor(n);
        final double n2 = n - floor;
        if (n2 > 0.5) {
            if (floor == -1.0) {
                return -0.0;
            }
            return floor + 1.0;
        }
        else {
            if (n2 < 0.5) {
                return floor;
            }
            return (((long)floor & 0x1L) == 0x0L) ? floor : (floor + 1.0);
        }
    }
    
    public static long round(final double n) {
        return (long)floor(n + 0.5);
    }
    
    public static int round(final float n) {
        return (int)floor(n + 0.5f);
    }
    
    public static int min(final int n, final int n2) {
        return (n <= n2) ? n : n2;
    }
    
    public static long min(final long n, final long n2) {
        return (n <= n2) ? n : n2;
    }
    
    public static float min(final float n, final float n2) {
        if (n > n2) {
            return n2;
        }
        if (n < n2) {
            return n;
        }
        if (n != n2) {
            return Float.NaN;
        }
        if (Float.floatToRawIntBits(n) == Integer.MIN_VALUE) {
            return n;
        }
        return n2;
    }
    
    public static double min(final double n, final double n2) {
        if (n > n2) {
            return n2;
        }
        if (n < n2) {
            return n;
        }
        if (n != n2) {
            return Double.NaN;
        }
        if (Double.doubleToRawLongBits(n) == Long.MIN_VALUE) {
            return n;
        }
        return n2;
    }
    
    public static int max(final int n, final int n2) {
        return (n <= n2) ? n2 : n;
    }
    
    public static long max(final long n, final long n2) {
        return (n <= n2) ? n2 : n;
    }
    
    public static float max(final float n, final float n2) {
        if (n > n2) {
            return n;
        }
        if (n < n2) {
            return n2;
        }
        if (n != n2) {
            return Float.NaN;
        }
        if (Float.floatToRawIntBits(n) == Integer.MIN_VALUE) {
            return n2;
        }
        return n;
    }
    
    public static double max(final double n, final double n2) {
        if (n > n2) {
            return n;
        }
        if (n < n2) {
            return n2;
        }
        if (n != n2) {
            return Double.NaN;
        }
        if (Double.doubleToRawLongBits(n) == Long.MIN_VALUE) {
            return n2;
        }
        return n;
    }
    
    public static double hypot(final double n, final double n2) {
        if (Double.isInfinite(n) || Double.isInfinite(n2)) {
            return Double.POSITIVE_INFINITY;
        }
        if (Double.isNaN(n) || Double.isNaN(n2)) {
            return Double.NaN;
        }
        final int exponent = getExponent(n);
        final int exponent2 = getExponent(n2);
        if (exponent > exponent2 + 27) {
            return abs(n);
        }
        if (exponent2 > exponent + 27) {
            return abs(n2);
        }
        final int n3 = (exponent + exponent2) / 2;
        final double scalb = scalb(n, -n3);
        final double scalb2 = scalb(n2, -n3);
        return scalb(sqrt(scalb * scalb + scalb2 * scalb2), n3);
    }
    
    public static double IEEEremainder(final double f1, final double f2) {
        return StrictMath.IEEEremainder(f1, f2);
    }
    
    public static int toIntExact(final long n) {
        if (n < -2147483648L || n > 2147483647L) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        }
        return (int)n;
    }
    
    public static int incrementExact(final int i) {
        if (i == Integer.MAX_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] { i, 1 });
        }
        return i + 1;
    }
    
    public static long incrementExact(final long l) {
        if (l == Long.MAX_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] { l, 1 });
        }
        return l + 1L;
    }
    
    public static int decrementExact(final int i) {
        if (i == Integer.MIN_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] { i, 1 });
        }
        return i - 1;
    }
    
    public static long decrementExact(final long l) {
        if (l == Long.MIN_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] { l, 1 });
        }
        return l - 1L;
    }
    
    public static int addExact(final int i, final int j) {
        final int n = i + j;
        if ((i ^ j) >= 0 && (n ^ j) < 0) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] { i, j });
        }
        return n;
    }
    
    public static long addExact(final long l, final long i) {
        final long n = l + i;
        if ((l ^ i) >= 0L && (n ^ i) < 0L) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] { l, i });
        }
        return n;
    }
    
    public static int subtractExact(final int i, final int j) {
        final int n = i - j;
        if ((i ^ j) < 0 && (n ^ j) >= 0) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] { i, j });
        }
        return n;
    }
    
    public static long subtractExact(final long l, final long i) {
        final long n = l - i;
        if ((l ^ i) < 0L && (n ^ i) >= 0L) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] { l, i });
        }
        return n;
    }
    
    public static int multiplyExact(final int i, final int j) {
        if ((j > 0 && (i > Integer.MAX_VALUE / j || i < Integer.MIN_VALUE / j)) || (j < -1 && (i > Integer.MIN_VALUE / j || i < Integer.MAX_VALUE / j)) || (j == -1 && i == Integer.MIN_VALUE)) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_MULTIPLICATION, new Object[] { i, j });
        }
        return i * j;
    }
    
    public static long multiplyExact(final long l, final long i) {
        if ((i > 0L && (l > Long.MAX_VALUE / i || l < Long.MIN_VALUE / i)) || (i < -1L && (l > Long.MIN_VALUE / i || l < Long.MAX_VALUE / i)) || (i == -1L && l == Long.MIN_VALUE)) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_MULTIPLICATION, new Object[] { l, i });
        }
        return l * i;
    }
    
    public static int floorDiv(final int n, final int n2) {
        if (n2 == 0) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        }
        final int n3 = n % n2;
        if ((n ^ n2) >= 0 || n3 == 0) {
            return n / n2;
        }
        return n / n2 - 1;
    }
    
    public static long floorDiv(final long n, final long n2) {
        if (n2 == 0L) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        }
        final long n3 = n % n2;
        if ((n ^ n2) >= 0L || n3 == 0L) {
            return n / n2;
        }
        return n / n2 - 1L;
    }
    
    public static int floorMod(final int n, final int n2) {
        if (n2 == 0) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        }
        final int n3 = n % n2;
        if ((n ^ n2) >= 0 || n3 == 0) {
            return n3;
        }
        return n2 + n3;
    }
    
    public static long floorMod(final long n, final long n2) {
        if (n2 == 0L) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        }
        final long n3 = n % n2;
        if ((n ^ n2) >= 0L || n3 == 0L) {
            return n3;
        }
        return n2 + n3;
    }
    
    public static double copySign(final double n, final double n2) {
        if ((Double.doubleToRawLongBits(n) ^ Double.doubleToRawLongBits(n2)) >= 0L) {
            return n;
        }
        return -n;
    }
    
    public static float copySign(final float n, final float n2) {
        if ((Float.floatToRawIntBits(n) ^ Float.floatToRawIntBits(n2)) >= 0) {
            return n;
        }
        return -n;
    }
    
    public static int getExponent(final double n) {
        return (int)(Double.doubleToRawLongBits(n) >>> 52 & 0x7FFL) - 1023;
    }
    
    public static int getExponent(final float n) {
        return (Float.floatToRawIntBits(n) >>> 23 & 0xFF) - 127;
    }
    
    public static void main(final String[] array) {
        final PrintStream out = System.out;
        FastMathCalc.printarray(out, "EXP_INT_TABLE_A", 1500, FastMath$ExpIntTable.EXP_INT_TABLE_A);
        FastMathCalc.printarray(out, "EXP_INT_TABLE_B", 1500, FastMath$ExpIntTable.EXP_INT_TABLE_B);
        FastMathCalc.printarray(out, "EXP_FRAC_TABLE_A", 1025, FastMath$ExpFracTable.EXP_FRAC_TABLE_A);
        FastMathCalc.printarray(out, "EXP_FRAC_TABLE_B", 1025, FastMath$ExpFracTable.EXP_FRAC_TABLE_B);
        FastMathCalc.printarray(out, "LN_MANT", 1024, FastMath$lnMant.LN_MANT);
        FastMathCalc.printarray(out, "SINE_TABLE_A", 14, FastMath.SINE_TABLE_A);
        FastMathCalc.printarray(out, "SINE_TABLE_B", 14, FastMath.SINE_TABLE_B);
        FastMathCalc.printarray(out, "COSINE_TABLE_A", 14, FastMath.COSINE_TABLE_A);
        FastMathCalc.printarray(out, "COSINE_TABLE_B", 14, FastMath.COSINE_TABLE_B);
        FastMathCalc.printarray(out, "TANGENT_TABLE_A", 14, FastMath.TANGENT_TABLE_A);
        FastMathCalc.printarray(out, "TANGENT_TABLE_B", 14, FastMath.TANGENT_TABLE_B);
    }
    
    static {
        LOG_MAX_VALUE = StrictMath.log(Double.MAX_VALUE);
        LN_QUICK_COEF = new double[][] { { 1.0, 5.669184079525E-24 }, { -0.25, -0.25 }, { 0.3333333134651184, 1.986821492305628E-8 }, { -0.25, -6.663542893624021E-14 }, { 0.19999998807907104, 1.1921056801463227E-8 }, { -0.1666666567325592, -7.800414592973399E-9 }, { 0.1428571343421936, 5.650007086920087E-9 }, { -0.12502530217170715, -7.44321345601866E-11 }, { 0.11113807559013367, 9.219544613762692E-9 } };
        LN_HI_PREC_COEF = new double[][] { { 1.0, -6.032174644509064E-23 }, { -0.25, -0.25 }, { 0.3333333134651184, 1.9868161777724352E-8 }, { -0.2499999701976776, -2.957007209750105E-8 }, { 0.19999954104423523, 1.5830993332061267E-10 }, { -0.16624879837036133, -2.6033824355191673E-8 } };
        SINE_TABLE_A = new double[] { 0.0, 0.1246747374534607, 0.24740394949913025, 0.366272509098053, 0.4794255495071411, 0.5850973129272461, 0.6816387176513672, 0.7675435543060303, 0.8414709568023682, 0.902267575263977, 0.9489846229553223, 0.9808930158615112, 0.9974949359893799, 0.9985313415527344 };
        SINE_TABLE_B = new double[] { 0.0, -4.068233003401932E-9, 9.755392680573412E-9, 1.9987994582857286E-8, -1.0902938113007961E-8, -3.9986783938944604E-8, 4.23719669792332E-8, -5.207000323380292E-8, 2.800552834259E-8, 1.883511811213715E-8, -3.5997360512765566E-9, 4.116164446561962E-8, 5.0614674548127384E-8, -1.0129027912496858E-9 };
        COSINE_TABLE_A = new double[] { 1.0, 0.9921976327896118, 0.9689123630523682, 0.9305076599121094, 0.8775825500488281, 0.8109631538391113, 0.7316888570785522, 0.6409968137741089, 0.5403022766113281, 0.4311765432357788, 0.3153223395347595, 0.19454771280288696, 0.07073719799518585, -0.05417713522911072 };
        COSINE_TABLE_B = new double[] { 0.0, 3.4439717236742845E-8, 5.865827662008209E-8, -3.7999795083850525E-8, 1.184154459111628E-8, -3.43338934259355E-8, 1.1795268640216787E-8, 4.438921624363781E-8, 2.925681159240093E-8, -2.6437112632041807E-8, 2.2860509143963117E-8, -4.813899778443457E-9, 3.6725170580355583E-9, 2.0217439756338078E-10 };
        TANGENT_TABLE_A = new double[] { 0.0, 0.1256551444530487, 0.25534194707870483, 0.3936265707015991, 0.5463024377822876, 0.7214844226837158, 0.9315965175628662, 1.1974215507507324, 1.5574076175689697, 2.092571258544922, 3.0095696449279785, 5.041914939880371, 14.101419448852539, -18.430862426757812 };
        TANGENT_TABLE_B = new double[] { 0.0, -7.877917738262007E-9, -2.5857668567479893E-8, 5.2240336371356666E-9, 5.206150291559893E-8, 1.8307188599677033E-8, -5.7618793749770706E-8, 7.848361555046424E-8, 1.0708593250394448E-7, 1.7827257129423813E-8, 2.893485277253286E-8, 3.1660099222737955E-7, 4.983191803254889E-7, -3.356118100840571E-7 };
        RECIP_2PI = new long[] { 2935890503282001226L, 9154082963658192752L, 3952090531849364496L, 9193070505571053912L, 7910884519577875640L, 113236205062349959L, 4577762542105553359L, -5034868814120038111L, 4208363204685324176L, 5648769086999809661L, 2819561105158720014L, -4035746434778044925L, -302932621132653753L, -2644281811660520851L, -3183605296591799669L, 6722166367014452318L, -3512299194304650054L, -7278142539171889152L };
        PI_O_4_BITS = new long[] { -3958705157555305932L, -4267615245585081135L };
        EIGHTHS = new double[] { 0.0, 0.125, 0.25, 0.375, 0.5, 0.625, 0.75, 0.875, 1.0, 1.125, 1.25, 1.375, 1.5, 1.625 };
        CBRTTWO = new double[] { 0.6299605249474366, 0.7937005259840998, 1.0, 1.2599210498948732, 1.5874010519681994 };
    }
}
