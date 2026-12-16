// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

public enum Vulcan_Q3
{
    public static final Vulcan_Q3 POSITIVE;
    public static final Vulcan_Q3 NEGATIVE;
    private final int Vulcan_g;
    private final String Vulcan_z;
    private static final Vulcan_Q3[] Vulcan_L;
    private static final String Vulcan_j;
    private static final Vulcan_Q3[] Vulcan_J;
    
    private Vulcan_Q3(final String name, final int ordinal, final String s, final int n, final int vulcan_g, final String vulcan_z) {
        this.Vulcan_g = vulcan_g;
        this.Vulcan_z = vulcan_z;
    }
    
    public int Vulcan_W() {
        return this.Vulcan_g;
    }
    
    @Override
    public String toString() {
        return this.Vulcan_z;
    }
    
    private static Vulcan_Q3[] Vulcan_n() {
        return new Vulcan_Q3[] { Vulcan_Q3.POSITIVE, Vulcan_Q3.NEGATIVE };
    }
    
    static {
        final String[] array = new String[7];
        int n = 0;
        String s;
        int n2 = (s = ".l8T\u007f\u001ee;\b0f,\\\u007f\u001ee;\b.l8T\u007f\u001ee;\u0010*L\u001c|Y3@^S\u0004nB#Z\bF\u000b=o4-\u001bg\u0003L\u0010Y-").length();
        int n3 = 8;
        int n4 = -1;
    Label_0024:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 58));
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
                        Label_0260: {
                            if (length > 1) {
                                break Label_0260;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 68;
                                    case 1 -> 25;
                                    case 2 -> 81;
                                    case 3 -> 39;
                                    case 4 -> 17;
                                    case 5 -> 109;
                                    default -> 9;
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
                            n2 = (s = "h>t\u0004'F=c\u0010r\u0014D$\u0001k\u0018\u0006\u0015V\"\u0012{\u0002P\u001e").length();
                            n3 = 8;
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
                    n5 = (n6 = (n7 = (n8 = 98)));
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
        Vulcan_j = array2[4];
        POSITIVE = new Vulcan_Q3(array2[0], 0, array2[2], 0, 1, array2[3]);
        NEGATIVE = new Vulcan_Q3(array2[5], 1, array2[1], 1, -1, array2[6]);
        Vulcan_J = Vulcan_n();
        Vulcan_L = new Vulcan_Q3[] { Vulcan_Q3.POSITIVE, Vulcan_Q3.NEGATIVE };
    }
}
