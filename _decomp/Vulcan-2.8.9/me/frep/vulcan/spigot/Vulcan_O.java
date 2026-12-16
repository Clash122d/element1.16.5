// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

public enum Vulcan_O
{
    public static final Vulcan_O SEND;
    public static final Vulcan_O RECEIVE;
    private static final Vulcan_O[] Vulcan_d;
    
    private Vulcan_O(final String name, final int ordinal) {
    }
    
    private static Vulcan_O[] Vulcan_I() {
        return new Vulcan_O[] { Vulcan_O.SEND, Vulcan_O.RECEIVE };
    }
    
    static {
        final String[] array = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "e^XVq\u001fV\u0004d^UW").length();
        int char1 = 7;
        int index = -1;
        Label_0023: {
            break Label_0023;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 121);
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
                                case 0 -> 78;
                                case 1 -> 98;
                                case 2 -> 98;
                                case 3 -> 106;
                                case 4 -> 65;
                                case 5 -> 48;
                                default -> 106;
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
        SEND = new Vulcan_O(array2[1], 0);
        RECEIVE = new Vulcan_O(array2[0], 1);
        Vulcan_d = Vulcan_I();
    }
}
