// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

class Vulcan__n
{
    @Vulcan__8("RegExp")
    private static final String Vulcan__;
    @Vulcan__8("RegExp")
    private static final String Vulcan_S;
    @Vulcan__8("RegExp")
    private static final String Vulcan_b;
    @Vulcan__8("RegExp")
    private static final String Vulcan_F;
    @Vulcan__8("RegExp")
    private static final String Vulcan_u;
    @Vulcan__8("RegExp")
    private static final String Vulcan_l;
    @Vulcan__8("RegExp")
    static final String Vulcan_P;
    
    static {
        final String[] array = new String[7];
        int n = 0;
        String s;
        int n2 = (s = "\u0015b\u001e2-\u001eC\u0002\u0010\u0015b\u001e5d\u0016A\u001dm\bFuh@\u0014b\u0007f\u0003\u000135\u0010O\n\u0015b\u001e2-\u001e6\u0019t\u001b\n\u0015b\u001e2gi\u000e\u0016t\u001b").length();
        int n3 = 8;
        int n4 = -1;
    Label_0024:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 28));
                ++n4;
                final String s2 = s;
                final int beginIndex = n4;
                String s3 = s2.substring(beginIndex, beginIndex + n3);
                int n9 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n10 = 0;
                    while (true) {
                        Label_0300: {
                            if (length > 1) {
                                break Label_0300;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 33;
                                    case 1 -> 65;
                                    case 2 -> 56;
                                    case 3 -> 114;
                                    case 4 -> 85;
                                    case 5 -> 41;
                                    default -> 118;
                                }));
                                ++n10;
                            } while (n8 == 0);
                        }
                        if (length > n10) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n9) {
                        default: {
                            array[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0024;
                            }
                            n2 = (s = "E2NeG@g\u0011(QB1Z\u0000H%K\u0004E\u0001\u00111)]\u00011Z\u00006 W\u00159U\u0016E1)\u00140Z\u0012R7(Z2L\u0005E2Nb79^F$K\u0016&_a\u0019Y)\u0017&M\u0005WV\u0015\u0013c$\u00177()\u00170L\u0010\u0016E2Nem1gD2\\\u0001#>[@w5\u0013C@gD").length();
                            n3 = 84;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            array[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0024;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 76)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        final String[] array2 = array;
        Vulcan_S = array2[1];
        Vulcan_b = array2[0];
        Vulcan_F = array2[4];
        Vulcan_l = array2[2];
        Vulcan_P = array2[5];
        Vulcan__ = array2[3];
        Vulcan_u = array2[6];
    }
}
