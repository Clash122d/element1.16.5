// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_Qs;
import me.frep.vulcan.spigot.Vulcan_eS;
import org.bukkit.event.block.BlockPlaceEvent;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'J', complexType = "Acceleration [2]", experimental = false, description = "Invalid pitch change.")
public class ScaffoldJ extends AbstractCheck
{
    private static final String[] b;
    
    public ScaffoldJ(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long n2 = n ^ 0x7A23C8EB8EB5L;
        final int i = (int)(n2 >>> 32);
        final int j = (int)(n2 << 32 >>> 40);
        final int n3 = (int)(n2 << 56 >>> 56);
        final long l = n ^ 0x4362C2111EBL;
        final long k = n ^ 0x5AE22BD6F3F3L;
        final long n4 = n ^ 0x4A2941A80F6CL;
        final boolean vulcan_W = ScaffoldO.Vulcan_W();
        Object vulcan_y = null;
        Label_0116: {
            Vulcan_QF vulcan_QF2;
            try {
                vulcan_QF2 = (Vulcan_QF)(vulcan_y = vulcan_QF);
                if (vulcan_W) {
                    break Label_0116;
                }
                final long n5 = n4;
                final int n6 = 1;
                final Object[] array2 = new Object[n6];
                final Long n7 = n5;
                final int n8 = 0;
                array2[n8] = n7;
                final boolean b = vulcan_QF2.Vulcan_D(array2);
                if (b) {
                    break Label_0116;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final long n5 = n4;
                final int n6 = 1;
                final Object[] array2 = new Object[n6];
                final Long n7 = n5;
                final int n8 = 0;
                array2[n8] = n7;
                final boolean b = vulcan_QF2.Vulcan_D(array2);
                if (!b) {
                    return;
                }
                vulcan_y = vulcan_QF.Vulcan_T(new Object[0]).Vulcan_y(new Object[0]);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)vulcan_y;
        boolean cancelled = false;
        Label_0210: {
            Label_0165: {
                try {
                    cancelled = blockPlaceEvent.isCancelled();
                    if (vulcan_W) {
                        break Label_0210;
                    }
                    if (!cancelled) {
                        break Label_0165;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                return;
            }
            Vulcan_eS.Vulcan_S(new Object[] { i, j, blockPlaceEvent, (int)(byte)n3 });
        }
        if (cancelled) {
            final double vulcan_c = this.Vulcan_B.Vulcan_p(new Object[0]).Vulcan_c(new Object[0]);
            final float vulcan_T = this.Vulcan_B.Vulcan_j(new Object[0]).Vulcan_T(new Object[0]);
            float vulcan_Z = 0.0f;
            Label_0336: {
                Label_0335: {
                    Label_0332: {
                        Label_0316: {
                            float n10 = 0.0f;
                            boolean b2 = false;
                            Label_0304: {
                                int n9;
                                try {
                                    n9 = (int)(n10 = (vulcan_Z = (Vulcan_Qs.Vulcan_Z(new Object[] { l, vulcan_c }) ? 1 : 0)));
                                    b2 = vulcan_W;
                                    if (longValue <= 0L) {
                                        break Label_0316;
                                    }
                                    if (b2) {
                                        break Label_0316;
                                    }
                                    if (n9 != 0) {
                                        break Label_0304;
                                    }
                                    break Label_0335;
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                                try {
                                    if (n9 == 0) {
                                        break Label_0335;
                                    }
                                    vulcan_Z = (n10 = fcmpl(vulcan_T, 18.0f));
                                }
                                catch (final RuntimeException ex5) {
                                    throw a(ex5);
                                }
                            }
                            try {
                                if (b2) {
                                    break Label_0332;
                                }
                                if (n10 <= 0) {
                                    break Label_0335;
                                }
                            }
                            catch (final RuntimeException ex6) {
                                throw a(ex6);
                            }
                        }
                        vulcan_Z = 1;
                    }
                    break Label_0336;
                }
                vulcan_Z = 0;
            }
            final float n11 = vulcan_Z;
            try {
                if (longValue > 0L) {
                    if (n11 != 0) {
                        this.Vulcan_s(new Object[] { ScaffoldJ.b[0] + vulcan_c + ScaffoldJ.b[1] + vulcan_T, k });
                    }
                }
            }
            catch (final RuntimeException ex7) {
                throw a(ex7);
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "yy{\fMZzynq\u0006O\u0002\f8~}\u0005U^Xqn{\u0001\u001c").length();
        int char1 = 13;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 74);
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
                                case 0 -> 82;
                                case 1 -> 80;
                                case 2 -> 82;
                                case 3 -> 35;
                                case 4 -> 107;
                                case 5 -> 117;
                                default -> 66;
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
