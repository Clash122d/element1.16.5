// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Date;

public class Vulcan__f
{
    public static final Vulcan_sA Vulcan_V;
    public static final Vulcan_sA Vulcan_a;
    public static final Vulcan_sA Vulcan_n;
    public static final Vulcan_sA Vulcan_F;
    public static final Vulcan_sA Vulcan_g;
    public static final Vulcan_sA Vulcan_q;
    public static final Vulcan_sA Vulcan_Y;
    public static final Vulcan_sA Vulcan_p;
    public static final Vulcan_sA Vulcan_R;
    private static final long a;
    
    public static String Vulcan_z(final Object[] array) {
        return Vulcan_p(new Object[] { new Date((long)array[0]), array[1], Vulcan_eq.Vulcan_D, new Long(Vulcan__f.a ^ (long)array[2] ^ 0x3E4CAE4D1DEDL), null });
    }
    
    public static String Vulcan_Y(final Object[] array) {
        return Vulcan_p(new Object[] { array[1], array[2], Vulcan_eq.Vulcan_D, new Long(Vulcan__f.a ^ (long)array[0] ^ 0x2B8931958346L), null });
    }
    
    public static String Vulcan_c(final Object[] array) {
        return Vulcan_p(new Object[] { new Date((long)array[0]), array[1], Vulcan_eq.Vulcan_D, new Long(Vulcan__f.a ^ (long)array[2] ^ 0x2F7BB0C3C6C1L), array[3] });
    }
    
    public static String Vulcan_i(final Object[] array) {
        return Vulcan_p(new Object[] { array[1], array[2], Vulcan_eq.Vulcan_D, new Long(Vulcan__f.a ^ (long)array[0] ^ 0x5D92F5D7B72DL), array[3] });
    }
    
    public static String Vulcan_C(final Object[] array) {
        return Vulcan_p(new Object[] { new Date((long)array[0]), array[2], null, new Long(Vulcan__f.a ^ (long)array[1] ^ 0x4136645D8E09L), null });
    }
    
    public static String Vulcan_Q(final Object[] array) {
        return Vulcan_p(new Object[] { array[1], array[2], null, new Long(Vulcan__f.a ^ (long)array[0] ^ 0x5252BF89320BL), null });
    }
    
    public static String Vulcan_R(final Object[] array) {
        return Vulcan_r(new Object[] { array[0], array[2], null, null, new Long(Vulcan__f.a ^ (long)array[1] ^ 0x6802F62BEF91L) });
    }
    
    public static String Vulcan_y(final Object[] array) {
        return Vulcan_p(new Object[] { new Date((long)array[0]), array[1], array[2], new Long(Vulcan__f.a ^ (long)array[3] ^ 0x34A2F5E4A83FL), null });
    }
    
    public static String Vulcan_I(final Object[] array) {
        return Vulcan_p(new Object[] { array[0], array[1], array[2], new Long(Vulcan__f.a ^ (long)array[3] ^ 0x69B46D4FCBAFL), null });
    }
    
    public static String Vulcan_w(final Object[] array) {
        return Vulcan_r(new Object[] { array[0], array[1], array[2], null, new Long(Vulcan__f.a ^ (long)array[3] ^ 0x52B1F2FB6433L) });
    }
    
    public static String Vulcan_T(final Object[] array) {
        return Vulcan_p(new Object[] { new Date((long)array[0]), array[1], null, new Long(Vulcan__f.a ^ (long)array[3] ^ 0x61DA07F7BABBL), array[2] });
    }
    
    public static String Vulcan_h(final Object[] array) {
        return Vulcan_p(new Object[] { array[0], array[2], null, new Long(Vulcan__f.a ^ (long)array[1] ^ 0x6B80E008E003L), array[3] });
    }
    
    public static String Vulcan_l(final Object[] array) {
        return Vulcan_r(new Object[] { array[1], array[2], null, array[3], new Long(Vulcan__f.a ^ (long)array[0] ^ 0x49A938C91178L) });
    }
    
    public static String Vulcan_Z(final Object[] array) {
        return Vulcan_p(new Object[] { new Date((long)array[0]), array[1], array[2], new Long(Vulcan__f.a ^ (long)array[4] ^ 0x2A70618021F7L), array[3] });
    }
    
    public static String Vulcan_p(final Object[] array) {
        final Date date = (Date)array[0];
        final String s = (String)array[1];
        final TimeZone timeZone = (TimeZone)array[2];
        final long longValue = (long)array[3];
        final Locale locale = (Locale)array[4];
        final long n = Vulcan__f.a ^ longValue;
        return Vulcan_sA.Vulcan_E(new Object[] { new Long(n ^ 0x144F6137CF5CL), s, timeZone, locale }).Vulcan_c(new Object[] { date, new Long(n ^ 0x4C3999E465B0L) });
    }
    
    public static String Vulcan_r(final Object[] array) {
        final Calendar calendar = (Calendar)array[0];
        final String s = (String)array[1];
        final TimeZone timeZone = (TimeZone)array[2];
        final Locale locale = (Locale)array[3];
        final long n = Vulcan__f.a ^ (long)array[4];
        return Vulcan_sA.Vulcan_E(new Object[] { new Long(n ^ 0x3C543453A577L), s, timeZone, locale }).Vulcan_A(new Object[] { calendar, new Long(n ^ 0x4141DD915A83L) });
    }
    
    static {
        a = me.frep.vulcan.spigot.Vulcan_a.a(3554378526622257097L, -8564924706078647283L, null).a(250608742259558L);
        final long n = Vulcan__f.a ^ 0x4D98B8DCB3A8L;
        final long value = n ^ 0x49486EF19AF1L;
        final long n2 = n ^ 0x248D671A6065L;
        final String[] array = new String[9];
        int n3 = 0;
        final String s;
        final int length = (s = "B\bp*7m\\\bf$\u0011\n\u001c%.\u001bR\u001a|H83\b-\u0014m\u000f\u0012mB\u0016\u0017\u001c%.\u001bR\u001a|H83E+py-f:\u000fE$B?\u0006\rB\bp*7m\\\bf$\u0011%\r\n-\u0014m\u000f\u0012mB\u0016\u0006\r\f\u001c%.\u001bR\u001a|H838%").length();
        int char1 = 11;
        int index = -1;
        while (true) {
            int n6;
            int n5;
            final int n4 = n5 = (n6 = 104);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n7 = 0;
            while (true) {
                Label_0200: {
                    if (length2 > 1) {
                        break Label_0200;
                    }
                    n6 = (n5 = n7);
                    do {
                        final char c = charArray[n5];
                        charArray[n6] = (char)(c ^ (n4 ^ switch (n7 % 7) {
                            case 0 -> 13;
                            case 1 -> 52;
                            case 2 -> 63;
                            case 3 -> 10;
                            case 4 -> 23;
                            case 5 -> 63;
                            default -> 89;
                        }));
                        ++n7;
                    } while (n4 == 0);
                }
                if (length2 > n7) {
                    continue;
                }
                break;
            }
            array[n3++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        final String s3;
        final int length3 = (s3 = "iP[\u0007\u0016z\u001c\fXSf\u0016g\u0001Ul>c~$\u0015A/mX\u0016D\u0015UlgR\u001bS5\u0001qz\fb90d/sF\fm\u000b").length();
        int char2 = 27;
        int index2 = -1;
        while (true) {
            int n11;
            int n10;
            final int n9 = n10 = (n11 = 33);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n12 = 0;
            while (true) {
                Label_0396: {
                    if (length4 > 1) {
                        break Label_0396;
                    }
                    n11 = (n10 = n12);
                    do {
                        final char c2 = charArray2[n10];
                        charArray2[n11] = (char)(c2 ^ (n9 ^ switch (n12 % 7) {
                            case 0 -> 13;
                            case 1 -> 52;
                            case 2 -> 63;
                            case 3 -> 10;
                            case 4 -> 23;
                            case 5 -> 63;
                            default -> 89;
                        }));
                        ++n12;
                    } while (n9 == 0);
                }
                if (length4 > n12) {
                    continue;
                }
                break;
            }
            array[n3++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        final String[] array2 = array;
        Vulcan_V = Vulcan_sA.Vulcan_n(new Object[] { array2[8], new Long(n2) });
        Vulcan_a = Vulcan_sA.Vulcan_n(new Object[] { array2[3], new Long(n2) });
        Vulcan_n = Vulcan_sA.Vulcan_n(new Object[] { array2[1], new Long(n2) });
        Vulcan_F = Vulcan_sA.Vulcan_n(new Object[] { array2[6], new Long(n2) });
        Vulcan_g = Vulcan_sA.Vulcan_n(new Object[] { array2[0], new Long(n2) });
        Vulcan_q = Vulcan_sA.Vulcan_n(new Object[] { array2[4], new Long(n2) });
        Vulcan_Y = Vulcan_sA.Vulcan_n(new Object[] { array2[2], new Long(n2) });
        Vulcan_p = Vulcan_sA.Vulcan_n(new Object[] { array2[5], new Long(n2) });
        Vulcan_R = Vulcan_sA.Vulcan_X(new Object[] { new Long(value), array2[7], Locale.US });
    }
}
