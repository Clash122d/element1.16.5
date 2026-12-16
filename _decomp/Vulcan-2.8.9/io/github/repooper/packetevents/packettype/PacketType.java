// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import io.github.repooper.packetevents.utils.server.ServerVersion;
import java.util.IdentityHashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Map;

public class PacketType
{
    public static final byte INVALID = Byte.MIN_VALUE;
    public static final Map packetIDMap;
    private static final boolean isNine;
    private static final long a;
    
    private static void Vulcan_k(final Object[] array) {
        final Class clazz = (Class)array[0];
        final int intValue = (int)array[1];
        final long n = PacketType.a ^ (long)array[2];
        final boolean vulcan_F = PacketTypeClasses.Vulcan_F();
        Label_0057: {
            Class clazz2;
            try {
                clazz2 = clazz;
                if (!vulcan_F) {
                    return;
                }
                if (clazz2 != null) {
                    break Label_0057;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (clazz2 != null) {
                    PacketType.packetIDMap.put(clazz, (byte)intValue);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
    }
    
    public static void Vulcan_q(final Object[] array) {
        final long n = PacketType.a ^ (long)array[0];
        final long l = n ^ 0x3088EAF907FAL;
        final long i = n ^ 0x5D4CE31E263DL;
        final long j = n ^ 0x7A01C3AA4674L;
        final long k = n ^ 0x470E098C77CCL;
        final long m = n ^ 0x7D3B8C36F593L;
        final long l2 = n ^ 0x4B295F866AB1L;
        final long l3 = n ^ 0x663FBACDEF2AL;
        PacketType$Status$Client.Vulcan_D(new Object[] { l2 });
        PacketType$Status$Server.Vulcan_A(new Object[] { k });
        PacketType$Handshaking$Client.Vulcan_R(new Object[] { l });
        PacketType$Login$Client.Vulcan_o(new Object[] { l3 });
        PacketType$Login$Server.Vulcan_w(new Object[] { m });
        PacketType$Play$Client.Vulcan_q(new Object[] { j });
        PacketType$Play$Server.Vulcan__(new Object[] { i });
    }
    
    static void Vulcan_w(final Object[] array) {
        Vulcan_k(new Object[] { array[0], (int)array[1], PacketType.a ^ (long)array[2] ^ 0x403CEF283B3EL });
    }
    
    static boolean Vulcan_s(final Object[] array) {
        return PacketType.isNine;
    }
    
    static {
        a = Vulcan_a.a(540798707671040492L, 4061941449488930199L, MethodHandles.lookup().lookupClass()).a(151151158731883L);
        packetIDMap = new IdentityHashMap();
        isNine = ServerVersion.Vulcan_V().Vulcan_i(ServerVersion.v_1_9);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
