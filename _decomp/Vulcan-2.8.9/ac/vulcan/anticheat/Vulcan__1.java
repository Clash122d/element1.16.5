// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

public final class Vulcan__1
{
    private static boolean Vulcan_h;
    private static final String a;
    
    private Vulcan__1() {
        throw new AssertionError((Object)Vulcan__1.a);
    }
    
    public static void Vulcan_h(final boolean vulcan_h) {
        Vulcan__1.Vulcan_h = vulcan_h;
    }
    
    public static boolean Vulcan_W() {
        return Vulcan__1.Vulcan_h;
    }
    
    public static boolean Vulcan_m() {
        final boolean vulcan_W = Vulcan_W();
        try {
            if (!vulcan_W) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (!Vulcan_m()) {
            Vulcan_h(true);
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 94);
        final char[] charArray = "4\\E?\u0004(k\u0000_\f\u001f\u0018&j\u0019H\f\u0002\u001f=?\u0017I\f\u0005\u001e:k\u0014BX\u0005\u0011=z\u0011".toCharArray();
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
                        case 0 -> 43;
                        case 1 -> 114;
                        case 2 -> 114;
                        case 3 -> 50;
                        case 4 -> 46;
                        case 5 -> 23;
                        default -> 65;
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
