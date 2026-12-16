// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import java.util.Optional;
import io.github.repooper.packetevents.utils.vector.Vector3f;
import me.frep.vulcan.spigot.Vulcan_D;
import io.github.repooper.packetevents.packetwrappers.play.in.blockplace.WrappedPacketInBlockPlace;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = '5', complexType = "Scaffold", description = "Invalid Block place.")
public class BadPackets5 extends AbstractCheck
{
    private static final String[] b;
    
    public BadPackets5(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x6E241BA2B323L;
        final long i = n ^ 0x5AE22BD6F3F3L;
        final long j = n ^ 0x5C9757579BD7L;
        final long k = n ^ 0x5FA0E74219CCL;
        final String vulcan_m = BadPacketsZ.Vulcan_m();
        if (vulcan_QF.Vulcan_x(new Object[] { l })) {
            final Optional vulcan_r = new WrappedPacketInBlockPlace(vulcan_QF.Vulcan_T(new Object[0])).Vulcan_r(new Object[] { k });
            final boolean vulcan_H = this.Vulcan_H(new Object[] { { Vulcan_D.CREATIVE }, j });
            Object value = null;
            Label_0192: {
                boolean b = false;
                Label_0175: {
                    try {
                        b = vulcan_H;
                        if (longValue < 0L || vulcan_m != null) {
                            break Label_0192;
                        }
                        if (!b) {
                            break Label_0175;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    return;
                    try {
                        final Optional optional = (Optional)(value = vulcan_r);
                        if (vulcan_m != null) {
                            break Label_0192;
                        }
                        optional.isPresent();
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (!b) {
                        return;
                    }
                    value = vulcan_r.get();
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            final Vector3f vector3f = (Vector3f)value;
            final float vulcan_Q = vector3f.Vulcan_Q(new Object[0]);
            final float vulcan_e = vector3f.Vulcan_e(new Object[0]);
            final float vulcan_W = vector3f.Vulcan_W(new Object[0]);
            Label_0409: {
                float n7 = 0.0f;
                Label_0398: {
                    float n6 = 0.0f;
                    Label_0377: {
                        Label_0366: {
                            float n5 = 0.0f;
                            Label_0345: {
                                Label_0334: {
                                    int n4 = 0;
                                    Label_0313: {
                                        Label_0302: {
                                            int n3 = 0;
                                            Label_0281: {
                                                String s = null;
                                                Label_0270: {
                                                    int n2;
                                                    try {
                                                        n2 = (n3 = (n4 = (int)(n5 = (n6 = (n7 = fcmpl(vulcan_Q, 1.0f))))));
                                                        final String s4;
                                                        final String s3;
                                                        final String s2;
                                                        s = (s2 = (s3 = (s4 = vulcan_m)));
                                                        if (longValue < 0L) {
                                                            break Label_0281;
                                                        }
                                                        if (s != null) {
                                                            break Label_0281;
                                                        }
                                                        if (n2 <= 0) {
                                                            break Label_0270;
                                                        }
                                                        break Label_0409;
                                                    }
                                                    catch (final RuntimeException ex4) {
                                                        throw a(ex4);
                                                    }
                                                    try {
                                                        if (n2 > 0) {
                                                            break Label_0409;
                                                        }
                                                        n4 = (n3 = (int)(n5 = (n6 = (n7 = fcmpl(vulcan_e, 1.0f)))));
                                                    }
                                                    catch (final RuntimeException ex5) {
                                                        throw a(ex5);
                                                    }
                                                }
                                                try {
                                                    final String s4;
                                                    final String s2;
                                                    final String s3 = s2 = (s4 = vulcan_m);
                                                    if (longValue <= 0L) {
                                                        break Label_0313;
                                                    }
                                                    if (s != null) {
                                                        break Label_0313;
                                                    }
                                                    if (n3 <= 0) {
                                                        break Label_0302;
                                                    }
                                                    break Label_0409;
                                                }
                                                catch (final RuntimeException ex6) {
                                                    throw a(ex6);
                                                }
                                            }
                                            try {
                                                if (n3 > 0) {
                                                    break Label_0409;
                                                }
                                                n5 = (n4 = (int)(n6 = (n7 = fcmpl(vulcan_W, 1.0f))));
                                            }
                                            catch (final RuntimeException ex7) {
                                                throw a(ex7);
                                            }
                                        }
                                        try {
                                            final String s4;
                                            final String s2;
                                            final String s3 = s2 = (s4 = vulcan_m);
                                            if (longValue <= 0L) {
                                                break Label_0345;
                                            }
                                            if (s2 != null) {
                                                break Label_0345;
                                            }
                                            if (n4 <= 0) {
                                                break Label_0334;
                                            }
                                            break Label_0409;
                                        }
                                        catch (final RuntimeException ex8) {
                                            throw a(ex8);
                                        }
                                    }
                                    try {
                                        if (n4 > 0) {
                                            break Label_0409;
                                        }
                                        n6 = (n5 = (n7 = fcmpg(vulcan_Q, 0.0f)));
                                    }
                                    catch (final RuntimeException ex9) {
                                        throw a(ex9);
                                    }
                                }
                                try {
                                    final String s3;
                                    final String s4 = s3 = vulcan_m;
                                    if (longValue < 0L) {
                                        break Label_0377;
                                    }
                                    if (s3 != null) {
                                        break Label_0377;
                                    }
                                    if (n5 >= 0) {
                                        break Label_0366;
                                    }
                                    break Label_0409;
                                }
                                catch (final RuntimeException ex10) {
                                    throw a(ex10);
                                }
                            }
                            try {
                                if (n5 < 0) {
                                    break Label_0409;
                                }
                                n7 = (n6 = fcmpg(vulcan_e, 0.0f));
                            }
                            catch (final RuntimeException ex11) {
                                throw a(ex11);
                            }
                        }
                        try {
                            if (longValue < 0L) {
                                break Label_0409;
                            }
                            final String s4 = vulcan_m;
                            if (s4 != null) {
                                break Label_0409;
                            }
                            if (n6 >= 0) {
                                break Label_0398;
                            }
                            break Label_0409;
                        }
                        catch (final RuntimeException ex12) {
                            throw a(ex12);
                        }
                    }
                    try {
                        if (n6 < 0) {
                            break Label_0409;
                        }
                        n7 = fcmpg(vulcan_W, 0.0f);
                    }
                    catch (final RuntimeException ex13) {
                        throw a(ex13);
                    }
                }
                try {
                    if (n7 < 0) {
                        this.Vulcan_s(new Object[] { BadPackets5.b[1] + vulcan_Q + BadPackets5.b[0] + vulcan_e + BadPackets5.b[2] + vulcan_W, i });
                    }
                }
                catch (final RuntimeException ex14) {
                    throw a(ex14);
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
        final int length = (s = "\u0013t@\u0002K0\u0003\u0013w@").length();
        int char1 = 3;
        int index = -1;
        Label_0021: {
            break Label_0021;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 123);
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
                                case 0 -> 72;
                                case 1 -> 118;
                                case 2 -> 6;
                                case 3 -> 18;
                                case 4 -> 29;
                                case 5 -> 99;
                                default -> 58;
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
