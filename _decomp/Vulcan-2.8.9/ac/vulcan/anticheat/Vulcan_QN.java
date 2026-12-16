// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public abstract class Vulcan_QN
{
    private static final Vulcan_QN Vulcan_m;
    private static final Vulcan_QN Vulcan_D;
    private static final Vulcan_QN Vulcan_e;
    private static final Vulcan_QN Vulcan_b;
    private static final Vulcan_QN Vulcan_w;
    private static final Vulcan_QN Vulcan_Q;
    private static final Vulcan_QN Vulcan_h;
    private static final Vulcan_QN Vulcan_Z;
    private static final Vulcan_QN Vulcan_T;
    private static final long a;
    
    public static Vulcan_QN Vulcan_B(final Object[] array) {
        return Vulcan_QN.Vulcan_m;
    }
    
    public static Vulcan_QN Vulcan_k(final Object[] array) {
        return Vulcan_QN.Vulcan_D;
    }
    
    public static Vulcan_QN Vulcan_W(final Object[] array) {
        return Vulcan_QN.Vulcan_e;
    }
    
    public static Vulcan_QN Vulcan_v(final Object[] array) {
        return Vulcan_QN.Vulcan_b;
    }
    
    public static Vulcan_QN Vulcan_h(final Object[] array) {
        return Vulcan_QN.Vulcan_w;
    }
    
    public static Vulcan_QN Vulcan_a(final Object[] array) {
        return Vulcan_QN.Vulcan_Q;
    }
    
    public static Vulcan_QN Vulcan_G(final Object[] array) {
        return Vulcan_QN.Vulcan_h;
    }
    
    public static Vulcan_QN Vulcan_D(final Object[] array) {
        return Vulcan_QN.Vulcan_Z;
    }
    
    public static Vulcan_QN Vulcan_x(final Object[] array) {
        return Vulcan_QN.Vulcan_T;
    }
    
    public static Vulcan_QN Vulcan_u(final Object[] array) {
        return new Vulcan_Qg((char)(int)array[0]);
    }
    
    public static Vulcan_QN Vulcan_n(final Object[] array) {
        final long longValue = (long)array[0];
        final char[] array2 = (char[])array[1];
        final long n = Vulcan_QN.a ^ longValue;
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Label_0079: {
            int n4 = 0;
            Label_0069: {
                int n2 = 0;
                Label_0047: {
                    char[] array3;
                    try {
                        array3 = array2;
                        if (vulcan_U != 0) {
                            break Label_0047;
                        }
                        if (array3 == null) {
                            break Label_0069;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw b(ex);
                    }
                    try {
                        final int n3;
                        n2 = (n3 = array3.length);
                        n4 = vulcan_U;
                        if (n < 0L) {
                            break Label_0079;
                        }
                        if (n4 != 0) {
                            break Label_0079;
                        }
                        if (n2 == 0) {
                            break Label_0069;
                        }
                        break Label_0069;
                    }
                    catch (final RuntimeException ex2) {
                        throw b(ex2);
                    }
                }
                try {
                    if (n2 == 0) {
                        return Vulcan_QN.Vulcan_T;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw b(ex3);
                }
            }
            int n3 = array2.length;
            try {
                if (n3 == n4) {
                    return new Vulcan_Qg(array2[0]);
                }
            }
            catch (final RuntimeException ex4) {
                throw b(ex4);
            }
        }
        return new Vulcan_Qo(array2);
    }
    
    public static Vulcan_QN Vulcan__(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan_QN.a ^ (long)array[1];
        final int vulcan_U = Vulcan__R.Vulcan_U();
        Label_0083: {
            int n4 = 0;
            Label_0071: {
                int n2 = 0;
                Label_0047: {
                    String s2;
                    try {
                        s2 = s;
                        if (vulcan_U != 0) {
                            break Label_0047;
                        }
                        if (s2 == null) {
                            break Label_0071;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw b(ex);
                    }
                    try {
                        final int n3;
                        n2 = (n3 = s2.length());
                        n4 = vulcan_U;
                        if (n <= 0L) {
                            break Label_0083;
                        }
                        if (n4 != 0) {
                            break Label_0083;
                        }
                        if (n2 == 0) {
                            break Label_0071;
                        }
                        break Label_0071;
                    }
                    catch (final RuntimeException ex2) {
                        throw b(ex2);
                    }
                }
                try {
                    if (n2 == 0) {
                        return Vulcan_QN.Vulcan_T;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw b(ex3);
                }
            }
            int n3 = s.length();
            try {
                if (n3 == n4) {
                    return new Vulcan_Qg(s.charAt(0));
                }
            }
            catch (final RuntimeException ex4) {
                throw b(ex4);
            }
        }
        return new Vulcan_Qo(s.toCharArray());
    }
    
    public static Vulcan_QN Vulcan_z(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_QN.a ^ longValue;
        Label_0043: {
            try {
                if (s == null) {
                    break Label_0043;
                }
                final String s2 = s;
                final int n2 = s2.length();
                if (n2 == 0) {
                    break Label_0043;
                }
                return new Vulcan_QZ(s);
            }
            catch (final RuntimeException ex) {
                throw b(ex);
            }
            try {
                final String s2 = s;
                final int n2 = s2.length();
                if (n2 == 0) {
                    return Vulcan_QN.Vulcan_T;
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        return new Vulcan_QZ(s);
    }
    
    protected Vulcan_QN() {
    }
    
    public abstract int Vulcan_K(final Object[] p0);
    
    public int Vulcan_y(final Object[] array) {
        final char[] array2 = (char[])array[0];
        return this.Vulcan_K(new Object[] { new Long(Vulcan_QN.a ^ (long)array[2] ^ 0x69C7CE819B6L), array2, new Integer((int)array[1]), new Integer(0), new Integer(array2.length) });
    }
    
    static {
        a = Vulcan_a.a(3828541372701078529L, 5144073153175710611L, null).a(12549250973863L);
        final String[] array = new String[2];
        int n = 0;
        final String s;
        final int length = (s = ";P\u0005<{1/8").length();
        int char1 = 2;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 84);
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
                            case 0 -> 72;
                            case 1 -> 38;
                            case 2 -> 111;
                            case 3 -> 118;
                            case 4 -> 96;
                            case 5 -> 121;
                            default -> 122;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            array[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String[] array2 = array;
        Vulcan_m = new Vulcan_Qg(',');
        Vulcan_D = new Vulcan_Qg('\t');
        Vulcan_e = new Vulcan_Qg(' ');
        Vulcan_b = new Vulcan_Qo(array2[1].toCharArray());
        Vulcan_w = new Vulcan_QK();
        Vulcan_Q = new Vulcan_Qg('\'');
        Vulcan_h = new Vulcan_Qg('\"');
        Vulcan_Z = new Vulcan_Qo(array2[0].toCharArray());
        Vulcan_T = new Vulcan_Q6();
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
