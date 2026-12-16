// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class Vulcan_sj
{
    private static final long a;
    private static final String[] b;
    
    public static double Vulcan_Q(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long n = Vulcan_sj.a ^ (long)array[1];
        final long value = n ^ 0x1887A8419C0FL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        double[] array5 = null;
        Label_0107: {
            Label_0089: {
                double[] array4 = null;
                Label_0073: {
                    Label_0055: {
                        double[] array3;
                        try {
                            array3 = (array4 = (array5 = array2));
                            if (vulcan_t != null) {
                                break Label_0073;
                            }
                            if (array3 == null) {
                                break Label_0055;
                            }
                            break Label_0055;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                throw new IllegalArgumentException(Vulcan_sj.b[0]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array5 = (array4 = array2);
                    try {
                        if (vulcan_t != null) {
                            break Label_0107;
                        }
                        final int n2 = array4.length;
                        if (n2 == 0) {
                            break Label_0089;
                        }
                        break Label_0089;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n2 = array4.length;
                    if (n2 == 0) {
                        throw new IllegalArgumentException(Vulcan_sj.b[2]);
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array5 = array2;
        }
        double value2 = array5[0];
        int n3 = 1;
        double vulcan_R = 0.0;
    Label_0191_Outer:
        while (true) {
            while (true) {
                Label_0196: {
                    if (n3 >= array2.length) {
                        break Label_0196;
                    }
                    vulcan_R = Vulcan_R(new Object[] { new Double(array2[n3]), new Long(value), new Double(value2) });
                    if (vulcan_t != null) {
                        break;
                    }
                    value2 = vulcan_R;
                    ++n3;
                    if (vulcan_t == null) {
                        continue Label_0191_Outer;
                    }
                }
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return vulcan_R;
    }
    
    public static float Vulcan_Z(final Object[] array) {
        final float[] array2 = (float[])array[0];
        final long n = Vulcan_sj.a ^ (long)array[1];
        final long value = n ^ 0x3120470FC2D8L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        float[] array5 = null;
        Label_0107: {
            Label_0089: {
                float[] array4 = null;
                Label_0073: {
                    Label_0055: {
                        float[] array3;
                        try {
                            array3 = (array4 = (array5 = array2));
                            if (vulcan_t != null) {
                                break Label_0073;
                            }
                            if (array3 == null) {
                                break Label_0055;
                            }
                            break Label_0055;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                throw new IllegalArgumentException(Vulcan_sj.b[0]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array5 = (array4 = array2);
                    try {
                        if (vulcan_t != null) {
                            break Label_0107;
                        }
                        final int n2 = array4.length;
                        if (n2 == 0) {
                            break Label_0089;
                        }
                        break Label_0089;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n2 = array4.length;
                    if (n2 == 0) {
                        throw new IllegalArgumentException(Vulcan_sj.b[2]);
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array5 = array2;
        }
        float value2 = array5[0];
        int n3 = 1;
        float vulcan_O = 0.0f;
    Label_0187_Outer:
        while (true) {
            while (true) {
                Label_0192: {
                    if (n3 >= array2.length) {
                        break Label_0192;
                    }
                    vulcan_O = Vulcan_O(new Object[] { new Float(array2[n3]), new Float(value2), new Long(value) });
                    if (vulcan_t != null) {
                        break;
                    }
                    value2 = vulcan_O;
                    ++n3;
                    if (vulcan_t == null) {
                        continue Label_0187_Outer;
                    }
                }
                if (n >= 0L) {
                    break;
                }
                continue;
            }
        }
        return vulcan_O;
    }
    
    public static double Vulcan_F(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        final long n = Vulcan_sj.a ^ (long)array[3] ^ 0x3068E21CD64L;
        return Vulcan_R(new Object[] { new Double(Vulcan_R(new Object[] { new Double(doubleValue), new Long(n), new Double(doubleValue2) })), new Long(n), new Double(doubleValue3) });
    }
    
    public static double Vulcan_R(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long longValue = (long)array[1];
        final double doubleValue2 = (double)array[2];
        final long n = Vulcan_sj.a ^ longValue;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        double v = 0.0;
        Label_0087: {
            boolean b2 = false;
            Label_0070: {
                boolean b;
                try {
                    b = (b2 = Double.isNaN(doubleValue));
                    if (vulcan_t != null) {
                        break Label_0087;
                    }
                    if (b) {
                        return doubleValue2;
                    }
                    break Label_0070;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b) {
                        return doubleValue2;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
                try {
                    v = doubleValue2;
                    if (vulcan_t != null) {
                        return v;
                    }
                    b2 = Double.isNaN(v);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (b2) {
                    return doubleValue;
                }
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        Math.min(doubleValue, doubleValue2);
        return v;
    }
    
    public static float Vulcan_w(final Object[] array) {
        final float floatValue = (float)array[0];
        final long longValue = (long)array[1];
        final float floatValue2 = (float)array[2];
        final float floatValue3 = (float)array[3];
        final long n = Vulcan_sj.a ^ longValue ^ 0x2E9432CD52C7L;
        return Vulcan_O(new Object[] { new Float(Vulcan_O(new Object[] { new Float(floatValue), new Float(floatValue2), new Long(n) })), new Float(floatValue3), new Long(n) });
    }
    
    public static float Vulcan_O(final Object[] array) {
        final float floatValue = (float)array[0];
        final float floatValue2 = (float)array[1];
        final long n = Vulcan_sj.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        float v = 0.0f;
        Label_0084: {
            boolean b2 = false;
            Label_0068: {
                boolean b;
                try {
                    b = (b2 = Float.isNaN(floatValue));
                    if (vulcan_t != null) {
                        break Label_0084;
                    }
                    if (b) {
                        return floatValue2;
                    }
                    break Label_0068;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b) {
                        return floatValue2;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
                try {
                    v = floatValue2;
                    if (vulcan_t != null) {
                        return v;
                    }
                    b2 = Float.isNaN(v);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (b2) {
                    return floatValue;
                }
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        Math.min(floatValue, floatValue2);
        return v;
    }
    
    public static double Vulcan_P(final Object[] array) {
        final double[] array2 = (double[])array[0];
        final long n = Vulcan_sj.a ^ (long)array[1];
        final long value = n ^ 0x428AEA018F74L;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        double[] array5 = null;
        Label_0107: {
            Label_0089: {
                double[] array4 = null;
                Label_0073: {
                    Label_0055: {
                        double[] array3;
                        try {
                            array3 = (array4 = (array5 = array2));
                            if (vulcan_t != null) {
                                break Label_0073;
                            }
                            if (array3 == null) {
                                break Label_0055;
                            }
                            break Label_0055;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                throw new IllegalArgumentException(Vulcan_sj.b[0]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array5 = (array4 = array2);
                    try {
                        if (vulcan_t != null) {
                            break Label_0107;
                        }
                        final int n2 = array4.length;
                        if (n2 == 0) {
                            break Label_0089;
                        }
                        break Label_0089;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n2 = array4.length;
                    if (n2 == 0) {
                        throw new IllegalArgumentException(Vulcan_sj.b[2]);
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array5 = array2;
        }
        double value2 = array5[0];
        int n3 = 1;
        double vulcan_f = 0.0;
    Label_0191_Outer:
        while (true) {
            while (true) {
                Label_0196: {
                    if (n3 >= array2.length) {
                        break Label_0196;
                    }
                    vulcan_f = Vulcan_f(new Object[] { new Double(array2[n3]), new Double(value2), new Long(value) });
                    if (vulcan_t != null) {
                        break;
                    }
                    value2 = vulcan_f;
                    ++n3;
                    if (vulcan_t == null) {
                        continue Label_0191_Outer;
                    }
                }
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return vulcan_f;
    }
    
    public static float Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final float[] array2 = (float[])array[1];
        final long n = Vulcan_sj.a ^ longValue;
        final long value = n ^ 0x71F84819E15EL;
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        float[] array5 = null;
        Label_0107: {
            Label_0089: {
                float[] array4 = null;
                Label_0073: {
                    Label_0055: {
                        float[] array3;
                        try {
                            array3 = (array4 = (array5 = array2));
                            if (vulcan_t != null) {
                                break Label_0073;
                            }
                            if (array3 == null) {
                                break Label_0055;
                            }
                            break Label_0055;
                        }
                        catch (final IllegalArgumentException ex) {
                            throw a(ex);
                        }
                        try {
                            if (array3 == null) {
                                throw new IllegalArgumentException(Vulcan_sj.b[1]);
                            }
                        }
                        catch (final IllegalArgumentException ex2) {
                            throw a(ex2);
                        }
                    }
                    array5 = (array4 = array2);
                    try {
                        if (vulcan_t != null) {
                            break Label_0107;
                        }
                        final int n2 = array4.length;
                        if (n2 == 0) {
                            break Label_0089;
                        }
                        break Label_0089;
                    }
                    catch (final IllegalArgumentException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final int n2 = array4.length;
                    if (n2 == 0) {
                        throw new IllegalArgumentException(Vulcan_sj.b[3]);
                    }
                }
                catch (final IllegalArgumentException ex4) {
                    throw a(ex4);
                }
            }
            array5 = array2;
        }
        float value2 = array5[0];
        int n3 = 1;
        float vulcan_g = 0.0f;
    Label_0187_Outer:
        while (true) {
            while (true) {
                Label_0192: {
                    if (n3 >= array2.length) {
                        break Label_0192;
                    }
                    vulcan_g = Vulcan_g(new Object[] { new Float(array2[n3]), new Float(value2), new Long(value) });
                    if (vulcan_t != null) {
                        break;
                    }
                    value2 = vulcan_g;
                    ++n3;
                    if (vulcan_t == null) {
                        continue Label_0187_Outer;
                    }
                }
                if (n > 0L) {
                    break;
                }
                continue;
            }
        }
        return vulcan_g;
    }
    
    public static double Vulcan_x(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue3 = (double)array[3];
        final long n = Vulcan_sj.a ^ longValue ^ 0x5BC2C6109E93L;
        return Vulcan_f(new Object[] { new Double(Vulcan_f(new Object[] { new Double(doubleValue), new Double(doubleValue2), new Long(n) })), new Double(doubleValue3), new Long(n) });
    }
    
    public static double Vulcan_f(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long n = Vulcan_sj.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        double v = 0.0;
        Label_0087: {
            boolean b2 = false;
            Label_0071: {
                boolean b;
                try {
                    b = (b2 = Double.isNaN(doubleValue));
                    if (vulcan_t != null) {
                        break Label_0087;
                    }
                    if (b) {
                        return doubleValue2;
                    }
                    break Label_0071;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b) {
                        return doubleValue2;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
                try {
                    v = doubleValue2;
                    if (vulcan_t != null) {
                        return v;
                    }
                    b2 = Double.isNaN(v);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (b2) {
                    return doubleValue;
                }
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        Math.max(doubleValue, doubleValue2);
        return v;
    }
    
    public static float Vulcan_x(final Object[] array) {
        final float floatValue = (float)array[0];
        final long longValue = (long)array[1];
        final float floatValue2 = (float)array[2];
        final float floatValue3 = (float)array[3];
        final long n = Vulcan_sj.a ^ longValue ^ 0x711CE11F830L;
        return Vulcan_g(new Object[] { new Float(Vulcan_g(new Object[] { new Float(floatValue), new Float(floatValue2), new Long(n) })), new Float(floatValue3), new Long(n) });
    }
    
    public static float Vulcan_g(final Object[] array) {
        final float floatValue = (float)array[0];
        final float floatValue2 = (float)array[1];
        final long n = Vulcan_sj.a ^ (long)array[2];
        final AbstractCheck[] vulcan_t = Vulcan_si.Vulcan_t();
        float v = 0.0f;
        Label_0087: {
            boolean b2 = false;
            Label_0070: {
                boolean b;
                try {
                    b = (b2 = Float.isNaN(floatValue));
                    if (vulcan_t != null) {
                        break Label_0087;
                    }
                    if (b) {
                        return floatValue2;
                    }
                    break Label_0070;
                }
                catch (final IllegalArgumentException ex) {
                    throw a(ex);
                }
                try {
                    if (b) {
                        return floatValue2;
                    }
                }
                catch (final IllegalArgumentException ex2) {
                    throw a(ex2);
                }
                try {
                    v = floatValue2;
                    if (vulcan_t != null) {
                        return v;
                    }
                    b2 = Float.isNaN(v);
                }
                catch (final IllegalArgumentException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (b2) {
                    return floatValue;
                }
            }
            catch (final IllegalArgumentException ex4) {
                throw a(ex4);
            }
        }
        Math.max(floatValue, floatValue2);
        return v;
    }
    
    static {
        a = Vulcan_a.a(-6342344703688682938L, -8114904340720333796L, null).a(256269878518913L);
        final String[] b2 = new String[4];
        int n = 0;
        final String s;
        final int length = (s = "g\u007f;R/w1Rn~\u001f\u001bv7\u0013y1\u0006Ng&\u0013y+\u001e\u0002\u001ag\u007f;R/w1Rn~\u001f\u001bv7\u0013y1\u0006Ng&\u0013y+\u001e\u0002").length();
        int char1 = 26;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 36);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0172: {
                    if (length2 > 1) {
                        break Label_0172;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 23;
                            case 1 -> 51;
                            case 2 -> 122;
                            case 3 -> 86;
                            case 4 -> 74;
                            case 5 -> 33;
                            default -> 103;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "ZM\u0004;?\r\bzQ\u001852\r\t~\u001f\u001376Y\u00125\u0016ZM\u0004;?\r\bzQ\u001852\r\t~\u001f\u001376Y\u00125").length();
        int char2 = 22;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 12);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0368: {
                    if (length4 > 1) {
                        break Label_0368;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 23;
                            case 1 -> 51;
                            case 2 -> 122;
                            case 3 -> 86;
                            case 4 -> 74;
                            case 5 -> 33;
                            default -> 103;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
    }
    
    private static IllegalArgumentException a(final IllegalArgumentException ex) {
        return ex;
    }
}
