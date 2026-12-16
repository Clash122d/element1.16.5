// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

public enum Vulcan_N4
{
    public static final Vulcan_N4 MISS;
    public static final Vulcan_N4 BLOCK;
    public static final Vulcan_N4 ENTITY;
    private static final Vulcan_N4[] Vulcan_h;
    
    private Vulcan_N4(final String name, final int ordinal) {
    }
    
    private static Vulcan_N4[] Vulcan_d() {
        return new Vulcan_N4[] { Vulcan_N4.MISS, Vulcan_N4.BLOCK, Vulcan_N4.ENTITY };
    }
    
    static {
        final String[] array = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "\bY\rX\u0005\u0007\\\u0011H/\u0006\u0000^\nB0n").length();
        int char1 = 4;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 103);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0191: {
                        if (length2 > 1) {
                            break Label_0191;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 34;
                                case 1 -> 119;
                                case 2 -> 57;
                                case 3 -> 108;
                                case 4 -> 3;
                                case 5 -> 80;
                                default -> 85;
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
        MISS = new Vulcan_N4(array2[0], 0);
        BLOCK = new Vulcan_N4(array2[1], 1);
        ENTITY = new Vulcan_N4(array2[2], 2);
        Vulcan_h = Vulcan_d();
    }
}
