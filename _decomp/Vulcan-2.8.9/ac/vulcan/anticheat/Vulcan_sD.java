// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_sD extends IllegalArgumentException
{
    private static final long serialVersionUID = 1174360235354917591L;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_sD(final String s) {
        final long n = Vulcan_sD.a ^ 0x19E76A91EA88L;
        super(((s == null) ? Vulcan_sD.b[0] : s) + Vulcan_sD.b[1]);
    }
    
    static {
        a = Vulcan_a.a(7699909029607986955L, -8700374068104804076L, null).a(189639643157362L);
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "\fF#36\u000fX9\u0012mY15/JX\"@d$>JX8X(h").length();
        int char1 = 8;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 29);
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
                            case 0 -> 80;
                            case 1 -> 41;
                            case 2 -> 89;
                            case 3 -> 91;
                            case 4 -> 70;
                            case 5 -> 119;
                            default -> 43;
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
        b = b2;
    }
}
