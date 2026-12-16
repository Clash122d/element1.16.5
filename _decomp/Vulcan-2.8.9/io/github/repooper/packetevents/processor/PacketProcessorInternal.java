// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.processor;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_Qh;
import io.github.repooper.packetevents.utils.reflection.ClassUtil;
import io.github.repooper.packetevents.utils.player.ClientVersion;
import io.github.repooper.packetevents.packetwrappers.handshaking.setprotocol.WrappedPacketHandshakingInSetProtocol;
import java.util.UUID;
import io.github.repooper.packetevents.event.impl.PostPacketPlaySendEvent;
import io.github.repooper.packetevents.event.impl.PostPacketPlayReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketPlaySendEvent;
import io.github.repooper.packetevents.event.impl.PacketConfigSendEvent;
import io.github.repooper.packetevents.packetwrappers.login.out.success.WrappedPacketLoginOutSuccess;
import io.github.repooper.packetevents.event.impl.PacketLoginSendEvent;
import io.github.repooper.packetevents.event.impl.PacketStatusSendEvent;
import io.github.repooper.packetevents.packettype.PacketState;
import io.github.repooper.packetevents.event.impl.PacketPlayReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketConfigReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketLoginReceiveEvent;
import io.github.repooper.packetevents.event.impl.PacketHandshakeReceiveEvent;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.event.impl.PacketStatusReceiveEvent;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class PacketProcessorInternal
{
    private static AbstractCheck[] Vulcan_I;
    private static final long a;
    
    public PacketProcessorInternal$PacketData Vulcan_s(final Object[] array) {
        final Player player = (Player)array[0];
        final Object o = array[1];
        Object o2 = array[2];
        final long n2;
        final long n = n2 = (PacketProcessorInternal.a ^ (long)array[3]);
        final long l = n2 ^ 0x583EE833D468L;
        final long i = n2 ^ 0x4366C0E04831L;
        final long j = n2 ^ 0x2D9B01A3D825L;
        final long k = n2 ^ 0x6469A5F5789EL;
        final AbstractCheck[] vulcan_W = Vulcan_W();
        final PacketProcessorInternal$PacketData packetProcessorInternal$PacketData = new PacketProcessorInternal$PacketData(this);
        packetProcessorInternal$PacketData.packet = o2;
        final PacketState vulcan_i = this.Vulcan_i(new Object[] { player, k, o2 });
        final AbstractCheck[] array2 = vulcan_W;
        try {
            if (vulcan_i == null) {
                return packetProcessorInternal$PacketData;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        switch (PacketProcessorInternal$1.$SwitchMap$io$github$retrooper$packetevents$packettype$PacketState[vulcan_i.ordinal()]) {
            case 1: {
                final PacketStatusReceiveEvent packetStatusReceiveEvent = new PacketStatusReceiveEvent(o, new NMSPacket(o2));
                PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, packetStatusReceiveEvent });
                final PacketStatusReceiveEvent packetStatusReceiveEvent2 = packetStatusReceiveEvent;
                final Object[] array3 = new Object[0];
                while (true) {
                    if (n >= 0L) {
                        o2 = packetStatusReceiveEvent2.Vulcan_K(array3).Vulcan_y(new Object[0]);
                        try {
                            this.Vulcan_d(new Object[] { packetStatusReceiveEvent });
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array4 = new Object[0];
                            if (!packetStatusReceiveEvent2.Vulcan_D(array3)) {
                                break;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                        o2 = null;
                        break;
                    }
                    continue;
                }
            }
            case 2: {
                final PacketHandshakeReceiveEvent packetHandshakeReceiveEvent = new PacketHandshakeReceiveEvent(o, new NMSPacket(o2));
                PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, packetHandshakeReceiveEvent });
                final PacketHandshakeReceiveEvent packetHandshakeReceiveEvent2 = packetHandshakeReceiveEvent;
                final Object[] array5 = new Object[0];
                while (true) {
                    if (n > 0L) {
                        o2 = packetHandshakeReceiveEvent2.Vulcan_K(array5).Vulcan_y(new Object[0]);
                        try {
                            this.Vulcan_P(new Object[] { i, packetHandshakeReceiveEvent });
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array6 = new Object[0];
                            if (!packetHandshakeReceiveEvent2.Vulcan_D(array5)) {
                                break;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                        o2 = null;
                        break;
                    }
                    continue;
                }
            }
            case 3: {
                final PacketLoginReceiveEvent packetLoginReceiveEvent = new PacketLoginReceiveEvent(o, new NMSPacket(o2));
                PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, packetLoginReceiveEvent });
                final PacketLoginReceiveEvent packetLoginReceiveEvent2 = packetLoginReceiveEvent;
                final Object[] array7 = new Object[0];
                while (true) {
                    if (n >= 0L) {
                        o2 = packetLoginReceiveEvent2.Vulcan_K(array7).Vulcan_y(new Object[0]);
                        try {
                            this.Vulcan_Y(new Object[] { packetLoginReceiveEvent });
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array8 = new Object[0];
                            if (!packetLoginReceiveEvent2.Vulcan_D(array7)) {
                                break;
                            }
                        }
                        catch (final RuntimeException ex4) {
                            throw a(ex4);
                        }
                        o2 = null;
                        break;
                    }
                    continue;
                }
            }
            case 4: {
                final PacketConfigReceiveEvent packetConfigReceiveEvent = new PacketConfigReceiveEvent(o, new NMSPacket(o2));
                PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, packetConfigReceiveEvent });
                final PacketConfigReceiveEvent packetConfigReceiveEvent2 = packetConfigReceiveEvent;
                final Object[] array9 = new Object[0];
                while (true) {
                    if (n > 0L) {
                        o2 = packetConfigReceiveEvent2.Vulcan_K(array9).Vulcan_y(new Object[0]);
                        try {
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array10 = new Object[0];
                            if (!packetConfigReceiveEvent2.Vulcan_D(array9)) {
                                break;
                            }
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                        o2 = null;
                        break;
                    }
                    continue;
                }
            }
            case 5: {
                final PacketPlayReceiveEvent packetPlayReceiveEvent = new PacketPlayReceiveEvent(player, o, new NMSPacket(o2));
                PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, packetPlayReceiveEvent });
                final PacketPlayReceiveEvent packetPlayReceiveEvent2 = packetPlayReceiveEvent;
                final Object[] array11 = new Object[0];
                while (true) {
                    if (n >= 0L) {
                        o2 = packetPlayReceiveEvent2.Vulcan_K(array11).Vulcan_y(new Object[0]);
                        try {
                            this.Vulcan_l(new Object[] { packetPlayReceiveEvent, j });
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array12 = new Object[0];
                            if (!packetPlayReceiveEvent2.Vulcan_D(array11)) {
                                break;
                            }
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                        o2 = null;
                        break;
                    }
                    continue;
                }
            }
        }
        packetProcessorInternal$PacketData.packet = o2;
        return packetProcessorInternal$PacketData;
    }
    
    public PacketProcessorInternal$PacketData Vulcan_F(final Object[] array) {
        final Player player = (Player)array[0];
        final Object o = array[1];
        Object o2 = array[2];
        final long n2;
        final long n = n2 = (PacketProcessorInternal.a ^ (long)array[3]);
        final long n3 = n2 ^ 0x7DFAA7111950L;
        final long l = n2 ^ 0x77C8C1D818ACL;
        final long i = n2 ^ 0x77C8C1D818ACL;
        final long j = n2 ^ 0x41ADEAD7B5A6L;
        final long n4 = n2 ^ 0x6D5B3A882894L;
        final long k = n4 >>> 16;
        final int n5 = (int)(n4 << 48 >>> 48);
        final long m = n2 ^ 0x77C8C1D818ACL;
        final long l2 = n2 ^ 0x77C8C1D818ACL;
        final PacketProcessorInternal$PacketData packetProcessorInternal$PacketData = new PacketProcessorInternal$PacketData(this);
        final AbstractCheck[] vulcan_W = Vulcan_W();
        packetProcessorInternal$PacketData.packet = o2;
        final AbstractCheck[] array2 = vulcan_W;
        final PacketState vulcan_i = this.Vulcan_i(new Object[] { player, j, o2 });
        try {
            if (vulcan_i == null) {
                return packetProcessorInternal$PacketData;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        switch (PacketProcessorInternal$1.$SwitchMap$io$github$retrooper$packetevents$packettype$PacketState[vulcan_i.ordinal()]) {
            case 1: {
                final PacketStatusSendEvent packetStatusSendEvent = new PacketStatusSendEvent(o, new NMSPacket(o2));
                boolean b2 = false;
                Label_0390: {
                    Label_0309: {
                        boolean b;
                        try {
                            PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { n3, packetStatusSendEvent });
                            b = (b2 = packetStatusSendEvent.Vulcan_F(new Object[] { l2 }));
                            if (array2 == null) {
                                break Label_0390;
                            }
                            if (b) {
                                break Label_0309;
                            }
                            break Label_0309;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                        try {
                            if (b) {
                                packetProcessorInternal$PacketData.postAction = packetStatusSendEvent.Vulcan_J(new Object[0]);
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    final PacketStatusSendEvent packetStatusSendEvent2 = packetStatusSendEvent;
                    final Object[] array3 = new Object[0];
                    Label_0380: {
                        if (n <= 0L) {
                            break Label_0380;
                        }
                        o2 = packetStatusSendEvent2.Vulcan_K(array3).Vulcan_y(new Object[0]);
                        try {
                            this.Vulcan_o(new Object[] { packetStatusSendEvent });
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array4 = new Object[0];
                            b2 = packetStatusSendEvent2.Vulcan_D(array3);
                        }
                        catch (final RuntimeException ex4) {
                            throw a(ex4);
                        }
                    }
                }
                if (b2) {
                    o2 = null;
                    break;
                }
                break;
            }
            case 3: {
                final PacketLoginSendEvent packetLoginSendEvent = new PacketLoginSendEvent(o, new NMSPacket(o2));
                boolean b4 = false;
                Label_0678: {
                    Label_0597: {
                        byte vulcan_F = 0;
                        Label_0582: {
                            AbstractCheck[] array5 = null;
                            Label_0528: {
                                try {
                                    final byte b3 = vulcan_F = (byte)((b4 = (packetLoginSendEvent.Vulcan_p(new Object[0]) != 0)) ? 1 : 0);
                                    array5 = array2;
                                    if (n < 0L) {
                                        break Label_0582;
                                    }
                                    if (array5 == null) {
                                        break Label_0582;
                                    }
                                    if (b3 != -116) {
                                        break Label_0528;
                                    }
                                }
                                catch (final RuntimeException ex5) {
                                    throw a(ex5);
                                }
                                PacketEvents.Vulcan_g().Vulcan_R().channels.put(new WrappedPacketLoginOutSuccess(packetLoginSendEvent.Vulcan_K(new Object[0])).Vulcan_S(new Object[] { k, (int)(short)n5 }).Vulcan_s(new Object[0]), o);
                            }
                            PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { n3, packetLoginSendEvent });
                            b4 = ((vulcan_F = (byte)(packetLoginSendEvent.Vulcan_F(new Object[] { l }) ? 1 : 0)) != 0);
                            try {
                                if (array5 == null) {
                                    break Label_0678;
                                }
                                if (vulcan_F != 0) {
                                    break Label_0597;
                                }
                                break Label_0597;
                            }
                            catch (final RuntimeException ex6) {
                                throw a(ex6);
                            }
                        }
                        try {
                            if (vulcan_F != 0) {
                                packetProcessorInternal$PacketData.postAction = packetLoginSendEvent.Vulcan_J(new Object[0]);
                            }
                        }
                        catch (final RuntimeException ex7) {
                            throw a(ex7);
                        }
                    }
                    final PacketLoginSendEvent packetLoginSendEvent2 = packetLoginSendEvent;
                    final Object[] array6 = new Object[0];
                    Label_0668: {
                        if (n <= 0L) {
                            break Label_0668;
                        }
                        o2 = packetLoginSendEvent2.Vulcan_K(array6).Vulcan_y(new Object[0]);
                        try {
                            this.Vulcan_h(new Object[] { packetLoginSendEvent });
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array7 = new Object[0];
                            b4 = packetLoginSendEvent2.Vulcan_D(array6);
                        }
                        catch (final RuntimeException ex8) {
                            throw a(ex8);
                        }
                    }
                }
                if (b4) {
                    o2 = null;
                    break;
                }
                break;
            }
            case 4: {
                final PacketConfigSendEvent packetConfigSendEvent = new PacketConfigSendEvent(o, new NMSPacket(o2));
                boolean b6 = false;
                Label_0842: {
                    Label_0776: {
                        boolean b5;
                        try {
                            PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { n3, packetConfigSendEvent });
                            b5 = (b6 = packetConfigSendEvent.Vulcan_F(new Object[] { i }));
                            if (array2 == null) {
                                break Label_0842;
                            }
                            if (b5) {
                                break Label_0776;
                            }
                            break Label_0776;
                        }
                        catch (final RuntimeException ex9) {
                            throw a(ex9);
                        }
                        try {
                            if (b5) {
                                packetProcessorInternal$PacketData.postAction = packetConfigSendEvent.Vulcan_J(new Object[0]);
                            }
                        }
                        catch (final RuntimeException ex10) {
                            throw a(ex10);
                        }
                    }
                    final PacketConfigSendEvent packetConfigSendEvent2 = packetConfigSendEvent;
                    final Object[] array8 = new Object[0];
                    Label_0832: {
                        if (n < 0L) {
                            break Label_0832;
                        }
                        o2 = packetConfigSendEvent2.Vulcan_K(array8).Vulcan_y(new Object[0]);
                        try {
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array9 = new Object[0];
                            b6 = packetConfigSendEvent2.Vulcan_D(array8);
                        }
                        catch (final RuntimeException ex11) {
                            throw a(ex11);
                        }
                    }
                }
                if (b6) {
                    o2 = null;
                    break;
                }
                break;
            }
            case 5: {
                final PacketPlaySendEvent packetPlaySendEvent = new PacketPlaySendEvent(player, o, new NMSPacket(o2));
                boolean b8 = false;
                Label_1023: {
                    Label_0942: {
                        boolean b7;
                        try {
                            PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { n3, packetPlaySendEvent });
                            b7 = (b8 = packetPlaySendEvent.Vulcan_F(new Object[] { m }));
                            if (array2 == null) {
                                break Label_1023;
                            }
                            if (b7) {
                                break Label_0942;
                            }
                            break Label_0942;
                        }
                        catch (final RuntimeException ex12) {
                            throw a(ex12);
                        }
                        try {
                            if (b7) {
                                packetProcessorInternal$PacketData.postAction = packetPlaySendEvent.Vulcan_J(new Object[0]);
                            }
                        }
                        catch (final RuntimeException ex13) {
                            throw a(ex13);
                        }
                    }
                    final PacketPlaySendEvent packetPlaySendEvent2 = packetPlaySendEvent;
                    final Object[] array10 = new Object[0];
                    Label_1013: {
                        if (n <= 0L) {
                            break Label_1013;
                        }
                        o2 = packetPlaySendEvent2.Vulcan_K(array10).Vulcan_y(new Object[0]);
                        try {
                            this.Vulcan_S(new Object[] { packetPlaySendEvent });
                            if (array2 == null) {
                                return packetProcessorInternal$PacketData;
                            }
                            final Object[] array11 = new Object[0];
                            b8 = packetPlaySendEvent2.Vulcan_D(array10);
                        }
                        catch (final RuntimeException ex14) {
                            throw a(ex14);
                        }
                    }
                }
                if (b8) {
                    o2 = null;
                    break;
                }
                break;
            }
        }
        packetProcessorInternal$PacketData.packet = o2;
        return packetProcessorInternal$PacketData;
    }
    
    public void Vulcan_r(final Object[] array) {
        final Player player = (Player)array[0];
        final Object o = array[1];
        final Object o2 = array[2];
        final long n = PacketProcessorInternal.a ^ (long)array[3];
        final long l = n ^ 0x65EA044DDEFCL;
        if (this.Vulcan_i(new Object[] { player, n ^ 0x59BD498B720AL, o2 }) == PacketState.PLAY) {
            final PostPacketPlayReceiveEvent postPacketPlayReceiveEvent = new PostPacketPlayReceiveEvent(player, o, new NMSPacket(o2));
            PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, postPacketPlayReceiveEvent });
            this.Vulcan_N(new Object[] { postPacketPlayReceiveEvent });
        }
    }
    
    public void Vulcan_a(final Object[] array) {
        final Player player = (Player)array[0];
        final Object o = array[1];
        final Object o2 = array[2];
        final long n = PacketProcessorInternal.a ^ (long)array[3];
        final long l = n ^ 0x2E9249E2262EL;
        final long i = n ^ 0xF39CB17F72AL;
        if (this.Vulcan_i(new Object[] { player, n ^ 0x12C504248AD8L, o2 }) == PacketState.PLAY) {
            final PostPacketPlaySendEvent postPacketPlaySendEvent = new PostPacketPlaySendEvent(player, o, new NMSPacket(o2));
            PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, postPacketPlaySendEvent });
            this.Vulcan_G(new Object[] { postPacketPlaySendEvent, i });
        }
    }
    
    private void Vulcan_l(final Object[] array) {
        final PacketPlayReceiveEvent packetPlayReceiveEvent = (PacketPlayReceiveEvent)array[0];
        final long l = PacketProcessorInternal.a ^ (long)array[1] ^ 0x1852DD26C3EFL;
        final AbstractCheck[] vulcan_W = Vulcan_W();
        PacketPlayReceiveEvent packetPlayReceiveEvent3 = null;
        Label_0066: {
            PacketPlayReceiveEvent packetPlayReceiveEvent2;
            try {
                packetPlayReceiveEvent2 = (packetPlayReceiveEvent3 = packetPlayReceiveEvent);
                if (vulcan_W == null) {
                    break Label_0066;
                }
                final int n = 0;
                final Object[] array2 = new Object[n];
                final byte b = packetPlayReceiveEvent2.Vulcan_p(array2);
                final byte b2 = -98;
                if (b == b2) {
                    break Label_0066;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final int n = 0;
                final Object[] array2 = new Object[n];
                final byte b = packetPlayReceiveEvent2.Vulcan_p(array2);
                final byte b2 = -98;
                if (b != b2) {
                    return;
                }
                packetPlayReceiveEvent3 = packetPlayReceiveEvent;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final UUID uniqueId = packetPlayReceiveEvent3.Vulcan_K(new Object[0]).getUniqueId();
        final long n2 = packetPlayReceiveEvent.Vulcan_c(new Object[0]) - PacketEvents.Vulcan_g().Vulcan_R().keepAliveMap.getOrDefault(uniqueId, packetPlayReceiveEvent.Vulcan_c(new Object[0]));
        final long n3 = (PacketEvents.Vulcan_g().Vulcan_R().Vulcan_k(new Object[] { l, packetPlayReceiveEvent.Vulcan_K(new Object[0]).getUniqueId() }) * 3L + n2) / 4L;
        PacketEvents.Vulcan_g().Vulcan_R().playerPingMap.put(uniqueId, (int)n2);
        PacketEvents.Vulcan_g().Vulcan_R().playerSmoothedPingMap.put(uniqueId, (int)n3);
    }
    
    private void Vulcan_S(final Object[] array) {
        final PacketPlaySendEvent packetPlaySendEvent = (PacketPlaySendEvent)array[0];
    }
    
    private void Vulcan_Y(final Object[] array) {
        final PacketLoginReceiveEvent packetLoginReceiveEvent = (PacketLoginReceiveEvent)array[0];
    }
    
    private void Vulcan_h(final Object[] array) {
        final PacketLoginSendEvent packetLoginSendEvent = (PacketLoginSendEvent)array[0];
    }
    
    private void Vulcan_P(final Object[] array) {
        final long longValue = (long)array[0];
        final PacketHandshakeReceiveEvent packetHandshakeReceiveEvent = (PacketHandshakeReceiveEvent)array[1];
        final long l = PacketProcessorInternal.a ^ longValue ^ 0x1BB376F3194FL;
        if (packetHandshakeReceiveEvent.Vulcan_p(new Object[0]) == -123) {
            PacketEvents.Vulcan_g().Vulcan_R().tempClientVersionMap.put(packetHandshakeReceiveEvent.Vulcan_c(new Object[0]), ClientVersion.Vulcan_H(new WrappedPacketHandshakingInSetProtocol(packetHandshakeReceiveEvent.Vulcan_K(new Object[0])).Vulcan_E(new Object[] { l })));
        }
    }
    
    private void Vulcan_d(final Object[] array) {
        final PacketStatusReceiveEvent packetStatusReceiveEvent = (PacketStatusReceiveEvent)array[0];
    }
    
    private void Vulcan_o(final Object[] array) {
        final PacketStatusSendEvent packetStatusSendEvent = (PacketStatusSendEvent)array[0];
    }
    
    private void Vulcan_N(final Object[] array) {
        final PostPacketPlayReceiveEvent postPacketPlayReceiveEvent = (PostPacketPlayReceiveEvent)array[0];
    }
    
    private void Vulcan_G(final Object[] array) {
        final PostPacketPlaySendEvent postPacketPlaySendEvent = (PostPacketPlaySendEvent)array[0];
        final long n = PacketProcessorInternal.a ^ (long)array[1];
        final AbstractCheck[] vulcan_W = Vulcan_W();
        Label_0088: {
            Player vulcan_K = null;
            Label_0066: {
                PostPacketPlaySendEvent postPacketPlaySendEvent3 = null;
                Label_0057: {
                    PostPacketPlaySendEvent postPacketPlaySendEvent2;
                    try {
                        postPacketPlaySendEvent2 = (postPacketPlaySendEvent3 = postPacketPlaySendEvent);
                        if (vulcan_W == null) {
                            break Label_0066;
                        }
                        final int n2 = 0;
                        final Object[] array2 = new Object[n2];
                        final byte b = postPacketPlaySendEvent2.Vulcan_p(array2);
                        final byte b2 = -34;
                        if (b == b2) {
                            break Label_0057;
                        }
                        return;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final int n2 = 0;
                        final Object[] array2 = new Object[n2];
                        final byte b = postPacketPlaySendEvent2.Vulcan_p(array2);
                        final byte b2 = -34;
                        if (b != b2) {
                            return;
                        }
                        postPacketPlaySendEvent3 = postPacketPlaySendEvent;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    vulcan_K = postPacketPlaySendEvent3.Vulcan_K(new Object[0]);
                    if (vulcan_W == null) {
                        return;
                    }
                    if (vulcan_K != null) {
                        break Label_0088;
                    }
                    return;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (vulcan_K != null) {
                    PacketEvents.Vulcan_g().Vulcan_R().keepAliveMap.put(postPacketPlaySendEvent.Vulcan_K(new Object[0]).getUniqueId(), postPacketPlaySendEvent.Vulcan_c(new Object[0]));
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
    }
    
    @Vulcan_Qh
    private PacketState Vulcan_i(final Object[] array) {
        final Player player = (Player)array[0];
        final long longValue = (long)array[1];
        final Object o = array[2];
        final long n = PacketProcessorInternal.a ^ longValue;
        final AbstractCheck[] vulcan_W = Vulcan_W();
        try {
            if (o == null) {
                return null;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Object o2 = null;
        Label_0077: {
            Label_0067: {
                Player player2;
                try {
                    player2 = (Player)(o2 = player);
                    if (vulcan_W == null) {
                        break Label_0077;
                    }
                    if (player2 != null) {
                        break Label_0067;
                    }
                    break Label_0067;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
                try {
                    if (player2 != null) {
                        return PacketState.PLAY;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            o2 = o;
        }
        final String vulcan_W2 = ClassUtil.Vulcan_W(new Object[] { o2.getClass() });
        Label_0219: {
            Label_0197: {
                boolean startsWith = false;
                Label_0176: {
                    AbstractCheck[] array4 = null;
                    Label_0160: {
                        boolean b2 = false;
                        Label_0139: {
                            AbstractCheck[] array2 = null;
                            Label_0123: {
                                boolean b;
                                try {
                                    final boolean b3;
                                    b = (b2 = (startsWith = (b3 = vulcan_W2.startsWith("PacketH"))));
                                    final AbstractCheck[] array3;
                                    array2 = (array3 = vulcan_W);
                                    if (n <= 0L) {
                                        break Label_0139;
                                    }
                                    if (array2 == null) {
                                        break Label_0139;
                                    }
                                    if (b) {
                                        break Label_0123;
                                    }
                                    break Label_0123;
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                                try {
                                    if (b) {
                                        return PacketState.HANDSHAKING;
                                    }
                                }
                                catch (final RuntimeException ex5) {
                                    throw a(ex5);
                                }
                            }
                            boolean b3;
                            startsWith = (b2 = (b3 = vulcan_W2.startsWith("PacketL")));
                            try {
                                array4 = vulcan_W;
                                if (n <= 0L) {
                                    break Label_0176;
                                }
                                if (array2 == null) {
                                    break Label_0176;
                                }
                                if (b2) {
                                    break Label_0160;
                                }
                                break Label_0160;
                            }
                            catch (final RuntimeException ex6) {
                                throw a(ex6);
                            }
                        }
                        try {
                            if (b2) {
                                return PacketState.LOGIN;
                            }
                        }
                        catch (final RuntimeException ex7) {
                            throw a(ex7);
                        }
                    }
                    boolean b3 = startsWith = vulcan_W2.startsWith("PacketS");
                    try {
                        if (n < 0L) {
                            break Label_0219;
                        }
                        if (array4 == null) {
                            break Label_0219;
                        }
                        if (startsWith) {
                            break Label_0197;
                        }
                        break Label_0197;
                    }
                    catch (final RuntimeException ex8) {
                        throw a(ex8);
                    }
                }
                try {
                    if (startsWith) {
                        return PacketState.STATUS;
                    }
                }
                catch (final RuntimeException ex9) {
                    throw a(ex9);
                }
            }
            boolean b3 = o.getClass().getName().contains("protocol.common");
            try {
                if (b3) {
                    return PacketState.CONFIG;
                }
            }
            catch (final RuntimeException ex10) {
                throw a(ex10);
            }
        }
        return null;
    }
    
    public static void Vulcan_n(final AbstractCheck[] vulcan_I) {
        PacketProcessorInternal.Vulcan_I = vulcan_I;
    }
    
    public static AbstractCheck[] Vulcan_W() {
        return PacketProcessorInternal.Vulcan_I;
    }
    
    static {
        a = Vulcan_a.a(-3404499855163248904L, -6137697799322576262L, MethodHandles.lookup().lookupClass()).a(129582107581129L);
        if (Vulcan_W() == null) {
            Vulcan_n(new AbstractCheck[5]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
