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
import java.util.UUID;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Random;

public class Vulcan_ej
{
    public static final float Vulcan_R;
    private static final float[] Vulcan_A;
    private static final int[] Vulcan_D;
    private static final String Vulcan_Z;
    private static final long a;
    private static final String[] b;
    
    public static float Vulcan_F(final Object[] array) {
        return Vulcan_ej.Vulcan_A[(int)((float)array[0] * 10430.378f) & 0xFFFF];
    }
    
    public static String spigot() {
        return Vulcan_ej.b[0];
    }
    
    public static String nonce() {
        return Vulcan_ej.b[3];
    }
    
    public static String resource() {
        return Vulcan_ej.b[2];
    }
    
    public static float Vulcan_s(final Object[] array) {
        return Vulcan_ej.Vulcan_A[(int)((float)array[0] * 10430.378f + 16384.0f) & 0xFFFF];
    }
    
    public static float Vulcan_l(final Object[] array) {
        return (float)Math.sqrt((float)array[0]);
    }
    
    public static float Vulcan_e(final Object[] array) {
        return (float)Math.sqrt((double)array[0]);
    }
    
    public static int Vulcan_x(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final int n2 = (int)floatValue;
        final String s = vulcan_b;
        float n4 = 0.0f;
        Label_0057: {
            float n3;
            try {
                n3 = (n4 = fcmpg(floatValue, (float)n2));
                if (s == null) {
                    return (int)n4;
                }
                if (n3 < 0) {
                    break Label_0057;
                }
                return n2;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n3 >= 0) {
                    return n2;
                }
                n4 = n2 - 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return (int)n4;
        n4 = n2;
        return (int)n4;
    }
    
    public static int Vulcan_N(final Object[] array) {
        return (int)((double)array[0] + 1024.0) - 1024;
    }
    
    public static int Vulcan_Q(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final int n2 = (int)doubleValue;
        final String s = vulcan_b;
        double n4 = 0.0;
        Label_0057: {
            double n3;
            try {
                n3 = (n4 = dcmpg(doubleValue, (double)n2));
                if (s == null) {
                    return (int)n4;
                }
                if (n3 < 0) {
                    break Label_0057;
                }
                return n2;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n3 >= 0) {
                    return n2;
                }
                n4 = n2 - 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return (int)n4;
        n4 = n2;
        return (int)n4;
    }
    
    public static long Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        final long n = Vulcan_ej.a ^ longValue;
        final long n2 = (long)doubleValue;
        try {
            if (doubleValue < n2) {
                return n2 - 1L;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return n2;
    }
    
    public static int Vulcan_X(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        double n3 = 0.0;
        double n5 = 0.0;
        Label_0062: {
            Label_0051: {
                double n2;
                double n4;
                try {
                    n2 = (n3 = doubleValue);
                    n4 = (n5 = 0.0);
                    if (vulcan_b == null) {
                        break Label_0062;
                    }
                    final double n6 = dcmpl(n2, n4);
                    if (n6 >= 0) {
                        break Label_0051;
                    }
                    break Label_0051;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final double n6 = dcmpl(n2, n4);
                    if (n6 >= 0) {
                        final double n7 = doubleValue;
                        return (int)n7;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            n3 = -doubleValue;
            n5 = 1.0;
        }
        final double n7 = n3 + n5;
        return (int)n7;
    }
    
    public static float Vulcan_B(final Object[] array) {
        final float floatValue = (float)array[0];
        final long n = Vulcan_ej.a ^ (long)array[1];
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0051: {
            float n2;
            try {
                final float n3;
                n2 = (n3 = floatValue);
                if (vulcan_b == null) {
                    return -n3;
                }
                final float n4 = 0.0f;
                final float n5 = fcmpl(n2, n4);
                if (n5 >= 0) {
                    break Label_0051;
                }
                break Label_0051;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final float n4 = 0.0f;
                final float n5 = fcmpl(n2, n4);
                if (n5 >= 0) {
                    return floatValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        float n3 = floatValue;
        return -n3;
    }
    
    public static int Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0049: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = intValue);
                if (vulcan_b == null) {
                    return -n3;
                }
                if (n2 >= 0) {
                    break Label_0049;
                }
                break Label_0049;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n2 >= 0) {
                    return intValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        int n3 = intValue;
        return -n3;
    }
    
    public static int Vulcan_B(final Object[] array) {
        final float floatValue = (float)array[0];
        final long n = Vulcan_ej.a ^ (long)array[1];
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final int n2 = (int)floatValue;
        final String s = vulcan_b;
        float n4 = 0.0f;
        Label_0057: {
            float n3;
            try {
                n3 = (n4 = fcmpl(floatValue, (float)n2));
                if (s == null) {
                    return (int)n4;
                }
                if (n3 > 0) {
                    break Label_0057;
                }
                return n2;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n3 <= 0) {
                    return n2;
                }
                n4 = n2 + 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return (int)n4;
        n4 = n2;
        return (int)n4;
    }
    
    public static int Vulcan_G(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long n = Vulcan_ej.a ^ (long)array[1];
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final int n2 = (int)doubleValue;
        final String s = vulcan_b;
        double n4 = 0.0;
        Label_0057: {
            double n3;
            try {
                n3 = (n4 = dcmpl(doubleValue, (double)n2));
                if (s == null) {
                    return (int)n4;
                }
                if (n3 > 0) {
                    break Label_0057;
                }
                return n2;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n3 <= 0) {
                    return n2;
                }
                n4 = n2 + 1;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return (int)n4;
        n4 = n2;
        return (int)n4;
    }
    
    public static int Vulcan_d(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long longValue = (long)array[2];
        final int intValue3 = (int)array[3];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        int n3 = 0;
        int n5 = 0;
        Label_0081: {
            Label_0073: {
                int n2;
                int n4;
                try {
                    n2 = (n3 = intValue);
                    n4 = (n5 = intValue2);
                    if (vulcan_b == null) {
                        break Label_0081;
                    }
                    if (n2 < n4) {
                        break Label_0073;
                    }
                    break Label_0081;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 < n4) {
                        return intValue2;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                final int n6 = n3 = intValue;
                if (vulcan_b == null) {
                    return n6;
                }
                n5 = intValue3;
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        int n6;
        if (n3 > n5) {
            n6 = intValue3;
        }
        else {
            n6 = intValue;
        }
        return n6;
    }
    
    public static float Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final float floatValue2 = (float)array[2];
        final float floatValue3 = (float)array[3];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        float n3 = 0.0f;
        float n4 = 0.0f;
        Label_0081: {
            Label_0073: {
                float n2;
                try {
                    n2 = (n3 = fcmpg(floatValue, floatValue2));
                    if (vulcan_b == null) {
                        break Label_0081;
                    }
                    if (n2 < 0) {
                        break Label_0073;
                    }
                    break Label_0081;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 < 0) {
                        return n4;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                n4 = floatValue;
                if (vulcan_b == null) {
                    return n4;
                }
                n3 = fcmpl(n4, floatValue3);
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        if (n3 > 0) {
            final float n5 = floatValue3;
        }
        else {
            final float n5 = floatValue;
        }
        return n4;
    }
    
    public static double Vulcan_R(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue3 = (double)array[3];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        double n3 = 0.0;
        double n4 = 0.0;
        Label_0083: {
            Label_0075: {
                double n2;
                try {
                    n2 = (n3 = dcmpg(doubleValue, doubleValue2));
                    if (vulcan_b == null) {
                        break Label_0083;
                    }
                    if (n2 < 0) {
                        break Label_0075;
                    }
                    break Label_0083;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (n2 < 0) {
                        return n4;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                n4 = doubleValue;
                if (vulcan_b == null) {
                    return n4;
                }
                n3 = dcmpl(n4, doubleValue3);
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        if (n3 > 0) {
            final double n5 = doubleValue3;
        }
        else {
            final double n5 = doubleValue;
        }
        return n4;
    }
    
    public static double Vulcan_Y(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue3 = (double)array[3];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        double n5 = 0.0;
        double n6 = 0.0;
        Label_0100: {
            double n3 = 0.0;
            Label_0084: {
                Label_0076: {
                    double n2;
                    try {
                        n2 = (n3 = dcmpg(doubleValue3, 0.0));
                        if (vulcan_b == null) {
                            break Label_0100;
                        }
                        if (n2 < 0) {
                            break Label_0076;
                        }
                        break Label_0084;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n2 < 0) {
                            return doubleValue;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    n5 = doubleValue3;
                    n6 = 1.0;
                    if (vulcan_b == null) {
                        return n5 + n6;
                    }
                    n3 = dcmpl(n5, n6);
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (n3 > 0) {
                    return doubleValue2;
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return n5 + n6;
    }
    
    public static double Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        double doubleValue = (double)array[1];
        double doubleValue2 = (double)array[2];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        double n3 = 0.0;
        double n5 = 0.0;
        Label_0089: {
            Label_0069: {
                double n2 = 0.0;
                Label_0065: {
                    try {
                        n2 = (n3 = dcmpg(doubleValue, 0.0));
                        if (vulcan_b == null) {
                            break Label_0069;
                        }
                        if (n2 >= 0) {
                            break Label_0065;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    doubleValue = -doubleValue;
                }
                final int n4;
                n3 = (n4 = dcmpg(doubleValue2, 0.0));
                try {
                    if (vulcan_b == null) {
                        break Label_0089;
                    }
                    if (n2 >= 0) {
                        break Label_0089;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            doubleValue2 = -doubleValue2;
            try {
                n5 = doubleValue;
                if (vulcan_b == null) {
                    return n5;
                }
                n3 = dcmpl(n5, doubleValue2);
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        if (n3 > 0) {
            final double n6 = doubleValue;
        }
        else {
            final double n6 = doubleValue2;
        }
        return n5;
    }
    
    public static int Vulcan_C(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        final int intValue2 = (int)array[2];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0061: {
            int n2;
            try {
                final int n3;
                n2 = (n3 = intValue);
                if (vulcan_b == null) {
                    return n3 / intValue2;
                }
                if (n2 < 0) {
                    break Label_0061;
                }
                break Label_0061;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n2 < 0) {
                    return -((-intValue - 1) / intValue2) - 1;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        int n3 = intValue;
        return n3 / intValue2;
    }
    
    public static int Vulcan_A(final Object[] array) {
        final long longValue = (long)array[0];
        final Random random = (Random)array[1];
        final int intValue = (int)array[2];
        final int intValue2 = (int)array[3];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0070: {
            int n2;
            int n3;
            try {
                final int nextInt;
                n2 = (nextInt = intValue);
                final int n4;
                n3 = (n4 = intValue2);
                if (vulcan_b == null) {
                    return nextInt + n4;
                }
                if (n2 >= n3) {
                    break Label_0070;
                }
                break Label_0070;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n2 >= n3) {
                    return intValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        int nextInt = random.nextInt(intValue2 - intValue + 1);
        int n4 = intValue;
        return nextInt + n4;
    }
    
    public static float Vulcan_T(final Object[] array) {
        final Random random = (Random)array[0];
        final float floatValue = (float)array[1];
        final long longValue = (long)array[2];
        final float floatValue2 = (float)array[3];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0071: {
            float n2;
            float n4;
            try {
                final float n3;
                n2 = (n3 = floatValue);
                final float n5;
                n4 = (n5 = floatValue2);
                if (vulcan_b == null) {
                    return n3 + n5;
                }
                final float n6 = fcmpl(n2, n4);
                if (n6 >= 0) {
                    break Label_0071;
                }
                break Label_0071;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final float n6 = fcmpl(n2, n4);
                if (n6 >= 0) {
                    return floatValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        float n3 = random.nextFloat() * (floatValue2 - floatValue);
        float n5 = floatValue;
        return n3 + n5;
    }
    
    public static double Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final Random random = (Random)array[1];
        final double doubleValue = (double)array[2];
        final double doubleValue2 = (double)array[3];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        Label_0072: {
            double n2;
            double n4;
            try {
                final double n3;
                n2 = (n3 = doubleValue);
                final double n5;
                n4 = (n5 = doubleValue2);
                if (vulcan_b == null) {
                    return n3 + n5;
                }
                final double n6 = dcmpl(n2, n4);
                if (n6 >= 0) {
                    break Label_0072;
                }
                break Label_0072;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final double n6 = dcmpl(n2, n4);
                if (n6 >= 0) {
                    return doubleValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        double n3 = random.nextDouble() * (doubleValue2 - doubleValue);
        double n5 = doubleValue;
        return n3 + n5;
    }
    
    public static double Vulcan_C(final Object[] array) {
        final long longValue = (long)array[0];
        final long[] array2 = (long[])array[1];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        long n2 = 0L;
        final long[] array3 = array2;
        final int length = array2.length;
        final String s = vulcan_b;
        int i = 0;
        long n4 = 0L;
        while (i < length) {
            final long n3 = array3[i];
            if (n > 0L) {
                n4 = n2 + n3;
                if (s == null) {
                    return n4 / (double)array2.length;
                }
                n2 = n4;
                ++i;
            }
            if (s == null) {
                break;
            }
        }
        return n4 / (double)array2.length;
    }
    
    public static boolean Vulcan_h(final Object[] array) {
        final float floatValue = (float)array[0];
        final long longValue = (long)array[1];
        final float floatValue2 = (float)array[2];
        final long l = Vulcan_ej.a ^ longValue ^ 0x1A48656A601AL;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        float n = 0.0f;
        Label_0105: {
            try {
                n = fcmpg(Vulcan_B(new Object[] { floatValue2 - floatValue, l }), 1.0E-5f);
                if (vulcan_b == null) {
                    return n != 0.0f;
                }
                if (n >= 0) {
                    break Label_0105;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return n != 0.0f;
        }
        return n != 0.0f;
    }
    
    public static int Vulcan_v(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        return (intValue % intValue2 + intValue2) % intValue2;
    }
    
    public static float Vulcan_h(final Object[] array) {
        final float floatValue = (float)array[0];
        final long n = Vulcan_ej.a ^ (long)array[1];
        final String vulcan_b = Vulcan__4.Vulcan_b();
        float n2 = floatValue % 360.0f;
        final String s = vulcan_b;
        float n3 = 0.0f;
        float n4 = 0.0f;
        Label_0062: {
            try {
                n3 = fcmpl(n2, 180.0f);
                if (s == null) {
                    break Label_0062;
                }
                if (n3 < 0) {
                    break Label_0062;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            n2 -= 360.0f;
            try {
                n4 = n2;
                if (s == null) {
                    return n4;
                }
                final float n5 = fcmpg(n4, -180.0f);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (n3 < 0) {
            n2 += 360.0f;
        }
        return n4;
    }
    
    public static double Vulcan_f(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long n = Vulcan_ej.a ^ (long)array[1];
        final String vulcan_b = Vulcan__4.Vulcan_b();
        double n2 = doubleValue % 360.0;
        final String s = vulcan_b;
        double n3 = 0.0;
        double n4 = 0.0;
        Label_0065: {
            try {
                n3 = dcmpl(n2, 180.0);
                if (s == null) {
                    break Label_0065;
                }
                if (n3 < 0) {
                    break Label_0065;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            n2 -= 360.0;
            try {
                n4 = n2;
                if (s == null) {
                    return n4;
                }
                final double n5 = dcmpg(n4, -180.0);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (n3 < 0) {
            n2 += 360.0;
        }
        return n4;
    }
    
    public static int Vulcan_T(final Object[] array) {
        final String s = (String)array[0];
        final int intValue = (int)array[1];
        try {
            return Integer.parseInt(s);
        }
        catch (final Throwable t) {
            return intValue;
        }
    }
    
    public static int Vulcan_o(final Object[] array) {
        return Math.max((int)array[2], Vulcan_T(new Object[] { array[0], (int)array[1] }));
    }
    
    public static double Vulcan_c(final Object[] array) {
        final String s = (String)array[0];
        final double doubleValue = (double)array[1];
        try {
            return Double.parseDouble(s);
        }
        catch (final Throwable t) {
            return doubleValue;
        }
    }
    
    public static double Vulcan_j(final Object[] array) {
        return Math.max((double)array[2], Vulcan_c(new Object[] { array[0], (double)array[1] }));
    }
    
    public static int Vulcan_z(final Object[] array) {
        final int n = (int)array[0] - 1;
        final int n2 = n | n >> 1;
        final int n3 = n2 | n2 >> 2;
        final int n4 = n3 | n3 >> 4;
        final int n5 = n4 | n4 >> 8;
        return (n5 | n5 >> 16) + 1;
    }
    
    private static boolean Vulcan_f(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = Vulcan_ej.a ^ longValue;
        Label_0047: {
            try {
                if (intValue == 0) {
                    return false;
                }
                final int n2 = intValue;
                final int n3 = intValue;
                final int n4 = 1;
                final int n5 = n3 - n4;
                final int n6 = n2 & n5;
                if (n6 == 0) {
                    break Label_0047;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final int n2 = intValue;
                final int n3 = intValue;
                final int n4 = 1;
                final int n5 = n3 - n4;
                final int n6 = n2 & n5;
                if (n6 == 0) {
                    return true;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return false;
    }
    
    private static int Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long l = Vulcan_ej.a ^ longValue ^ 0x1E8D52655620L;
        try {
            if (Vulcan_f(new Object[] { l, intValue })) {
                final int vulcan_z = intValue;
                return Vulcan_ej.Vulcan_D[(int)(vulcan_z * 125613361L >> 27) & 0x1F];
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        final int vulcan_z = Vulcan_z(new Object[] { intValue });
        return Vulcan_ej.Vulcan_D[(int)(vulcan_z * 125613361L >> 27) & 0x1F];
    }
    
    public static int Vulcan_j(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = Vulcan_ej.a ^ (long)array[1];
        final long l = n ^ 0x561A11EF9AFL;
        final long i = n ^ 0x4ED600A0A080L;
        int vulcan_L;
        try {
            vulcan_L = Vulcan_L(new Object[] { i, intValue });
            if (Vulcan_f(new Object[] { l, intValue })) {
                final int n2 = 0;
                return vulcan_L - n2;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        final int n2 = 1;
        return vulcan_L - n2;
    }
    
    public static int Vulcan_O(final Object[] array) {
        final int intValue = (int)array[0];
        final long longValue = (long)array[1];
        int intValue2 = (int)array[2];
        final long n = Vulcan_ej.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        int n5 = 0;
        Label_0120: {
            Label_0116: {
                Label_0097: {
                    String s = null;
                    Label_0095: {
                        int n3 = 0;
                        Label_0068: {
                            Label_0066: {
                                int n2;
                                try {
                                    final int n4;
                                    n2 = (n3 = (n4 = (n5 = intValue2)));
                                    if (vulcan_b == null) {
                                        break Label_0068;
                                    }
                                    if (n2 == 0) {
                                        return 0;
                                    }
                                    break Label_0066;
                                }
                                catch (final RuntimeException ex) {
                                    throw a(ex);
                                }
                                try {
                                    if (n2 == 0) {
                                        return 0;
                                    }
                                }
                                catch (final RuntimeException ex2) {
                                    throw a(ex2);
                                }
                            }
                            int n4 = n3 = (n5 = intValue);
                            try {
                                s = vulcan_b;
                                if (n < 0L) {
                                    break Label_0097;
                                }
                                if (s == null) {
                                    break Label_0097;
                                }
                                if (n3 == 0) {
                                    return intValue2;
                                }
                                break Label_0095;
                            }
                            catch (final RuntimeException ex3) {
                                throw a(ex3);
                            }
                        }
                        try {
                            if (n3 == 0) {
                                return intValue2;
                            }
                        }
                        catch (final RuntimeException ex4) {
                            throw a(ex4);
                        }
                    }
                    int n4;
                    n5 = (n4 = intValue);
                    try {
                        if (s == null) {
                            break Label_0120;
                        }
                        if (n4 >= 0) {
                            break Label_0116;
                        }
                    }
                    catch (final RuntimeException ex5) {
                        throw a(ex5);
                    }
                }
                intValue2 *= -1;
            }
            n5 = intValue % intValue2;
        }
        final int n6 = n5;
        Label_0139: {
            int n7;
            try {
                final int n8;
                n7 = (n8 = n6);
                if (vulcan_b == null) {
                    return n8 - n6;
                }
                if (n7 == 0) {
                    break Label_0139;
                }
                break Label_0139;
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
            try {
                if (n7 == 0) {
                    return intValue;
                }
            }
            catch (final RuntimeException ex7) {
                throw a(ex7);
            }
        }
        int n8 = intValue + intValue2;
        return n8 - n6;
    }
    
    public static int Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final float floatValue2 = (float)array[2];
        final float floatValue3 = (float)array[3];
        final long l = Vulcan_ej.a ^ longValue ^ 0x4669AFA5AC3CL;
        return Vulcan_Z(new Object[] { Vulcan_x(new Object[] { l, floatValue * 255.0f }), Vulcan_x(new Object[] { l, floatValue2 * 255.0f }), Vulcan_x(new Object[] { l, floatValue3 * 255.0f }) });
    }
    
    public static int Vulcan_Z(final Object[] array) {
        return (((int)array[0] << 8) + (int)array[1] << 8) + (int)array[2];
    }
    
    public static int Vulcan_y(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long n = Vulcan_ej.a ^ (long)array[2];
        final int n2 = (intValue & 0xFF0000) >> 16;
        final int n3 = (intValue2 & 0xFF0000) >> 16;
        final int n4 = (intValue & 0xFF00) >> 8;
        final int n5 = (intValue2 & 0xFF00) >> 8;
        final int n6 = (intValue & 0xFF) >> 0;
        final int n7 = (intValue2 & 0xFF) >> 0;
        final int n8 = (int)(n2 * (float)n3 / 255.0f);
        final int n9 = (int)(n4 * (float)n5 / 255.0f);
        Vulcan__4.Vulcan_b();
        final int n10 = (int)(n6 * (float)n7 / 255.0f);
        int n11;
        try {
            n11 = ((intValue & 0xFF000000) | n8 << 16 | n9 << 8 | n10);
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan__4.Vulcan_m("UL8Wr");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return n11;
    }
    
    public static long Vulcan_B(final Object[] array) {
        final Vulcan__4 vulcan__4 = (Vulcan__4)array[0];
        return Vulcan_l(new Object[] { vulcan__4.Vulcan_O(new Object[0]), vulcan__4.Vulcan_A(new Object[0]), vulcan__4.Vulcan_m(new Object[0]) });
    }
    
    public static long Vulcan_l(final Object[] array) {
        final long n = (long)((int)array[0] * 3129871) ^ (int)array[2] * 116129781L ^ (long)(int)array[1];
        return n * n * 42317861L + n * 11L;
    }
    
    public static UUID Vulcan_Z(final Object[] array) {
        final Random random = (Random)array[0];
        return new UUID((random.nextLong() & 0xFFFFFFFFFFFF0FFFL) | 0x4000L, (random.nextLong() & 0x3FFFFFFFFFFFFFFFL) | Long.MIN_VALUE);
    }
    
    static {
        a = Vulcan_a.a(8695440208931394045L, 2205769184281825129L, MethodHandles.lookup().lookupClass()).a(154012999071968L);
        final long n = Vulcan_ej.a ^ 0x47F02E7AFD34L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[4];
        int n2 = 0;
        String s;
        int n3 = (s = "\u00d7\u0016¢\u0013i\u00d2\u00f4az¶w\b\u00f4uc\u0017\u0010¨°«I\u009c\u00f2\u0012\u0092ra\u00f3\u00dd\u0098\u00ed\u00eaV").length();
        int n4 = 16;
        int n5 = -1;
    Label_0142:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0142;
                            }
                            n3 = (s = "\u00e9m\u0097)E\b¼\u00ecr\u0085\u0088\"`:\u00d8=\u001f(:\u009e*\u0006\u001b\u001e\u0010SWcG\u009e\u0085x¦T\u0006{\u00d6\u0018\b0¥").length();
                            n4 = 24;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0142;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
        Vulcan_Z = Vulcan_ej.b[1];
        Vulcan_R = Vulcan_l(new Object[] { 2.0f });
        Vulcan_A = new float[65536];
        int j = 0;
        try {
            while (j < 65536) {
                Vulcan_ej.Vulcan_A[j] = (float)Math.sin(j * 3.141592653589793 * 2.0 / 65536.0);
                ++j;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Vulcan_D = new int[] { 0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9 };
    }
    
    private static RuntimeException a(final RuntimeException ex) {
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
