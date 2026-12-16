// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.util.Iterator;

class Vulcan_Qt implements Iterable
{
    private static final String Vulcan_b;
    final Vulcan__u Vulcan_k;
    final Vulcan__u Vulcan_e;
    
    Vulcan_Qt(final Vulcan__u vulcan_k, final Vulcan__u vulcan_e) {
        this.Vulcan_k = vulcan_k;
        this.Vulcan_e = vulcan_e;
    }
    
    @Override
    public Iterator iterator() {
        return (Iterator)new Vulcan_sM(this);
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 8);
        final char[] charArray = "\u0007!o<\u001cJ\u0018v^\u0003=".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0131: {
                if (length > 1) {
                    break Label_0131;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 76;
                        case 1 -> 101;
                        case 2 -> 56;
                        case 3 -> 4;
                        case 4 -> 36;
                        case 5 -> 114;
                        default -> 32;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_b = new String(charArray).intern();
                final String vulcan_b = Vulcan_Qt.Vulcan_b;
                return;
            }
            continue;
        }
    }
}
