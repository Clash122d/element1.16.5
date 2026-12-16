// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

public final class Vulcan__Z
{
    public static final short Vulcan_D = -24768;
    public static final short Vulcan_e = -23769;
    public static final short Vulcan_x = -30768;
    public static final short Vulcan_k = -29769;
    public static final short Vulcan_M = -29768;
    public static final short Vulcan_q = -28769;
    public static final short Vulcan_i = -28768;
    public static final short Vulcan_F = -27769;
    public static final short Vulcan_K = -27768;
    public static final short Vulcan_h = -26769;
    public static final short Vulcan_S = -26768;
    public static final short Vulcan_g = -25769;
    public static final short Vulcan_s = -23768;
    public static final short Vulcan_E = -22769;
    private static boolean Vulcan_I;
    private static final String a;
    
    private Vulcan__Z() {
        throw new UnsupportedOperationException(Vulcan__Z.a);
    }
    
    public static void Vulcan_T(final boolean vulcan_I) {
        Vulcan__Z.Vulcan_I = vulcan_I;
    }
    
    public static boolean Vulcan_H() {
        return Vulcan__Z.Vulcan_I;
    }
    
    public static boolean Vulcan_s() {
        final boolean vulcan_H = Vulcan_H();
        try {
            if (!vulcan_H) {
                return true;
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_H()) {
            Vulcan_T(true);
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 35);
        final char[] charArray = "r,\"\fjW\u0000\u0006%k\n>W\u001fO02_)R\u0012U7k\u001e$ZSE%%\u0011%JSD!k\u0016$M\u0007G*?\u0016+J\u0016B".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0139: {
                if (length > 1) {
                    break Label_0139;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 5;
                        case 1 -> 103;
                        case 2 -> 104;
                        case 3 -> 92;
                        case 4 -> 105;
                        case 5 -> 29;
                        default -> 80;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                a = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
