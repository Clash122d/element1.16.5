// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

final class Vulcan_sd
{
    static final int[] Vulcan_o;
    static final int[] Vulcan_T;
    static final int[] Vulcan_V;
    private static final String Vulcan_t;
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 87);
        final char[] charArray = "\u001c#\u0010NY\u000f\u0019m\\}L".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0132: {
                if (length > 1) {
                    break Label_0132;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 8;
                        case 1 -> 56;
                        case 2 -> 24;
                        case 3 -> 41;
                        case 4 -> 62;
                        case 5 -> 104;
                        default -> 126;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_t = new String(charArray).intern();
                final String vulcan_t = Vulcan_sd.Vulcan_t;
                Vulcan_V = new int[Vulcan_QA.values().length];
                try {
                    Vulcan_sd.Vulcan_V[Vulcan_QA.HORIZONTAL.ordinal()] = 1;
                }
                catch (final NoSuchFieldError noSuchFieldError) {}
                try {
                    Vulcan_sd.Vulcan_V[Vulcan_QA.VERTICAL.ordinal()] = 2;
                }
                catch (final NoSuchFieldError noSuchFieldError2) {}
                Vulcan_T = new int[Vulcan_L.values().length];
                try {
                    Vulcan_sd.Vulcan_T[Vulcan_L.NORTH.ordinal()] = 1;
                }
                catch (final NoSuchFieldError noSuchFieldError3) {}
                try {
                    Vulcan_sd.Vulcan_T[Vulcan_L.EAST.ordinal()] = 2;
                }
                catch (final NoSuchFieldError noSuchFieldError4) {}
                try {
                    Vulcan_sd.Vulcan_T[Vulcan_L.SOUTH.ordinal()] = 3;
                }
                catch (final NoSuchFieldError noSuchFieldError5) {}
                try {
                    Vulcan_sd.Vulcan_T[Vulcan_L.WEST.ordinal()] = 4;
                }
                catch (final NoSuchFieldError noSuchFieldError6) {}
                try {
                    Vulcan_sd.Vulcan_T[Vulcan_L.UP.ordinal()] = 5;
                }
                catch (final NoSuchFieldError noSuchFieldError7) {}
                try {
                    Vulcan_sd.Vulcan_T[Vulcan_L.DOWN.ordinal()] = 6;
                }
                catch (final NoSuchFieldError noSuchFieldError8) {}
                Vulcan_o = new int[Vulcan_Qu.values().length];
                try {
                    Vulcan_sd.Vulcan_o[Vulcan_Qu.X.ordinal()] = 1;
                }
                catch (final NoSuchFieldError noSuchFieldError9) {}
                try {
                    Vulcan_sd.Vulcan_o[Vulcan_Qu.Y.ordinal()] = 2;
                }
                catch (final NoSuchFieldError noSuchFieldError10) {}
                try {
                    Vulcan_sd.Vulcan_o[Vulcan_Qu.Z.ordinal()] = 3;
                }
                catch (final NoSuchFieldError noSuchFieldError11) {}
                return;
            }
            continue;
        }
    }
}
