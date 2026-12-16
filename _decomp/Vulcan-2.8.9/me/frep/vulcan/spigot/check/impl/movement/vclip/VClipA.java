// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.vclip;

import me.frep.vulcan.spigot.Vulcan_D;
import me.frep.vulcan.spigot.Vulcan__C;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "VClip", type = 'A', complexType = "Clip", description = "Large vertical movement.")
public class VClipA extends AbstractCheck
{
    private static int[] Vulcan_q;
    private static final String[] b;
    
    public VClipA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        final long i = n ^ 0x42951C5E3CD3L;
        final long j = n ^ 0x5C9757579BD7L;
        final int[] vulcan_O = Vulcan_O();
        int n5 = 0;
        Label_0220: {
            Label_0202: {
                int vulcan_T = 0;
                Label_0180: {
                    int[] array4 = null;
                    Label_0155: {
                        int n4 = 0;
                        Label_0134: {
                            int[] array2 = null;
                            Label_0119: {
                                int n3 = 0;
                                Label_0098: {
                                    Label_0083: {
                                        int n2;
                                        try {
                                            n2 = (n3 = (n4 = (vulcan_T = (n5 = (vulcan_QF.Vulcan_s(new Object[] { i }) ? 1 : 0)))));
                                            if (vulcan_O != null) {
                                                break Label_0098;
                                            }
                                            if (n2 != 0) {
                                                break Label_0083;
                                            }
                                            return;
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            if (n2 == 0) {
                                                return;
                                            }
                                            n4 = (n3 = (vulcan_T = (n5 = (this.Vulcan_i(new Object[0]) ? 1 : 0))));
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    try {
                                        final int[] array3;
                                        array2 = (array3 = vulcan_O);
                                        if (longValue < 0L) {
                                            break Label_0134;
                                        }
                                        if (array2 != null) {
                                            break Label_0134;
                                        }
                                        if (n3 == 0) {
                                            break Label_0119;
                                        }
                                        return;
                                    }
                                    catch (final RuntimeException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                try {
                                    if (n3 != 0) {
                                        return;
                                    }
                                    vulcan_T = (n4 = (n5 = (this.Vulcan_n(new Object[0]) ? 1 : 0)));
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                array4 = vulcan_O;
                                if (longValue <= 0L) {
                                    break Label_0180;
                                }
                                if (array2 != null) {
                                    break Label_0180;
                                }
                                if (n4 == 0) {
                                    break Label_0155;
                                }
                                return;
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (n4 != 0) {
                                return;
                            }
                            n5 = (vulcan_T = this.Vulcan_B.Vulcan_F(new Object[0]).Vulcan_T(new Object[0]));
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        if (array4 != null) {
                            break Label_0220;
                        }
                        final int n6 = 30;
                        if (vulcan_T < n6) {
                            return;
                        }
                        break Label_0202;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    final int n6 = 30;
                    if (vulcan_T < n6) {
                        return;
                    }
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            n5 = this.Vulcan_B.Vulcan_p(new Object[0]).Vulcan_q(new Object[0]);
        }
        final int n7 = n5;
        final double vulcan_F = this.Vulcan_B.Vulcan_p(new Object[0]).Vulcan_F(new Object[0]);
        int n9 = 0;
        Label_0260: {
            int n8;
            try {
                n8 = (n9 = n7);
                if (vulcan_O != null) {
                    break Label_0260;
                }
                final int n10 = 5;
                if (n8 < n10) {
                    break Label_0260;
                }
                return;
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
            try {
                final int n10 = 5;
                if (n8 >= n10) {
                    return;
                }
                n9 = n7;
            }
            catch (final RuntimeException ex10) {
                throw a(ex10);
            }
        }
        if (n9 > 0) {
            final double abs = Math.abs(vulcan_F - Vulcan__C.Vulcan_I.get(n7));
            int vulcan_u = 0;
            Label_0350: {
                Label_0349: {
                    Label_0338: {
                        int n11;
                        try {
                            n11 = (vulcan_u = this.Vulcan_B.Vulcan_F(new Object[0]).Vulcan_u(new Object[0]));
                            if (vulcan_O != null) {
                                break Label_0338;
                            }
                            final int n12 = 50;
                            if (n11 < n12) {
                                break Label_0338;
                            }
                            break Label_0349;
                        }
                        catch (final RuntimeException ex11) {
                            throw a(ex11);
                        }
                        try {
                            final int n12 = 50;
                            if (n11 >= n12) {
                                break Label_0349;
                            }
                            vulcan_u = 1;
                        }
                        catch (final RuntimeException ex12) {
                            throw a(ex12);
                        }
                    }
                    break Label_0350;
                }
                vulcan_u = 0;
            }
            final int n13 = vulcan_u;
            int vulcan_tR = 0;
            Label_0399: {
                Label_0398: {
                    Label_0387: {
                        int n14;
                        try {
                            n14 = (vulcan_tR = this.Vulcan_B.Vulcan_F(new Object[0]).Vulcan_tR(new Object[0]));
                            if (vulcan_O != null) {
                                break Label_0387;
                            }
                            final int n15 = 20;
                            if (n14 < n15) {
                                break Label_0387;
                            }
                            break Label_0398;
                        }
                        catch (final RuntimeException ex13) {
                            throw a(ex13);
                        }
                        try {
                            final int n15 = 20;
                            if (n14 >= n15) {
                                break Label_0398;
                            }
                            vulcan_tR = 1;
                        }
                        catch (final RuntimeException ex14) {
                            throw a(ex14);
                        }
                    }
                    break Label_0399;
                }
                vulcan_tR = 0;
            }
            final int n16 = vulcan_tR;
            final int vulcan_H = this.Vulcan_H(new Object[] { { Vulcan_D.VELOCITY, Vulcan_D.JOINED, Vulcan_D.TELEPORT, Vulcan_D.LIQUID, Vulcan_D.CLIMBABLE, Vulcan_D.GLIDING, Vulcan_D.RIPTIDE, Vulcan_D.COLLIDING_VERTICALLY, Vulcan_D.HOPPER, Vulcan_D.SLIME, Vulcan_D.SCAFFOLDING, Vulcan_D.BOAT, Vulcan_D.TRAPDOOR, Vulcan_D.STAIRS, Vulcan_D.SHULKER, Vulcan_D.FLIGHT, Vulcan_D.CREATIVE, Vulcan_D.SLAB, Vulcan_D.ILLEGAL_BLOCK, Vulcan_D.TELEPORT, Vulcan_D.FENCE, Vulcan_D.JUMP_BOOST, Vulcan_D.HONEY, Vulcan_D.FISHING_ROD, Vulcan_D.WEB, Vulcan_D.FULLY_STUCK, Vulcan_D.SHULKER_BOX, Vulcan_D.ELYTRA, Vulcan_D.VEHICLE, Vulcan_D.BED, Vulcan_D.BLOCK_PLACE, Vulcan_D.SLEEPING, Vulcan_D.CANCELLED_BREAK, Vulcan_D.ANVIL, Vulcan_D.PISTON, Vulcan_D.TURTLE_EGG, Vulcan_D.DOOR, Vulcan_D.DEATH, Vulcan_D.PARTIALLY_STUCK, Vulcan_D.WALL, Vulcan_D.PLACED_WEB, Vulcan_D.ENDER_PEARL, Vulcan_D.BUKKIT_VELOCITY, Vulcan_D.LEVITATION, Vulcan_D.BUBBLE_COLUMN, Vulcan_D.FROZEN, Vulcan_D.BLOCK_BREAK, Vulcan_D.SWEET_BERRIES, Vulcan_D.EMPTIED_BUCKET, Vulcan_D.SERVER_POSITION_FAST, Vulcan_D.FARMLAND, Vulcan_D.LENIENT_SCAFFOLDING, Vulcan_D.ATTACK_DAMAGE, Vulcan_D.SEAGRASS, Vulcan_D.DRIPSTONE, Vulcan_D.WATERLOGGED, Vulcan_D.CHEST, Vulcan_D.SOUL_SAND, Vulcan_D.GLITCHED_BLOCKS_ABOVE, Vulcan_D.POWDER_SNOW }, j }) ? 1 : 0;
            Label_0960: {
                double n20 = 0.0;
                Label_0947: {
                    double n19 = 0.0;
                    Label_0926: {
                        Label_0915: {
                            int n18 = 0;
                            Label_0894: {
                                Label_0871: {
                                    int n17;
                                    int[] array5;
                                    try {
                                        n17 = (n18 = (int)(n19 = (n20 = n13)));
                                        final int[] array7;
                                        final int[] array6;
                                        array5 = (array6 = (array7 = vulcan_O));
                                        if (longValue <= 0L) {
                                            break Label_0871;
                                        }
                                        if (array5 != null) {
                                            break Label_0871;
                                        }
                                        if (n17 != 0) {
                                            return;
                                        }
                                    }
                                    catch (final RuntimeException ex15) {
                                        throw a(ex15);
                                    }
                                    final int n21;
                                    n18 = (n21 = (int)(n19 = (n20 = n16)));
                                    try {
                                        final int[] array6;
                                        final int[] array7 = array6 = vulcan_O;
                                        if (longValue < 0L) {
                                            break Label_0894;
                                        }
                                        if (array5 != null) {
                                            break Label_0894;
                                        }
                                        if (n17 != 0) {
                                            return;
                                        }
                                    }
                                    catch (final RuntimeException ex16) {
                                        throw a(ex16);
                                    }
                                }
                                n19 = (n18 = (int)(n20 = vulcan_H));
                                try {
                                    final int[] array6;
                                    final int[] array7 = array6 = vulcan_O;
                                    if (longValue <= 0L) {
                                        break Label_0926;
                                    }
                                    if (array6 != null) {
                                        break Label_0926;
                                    }
                                    if (n18 == 0) {
                                        break Label_0915;
                                    }
                                    return;
                                }
                                catch (final RuntimeException ex17) {
                                    throw a(ex17);
                                }
                            }
                            try {
                                if (n18 != 0) {
                                    return;
                                }
                                n20 = (n19 = dcmpg(vulcan_F, 0.0));
                            }
                            catch (final RuntimeException ex18) {
                                throw a(ex18);
                            }
                        }
                        try {
                            if (longValue <= 0L) {
                                break Label_0960;
                            }
                            final int[] array7 = vulcan_O;
                            if (array7 != null) {
                                break Label_0960;
                            }
                            if (n19 < 0) {
                                break Label_0947;
                            }
                            return;
                        }
                        catch (final RuntimeException ex19) {
                            throw a(ex19);
                        }
                    }
                    try {
                        if (n19 >= 0) {
                            return;
                        }
                        n20 = dcmpl(abs, 0.75);
                    }
                    catch (final RuntimeException ex20) {
                        throw a(ex20);
                    }
                }
                try {
                    if (n20 > 0) {
                        this.Vulcan_s(new Object[] { VClipA.b[0] + vulcan_F + VClipA.b[1] + n7, l });
                    }
                }
                catch (final RuntimeException ex21) {
                    throw a(ex21);
                }
            }
        }
    }
    
    public static void Vulcan_n(final int[] vulcan_q) {
        VClipA.Vulcan_q = vulcan_q;
    }
    
    public static int[] Vulcan_O() {
        return VClipA.Vulcan_q;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final int[] array = null;
        final String s;
        final int length = (s = "{\u001f-\u000f7bc\u0007?\u000e(\u0018=Hc").length();
        int char1 = 7;
        Vulcan_n(array);
        int index = -1;
        Label_0027: {
            break Label_0027;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 68);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0195: {
                        if (length2 > 1) {
                            break Label_0195;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 91;
                                case 1 -> 62;
                                case 2 -> 5;
                                case 3 -> 63;
                                case 4 -> 18;
                                case 5 -> 127;
                                default -> 26;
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
