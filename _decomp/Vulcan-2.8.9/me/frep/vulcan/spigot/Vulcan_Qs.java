// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import java.util.Map;
import org.bukkit.util.NumberConversions;
import java.math.RoundingMode;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.function.Supplier;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.Collection;
import java.text.DecimalFormat;

public final class Vulcan_Qs
{
    public static final double Vulcan_B;
    private static String[] Vulcan_S;
    private static final long a;
    private static final String[] b;
    
    public static double Vulcan_C(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        return Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2);
    }
    
    public static double Vulcan__(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        return Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3);
    }
    
    public static String Vulcan_w(final Object[] array) {
        return new DecimalFormat(Vulcan_Qs.b[0]).format((double)array[0]);
    }
    
    public static float Vulcan_z(final Object[] array) {
        final float abs = Math.abs((float)array[0] % 360.0f - (float)array[1] % 360.0f);
        return (float)Math.abs(Math.min(360.0 - abs, abs));
    }
    
    public static double Vulcan_m(final Object[] array) {
        final Collection collection = (Collection)array[0];
        final long n = Vulcan_Qs.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        int n2 = 0;
        double n3 = 0.0;
        double n4 = 0.0;
        final String[] array2 = vulcan_j;
        while (true) {
            for (final Number n5 : collection) {
                if (n >= 0L) {
                    final double n6 = n3 + n5.doubleValue();
                    if (array2 == null) {
                        final double n7 = n6;
                        double n9 = 0.0;
                        for (final Number n8 : collection) {
                            if (n > 0L) {
                                n9 = n4 + Math.pow(n8.doubleValue() - n7, 2.0);
                                if (array2 == null) {
                                    return n9;
                                }
                                n4 = n9;
                            }
                            if (array2 == null) {
                                break;
                            }
                        }
                        return n9;
                    }
                    n3 = n6;
                    ++n2;
                }
                if (array2 == null) {
                    break;
                }
            }
            final double n10 = n3;
            if (n > 0L) {
                final double n11 = n10 / n2;
            }
            continue;
        }
    }
    
    public static double Vulcan_T(final Object[] array) {
        return Math.sqrt(Vulcan_m(new Object[] { array[0], Vulcan_Qs.a ^ (long)array[1] ^ 0x4284CD6E2368L }));
    }
    
    public static double Vulcan_R(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final int intValue3 = (int)array[2];
        final Collection collection = (Collection)array[3];
        final long n = ((long)intValue << 32 | (long)intValue2 << 48 >>> 32 | (long)intValue3 << 48 >>> 48) ^ Vulcan_Qs.a ^ 0x589C7952F8B0L;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        double n2 = 0.0;
        int n3 = 0;
        final ArrayList arrayList = Lists.newArrayList();
        final Iterator iterator = collection.iterator();
        final String[] array2 = vulcan_j;
    Label_0186:
        while (true) {
            while (iterator.hasNext()) {
                final Number n4 = (Number)iterator.next();
                final double n5 = n2 + n4.doubleValue();
                if (intValue > 0) {
                    n2 = n5;
                    try {
                        ++n3;
                        arrayList.add(n4.doubleValue());
                        Block_8: {
                            while (array2 != null) {
                                if (array2 != null) {
                                    continue Label_0186;
                                }
                                if (intValue2 >= 0) {
                                    break Block_8;
                                }
                            }
                            break Label_0186;
                        }
                    }
                    catch (final NullPointerException ex) {
                        throw a(ex);
                    }
                    break;
                    final double n6 = n2 / n3;
                }
                final double n7 = n5;
                try {
                    if (n3 % 2 != 0) {
                        final double doubleValue = (double)arrayList.get(n3 / 2);
                        return 3.0 * (n7 - doubleValue) / Vulcan_m(new Object[] { collection, n });
                    }
                }
                catch (final NullPointerException ex2) {
                    throw a(ex2);
                }
                final double doubleValue = ((double)arrayList.get((n3 - 1) / 2) + (double)arrayList.get(n3 / 2)) / 2.0;
                return 3.0 * (n7 - doubleValue) / Vulcan_m(new Object[] { collection, n });
            }
            Collections.sort((List<Comparable>)arrayList);
            continue Label_0186;
        }
    }
    
    public static double Vulcan_A(final Object[] array) {
        final Collection collection = (Collection)array[0];
        final long n = Vulcan_Qs.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0047: {
            Collection collection2;
            try {
                collection2 = collection;
                if (vulcan_j == null) {
                    break Label_0047;
                }
                if (collection2 == null) {
                    return 0.0;
                }
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                if (collection2.isEmpty()) {
                    return 0.0;
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        double n2 = 0.0;
        double n4 = 0.0;
        for (final Number n3 : collection) {
            if (n > 0L) {
                n4 = n2 + n3.doubleValue();
                if (vulcan_j == null) {
                    return n4;
                }
                n2 = n4;
            }
            if (vulcan_j == null) {
                break;
            }
        }
        final double n5 = n2;
        if (n > 0L) {
            final double n6 = n5 / collection.size();
            return n4;
        }
        return n4;
    }
    
    public static double Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final Collection collection = (Collection)array[1];
        final long n = Vulcan_Qs.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        double n2 = 0.0;
        int n3 = 0;
        final Iterator iterator = collection.iterator();
        final String[] array2 = vulcan_j;
        String[] array3;
        int n4;
        double n5;
        double n6;
        double n8;
        double n9;
        double n7;
        double n10;
        double n11;
        double n12;
        double n13;
        double n15;
        double n16;
        double n17 = 0.0;
        Label_0142:Label_0144_Outer:
        while (true) {
        Label_0172_Outer:
            while (true) {
                while (true) {
                    while (iterator.hasNext()) {
                        n2 += ((Number)iterator.next()).doubleValue();
                        try {
                            ++n3;
                            do {
                                array3 = array2;
                                if (n >= 0L && array3 == null) {
                                    break Label_0142;
                                }
                                if (array3 == null) {
                                    continue Label_0144_Outer;
                                }
                                continue Label_0142;
                            } while (n < 0L);
                        }
                        catch (final NullPointerException ex) {
                            throw a(ex);
                        }
                        break;
                        n4 = n3;
                        n5 = n4 * (n3 + 1.0);
                        n6 = (n3 - 1.0) * (n3 - 2.0) * (n3 - 3.0);
                        n7 = n8 / n9;
                        n10 = 3.0 * Math.pow(n3 - 1.0, 2.0) / ((n3 - 2.0) * (n3 - 3.0));
                        n11 = n2 / n3;
                        n12 = 0.0;
                        n13 = 0.0;
                        for (final Number n14 : collection) {
                            n12 += Math.pow(n11 - n14.doubleValue(), 2.0);
                            if (n >= 0L) {
                                n15 = n13 + Math.pow(n11 - n14.doubleValue(), 4.0);
                                if (array2 == null) {
                                    return n15;
                                }
                                n13 = n15;
                            }
                            if (array2 == null) {
                                break;
                            }
                        }
                        n16 = n7 * (n13 / Math.pow(n12 / n2, 2.0));
                        if (n >= 0L) {
                            return n15;
                        }
                        return n15;
                    }
                    try {
                        n8 = n3;
                        n9 = 3.0;
                        if (n < 0L) {
                            continue;
                        }
                        n17 = (n4 = dcmpg(n8, n9));
                        if (array2 == null) {
                            continue Label_0172_Outer;
                        }
                        if (n17 < 0) {
                            return 0.0;
                        }
                        continue Label_0142;
                    }
                    catch (final NullPointerException ex2) {
                        throw a(ex2);
                    }
                    break;
                }
                break;
            }
            try {
                if (n17 < 0) {
                    return 0.0;
                }
            }
            catch (final NullPointerException ex3) {
                throw a(ex3);
            }
            continue Label_0142;
        }
    }
    
    public static Number Vulcan_e(final Object[] array) {
        final Collection collection = (Collection)array[0];
        final HashMap hashMap = new HashMap();
        collection.forEach(Vulcan_Qs::lambda$getModeElevated$0);
        return (Number)((Vulcan_eJ)hashMap.keySet().stream().map(Vulcan_Qs::lambda$getModeElevated$1).max(Comparator.comparing((Function<? super T, ?>)Vulcan_eJ::Vulcan_B, Comparator.naturalOrder())).orElseThrow(NullPointerException::new)).Vulcan_L(new Object[0]);
    }
    
    public static Double Vulcan_y(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final HashMap hashMap = new HashMap();
        Arrays.stream(array2).forEach(Vulcan_Qs::lambda$getMode$2);
        return (Double)((Vulcan_eJ)hashMap.keySet().stream().map(Vulcan_Qs::lambda$getMode$3).max(Comparator.comparing((Function<? super T, ?>)Vulcan_eJ::Vulcan_B, Comparator.naturalOrder())).orElseThrow(NullPointerException::new)).Vulcan_L(new Object[0]);
    }
    
    public static double Vulcan_l(final Object[] array) {
        final double doubleValue = (double)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan_Qs.a ^ (long)array[2];
        try {
            if (intValue < 0) {
                throw new IllegalArgumentException();
            }
        }
        catch (final NullPointerException ex) {
            throw a(ex);
        }
        return new BigDecimal(doubleValue).setScale(intValue, RoundingMode.HALF_UP).doubleValue();
    }
    
    public static int Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final Collection collection = (Collection)array[1];
        final long n = Vulcan_Qs.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        int n2 = (int)collection.toArray()[0];
        int n3 = 0;
        final String[] array2 = vulcan_j;
        final Iterator iterator = collection.iterator();
        Number n4;
    Block_6:
        do {
            iterator.hasNext();
            int i = 0;
        Label_0064:
            while (i != 0) {
                final Number obj = (Number)iterator.next();
                int n5;
                int equals = n5 = 1;
                String[] array3 = null;
                while (array3 != null) {
                    int n6 = n5;
                    final Iterator iterator2 = collection.iterator();
                Label_0112_Outer:
                    while (true) {
                        while (true) {
                            Label_0197: {
                                if (!iterator2.hasNext()) {
                                    break Label_0197;
                                }
                                final Object next = iterator2.next();
                                int n8;
                                int n7;
                                i = (n5 = (n7 = (n8 = (equals = (((Number)next).equals(obj) ? 1 : 0)))));
                                if (array2 == null) {
                                    continue Label_0064;
                                }
                                Label_0192: {
                                    Label_0190: {
                                        Label_0161: {
                                            Label_0159: {
                                                try {
                                                    final String[] array4;
                                                    array3 = (array4 = array2);
                                                    if (n <= 0L) {
                                                        break;
                                                    }
                                                    if (n <= 0L) {
                                                        break Label_0161;
                                                    }
                                                    if (array3 == null) {
                                                        break Label_0161;
                                                    }
                                                    if (i == 0) {
                                                        break Label_0159;
                                                    }
                                                }
                                                catch (final NullPointerException ex) {
                                                    throw a(ex);
                                                }
                                                ++n6;
                                            }
                                            n8 = (n7 = n6);
                                            try {
                                                final String[] array4 = array2;
                                                if (array4 == null) {
                                                    break Label_0190;
                                                }
                                                if (n7 <= n3) {
                                                    break Label_0192;
                                                }
                                            }
                                            catch (final NullPointerException ex2) {
                                                throw a(ex2);
                                            }
                                        }
                                        n2 = (int)obj;
                                        n8 = n6;
                                    }
                                    n3 = n8;
                                }
                                if (array2 != null) {
                                    continue Label_0112_Outer;
                                }
                            }
                            Object next;
                            n4 = (Number)(next = array2);
                            if (n >= 0L) {
                                continue Block_6;
                            }
                            continue;
                        }
                    }
                }
                return equals;
            }
            break;
        } while (n4 != null);
        return n2;
    }
    
    private static double Vulcan_c(final Object[] array) {
        final List list = (List)array[0];
        final long n = Vulcan_Qs.a ^ (long)array[1];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0053: {
            List list2;
            try {
                final Object value;
                list2 = (List)(value = list);
                if (vulcan_j == null) {
                    return (double)value;
                }
                final int n2 = list2.size();
                final int n3 = 2;
                final int n4 = n2 % n3;
                if (n4 == 0) {
                    break Label_0053;
                }
                break Label_0053;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                final int n2 = list2.size();
                final int n3 = 2;
                final int n4 = n2 % n3;
                if (n4 == 0) {
                    return ((double)list.get(list.size() / 2) + (double)list.get(list.size() / 2 - 1)) / 2.0;
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        Object value = list.get(list.size() / 2);
        return (double)value;
    }
    
    public static boolean Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Number n = (Number)array[1];
        final long n2 = Vulcan_Qs.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0071: {
            int n4 = 0;
            double contains = 0.0;
            Label_0051: {
                int n3;
                try {
                    n3 = (int)(contains = (n4 = dcmpg(n.doubleValue(), 1.0)));
                    if (vulcan_j == null) {
                        break Label_0071;
                    }
                    if (n3 < 0) {
                        break Label_0051;
                    }
                    return false;
                }
                catch (final NullPointerException ex) {
                    throw a(ex);
                }
                try {
                    if (n3 >= 0) {
                        return false;
                    }
                    n4 = (int)(contains = (Double.toString(n.doubleValue()).contains("E") ? 1 : 0));
                }
                catch (final NullPointerException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_j == null) {
                    return n4 != 0;
                }
                if (contains == 0) {
                    return false;
                }
            }
            catch (final NullPointerException ex3) {
                throw a(ex3);
            }
        }
        int n4 = true ? 1 : 0;
        return n4 != 0;
        n4 = (false ? 1 : 0);
        return n4 != 0;
    }
    
    public static long Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final long longValue2 = (long)array[1];
        final long n = Vulcan_Qs.a ^ (long)array[2] ^ 0x2FAF74A95A7BL;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        Label_0076: {
            long n2;
            long n4;
            try {
                final long n3;
                n2 = (n3 = longValue2);
                final long n5;
                n4 = (n5 = 16384L);
                if (vulcan_j == null) {
                    return Vulcan_m(new Object[] { n3, n5, n });
                }
                final long n6 = lcmp(n2, n4);
                if (n6 <= 0) {
                    break Label_0076;
                }
                break Label_0076;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                final long n6 = lcmp(n2, n4);
                if (n6 <= 0) {
                    return longValue;
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        long n3 = longValue2;
        long n5 = longValue % longValue2;
        return Vulcan_m(new Object[] { n3, n5, n });
    }
    
    public static double Vulcan_J(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final double doubleValue = (double)array[2];
        final int intValue3 = (int)array[3];
        final double doubleValue2 = (double)array[4];
        final long n = ((long)intValue << 32 | (long)intValue2 << 48 >>> 32 | (long)intValue3 << 48 >>> 48) ^ Vulcan_Qs.a ^ 0x2FAF74A95A7BL;
        final int i = (int)(n >>> 32);
        final int j = (int)(n << 32 >>> 48);
        final int n2 = (int)(n << 48 >>> 48);
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        double abs = 0.0;
        double n5 = 0.0;
        Label_0230: {
            double n4 = 0.0;
            Label_0210: {
                Label_0146: {
                    double n3;
                    try {
                        n3 = (n4 = dcmpg(doubleValue, doubleValue2));
                        if (vulcan_j == null) {
                            break Label_0230;
                        }
                        if (n3 < 0) {
                            break Label_0146;
                        }
                        break Label_0210;
                    }
                    catch (final NullPointerException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n3 < 0) {
                            return Vulcan_J(new Object[] { i, j, doubleValue2, (int)(short)n2, doubleValue });
                        }
                    }
                    catch (final NullPointerException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    abs = Math.abs(doubleValue2);
                    n5 = 0.001;
                    if (vulcan_j == null) {
                        return Vulcan_J(new Object[] { i, j, abs, (int)(short)n2, n5 });
                    }
                    n4 = dcmpg(abs, n5);
                }
                catch (final NullPointerException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (n4 < 0) {
                    return doubleValue;
                }
            }
            catch (final NullPointerException ex4) {
                throw a(ex4);
            }
        }
        final double n6 = doubleValue - Math.floor(doubleValue / doubleValue2) * doubleValue2;
        return Vulcan_J(new Object[] { i, j, abs, (int)(short)n2, n5 });
    }
    
    public static double Vulcan_M(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue3 = (double)array[3];
        final double doubleValue4 = (double)array[4];
        final long n = Vulcan_Qs.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        final double degrees = Math.toDegrees(Math.atan2(doubleValue2 - doubleValue4, doubleValue3 - doubleValue));
        final String[] array2 = vulcan_j;
        double n3 = 0.0;
        double n5 = 0.0;
        Label_0111: {
            double n2;
            double n4;
            try {
                n2 = (n3 = degrees);
                n4 = (n5 = 0.0);
                if (array2 == null) {
                    return n3 + n5;
                }
                final double n6 = dcmpg(n2, n4);
                if (n6 < 0) {
                    break Label_0111;
                }
                return degrees;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                final double n6 = dcmpg(n2, n4);
                if (n6 >= 0) {
                    return degrees;
                }
                n3 = 360.0;
                n5 = degrees;
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
        return n3 + n5;
        n7 = degrees;
        return n7;
    }
    
    public static double Vulcan_r(final Object[] array) {
        final double abs = Math.abs((double)array[0] % 360.0 - (double)array[1] % 360.0);
        return Math.abs(Math.min(360.0 - abs, abs));
    }
    
    public static double Vulcan_Q(final Object[] array) {
        return Math.abs((double)array[0] % 360.0 - (double)array[1] % 360.0);
    }
    
    public static double Vulcan_G(final Object[] array) {
        return 20.0 / Vulcan_A(new Object[] { array[0], Vulcan_Qs.a ^ (long)array[1] ^ 0x495F7DD1907EL }) * 50.0;
    }
    
    public static int Vulcan_k(final Object[] array) {
        final Collection collection = (Collection)array[0];
        return (int)(collection.size() - collection.stream().distinct().count());
    }
    
    public static int Vulcan_l(final Object[] array) {
        return (int)((Collection)array[0]).stream().distinct().count();
    }
    
    public static int Vulcan_j(final Object[] array) {
        return NumberConversions.floor(((Vulcan_eR)array[0]).Vulcan_l(new Object[0]).Vulcan_H(new Object[0]) / 50.0) + 3;
    }
    
    private Vulcan_Qs() {
        throw new UnsupportedOperationException(Vulcan_Qs.b[1]);
    }
    
    private static Vulcan_eJ lambda$getMode$3(final Map map, final Double n) {
        return new Vulcan_eJ(n, map.get(n));
    }
    
    private static void lambda$getMode$2(final Map map, final double n) {
        map.put(n, map.getOrDefault(n, 0) + 1);
    }
    
    private static Vulcan_eJ lambda$getModeElevated$1(final Map map, final Number n) {
        return new Vulcan_eJ(n, map.get(n));
    }
    
    private static void lambda$getModeElevated$0(final Map map, final Number key) {
        map.put(key, map.getOrDefault(key, 0) + 1);
    }
    
    static {
        a = Vulcan_a.a(7966418411029036360L, 7496292127205814220L, MethodHandles.lookup().lookupClass()).a(91084176768298L);
        final String[] array = new String[2];
        final long n = Vulcan_Qs.a ^ 0x87A31E0DC36L;
        Vulcan_M(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = "\u001d\u00d3«\bC7\u001b\u00938K\u0087\u009f\u00fb\u0014\u0081\u00c2K½i\u009f\u0084  \u0093\u00e9¬±\u0087T\u00cd'jdP\u001fs|\u00c1\u0017a\u007f\u008e\u00e0²\u009f\u008cn¸\u00day\u0004\u001as/nn\u00c2\u00dd\r\\z\u00f3\u00f8\b\u0095").length();
        int char1 = 8;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            b2[n2++] = a(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        b = b2;
        Vulcan_B = Math.pow(2.0, 24.0);
    }
    
    public static void Vulcan_M(final String[] vulcan_S) {
        Vulcan_Qs.Vulcan_S = vulcan_S;
    }
    
    public static String[] Vulcan_w() {
        return Vulcan_Qs.Vulcan_S;
    }
    
    private static NullPointerException a(final NullPointerException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
