// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.util.Iterator;

class Vulcan_eU implements Iterable
{
    private static final String Vulcan_t;
    final Vulcan__u Vulcan_y;
    final Vulcan__u Vulcan_Y;
    
    Vulcan_eU(final Vulcan__u vulcan_y, final Vulcan__u vulcan_Y) {
        this.Vulcan_y = vulcan_y;
        this.Vulcan_Y = vulcan_Y;
    }
    
    @Override
    public Iterator iterator() {
        return (Iterator)new Vulcan_Qp(this);
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 55);
        final char[] charArray = "]Z/I\rZ>,%CJ".toCharArray();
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
                        case 0 -> 41;
                        case 1 -> 33;
                        case 2 -> 71;
                        case 3 -> 78;
                        case 4 -> 10;
                        case 5 -> 93;
                        default -> 57;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_t = new String(charArray).intern();
                final String vulcan_t = Vulcan_eU.Vulcan_t;
                return;
            }
            continue;
        }
    }
}
