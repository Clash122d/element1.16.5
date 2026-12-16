// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'Y', complexType = "Invalid Position", description = "NaN X/Y/Z values.")
public class BadPacketsY extends AbstractCheck
{
    private static final String[] b;
    
    public BadPacketsY(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        final long i = n ^ 0x42951C5E3CD3L;
        final String vulcan_m = BadPacketsZ.Vulcan_m();
        if (vulcan_QF.Vulcan_s(new Object[] { i })) {
            final double vulcan_u = this.Vulcan_B.Vulcan_p(new Object[0]).Vulcan_u(new Object[0]);
            final double vulcan_l = this.Vulcan_B.Vulcan_p(new Object[0]).Vulcan_l(new Object[0]);
            final double vulcan_K = this.Vulcan_B.Vulcan_p(new Object[0]).Vulcan_K(new Object[0]);
            Label_0295: {
                double n7 = 0.0;
                Label_0282: {
                    double n6 = 0.0;
                    Label_0261: {
                        Label_0248: {
                            double n5 = 0.0;
                            Label_0227: {
                                Label_0214: {
                                    int n4 = 0;
                                    Label_0193: {
                                        Label_0181: {
                                            int n3 = 0;
                                            Label_0160: {
                                                String s = null;
                                                Label_0148: {
                                                    int n2;
                                                    try {
                                                        n2 = (n3 = (n4 = (int)(n5 = (n6 = (n7 = (Double.isNaN(vulcan_u) ? 1 : 0))))));
                                                        final String s4;
                                                        final String s3;
                                                        final String s2;
                                                        s = (s2 = (s3 = (s4 = vulcan_m)));
                                                        if (longValue <= 0L) {
                                                            break Label_0160;
                                                        }
                                                        if (s != null) {
                                                            break Label_0160;
                                                        }
                                                        if (n2 == 0) {
                                                            break Label_0148;
                                                        }
                                                        break Label_0295;
                                                    }
                                                    catch (final RuntimeException ex) {
                                                        throw a(ex);
                                                    }
                                                    try {
                                                        if (n2 != 0) {
                                                            break Label_0295;
                                                        }
                                                        n4 = (n3 = (int)(n5 = (n6 = (n7 = (Double.isNaN(vulcan_l) ? 1 : 0)))));
                                                    }
                                                    catch (final RuntimeException ex2) {
                                                        throw a(ex2);
                                                    }
                                                }
                                                try {
                                                    final String s4;
                                                    final String s2;
                                                    final String s3 = s2 = (s4 = vulcan_m);
                                                    if (longValue < 0L) {
                                                        break Label_0193;
                                                    }
                                                    if (s != null) {
                                                        break Label_0193;
                                                    }
                                                    if (n3 == 0) {
                                                        break Label_0181;
                                                    }
                                                    break Label_0295;
                                                }
                                                catch (final RuntimeException ex3) {
                                                    throw a(ex3);
                                                }
                                            }
                                            try {
                                                if (n3 != 0) {
                                                    break Label_0295;
                                                }
                                                n5 = (n4 = (int)(n6 = (n7 = (Double.isNaN(vulcan_K) ? 1 : 0))));
                                            }
                                            catch (final RuntimeException ex4) {
                                                throw a(ex4);
                                            }
                                        }
                                        try {
                                            final String s4;
                                            final String s2;
                                            final String s3 = s2 = (s4 = vulcan_m);
                                            if (longValue < 0L) {
                                                break Label_0227;
                                            }
                                            if (s2 != null) {
                                                break Label_0227;
                                            }
                                            if (n4 == 0) {
                                                break Label_0214;
                                            }
                                            break Label_0295;
                                        }
                                        catch (final RuntimeException ex5) {
                                            throw a(ex5);
                                        }
                                    }
                                    try {
                                        if (n4 != 0) {
                                            break Label_0295;
                                        }
                                        n6 = (n5 = (n7 = dcmpl(vulcan_u, 2.147483647E9)));
                                    }
                                    catch (final RuntimeException ex6) {
                                        throw a(ex6);
                                    }
                                }
                                try {
                                    final String s3;
                                    final String s4 = s3 = vulcan_m;
                                    if (longValue < 0L) {
                                        break Label_0261;
                                    }
                                    if (s3 != null) {
                                        break Label_0261;
                                    }
                                    if (n5 < 0) {
                                        break Label_0248;
                                    }
                                    break Label_0295;
                                }
                                catch (final RuntimeException ex7) {
                                    throw a(ex7);
                                }
                            }
                            try {
                                if (n5 >= 0) {
                                    break Label_0295;
                                }
                                n7 = (n6 = dcmpl(vulcan_l, 2.147483647E9));
                            }
                            catch (final RuntimeException ex8) {
                                throw a(ex8);
                            }
                        }
                        try {
                            if (longValue <= 0L) {
                                break Label_0295;
                            }
                            final String s4 = vulcan_m;
                            if (s4 != null) {
                                break Label_0295;
                            }
                            if (n6 < 0) {
                                break Label_0282;
                            }
                            break Label_0295;
                        }
                        catch (final RuntimeException ex9) {
                            throw a(ex9);
                        }
                    }
                    try {
                        if (n6 >= 0) {
                            break Label_0295;
                        }
                        n7 = dcmpl(vulcan_K, 2.147483647E9);
                    }
                    catch (final RuntimeException ex10) {
                        throw a(ex10);
                    }
                }
                try {
                    if (n7 >= 0) {
                        this.Vulcan_s(new Object[] { BadPacketsY.b[1] + vulcan_u + BadPacketsY.b[2] + vulcan_l + BadPacketsY.b[0] + vulcan_K, l });
                    }
                }
                catch (final RuntimeException ex11) {
                    throw a(ex11);
                }
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "\u0011p\u0011\u0002I7\u0003\u0011s\u0011").length();
        int char1 = 3;
        int index = -1;
        Label_0021: {
            break Label_0021;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 28);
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
                                case 0 -> 45;
                                case 1 -> 22;
                                case 2 -> 48;
                                case 3 -> 73;
                                case 4 -> 50;
                                case 5 -> 39;
                                default -> 1;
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
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
