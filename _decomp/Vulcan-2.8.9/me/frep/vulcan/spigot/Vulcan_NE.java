// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

public final class Vulcan_NE
{
    public static final short Vulcan_V = -24768;
    public static final short Vulcan_P = -23769;
    public static final short Vulcan_o = -30768;
    public static final short Vulcan_R = -29769;
    public static final short Vulcan_s = -29768;
    public static final short Vulcan_L = -28769;
    public static final short Vulcan_v = -28768;
    public static final short Vulcan_G = -27769;
    public static final short Vulcan_m = -27768;
    public static final short Vulcan_C = -26769;
    public static final short Vulcan_q = -26768;
    public static final short Vulcan_O = -25769;
    public static final short Vulcan_Y = -23768;
    public static final short Vulcan_B = -22769;
    private static final String a;
    
    private Vulcan_NE() {
        throw new UnsupportedOperationException(Vulcan_NE.a);
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 83);
        final char[] charArray = "ps=ZMa<\u0004zt\\\u0019a#Mo-\t\u000ed.WhtH\u0003loGz:G\u0002|oF~t@\u0003{;Eu @\f|*@".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 119;
                        case 1 -> 72;
                        case 2 -> 7;
                        case 3 -> 122;
                        case 4 -> 62;
                        case 5 -> 91;
                        default -> 28;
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
