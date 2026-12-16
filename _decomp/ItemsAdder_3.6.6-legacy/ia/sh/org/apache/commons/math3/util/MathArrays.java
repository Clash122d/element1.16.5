// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.Iterator;
import java.util.TreeSet;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.distribution.UniformIntegerDistribution;
import ia.sh.org.apache.commons.math3.random.RandomGenerator;
import ia.sh.org.apache.commons.math3.random.Well19937c;
import ia.sh.org.apache.commons.math3.exception.NoDataException;
import java.util.Arrays;
import java.lang.reflect.Array;
import ia.sh.org.apache.commons.math3.Field;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import ia.sh.org.apache.commons.math3.exception.MathIllegalArgumentException;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import ia.sh.org.apache.commons.math3.exception.NullArgumentException;
import ia.sh.org.apache.commons.math3.exception.NotPositiveException;
import ia.sh.org.apache.commons.math3.exception.NotANumberException;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.exception.NonMonotonicSequenceException;
import ia.sh.org.apache.commons.math3.exception.DimensionMismatchException;
import ia.sh.org.apache.commons.math3.exception.MathInternalError;

public class MathArrays
{
    private MathArrays() {
    }
    
    public static double[] scale(final double n, final double[] array) {
        final double[] array2 = new double[array.length];
        for (int i = 0; i < array.length; ++i) {
            array2[i] = array[i] * n;
        }
        return array2;
    }
    
    public static void scaleInPlace(final double n, final double[] array) {
        for (int i = 0; i < array.length; ++i) {
            final int n2 = i;
            array[n2] *= n;
        }
    }
    
    public static double[] ebeAdd(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        final double[] array3 = array.clone();
        for (int i = 0; i < array.length; ++i) {
            final double[] array4 = array3;
            final int n = i;
            array4[n] += array2[i];
        }
        return array3;
    }
    
    public static double[] ebeSubtract(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        final double[] array3 = array.clone();
        for (int i = 0; i < array.length; ++i) {
            final double[] array4 = array3;
            final int n = i;
            array4[n] -= array2[i];
        }
        return array3;
    }
    
    public static double[] ebeMultiply(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        final double[] array3 = array.clone();
        for (int i = 0; i < array.length; ++i) {
            final double[] array4 = array3;
            final int n = i;
            array4[n] *= array2[i];
        }
        return array3;
    }
    
    public static double[] ebeDivide(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        final double[] array3 = array.clone();
        for (int i = 0; i < array.length; ++i) {
            final double[] array4 = array3;
            final int n = i;
            array4[n] /= array2[i];
        }
        return array3;
    }
    
    public static double distance1(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        double n = 0.0;
        for (int i = 0; i < array.length; ++i) {
            n += FastMath.abs(array[i] - array2[i]);
        }
        return n;
    }
    
    public static int distance1(final int[] array, final int[] array2) {
        checkEqualLength(array, array2);
        int n = 0;
        for (int i = 0; i < array.length; ++i) {
            n += FastMath.abs(array[i] - array2[i]);
        }
        return n;
    }
    
    public static double distance(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        double n = 0.0;
        for (int i = 0; i < array.length; ++i) {
            final double n2 = array[i] - array2[i];
            n += n2 * n2;
        }
        return FastMath.sqrt(n);
    }
    
    public static double cosAngle(final double[] array, final double[] array2) {
        return linearCombination(array, array2) / (safeNorm(array) * safeNorm(array2));
    }
    
    public static double distance(final int[] array, final int[] array2) {
        checkEqualLength(array, array2);
        double n = 0.0;
        for (int i = 0; i < array.length; ++i) {
            final double n2 = array[i] - array2[i];
            n += n2 * n2;
        }
        return FastMath.sqrt(n);
    }
    
    public static double distanceInf(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        double max = 0.0;
        for (int i = 0; i < array.length; ++i) {
            max = FastMath.max(max, FastMath.abs(array[i] - array2[i]));
        }
        return max;
    }
    
    public static int distanceInf(final int[] array, final int[] array2) {
        checkEqualLength(array, array2);
        int max = 0;
        for (int i = 0; i < array.length; ++i) {
            max = FastMath.max(max, FastMath.abs(array[i] - array2[i]));
        }
        return max;
    }
    
    public static <T extends Comparable<? super T>> boolean isMonotonic(final T[] array, final MathArrays$OrderDirection mathArrays$OrderDirection, final boolean b) {
        Comparable<? super T> comparable = array[0];
        for (int length = array.length, i = 1; i < length; ++i) {
            switch (MathArrays$3.$SwitchMap$org$apache$commons$math3$util$MathArrays$OrderDirection[mathArrays$OrderDirection.ordinal()]) {
                case 1: {
                    final int compareTo = comparable.compareTo(array[i]);
                    if (b) {
                        if (compareTo >= 0) {
                            return false;
                        }
                        break;
                    }
                    else {
                        if (compareTo > 0) {
                            return false;
                        }
                        break;
                    }
                    break;
                }
                case 2: {
                    final int compareTo2 = array[i].compareTo((Object)comparable);
                    if (b) {
                        if (compareTo2 >= 0) {
                            return false;
                        }
                        break;
                    }
                    else {
                        if (compareTo2 > 0) {
                            return false;
                        }
                        break;
                    }
                    break;
                }
                default: {
                    throw new MathInternalError();
                }
            }
            comparable = array[i];
        }
        return true;
    }
    
    public static boolean isMonotonic(final double[] array, final MathArrays$OrderDirection mathArrays$OrderDirection, final boolean b) {
        return checkOrder(array, mathArrays$OrderDirection, b, false);
    }
    
    public static boolean checkEqualLength(final double[] array, final double[] array2, final boolean b) {
        if (array.length == array2.length) {
            return true;
        }
        if (b) {
            throw new DimensionMismatchException(array.length, array2.length);
        }
        return false;
    }
    
    public static void checkEqualLength(final double[] array, final double[] array2) {
        checkEqualLength(array, array2, true);
    }
    
    public static boolean checkEqualLength(final int[] array, final int[] array2, final boolean b) {
        if (array.length == array2.length) {
            return true;
        }
        if (b) {
            throw new DimensionMismatchException(array.length, array2.length);
        }
        return false;
    }
    
    public static void checkEqualLength(final int[] array, final int[] array2) {
        checkEqualLength(array, array2, true);
    }
    
    public static boolean checkOrder(final double[] array, final MathArrays$OrderDirection mathArrays$OrderDirection, final boolean b, final boolean b2) {
        double d = array[0];
        int length = 0;
        int i = 0;
    Label_0132:
        for (length = array.length, i = 1; i < length; ++i) {
            switch (MathArrays$3.$SwitchMap$org$apache$commons$math3$util$MathArrays$OrderDirection[mathArrays$OrderDirection.ordinal()]) {
                case 1: {
                    if (b) {
                        if (array[i] <= d) {
                            break Label_0132;
                        }
                        break;
                    }
                    else {
                        if (array[i] < d) {
                            break Label_0132;
                        }
                        break;
                    }
                    break;
                }
                case 2: {
                    if (b) {
                        if (array[i] >= d) {
                            break Label_0132;
                        }
                        break;
                    }
                    else {
                        if (array[i] > d) {
                            break Label_0132;
                        }
                        break;
                    }
                    break;
                }
                default: {
                    throw new MathInternalError();
                }
            }
            d = array[i];
        }
        if (i == length) {
            return true;
        }
        if (b2) {
            throw new NonMonotonicSequenceException(array[i], d, i, mathArrays$OrderDirection, b);
        }
        return false;
    }
    
    public static void checkOrder(final double[] array, final MathArrays$OrderDirection mathArrays$OrderDirection, final boolean b) {
        checkOrder(array, mathArrays$OrderDirection, b, true);
    }
    
    public static void checkOrder(final double[] array) {
        checkOrder(array, MathArrays$OrderDirection.INCREASING, true);
    }
    
    public static void checkRectangular(final long[][] array) {
        MathUtils.checkNotNull(array);
        for (int i = 1; i < array.length; ++i) {
            if (array[i].length != array[0].length) {
                throw new DimensionMismatchException(LocalizedFormats.DIFFERENT_ROWS_LENGTHS, array[i].length, array[0].length);
            }
        }
    }
    
    public static void checkPositive(final double[] array) {
        for (int i = 0; i < array.length; ++i) {
            if (array[i] <= 0.0) {
                throw new NotStrictlyPositiveException(array[i]);
            }
        }
    }
    
    public static void checkNotNaN(final double[] array) {
        for (int i = 0; i < array.length; ++i) {
            if (Double.isNaN(array[i])) {
                throw new NotANumberException();
            }
        }
    }
    
    public static void checkNonNegative(final long[] array) {
        for (int i = 0; i < array.length; ++i) {
            if (array[i] < 0L) {
                throw new NotPositiveException(array[i]);
            }
        }
    }
    
    public static void checkNonNegative(final long[][] array) {
        for (int i = 0; i < array.length; ++i) {
            for (int j = 0; j < array[i].length; ++j) {
                if (array[i][j] < 0L) {
                    throw new NotPositiveException(array[i][j]);
                }
            }
        }
    }
    
    public static double safeNorm(final double[] array) {
        final double n = 3.834E-20;
        final double n2 = 1.304E19;
        double n3 = 0.0;
        double n4 = 0.0;
        double a = 0.0;
        double n5 = 0.0;
        double n6 = 0.0;
        final double n7 = n2 / array.length;
        for (int i = 0; i < array.length; ++i) {
            final double abs = FastMath.abs(array[i]);
            if (abs < n || abs > n7) {
                if (abs > n) {
                    if (abs > n5) {
                        final double n8 = n5 / abs;
                        n3 = 1.0 + n3 * n8 * n8;
                        n5 = abs;
                    }
                    else {
                        final double n9 = abs / n5;
                        n3 += n9 * n9;
                    }
                }
                else if (abs > n6) {
                    final double n10 = n6 / abs;
                    a = 1.0 + a * n10 * n10;
                    n6 = abs;
                }
                else if (abs != 0.0) {
                    final double n11 = abs / n6;
                    a += n11 * n11;
                }
            }
            else {
                n4 += abs * abs;
            }
        }
        double n12;
        if (n3 != 0.0) {
            n12 = n5 * Math.sqrt(n3 + n4 / n5 / n5);
        }
        else if (n4 == 0.0) {
            n12 = n6 * Math.sqrt(a);
        }
        else if (n4 >= n6) {
            n12 = Math.sqrt(n4 * (1.0 + n6 / n4 * (n6 * a)));
        }
        else {
            n12 = Math.sqrt(n6 * (n4 / n6 + n6 * a));
        }
        return n12;
    }
    
    public static void sortInPlace(final double[] array, final double[]... array2) {
        sortInPlace(array, MathArrays$OrderDirection.INCREASING, array2);
    }
    
    public static void sortInPlace(final double[] array, final MathArrays$OrderDirection mathArrays$OrderDirection, final double[]... array2) {
        if (array == null) {
            throw new NullArgumentException();
        }
        final int length = array2.length;
        final int length2 = array.length;
        for (final double[] array3 : array2) {
            if (array3 == null) {
                throw new NullArgumentException();
            }
            if (array3.length != length2) {
                throw new DimensionMismatchException(array3.length, length2);
            }
        }
        final ArrayList list = new ArrayList(length2);
        for (int j = 0; j < length2; ++j) {
            list.add((Object)new MathArrays$PairDoubleInteger(array[j], j));
        }
        Collections.sort((List<Object>)list, (Comparator<? super Object>)((mathArrays$OrderDirection == MathArrays$OrderDirection.INCREASING) ? new MathArrays$1() : new MathArrays$2()));
        final int[] array4 = new int[length2];
        for (int k = 0; k < length2; ++k) {
            final MathArrays$PairDoubleInteger mathArrays$PairDoubleInteger = (MathArrays$PairDoubleInteger)list.get(k);
            array[k] = mathArrays$PairDoubleInteger.getKey();
            array4[k] = mathArrays$PairDoubleInteger.getValue();
        }
        for (final double[] array5 : array2) {
            final double[] array6 = array5.clone();
            for (int n = 0; n < length2; ++n) {
                array5[n] = array6[array4[n]];
            }
        }
    }
    
    public static int[] copyOf(final int[] array) {
        return copyOf(array, array.length);
    }
    
    public static double[] copyOf(final double[] array) {
        return copyOf(array, array.length);
    }
    
    public static int[] copyOf(final int[] array, final int n) {
        final int[] array2 = new int[n];
        System.arraycopy(array, 0, array2, 0, FastMath.min(n, array.length));
        return array2;
    }
    
    public static double[] copyOf(final double[] array, final int n) {
        final double[] array2 = new double[n];
        System.arraycopy(array, 0, array2, 0, FastMath.min(n, array.length));
        return array2;
    }
    
    public static double[] copyOfRange(final double[] array, final int n, final int n2) {
        final int n3 = n2 - n;
        final double[] array2 = new double[n3];
        System.arraycopy(array, n, array2, 0, FastMath.min(n3, array.length - n));
        return array2;
    }
    
    public static double linearCombination(final double[] array, final double[] array2) {
        checkEqualLength(array, array2);
        final int length = array.length;
        if (length == 1) {
            return array[0] * array2[0];
        }
        final double[] array3 = new double[length];
        double n = 0.0;
        for (int i = 0; i < length; ++i) {
            final double n2 = array[i];
            final double longBitsToDouble = Double.longBitsToDouble(Double.doubleToRawLongBits(n2) & 0xFFFFFFFFF8000000L);
            final double n3 = n2 - longBitsToDouble;
            final double n4 = array2[i];
            final double longBitsToDouble2 = Double.longBitsToDouble(Double.doubleToRawLongBits(n4) & 0xFFFFFFFFF8000000L);
            final double n5 = n4 - longBitsToDouble2;
            array3[i] = n2 * n4;
            n += n3 * n5 - (array3[i] - longBitsToDouble * longBitsToDouble2 - n3 * longBitsToDouble2 - longBitsToDouble * n5);
        }
        final double n6 = array3[0];
        final double n7 = array3[1];
        double n8 = n6 + n7;
        final double n9 = n8 - n7;
        double n10 = n7 - (n8 - n9) + (n6 - n9);
        for (int n11 = length - 1, j = 1; j < n11; ++j) {
            final double n12 = array3[j + 1];
            final double n13 = n8 + n12;
            final double n14 = n13 - n12;
            n10 += n12 - (n13 - n14) + (n8 - n14);
            n8 = n13;
        }
        double v = n8 + (n + n10);
        if (Double.isNaN(v)) {
            v = 0.0;
            for (int k = 0; k < length; ++k) {
                v += array[k] * array2[k];
            }
        }
        return v;
    }
    
    public static double linearCombination(final double n, final double n2, final double n3, final double n4) {
        final double longBitsToDouble = Double.longBitsToDouble(Double.doubleToRawLongBits(n) & 0xFFFFFFFFF8000000L);
        final double n5 = n - longBitsToDouble;
        final double longBitsToDouble2 = Double.longBitsToDouble(Double.doubleToRawLongBits(n2) & 0xFFFFFFFFF8000000L);
        final double n6 = n2 - longBitsToDouble2;
        final double n7 = n * n2;
        final double n8 = n5 * n6 - (n7 - longBitsToDouble * longBitsToDouble2 - n5 * longBitsToDouble2 - longBitsToDouble * n6);
        final double longBitsToDouble3 = Double.longBitsToDouble(Double.doubleToRawLongBits(n3) & 0xFFFFFFFFF8000000L);
        final double n9 = n3 - longBitsToDouble3;
        final double longBitsToDouble4 = Double.longBitsToDouble(Double.doubleToRawLongBits(n4) & 0xFFFFFFFFF8000000L);
        final double n10 = n4 - longBitsToDouble4;
        final double n11 = n3 * n4;
        final double n12 = n9 * n10 - (n11 - longBitsToDouble3 * longBitsToDouble4 - n9 * longBitsToDouble4 - longBitsToDouble3 * n10);
        final double n13 = n7 + n11;
        final double n14 = n13 - n11;
        double v = n13 + (n8 + n12 + (n11 - (n13 - n14) + (n7 - n14)));
        if (Double.isNaN(v)) {
            v = n * n2 + n3 * n4;
        }
        return v;
    }
    
    public static double linearCombination(final double n, final double n2, final double n3, final double n4, final double n5, final double n6) {
        final double longBitsToDouble = Double.longBitsToDouble(Double.doubleToRawLongBits(n) & 0xFFFFFFFFF8000000L);
        final double n7 = n - longBitsToDouble;
        final double longBitsToDouble2 = Double.longBitsToDouble(Double.doubleToRawLongBits(n2) & 0xFFFFFFFFF8000000L);
        final double n8 = n2 - longBitsToDouble2;
        final double n9 = n * n2;
        final double n10 = n7 * n8 - (n9 - longBitsToDouble * longBitsToDouble2 - n7 * longBitsToDouble2 - longBitsToDouble * n8);
        final double longBitsToDouble3 = Double.longBitsToDouble(Double.doubleToRawLongBits(n3) & 0xFFFFFFFFF8000000L);
        final double n11 = n3 - longBitsToDouble3;
        final double longBitsToDouble4 = Double.longBitsToDouble(Double.doubleToRawLongBits(n4) & 0xFFFFFFFFF8000000L);
        final double n12 = n4 - longBitsToDouble4;
        final double n13 = n3 * n4;
        final double n14 = n11 * n12 - (n13 - longBitsToDouble3 * longBitsToDouble4 - n11 * longBitsToDouble4 - longBitsToDouble3 * n12);
        final double longBitsToDouble5 = Double.longBitsToDouble(Double.doubleToRawLongBits(n5) & 0xFFFFFFFFF8000000L);
        final double n15 = n5 - longBitsToDouble5;
        final double longBitsToDouble6 = Double.longBitsToDouble(Double.doubleToRawLongBits(n6) & 0xFFFFFFFFF8000000L);
        final double n16 = n6 - longBitsToDouble6;
        final double n17 = n5 * n6;
        final double n18 = n15 * n16 - (n17 - longBitsToDouble5 * longBitsToDouble6 - n15 * longBitsToDouble6 - longBitsToDouble5 * n16);
        final double n19 = n9 + n13;
        final double n20 = n19 - n13;
        final double n21 = n13 - (n19 - n20) + (n9 - n20);
        final double n22 = n19 + n17;
        final double n23 = n22 - n17;
        double v = n22 + (n10 + n14 + n18 + n21 + (n17 - (n22 - n23) + (n19 - n23)));
        if (Double.isNaN(v)) {
            v = n * n2 + n3 * n4 + n5 * n6;
        }
        return v;
    }
    
    public static double linearCombination(final double n, final double n2, final double n3, final double n4, final double n5, final double n6, final double n7, final double n8) {
        final double longBitsToDouble = Double.longBitsToDouble(Double.doubleToRawLongBits(n) & 0xFFFFFFFFF8000000L);
        final double n9 = n - longBitsToDouble;
        final double longBitsToDouble2 = Double.longBitsToDouble(Double.doubleToRawLongBits(n2) & 0xFFFFFFFFF8000000L);
        final double n10 = n2 - longBitsToDouble2;
        final double n11 = n * n2;
        final double n12 = n9 * n10 - (n11 - longBitsToDouble * longBitsToDouble2 - n9 * longBitsToDouble2 - longBitsToDouble * n10);
        final double longBitsToDouble3 = Double.longBitsToDouble(Double.doubleToRawLongBits(n3) & 0xFFFFFFFFF8000000L);
        final double n13 = n3 - longBitsToDouble3;
        final double longBitsToDouble4 = Double.longBitsToDouble(Double.doubleToRawLongBits(n4) & 0xFFFFFFFFF8000000L);
        final double n14 = n4 - longBitsToDouble4;
        final double n15 = n3 * n4;
        final double n16 = n13 * n14 - (n15 - longBitsToDouble3 * longBitsToDouble4 - n13 * longBitsToDouble4 - longBitsToDouble3 * n14);
        final double longBitsToDouble5 = Double.longBitsToDouble(Double.doubleToRawLongBits(n5) & 0xFFFFFFFFF8000000L);
        final double n17 = n5 - longBitsToDouble5;
        final double longBitsToDouble6 = Double.longBitsToDouble(Double.doubleToRawLongBits(n6) & 0xFFFFFFFFF8000000L);
        final double n18 = n6 - longBitsToDouble6;
        final double n19 = n5 * n6;
        final double n20 = n17 * n18 - (n19 - longBitsToDouble5 * longBitsToDouble6 - n17 * longBitsToDouble6 - longBitsToDouble5 * n18);
        final double longBitsToDouble7 = Double.longBitsToDouble(Double.doubleToRawLongBits(n7) & 0xFFFFFFFFF8000000L);
        final double n21 = n7 - longBitsToDouble7;
        final double longBitsToDouble8 = Double.longBitsToDouble(Double.doubleToRawLongBits(n8) & 0xFFFFFFFFF8000000L);
        final double n22 = n8 - longBitsToDouble8;
        final double n23 = n7 * n8;
        final double n24 = n21 * n22 - (n23 - longBitsToDouble7 * longBitsToDouble8 - n21 * longBitsToDouble8 - longBitsToDouble7 * n22);
        final double n25 = n11 + n15;
        final double n26 = n25 - n15;
        final double n27 = n15 - (n25 - n26) + (n11 - n26);
        final double n28 = n25 + n19;
        final double n29 = n28 - n19;
        final double n30 = n19 - (n28 - n29) + (n25 - n29);
        final double n31 = n28 + n23;
        final double n32 = n31 - n23;
        double v = n31 + (n12 + n16 + n20 + n24 + n27 + n30 + (n23 - (n31 - n32) + (n28 - n32)));
        if (Double.isNaN(v)) {
            v = n * n2 + n3 * n4 + n5 * n6 + n7 * n8;
        }
        return v;
    }
    
    public static boolean equals(final float[] array, final float[] array2) {
        if (array == null || array2 == null) {
            return !(array == null ^ array2 == null);
        }
        if (array.length != array2.length) {
            return false;
        }
        for (int i = 0; i < array.length; ++i) {
            if (!Precision.equals(array[i], array2[i])) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean equalsIncludingNaN(final float[] array, final float[] array2) {
        if (array == null || array2 == null) {
            return !(array == null ^ array2 == null);
        }
        if (array.length != array2.length) {
            return false;
        }
        for (int i = 0; i < array.length; ++i) {
            if (!Precision.equalsIncludingNaN(array[i], array2[i])) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean equals(final double[] array, final double[] array2) {
        if (array == null || array2 == null) {
            return !(array == null ^ array2 == null);
        }
        if (array.length != array2.length) {
            return false;
        }
        for (int i = 0; i < array.length; ++i) {
            if (!Precision.equals(array[i], array2[i])) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean equalsIncludingNaN(final double[] array, final double[] array2) {
        if (array == null || array2 == null) {
            return !(array == null ^ array2 == null);
        }
        if (array.length != array2.length) {
            return false;
        }
        for (int i = 0; i < array.length; ++i) {
            if (!Precision.equalsIncludingNaN(array[i], array2[i])) {
                return false;
            }
        }
        return true;
    }
    
    public static double[] normalizeArray(final double[] array, final double n) {
        if (Double.isInfinite(n)) {
            throw new MathIllegalArgumentException(LocalizedFormats.NORMALIZE_INFINITE, new Object[0]);
        }
        if (Double.isNaN(n)) {
            throw new MathIllegalArgumentException(LocalizedFormats.NORMALIZE_NAN, new Object[0]);
        }
        double n2 = 0.0;
        final int length = array.length;
        final double[] array2 = new double[length];
        for (int i = 0; i < length; ++i) {
            if (Double.isInfinite(array[i])) {
                throw new MathIllegalArgumentException(LocalizedFormats.INFINITE_ARRAY_ELEMENT, new Object[] { array[i], i });
            }
            if (!Double.isNaN(array[i])) {
                n2 += array[i];
            }
        }
        if (n2 == 0.0) {
            throw new MathArithmeticException(LocalizedFormats.ARRAY_SUMS_TO_ZERO, new Object[0]);
        }
        for (int j = 0; j < length; ++j) {
            if (Double.isNaN(array[j])) {
                array2[j] = Double.NaN;
            }
            else {
                array2[j] = array[j] * n / n2;
            }
        }
        return array2;
    }
    
    public static <T> T[] buildArray(final Field<T> field, final int length) {
        final Object[] a = (Object[])Array.newInstance(field.getRuntimeClass(), length);
        Arrays.fill(a, field.getZero());
        return (T[])a;
    }
    
    public static <T> T[][] buildArray(final Field<T> field, final int length, final int n) {
        Object[][] array;
        if (n < 0) {
            array = (Object[][])Array.newInstance(buildArray(field, 0).getClass(), length);
        }
        else {
            array = (Object[][])Array.newInstance(field.getRuntimeClass(), length, n);
            for (int i = 0; i < length; ++i) {
                Arrays.fill(array[i], field.getZero());
            }
        }
        return (T[][])array;
    }
    
    public static double[] convolve(final double[] array, final double[] array2) {
        MathUtils.checkNotNull(array);
        MathUtils.checkNotNull(array2);
        final int length = array.length;
        final int length2 = array2.length;
        if (length == 0 || length2 == 0) {
            throw new NoDataException();
        }
        final int n = length + length2 - 1;
        final double[] array3 = new double[n];
        for (int i = 0; i < n; ++i) {
            double n2 = 0.0;
            for (int max = FastMath.max(0, i + 1 - length), n3 = i - max; max < length2 && n3 >= 0; n2 += array[n3--] * array2[max++]) {}
            array3[i] = n2;
        }
        return array3;
    }
    
    public static void shuffle(final int[] array, final int n, final MathArrays$Position mathArrays$Position) {
        shuffle(array, n, mathArrays$Position, new Well19937c());
    }
    
    public static void shuffle(final int[] array, final int n, final MathArrays$Position mathArrays$Position, final RandomGenerator randomGenerator) {
        switch (MathArrays$3.$SwitchMap$org$apache$commons$math3$util$MathArrays$Position[mathArrays$Position.ordinal()]) {
            case 1: {
                for (int i = array.length - 1; i >= n; --i) {
                    int sample;
                    if (i == n) {
                        sample = n;
                    }
                    else {
                        sample = new UniformIntegerDistribution(randomGenerator, n, i).sample();
                    }
                    final int n2 = array[sample];
                    array[sample] = array[i];
                    array[i] = n2;
                }
                break;
            }
            case 2: {
                for (int j = 0; j <= n; ++j) {
                    int sample2;
                    if (j == n) {
                        sample2 = n;
                    }
                    else {
                        sample2 = new UniformIntegerDistribution(randomGenerator, j, n).sample();
                    }
                    final int n3 = array[sample2];
                    array[sample2] = array[j];
                    array[j] = n3;
                }
                break;
            }
            default: {
                throw new MathInternalError();
            }
        }
    }
    
    public static void shuffle(final int[] array, final RandomGenerator randomGenerator) {
        shuffle(array, 0, MathArrays$Position.TAIL, randomGenerator);
    }
    
    public static void shuffle(final int[] array) {
        shuffle(array, new Well19937c());
    }
    
    public static int[] natural(final int n) {
        return sequence(n, 0, 1);
    }
    
    public static int[] sequence(final int n, final int n2, final int n3) {
        final int[] array = new int[n];
        for (int i = 0; i < n; ++i) {
            array[i] = n2 + i * n3;
        }
        return array;
    }
    
    public static boolean verifyValues(final double[] array, final int n, final int n2) {
        return verifyValues(array, n, n2, false);
    }
    
    public static boolean verifyValues(final double[] array, final int i, final int j, final boolean b) {
        if (array == null) {
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        }
        if (i < 0) {
            throw new NotPositiveException(LocalizedFormats.START_POSITION, i);
        }
        if (j < 0) {
            throw new NotPositiveException(LocalizedFormats.LENGTH, j);
        }
        if (i + j > array.length) {
            throw new NumberIsTooLargeException(LocalizedFormats.SUBARRAY_ENDS_AFTER_ARRAY_END, i + j, array.length, true);
        }
        return j != 0 || b;
    }
    
    public static boolean verifyValues(final double[] array, final double[] array2, final int n, final int n2) {
        return verifyValues(array, array2, n, n2, false);
    }
    
    public static boolean verifyValues(final double[] array, final double[] array2, final int n, final int n2, final boolean b) {
        if (array2 == null || array == null) {
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        }
        checkEqualLength(array2, array);
        int n3 = 0;
        for (int i = n; i < n + n2; ++i) {
            final double n4 = array2[i];
            if (Double.isNaN(n4)) {
                throw new MathIllegalArgumentException(LocalizedFormats.NAN_ELEMENT_AT_INDEX, new Object[] { i });
            }
            if (Double.isInfinite(n4)) {
                throw new MathIllegalArgumentException(LocalizedFormats.INFINITE_ARRAY_ELEMENT, new Object[] { n4, i });
            }
            if (n4 < 0.0) {
                throw new MathIllegalArgumentException(LocalizedFormats.NEGATIVE_ELEMENT_AT_INDEX, new Object[] { i, n4 });
            }
            if (n3 == 0 && n4 > 0.0) {
                n3 = 1;
            }
        }
        if (n3 == 0) {
            throw new MathIllegalArgumentException(LocalizedFormats.WEIGHT_AT_LEAST_ONE_NON_ZERO, new Object[0]);
        }
        return verifyValues(array, n, n2, b);
    }
    
    public static double[] concatenate(final double[]... array) {
        int n = 0;
        for (int length = array.length, i = 0; i < length; ++i) {
            n += array[i].length;
        }
        int n2 = 0;
        final double[] array2 = new double[n];
        for (int j = 0; j < array.length; ++j) {
            final int length2 = array[j].length;
            System.arraycopy(array[j], 0, array2, n2, length2);
            n2 += length2;
        }
        return array2;
    }
    
    public static double[] unique(final double[] array) {
        final TreeSet set = new TreeSet();
        for (int i = 0; i < array.length; ++i) {
            set.add(array[i]);
        }
        final int size = set.size();
        final double[] array2 = new double[size];
        final Iterator iterator = set.iterator();
        int n = 0;
        while (iterator.hasNext()) {
            array2[size - ++n] = (double)iterator.next();
        }
        return array2;
    }
}
