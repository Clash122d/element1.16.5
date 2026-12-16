// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Arrays;

public class Vulcan__a extends IllegalArgumentException
{
    private static final long serialVersionUID = 4954193403612068178L;
    private static final long a;
    private static final String[] b;
    
    public Vulcan__a(final String str) {
        super(str + Vulcan__a.b[0]);
    }
    
    public Vulcan__a(final String str, final String[] array) {
        super(str + Vulcan__a.b[1] + Vulcan_O(new Object[] { array, new Long(Vulcan__a.a ^ 0x2A130AEDE952L ^ 0x211B4C01F0FEL) }));
    }
    
    private static final String Vulcan_O(final Object[] array) {
        final Object[] array2 = (Object[])array[0];
        final long n = Vulcan__a.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0046: {
            Object[] array3;
            try {
                final Object[] array4;
                array3 = (array4 = array2);
                if (vulcan_P) {
                    return Arrays.asList(array4).toString();
                }
                if (array3 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final Vulcan__a vulcan__a) {
                throw a(vulcan__a);
            }
            try {
                if (array3 == null) {
                    return null;
                }
            }
            catch (final Vulcan__a vulcan__a2) {
                throw a(vulcan__a2);
            }
        }
        Object[] array4 = array2;
        return Arrays.asList(array4).toString();
    }
    
    static {
        a = Vulcan_a.a(1922387165812232369L, 4561121073458584623L, null).a(194617749563728L);
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "l.t`w)\u0013#*w,{3\u0015b!l.t`s.\u0003?.i'>3\u0018)ga/r+\u001f;.i'>.\u0004)*tz>").length();
        int char1 = 15;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 120);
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
                            case 0 -> 52;
                            case 1 -> 63;
                            case 2 -> 127;
                            case 3 -> 56;
                            case 4 -> 102;
                            case 5 -> 63;
                            default -> 8;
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
    
    private static Vulcan__a a(final Vulcan__a vulcan__a) {
        return vulcan__a;
    }
}
