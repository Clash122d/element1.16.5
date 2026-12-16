// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.math.fast;

final class CommonsAccurateMath
{
    private static final long HEX_40000000 = 1073741824L;
    private static final boolean RECOMPUTE_TABLES_AT_RUNTIME = false;
    static final int EXP_INT_TABLE_MAX_INDEX = 750;
    static final int EXP_INT_TABLE_LEN = 1500;
    static final int LN_MANT_LEN = 1024;
    static final int EXP_FRAC_TABLE_LEN = 1025;
    private static final double LOG_MAX_VALUE;
    
    private static double exp_(final double n, final double n2, final double[] array) {
        double n10;
        double n11;
        int n12;
        if (n < 0.0) {
            int n3 = (int)(-n);
            if (n3 > 746) {
                if (array != null) {
                    array[1] = (array[0] = 0.0);
                }
                return 0.0;
            }
            if (n3 > 709) {
                final double n4 = exp_(n + 40.19140625, n2, array) / 2.8504009514401178E17;
                if (array != null) {
                    final int n5 = 0;
                    array[n5] /= 2.8504009514401178E17;
                    final int n6 = 1;
                    array[n6] /= 2.8504009514401178E17;
                }
                return n4;
            }
            if (n3 == 709) {
                final double n7 = exp_(n + 1.494140625, n2, array) / 4.455505956692757;
                if (array != null) {
                    final int n8 = 0;
                    array[n8] /= 4.455505956692757;
                    final int n9 = 1;
                    array[n9] /= 4.455505956692757;
                }
                return n7;
            }
            ++n3;
            n10 = CommonsAccurateMath$ExpIntTable.EXP_INT_TABLE_A[750 - n3];
            n11 = CommonsAccurateMath$ExpIntTable.EXP_INT_TABLE_B[750 - n3];
            n12 = -n3;
        }
        else {
            n12 = (int)n;
            if (n12 > 709) {
                if (array != null) {
                    array[0] = Double.POSITIVE_INFINITY;
                    array[1] = 0.0;
                }
                return Double.POSITIVE_INFINITY;
            }
            n10 = CommonsAccurateMath$ExpIntTable.EXP_INT_TABLE_A[750 + n12];
            n11 = CommonsAccurateMath$ExpIntTable.EXP_INT_TABLE_B[750 + n12];
        }
        final int n13 = (int)((n - n12) * 1024.0);
        final double n14 = CommonsAccurateMath$ExpFracTable.EXP_FRAC_TABLE_A[n13];
        final double n15 = CommonsAccurateMath$ExpFracTable.EXP_FRAC_TABLE_B[n13];
        final double n16 = n - (n12 + n13 / 1024.0);
        final double n17 = (((0.04168701738764507 * n16 + 0.1666666505023083) * n16 + 0.5000000000042687) * n16 + 1.0) * n16 - 3.940510424527919E-20;
        final double n18 = n10 * n14;
        final double n19 = n10 * n15 + n11 * n14 + n11 * n15;
        final double n20 = n19 + n18;
        double n21;
        if (n2 != 0.0) {
            n21 = n20 * n2 * n17 + n20 * n2 + n20 * n17 + n19 + n18;
        }
        else {
            n21 = n20 * n17 + n19 + n18;
        }
        if (array != null) {
            array[0] = n18;
            array[1] = n20 * n2 * n17 + n20 * n2 + n20 * n17 + n19;
        }
        return n21;
    }
    
    static double expm1(final double n) {
        return expm1_(n, null);
    }
    
    private static double expm1_(double v, final double[] array) {
        if (Double.isNaN(v) || v == 0.0) {
            return v;
        }
        if (v > -1.0 && v < 1.0) {
            boolean b = false;
            if (v < 0.0) {
                v = -v;
                b = true;
            }
            final int n = (int)(v * 1024.0);
            final double n2 = CommonsAccurateMath$ExpFracTable.EXP_FRAC_TABLE_A[n] - 1.0;
            final double n3 = CommonsAccurateMath$ExpFracTable.EXP_FRAC_TABLE_B[n];
            final double n4 = n2 + n3;
            final double n5 = -(n4 - n2 - n3);
            final double n6 = n4;
            final double n7 = n6 * 1.073741824E9;
            final double n8 = n6 + n7 - n7;
            final double n9 = n5 + (n6 - n8);
            final double n10 = v - n / 1024.0;
            final double n11 = (((0.008336750013465571 * n10 + 0.041666663879186654) * n10 + 0.16666666666745392) * n10 + 0.49999999999999994) * n10 * n10;
            final double n12 = n10;
            final double n13 = n12 + n11;
            final double n14 = -(n13 - n12 - n11);
            final double n15 = n13;
            final double n16 = n15 * 1.073741824E9;
            final double n17 = n15 + n16 - n16;
            final double n18 = n14 + (n15 - n17);
            final double n19 = n17;
            final double n20 = n19 * n8;
            final double n21 = n20 + n19 * n9;
            final double n22 = -(n21 - n20 - n19 * n9);
            final double n23 = n21;
            final double n24 = n23 + n18 * n8;
            final double n25 = n22 + -(n24 - n23 - n18 * n8);
            final double n26 = n24;
            final double n27 = n26 + n18 * n9;
            final double n28 = n25 + -(n27 - n26 - n18 * n9);
            final double n29 = n27;
            final double n30 = n29 + n8;
            final double n31 = n28 + -(n30 - n8 - n29);
            final double n32 = n30;
            final double n33 = n32 + n19;
            final double n34 = n31 + -(n33 - n32 - n19);
            final double n35 = n33;
            final double n36 = n35 + n9;
            final double n37 = n34 + -(n36 - n35 - n9);
            final double n38 = n36;
            final double n39 = n38 + n18;
            double n40 = n37 + -(n39 - n38 - n18);
            double n41 = n39;
            if (b) {
                final double n42 = 1.0 + n41;
                final double n43 = 1.0 / n42;
                final double n44 = -(n42 - 1.0 - n41) + n40;
                final double n45 = n41 * n43;
                final double n46 = n45 * 1.073741824E9;
                final double n47 = n45 + n46 - n46;
                final double n48 = n45 - n47;
                final double n49 = n42 * 1.073741824E9;
                final double n50 = n42 + n49 - n49;
                final double n51 = n42 - n50;
                final double n52 = n48 + (n41 - n50 * n47 - n50 * n48 - n51 * n47 - n51 * n48) * n43 + n40 * n43 + -n41 * n44 * n43 * n43;
                n41 = -n47;
                n40 = -n52;
            }
            if (array != null) {
                array[0] = n41;
                array[1] = n40;
            }
            return n41 + n40;
        }
        final double[] array2 = new double[2];
        exp_(v, 0.0, array2);
        if (v > 0.0) {
            return -1.0 + array2[0] + array2[1];
        }
        final double n53 = -1.0 + array2[0];
        return n53 + (-(n53 + 1.0 - array2[0]) + array2[1]);
    }
    
    static double cosh(double n) {
        if (Double.isNaN(n)) {
            return n;
        }
        if (n > 20.0) {
            if (n >= CommonsAccurateMath.LOG_MAX_VALUE) {
                final double exp = Math.exp(0.5 * n);
                return 0.5 * exp * exp;
            }
            return 0.5 * Math.exp(n);
        }
        else {
            if (n >= -20.0) {
                final double[] array = new double[2];
                if (n < 0.0) {
                    n = -n;
                }
                exp_(n, 0.0, array);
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
            if (n <= -CommonsAccurateMath.LOG_MAX_VALUE) {
                final double exp2 = Math.exp(-0.5 * n);
                return 0.5 * exp2 * exp2;
            }
            return 0.5 * Math.exp(-n);
        }
    }
    
    static double sinh(double n) {
        boolean b = false;
        if (Double.isNaN(n)) {
            return n;
        }
        if (n > 20.0) {
            if (n >= CommonsAccurateMath.LOG_MAX_VALUE) {
                final double exp = Math.exp(0.5 * n);
                return 0.5 * exp * exp;
            }
            return 0.5 * Math.exp(n);
        }
        else if (n < -20.0) {
            if (n <= -CommonsAccurateMath.LOG_MAX_VALUE) {
                final double exp2 = Math.exp(-0.5 * n);
                return -0.5 * exp2 * exp2;
            }
            return -0.5 * Math.exp(-n);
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
                exp_(n, 0.0, array);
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
                expm1_(n, array2);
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
    
    static double tanh(double v) {
        boolean b = false;
        if (Double.isNaN(v)) {
            return v;
        }
        if (v > 20.0) {
            return 1.0;
        }
        if (v < -20.0) {
            return -1.0;
        }
        if (v == 0.0) {
            return v;
        }
        if (v < 0.0) {
            v = -v;
            b = true;
        }
        double n20;
        if (v >= 0.5) {
            final double[] array = new double[2];
            exp_(v * 2.0, 0.0, array);
            final double n = array[0] + array[1];
            final double n2 = -(n - array[0] - array[1]);
            final double n3 = -1.0 + n;
            final double n4 = -(n3 + 1.0 - n);
            final double n5 = n3 + n2;
            final double n6 = n4 + -(n5 - n3 - n2);
            final double n7 = n5;
            final double n8 = 1.0 + n;
            final double n9 = -(n8 - 1.0 - n);
            final double n10 = n8 + n2;
            final double n11 = n9 + -(n10 - n8 - n2);
            final double n12 = n10;
            final double n13 = n12 * 1.073741824E9;
            final double n14 = n12 + n13 - n13;
            final double n15 = n12 - n14;
            final double n16 = n7 / n12;
            final double n17 = n16 * 1.073741824E9;
            final double n18 = n16 + n17 - n17;
            final double n19 = n16 - n18;
            n20 = n18 + (n19 + (n7 - n14 * n18 - n14 * n19 - n15 * n18 - n15 * n19) / n12 + n6 / n12 + -n11 * n7 / n12 / n12);
        }
        else {
            final double[] array2 = new double[2];
            expm1_(v * 2.0, array2);
            final double n21 = array2[0] + array2[1];
            final double n22 = -(n21 - array2[0] - array2[1]);
            final double n23 = n21;
            final double n24 = n22;
            final double n25 = 2.0 + n21;
            final double n26 = -(n25 - 2.0 - n21);
            final double n27 = n25 + n22;
            final double n28 = n26 + -(n27 - n25 - n22);
            final double n29 = n27;
            final double n30 = n29 * 1.073741824E9;
            final double n31 = n29 + n30 - n30;
            final double n32 = n29 - n31;
            final double n33 = n23 / n29;
            final double n34 = n33 * 1.073741824E9;
            final double n35 = n33 + n34 - n34;
            final double n36 = n33 - n35;
            n20 = n35 + (n36 + (n23 - n31 * n35 - n31 * n36 - n32 * n35 - n32 * n36) / n29 + n24 / n29 + -n28 * n23 / n29 / n29);
        }
        if (b) {
            n20 = -n20;
        }
        return n20;
    }
    
    static {
        LOG_MAX_VALUE = StrictMath.log(Double.MAX_VALUE);
    }
}
