// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;

public class Vulcan_sz extends IllegalArgumentException
{
    private static final long serialVersionUID = 8063272569377254819L;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_sz(final Class clazz, final Object o) {
        final long value = Vulcan_sz.a ^ 0xBF107E3935AL ^ 0x71EDA8D8BFB3L;
        final StringBuffer sb = new StringBuffer();
        final String[] b = Vulcan_sz.b;
        super(sb.append(b[0]).append(Vulcan_o(new Object[] { clazz, new Long(value) })).append(b[1]).append((o == null) ? b[4] : o.getClass().getName()).toString());
    }
    
    public Vulcan_sz(final Class clazz, final Class clazz2) {
        final long n = Vulcan_sz.a ^ 0x60F723267520L ^ 0x1AEB8C1D59C9L;
        final StringBuffer sb = new StringBuffer();
        final String[] b = Vulcan_sz.b;
        super(sb.append(b[2]).append(Vulcan_o(new Object[] { clazz, new Long(n) })).append(b[3]).append(Vulcan_o(new Object[] { clazz2, new Long(n) })).toString());
    }
    
    public Vulcan_sz(final String s) {
        super(s);
    }
    
    private static final String Vulcan_o(final Object[] array) {
        final Class clazz = (Class)array[0];
        final long n = Vulcan_sz.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_B.Vulcan_P();
        Label_0046: {
            Class clazz2;
            try {
                final Class clazz3;
                clazz2 = (clazz3 = clazz);
                if (vulcan_P) {
                    return clazz3.getName();
                }
                if (clazz2 == null) {
                    break Label_0046;
                }
                break Label_0046;
            }
            catch (final Vulcan_sz vulcan_sz) {
                throw a(vulcan_sz);
            }
            try {
                if (clazz2 == null) {
                    return null;
                }
            }
            catch (final Vulcan_sz vulcan_sz2) {
                throw a(vulcan_sz2);
            }
        }
        Class clazz3 = clazz;
        return clazz3.getName();
    }
    
    static {
        a = Vulcan_a.a(4380195673774053703L, -2915822563379010617L, null).a(244590233944739L);
        final String[] b2 = new String[5];
        int n = 0;
        final String s;
        final int length = (s = " \u0001~Jc\u0003\u0015\u0001C.\nIYoLt\u0002\u0011\tC.\n \u0001~Jc\u0003\u0015\u0001C.").length();
        int char1 = 10;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 110);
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
                            case 0 -> 11;
                            case 1 -> 23;
                            case 2 -> 96;
                            case 3 -> 65;
                            case 4 -> 110;
                            case 5 -> 25;
                            default -> 30;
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
        final String s3;
        final int length3 = (s3 = ">.\u0018;\u0003uf~4Y\u0004|{\u00154").length();
        int char2 = 10;
        int index2 = -1;
        while (true) {
            int n9;
            int n8;
            final int n7 = n8 = (n9 = 25);
            ++index2;
            final String s4 = s3;
            final int beginIndex2 = index2;
            final char[] charArray2 = s4.substring(beginIndex2, beginIndex2 + char2).toCharArray();
            final int length4 = charArray2.length;
            int n10 = 0;
            while (true) {
                Label_0368: {
                    if (length4 > 1) {
                        break Label_0368;
                    }
                    n9 = (n8 = n10);
                    do {
                        final char c2 = charArray2[n8];
                        charArray2[n9] = (char)(c2 ^ (n7 ^ switch (n10 % 7) {
                            case 0 -> 11;
                            case 1 -> 23;
                            case 2 -> 96;
                            case 3 -> 65;
                            case 4 -> 110;
                            case 5 -> 25;
                            default -> 30;
                        }));
                        ++n10;
                    } while (n7 == 0);
                }
                if (length4 > n10) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray2).intern();
            if ((index2 += char2) >= length3) {
                break;
            }
            char2 = s3.charAt(index2);
        }
        b = b2;
    }
    
    private static Vulcan_sz a(final Vulcan_sz vulcan_sz) {
        return vulcan_sz;
    }
}
