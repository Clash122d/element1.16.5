// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

public final class Vulcan__
{
    private static final String a;
    
    private Vulcan__() {
        throw new AssertionError((Object)Vulcan__.a);
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 80);
        final char[] charArray = "D0\t\u001d-yyh:\u001e\u0004.ydo!K\n/ycn&\u001f\t$-ca!\u000e\f".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0127: {
                if (length > 1) {
                    break Label_0127;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 80;
                        case 1 -> 5;
                        case 2 -> 59;
                        case 3 -> 56;
                        case 4 -> 26;
                        case 5 -> 9;
                        default -> 90;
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
