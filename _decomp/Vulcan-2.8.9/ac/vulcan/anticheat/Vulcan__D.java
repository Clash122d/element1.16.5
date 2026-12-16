// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

@Deprecated
public final class Vulcan__d
{
    private static String Vulcan_S;
    private static final String b;
    
    private Vulcan__d() {
        throw new AssertionError((Object)Vulcan__d.b);
    }
    
    public static void Vulcan_j(final String vulcan_S) {
        Vulcan__d.Vulcan_S = vulcan_S;
    }
    
    public static String Vulcan_W() {
        return Vulcan__d.Vulcan_S;
    }
    
    static {
        if (Vulcan_W() == null) {
            Vulcan_j("lb2a2");
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 56);
        final char[] charArray = "B;\u000f7\u000f\fb|>\n\u0000\u0013Bb`0\u0011\u0018\u0004B\u007fg+D\u0016\u0005Bxf,\u0010\u0015\u000e\u0016xi+\u0001\u0010".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0140: {
                if (length > 1) {
                    break Label_0140;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 48;
                        case 1 -> 103;
                        case 2 -> 92;
                        case 3 -> 76;
                        case 4 -> 88;
                        case 5 -> 90;
                        default -> 41;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
