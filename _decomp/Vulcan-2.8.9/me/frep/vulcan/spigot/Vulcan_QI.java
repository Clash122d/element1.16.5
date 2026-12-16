// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

public enum Vulcan_QI
{
    public static final Vulcan_QI MISS;
    public static final Vulcan_QI BLOCK;
    public static final Vulcan_QI ENTITY;
    private static final Vulcan_QI[] Vulcan_k;
    
    private Vulcan_QI(final String name, final int ordinal) {
    }
    
    private static Vulcan_QI[] Vulcan_W() {
        return new Vulcan_QI[] { Vulcan_QI.MISS, Vulcan_QI.BLOCK, Vulcan_QI.ENTITY };
    }
    
    static {
        final String[] array = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "{FVA\u0006sAQ[\u000fB\u0005tCJQ\u0010").length();
        int char1 = 4;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 104);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 94;
                                case 1 -> 103;
                                case 2 -> 109;
                                case 3 -> 122;
                                case 4 -> 51;
                                case 5 -> 115;
                                default -> 63;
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
            } while ((index += char1) < length);
        }
        final String[] array2 = array;
        MISS = new Vulcan_QI(array2[0], 0);
        BLOCK = new Vulcan_QI(array2[2], 1);
        ENTITY = new Vulcan_QI(array2[1], 2);
        Vulcan_k = Vulcan_W();
    }
}
