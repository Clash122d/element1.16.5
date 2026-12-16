// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.impl.PlayerEjectEvent;
import io.github.repooper.packetevents.utils.player.ClientVersion;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.event.impl.PostPlayerInjectEvent;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.play.out.entity.WrappedPacketOutEntity;
import io.github.repooper.packetevents.packetwrappers.play.out.entityvelocity.WrappedPacketOutEntityVelocity;
import io.github.repooper.packetevents.event.impl.PacketPlaySendEvent;
import io.github.repooper.packetevents.event.impl.PacketPlayReceiveEvent;
import io.github.repooper.packetevents.event.priority.PacketEventPriority;
import io.github.repooper.packetevents.event.PacketListenerAbstract;

public class Vulcan_sa extends PacketListenerAbstract
{
    private static final long b;
    
    public Vulcan_sa(final PacketEventPriority packetEventPriority) {
        final long n = Vulcan_sa.b ^ 0x68FBEF45B0CDL;
        final long l = n ^ 0x6376DD131ADL;
        final long i = n ^ 0x6AA1B9EC2D59L;
        final long n2 = n ^ 0x3510DF0930A2L;
        final int j = (int)(n2 >>> 32);
        final int n3 = (int)(n2 << 32 >>> 48);
        final int n4 = (int)(n2 << 48 >>> 48);
        super(packetEventPriority);
        this.Vulcan_x(new Object[] { l });
        this.Vulcan_e(new Object[] { j, (int)(short)n3, { -93, -96, -94, -95, -100, -71, -88, -103, -68, -69, -105, -104, -86, -87, -98, -85, -78, -110, -92, -70, -75, -107, 28 }, (int)(char)n4 });
        this.Vulcan_X(new Object[] { i, { -13, -48, -23, -25, -26, 3, -17, -3, -36, 23, -10, 29, -38, 22 } });
    }
    
    @Override
    public void Vulcan_t(final PacketPlayReceiveEvent packetPlayReceiveEvent) {
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { packetPlayReceiveEvent.Vulcan_K(new Object[0]) });
        try {
            if (vulcan_x == null) {
                return;
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        Vulcan_ez.INSTANCE.Vulcan_p().execute(Vulcan_sa::lambda$onPacketPlayReceive$0);
        Vulcan_ez.INSTANCE.Vulcan_a(Vulcan_ez.INSTANCE.Vulcan_j() + 1);
    }
    
    @Override
    public void Vulcan_D(final PacketPlaySendEvent packetPlaySendEvent) {
        final long l = Vulcan_sa.b ^ 0x7915CB908EC3L ^ 0x15D3C24D3F12L;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { packetPlaySendEvent.Vulcan_K(new Object[0]) });
        try {
            if (vulcan_x == null) {
                return;
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        if (packetPlaySendEvent.Vulcan_p(new Object[0]) == 3) {
            final WrappedPacketOutEntityVelocity wrappedPacketOutEntityVelocity = new WrappedPacketOutEntityVelocity(packetPlaySendEvent.Vulcan_K(new Object[0]));
            try {
                if (wrappedPacketOutEntityVelocity.Vulcan_M(new Object[] { l }) == vulcan_x.Vulcan_h(new Object[0]).getEntityId()) {
                    Vulcan_ez.INSTANCE.Vulcan_p().execute(Vulcan_sa::lambda$onPacketPlaySend$1);
                    Vulcan_ez.INSTANCE.Vulcan_C(Vulcan_ez.INSTANCE.Vulcan_B() + 1);
                }
            }
            catch (final RuntimeException ex2) {
                throw b(ex2);
            }
        }
        else {
            Label_0328: {
                try {
                    if (packetPlaySendEvent.Vulcan_p(new Object[0]) != -26) {
                        if (packetPlaySendEvent.Vulcan_p(new Object[0]) != -25) {
                            break Label_0328;
                        }
                    }
                }
                catch (final RuntimeException ex3) {
                    throw b(ex3);
                }
                final WrappedPacketOutEntity wrappedPacketOutEntity = new WrappedPacketOutEntity(packetPlaySendEvent.Vulcan_K(new Object[0]));
                Label_0284: {
                    try {
                        if (vulcan_x.Vulcan_R(new Object[0]).Vulcan_d(new Object[0]) == null) {
                            return;
                        }
                        final Vulcan_eR vulcan_eR = vulcan_x;
                        final int n = 0;
                        final Object[] array = new Object[n];
                        final Vulcan_QG vulcan_QG = vulcan_eR.Vulcan_R(array);
                        final int n2 = 0;
                        final Object[] array2 = new Object[n2];
                        final Entity entity = vulcan_QG.Vulcan_d(array2);
                        final int n3 = entity.getEntityId();
                        final WrappedPacketOutEntity wrappedPacketOutEntity2 = wrappedPacketOutEntity;
                        final long n4 = l;
                        final int n5 = 1;
                        final Object[] array3 = new Object[n5];
                        final Long n6 = n4;
                        final int n7 = 0;
                        array3[n7] = n6;
                        final int n8 = wrappedPacketOutEntity2.Vulcan_M(array3);
                        if (n3 == n8) {
                            break Label_0284;
                        }
                        return;
                    }
                    catch (final RuntimeException ex4) {
                        throw b(ex4);
                    }
                    try {
                        final Vulcan_eR vulcan_eR = vulcan_x;
                        final int n = 0;
                        final Object[] array = new Object[n];
                        final Vulcan_QG vulcan_QG = vulcan_eR.Vulcan_R(array);
                        final int n2 = 0;
                        final Object[] array2 = new Object[n2];
                        final Entity entity = vulcan_QG.Vulcan_d(array2);
                        final int n3 = entity.getEntityId();
                        final WrappedPacketOutEntity wrappedPacketOutEntity2 = wrappedPacketOutEntity;
                        final long n4 = l;
                        final int n5 = 1;
                        final Object[] array3 = new Object[n5];
                        final Long n6 = n4;
                        final int n7 = 0;
                        array3[n7] = n6;
                        final int n8 = wrappedPacketOutEntity2.Vulcan_M(array3);
                        if (n3 == n8) {
                            Vulcan_ez.INSTANCE.Vulcan_p().execute(Vulcan_sa::lambda$onPacketPlaySend$2);
                            Vulcan_ez.INSTANCE.Vulcan_C(Vulcan_ez.INSTANCE.Vulcan_B() + 1);
                        }
                    }
                    catch (final RuntimeException ex5) {
                        throw b(ex5);
                    }
                }
                return;
            }
            Vulcan_ez.INSTANCE.Vulcan_p().execute(Vulcan_sa::lambda$onPacketPlaySend$3);
            Vulcan_ez.INSTANCE.Vulcan_C(Vulcan_ez.INSTANCE.Vulcan_B() + 1);
        }
    }
    
    @Override
    public void Vulcan_c(final PostPlayerInjectEvent postPlayerInjectEvent) {
        final long n = Vulcan_sa.b ^ 0x54FD28BAE7D0L;
        final long l = n ^ 0x1948D360783EL;
        final long i = n ^ 0xF55A0DFB081L;
        final long j = n ^ 0x1FE2CDFA58FBL;
        final long k = n ^ 0x68A016D1EA25L;
        final Player vulcan_K = postPlayerInjectEvent.Vulcan_K(new Object[0]);
        boolean b2 = false;
        Label_0088: {
            Label_0079: {
                try {
                    if (vulcan_K.hasMetadata("NPC")) {
                        break Label_0079;
                    }
                    final Player player = vulcan_K;
                    final String s = "npc";
                    final boolean b = player.hasMetadata(s);
                    if (b) {
                        break Label_0079;
                    }
                    break Label_0079;
                }
                catch (final RuntimeException ex) {
                    throw b(ex);
                }
                try {
                    final Player player = vulcan_K;
                    final String s = "npc";
                    final boolean b = player.hasMetadata(s);
                    if (b) {
                        b2 = true;
                        break Label_0088;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw b(ex2);
                }
            }
            b2 = false;
        }
        final boolean b3 = b2;
        try {
            if (!b3) {
                Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_w(new Object[] { vulcan_K, i });
            }
        }
        catch (final RuntimeException ex3) {
            throw b(ex3);
        }
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { vulcan_K });
        try {
            if (vulcan_x == null) {
                return;
            }
        }
        catch (final RuntimeException ex4) {
            throw b(ex4);
        }
        final ClientVersion vulcan_w = postPlayerInjectEvent.Vulcan_w(new Object[] { j });
        Label_0227: {
            try {
                vulcan_x.Vulcan_g(new Object[] { vulcan_w });
                if (!vulcan_K.hasPermission("vulcan.alerts")) {
                    break Label_0227;
                }
                final boolean b4 = Vulcan__j.Vulcan_qy;
                if (b4) {
                    break Label_0227;
                }
                break Label_0227;
            }
            catch (final RuntimeException ex5) {
                throw b(ex5);
            }
            try {
                final boolean b4 = Vulcan__j.Vulcan_qy;
                if (b4) {
                    Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_Q(new Object[] { vulcan_K, k });
                }
            }
            catch (final RuntimeException ex6) {
                throw b(ex6);
            }
        }
        vulcan_x.Vulcan_p(new Object[0]).Vulcan_nB(new Object[0]);
        vulcan_x.Vulcan_F(new Object[0]).Vulcan_g(new Object[] { l });
    }
    
    @Override
    public void Vulcan_a(final PlayerEjectEvent playerEjectEvent) {
        Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_U(new Object[] { Vulcan_sa.b ^ 0x93C0369C69AL ^ 0x3C2913A742CBL, playerEjectEvent.Vulcan_K(new Object[0]) });
    }
    
    private static void lambda$onPacketPlaySend$3(final Vulcan_eR vulcan_eR, final PacketPlaySendEvent packetPlaySendEvent) {
        Vulcan_ez.INSTANCE.Vulcan_V().Vulcan_f(vulcan_eR, new Vulcan_QF(Vulcan_O.SEND, packetPlaySendEvent.Vulcan_K(new Object[0]), packetPlaySendEvent.Vulcan_p(new Object[0])));
    }
    
    private static void lambda$onPacketPlaySend$2(final Vulcan_eR vulcan_eR, final WrappedPacketOutEntity wrappedPacketOutEntity) {
        Vulcan_ez.INSTANCE.Vulcan_V().Vulcan_W(vulcan_eR, wrappedPacketOutEntity);
    }
    
    private static void lambda$onPacketPlaySend$1(final Vulcan_eR vulcan_eR, final PacketPlaySendEvent packetPlaySendEvent) {
        Vulcan_ez.INSTANCE.Vulcan_V().Vulcan_f(vulcan_eR, new Vulcan_QF(Vulcan_O.SEND, packetPlaySendEvent.Vulcan_K(new Object[0]), packetPlaySendEvent.Vulcan_p(new Object[0])));
    }
    
    private static void lambda$onPacketPlayReceive$0(final Vulcan_eR vulcan_eR, final PacketPlayReceiveEvent packetPlayReceiveEvent) {
        Vulcan_ez.INSTANCE.Vulcan_C().Vulcan_Z(new Object[] { vulcan_eR, new Vulcan_QF(Vulcan_O.RECEIVE, packetPlayReceiveEvent.Vulcan_K(new Object[0]), packetPlayReceiveEvent.Vulcan_p(new Object[0])), Vulcan_sa.b ^ 0x499B5010D1D4L ^ 0x5275050F4FE6L });
    }
    
    static {
        b = Vulcan_a.a(8695926401460252946L, -7274912149066310908L, MethodHandles.lookup().lookupClass()).a(16360616682040L);
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
