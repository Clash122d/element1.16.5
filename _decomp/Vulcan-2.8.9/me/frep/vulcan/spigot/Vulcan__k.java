// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.packetwrappers.play.out.explosion.WrappedPacketOutExplosion;
import io.github.repooper.packetevents.packetwrappers.play.out.gamestatechange.WrappedPacketOutGameStateChange;
import io.github.repooper.packetevents.packetwrappers.play.out.removeentityeffect.WrappedPacketOutRemoveEntityEffect;
import io.github.repooper.packetevents.packetwrappers.play.out.entityeffect.WrappedPacketOutEntityEffect;
import io.github.repooper.packetevents.packetwrappers.play.out.abilities.WrappedPacketOutAbilities;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.play.out.position.WrappedPacketOutPosition;
import io.github.repooper.packetevents.packetwrappers.play.out.entityvelocity.WrappedPacketOutEntityVelocity;
import io.github.repooper.packetevents.packetwrappers.play.out.entity.WrappedPacketOutEntity;

public class Vulcan__k
{
    private static final long a;
    
    public void Vulcan_W(final Vulcan_eR vulcan_eR, final WrappedPacketOutEntity wrappedPacketOutEntity) {
        vulcan_eR.Vulcan_R(new Object[0]).Vulcan_F(new Object[] { wrappedPacketOutEntity, Vulcan__k.a ^ 0x5DE65C34F480L ^ 0x7084C87F71C9L });
    }
    
    public void Vulcan_f(final Vulcan_eR vulcan_eR, final Vulcan_QF vulcan_QF) {
        final long n = Vulcan__k.a ^ 0x40801A8CE887L;
        final long l = n ^ 0x15FC9A4C160L;
        final long i = n ^ 0x2B01FF84E229L;
        final long j = n ^ 0x57C3FC4935A3L;
        final long k = n ^ 0x542A386D3100L;
        final long m = n ^ 0x4A440039C39CL;
        final long l2 = n ^ 0x77F0EBB26E19L;
        final long l3 = n ^ 0x15E377A05D41L;
        final long l4 = n ^ 0x34C4FE21D932L;
        final long l5 = n ^ 0x5B4ADF01DE5EL;
        final long l6 = n ^ 0x2846CF39D6FCL;
        final long l7 = n ^ 0x2F7D9455900FL;
        final long l8 = n ^ 0x732A72F5F447L;
        final long l9 = n ^ 0x2A7AB4479DACL;
        final long l10 = n ^ 0x34988D6559DCL;
        final long l11 = n ^ 0x42597214ECC8L;
        final long l12 = n ^ 0x1CE20543E604L;
        final long l13 = n ^ 0x1705BEF78EE5L;
        final long l14 = n ^ 0x362EC828305FL;
        final long l15 = n ^ 0x203EAB696DAL;
        final long l16 = n ^ 0x2165A146C948L;
        final boolean vulcan_L = Vulcan_s3.Vulcan_L();
        boolean b = false;
        Label_1107: {
            Label_1088: {
                Label_1023: {
                    Label_1004: {
                        Label_0884: {
                            Label_0865: {
                                Label_0745: {
                                    Label_0695: {
                                        int n5 = 0;
                                        Label_0680: {
                                            Label_0661: {
                                                Label_0574: {
                                                    Label_0555: {
                                                        Label_0395: {
                                                            Label_0376: {
                                                                try {
                                                                    final int vulcan_E;
                                                                    final int n7;
                                                                    final int n6;
                                                                    final int n4;
                                                                    final int n3;
                                                                    final int n2 = n3 = (n4 = (n5 = (n6 = (n7 = (vulcan_E = ((b = vulcan_QF.Vulcan_W(new Object[] { l10 })) ? 1 : 0))))));
                                                                    if (!vulcan_L) {
                                                                        break Label_0395;
                                                                    }
                                                                    if (n2 == 0) {
                                                                        break Label_0376;
                                                                    }
                                                                }
                                                                catch (final RuntimeException ex) {
                                                                    throw a(ex);
                                                                }
                                                                final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = new WrappedPacketOutEntityVelocity(vulcan_QF.Vulcan_T(new Object[0]));
                                                                Label_0254: {
                                                                    int n8;
                                                                    try {
                                                                        final int vulcan_E;
                                                                        final int n7;
                                                                        final int n6;
                                                                        final int n4;
                                                                        final int n3;
                                                                        n8 = (n3 = (n4 = (n5 = (n6 = (n7 = (vulcan_E = ((b = (wrappedPacketOutEntityVelocity.Vulcan_M(new Object[] { m }) != 0)) ? 1 : 0)))))));
                                                                        if (!vulcan_L) {
                                                                            break Label_0395;
                                                                        }
                                                                        final Vulcan_eR vulcan_eR2 = vulcan_eR;
                                                                        final int n9 = 0;
                                                                        final Object[] array = new Object[n9];
                                                                        final Player player = vulcan_eR2.Vulcan_h(array);
                                                                        final int n10 = player.getEntityId();
                                                                        if (n8 == n10) {
                                                                            break Label_0254;
                                                                        }
                                                                        break Label_0376;
                                                                    }
                                                                    catch (final RuntimeException ex2) {
                                                                        throw a(ex2);
                                                                    }
                                                                    try {
                                                                        final Vulcan_eR vulcan_eR2 = vulcan_eR;
                                                                        final int n9 = 0;
                                                                        final Object[] array = new Object[n9];
                                                                        final Player player = vulcan_eR2.Vulcan_h(array);
                                                                        final int n10 = player.getEntityId();
                                                                        if (n8 == n10) {
                                                                            vulcan_eR.Vulcan_U(new Object[0]).Vulcan_v(new Object[] { l16, wrappedPacketOutEntityVelocity.Vulcan_B(new Object[] { i }), wrappedPacketOutEntityVelocity.Vulcan_p(new Object[] { l8 }), wrappedPacketOutEntityVelocity.Vulcan_r(new Object[] { l12 }) });
                                                                        }
                                                                    }
                                                                    catch (final RuntimeException ex3) {
                                                                        throw a(ex3);
                                                                    }
                                                                }
                                                            }
                                                            int vulcan_E;
                                                            int n7;
                                                            int n6;
                                                            int n3;
                                                            int n4 = n3 = (n5 = (n6 = (n7 = (vulcan_E = ((b = vulcan_QF.Vulcan_o(new Object[] { l13 })) ? 1 : 0)))));
                                                            try {
                                                                if (!vulcan_L) {
                                                                    break Label_0574;
                                                                }
                                                                if (n3 == 0) {
                                                                    break Label_0555;
                                                                }
                                                            }
                                                            catch (final RuntimeException ex4) {
                                                                throw a(ex4);
                                                            }
                                                        }
                                                        vulcan_eR.Vulcan_F(new Object[0]).Vulcan_b(new Object[] { new WrappedPacketOutPosition(vulcan_QF.Vulcan_T(new Object[0])), l });
                                                        vulcan_eR.Vulcan_R(new Object[0]).Vulcan__(new Object[0]);
                                                        for (final AbstractCheck abstractCheck : vulcan_eR.Vulcan_x(new Object[0])) {
                                                            try {
                                                                abstractCheck.Vulcan_Z(new Object[] { l11, vulcan_QF });
                                                                if (!vulcan_L) {
                                                                    break Label_0661;
                                                                }
                                                                if (vulcan_L) {
                                                                    continue;
                                                                }
                                                            }
                                                            catch (final RuntimeException ex5) {
                                                                throw a(ex5);
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    int vulcan_E;
                                                    int n7;
                                                    int n6;
                                                    int n4;
                                                    n5 = (n4 = (n6 = (n7 = (vulcan_E = ((b = vulcan_QF.Vulcan_V(new Object[] { l4 })) ? 1 : 0)))));
                                                    try {
                                                        if (!vulcan_L) {
                                                            break Label_0680;
                                                        }
                                                        if (n4 == 0) {
                                                            break Label_0661;
                                                        }
                                                    }
                                                    catch (final RuntimeException ex6) {
                                                        throw a(ex6);
                                                    }
                                                }
                                                final WrappedPacketOutAbilities wrappedPacketOutAbilities = new WrappedPacketOutAbilities(vulcan_QF.Vulcan_T(new Object[0]));
                                                vulcan_eR.Vulcan_F(new Object[0]).Vulcan_Cx(new Object[] { wrappedPacketOutAbilities });
                                                vulcan_eR.Vulcan_p(new Object[0]).Vulcan_k(new Object[] { l9, wrappedPacketOutAbilities });
                                            }
                                            int vulcan_E;
                                            int n7;
                                            int n6 = n5 = (n7 = (vulcan_E = ((b = vulcan_QF.Vulcan_I(new Object[] { l5 })) ? 1 : 0)));
                                            try {
                                                if (!vulcan_L) {
                                                    break Label_0745;
                                                }
                                                if (n5 != 0) {
                                                    break Label_0695;
                                                }
                                                break Label_0695;
                                            }
                                            catch (final RuntimeException ex7) {
                                                throw a(ex7);
                                            }
                                        }
                                        try {
                                            if (n5 != 0) {
                                                vulcan_eR.Vulcan_F(new Object[0]).Vulcan_pd(new Object[] { 0 });
                                            }
                                        }
                                        catch (final RuntimeException ex8) {
                                            throw a(ex8);
                                        }
                                    }
                                    int vulcan_E;
                                    int n6;
                                    int n7 = n6 = (vulcan_E = ((b = vulcan_QF.Vulcan_K(new Object[] { l7 })) ? 1 : 0));
                                    try {
                                        if (!vulcan_L) {
                                            break Label_0884;
                                        }
                                        if (n6 == 0) {
                                            break Label_0865;
                                        }
                                    }
                                    catch (final RuntimeException ex9) {
                                        throw a(ex9);
                                    }
                                }
                                final WrappedPacketOutEntityEffect wrappedPacketOutEntityEffect = new WrappedPacketOutEntityEffect(vulcan_QF.Vulcan_T(new Object[0]));
                                Label_0825: {
                                    int n11;
                                    try {
                                        final int vulcan_E;
                                        final int n7;
                                        n11 = (n7 = (vulcan_E = ((b = (wrappedPacketOutEntityEffect.Vulcan_M(new Object[] { m }) != 0)) ? 1 : 0)));
                                        if (!vulcan_L) {
                                            break Label_0884;
                                        }
                                        final Vulcan_eR vulcan_eR3 = vulcan_eR;
                                        final int n12 = 0;
                                        final Object[] array2 = new Object[n12];
                                        final Player player2 = vulcan_eR3.Vulcan_h(array2);
                                        final int n13 = player2.getEntityId();
                                        if (n11 == n13) {
                                            break Label_0825;
                                        }
                                        break Label_0865;
                                    }
                                    catch (final RuntimeException ex10) {
                                        throw a(ex10);
                                    }
                                    try {
                                        final Vulcan_eR vulcan_eR3 = vulcan_eR;
                                        final int n12 = 0;
                                        final Object[] array2 = new Object[n12];
                                        final Player player2 = vulcan_eR3.Vulcan_h(array2);
                                        final int n13 = player2.getEntityId();
                                        if (n11 == n13) {
                                            vulcan_eR.Vulcan_F(new Object[0]).Vulcan_vt(new Object[] { wrappedPacketOutEntityEffect, j });
                                        }
                                    }
                                    catch (final RuntimeException ex11) {
                                        throw a(ex11);
                                    }
                                }
                            }
                            int n7;
                            int vulcan_E = n7 = ((b = vulcan_QF.Vulcan_w(new Object[] { l2 })) ? 1 : 0);
                            try {
                                if (!vulcan_L) {
                                    break Label_1023;
                                }
                                if (n7 == 0) {
                                    break Label_1004;
                                }
                            }
                            catch (final RuntimeException ex12) {
                                throw a(ex12);
                            }
                        }
                        final WrappedPacketOutRemoveEntityEffect wrappedPacketOutRemoveEntityEffect = new WrappedPacketOutRemoveEntityEffect(vulcan_QF.Vulcan_T(new Object[0]));
                        Label_0964: {
                            boolean b2;
                            try {
                                final int vulcan_E;
                                b2 = ((vulcan_E = ((b = (wrappedPacketOutRemoveEntityEffect.Vulcan_M(new Object[] { m }) != 0)) ? 1 : 0)) != 0);
                                if (!vulcan_L) {
                                    break Label_1023;
                                }
                                final Vulcan_eR vulcan_eR4 = vulcan_eR;
                                final int n14 = 0;
                                final Object[] array3 = new Object[n14];
                                final Player player3 = vulcan_eR4.Vulcan_h(array3);
                                final int n15 = player3.getEntityId();
                                if ((b2 ? 1 : 0) == n15) {
                                    break Label_0964;
                                }
                                break Label_1004;
                            }
                            catch (final RuntimeException ex13) {
                                throw a(ex13);
                            }
                            try {
                                final Vulcan_eR vulcan_eR4 = vulcan_eR;
                                final int n14 = 0;
                                final Object[] array3 = new Object[n14];
                                final Player player3 = vulcan_eR4.Vulcan_h(array3);
                                final int n15 = player3.getEntityId();
                                if ((b2 ? 1 : 0) == n15) {
                                    vulcan_eR.Vulcan_F(new Object[0]).Vulcan_me(new Object[] { l15, wrappedPacketOutRemoveEntityEffect });
                                }
                            }
                            catch (final RuntimeException ex14) {
                                throw a(ex14);
                            }
                        }
                    }
                    int vulcan_E;
                    b = ((vulcan_E = (vulcan_QF.Vulcan_E(new Object[] { l14 }) ? 1 : 0)) != 0);
                    try {
                        if (!vulcan_L) {
                            break Label_1107;
                        }
                        if (vulcan_E == 0) {
                            break Label_1088;
                        }
                    }
                    catch (final RuntimeException ex15) {
                        throw a(ex15);
                    }
                }
                vulcan_eR.Vulcan_F(new Object[0]).Vulcan_RL(new Object[] { new WrappedPacketOutGameStateChange(vulcan_QF.Vulcan_T(new Object[0])), l3 });
            }
            b = vulcan_QF.Vulcan_H(new Object[] { l6 });
        }
        if (b) {
            vulcan_eR.Vulcan_F(new Object[0]).Vulcan__(new Object[] { new WrappedPacketOutExplosion(vulcan_QF.Vulcan_T(new Object[0])), k });
        }
        boolean b4 = false;
        Label_1187: {
            Label_1178: {
                try {
                    if (AbstractCheck.Vulcan_U() != 0) {
                        return;
                    }
                    final boolean b3 = vulcan_L;
                    if (b3) {
                        break Label_1178;
                    }
                    break Label_1178;
                }
                catch (final RuntimeException ex16) {
                    throw a(ex16);
                }
                try {
                    final boolean b3 = vulcan_L;
                    if (b3) {
                        b4 = false;
                        break Label_1187;
                    }
                }
                catch (final RuntimeException ex17) {
                    throw a(ex17);
                }
            }
            b4 = true;
        }
        Vulcan_s3.Vulcan_n(b4);
    }
    
    static {
        a = Vulcan_a.a(8952683865140251059L, 3534123568665277747L, MethodHandles.lookup().lookupClass()).a(201925811843499L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
