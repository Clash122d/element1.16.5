// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.immutableset;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.List;
import io.github.repooper.packetevents.utils.server.ServerUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.PacketEvents;

public class ImmutableSetCustom
{
    private final ImmutableSetAbstract immutableSetAbstract;
    private static boolean Vulcan_D;
    private static final long a;
    
    public ImmutableSetCustom() {
        final long n = ImmutableSetCustom.a ^ 0x68BC02FDF1B3L;
        final boolean vulcan_u = Vulcan_u();
        final boolean b = vulcan_u;
        Label_0071: {
            Label_0049: {
                try {
                    if (!b) {
                        break Label_0071;
                    }
                    final PacketEvents packetEvents = PacketEvents.Vulcan_g();
                    final ServerUtils serverUtils = packetEvents.Vulcan_m();
                    final int n2 = 0;
                    final Object[] array = new Object[n2];
                    final ServerVersion serverVersion = serverUtils.Vulcan_G(array);
                    final ServerVersion serverVersion2 = ServerVersion.v_1_8;
                    final boolean b2 = serverVersion.Vulcan_S(serverVersion2);
                    if (b2) {
                        break Label_0049;
                    }
                    break Label_0071;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final PacketEvents packetEvents = PacketEvents.Vulcan_g();
                    final ServerUtils serverUtils = packetEvents.Vulcan_m();
                    final int n2 = 0;
                    final Object[] array = new Object[n2];
                    final ServerVersion serverVersion = serverUtils.Vulcan_G(array);
                    final ServerVersion serverVersion2 = ServerVersion.v_1_8;
                    final boolean b2 = serverVersion.Vulcan_S(serverVersion2);
                    if (!b2) {
                        break Label_0071;
                    }
                    this.immutableSetAbstract = new ImmutableSet_7();
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (!b) {
                    this.immutableSetAbstract = new ImmutableSet_8();
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public ImmutableSetCustom(final List list) {
        final long n = ImmutableSetCustom.a ^ 0x5DB03B6D366EL;
        final boolean vulcan_A = Vulcan_A();
        final boolean b = vulcan_A;
        Label_0075: {
            Label_0051: {
                try {
                    if (b) {
                        break Label_0075;
                    }
                    final PacketEvents packetEvents = PacketEvents.Vulcan_g();
                    final ServerUtils serverUtils = packetEvents.Vulcan_m();
                    final int n2 = 0;
                    final Object[] array = new Object[n2];
                    final ServerVersion serverVersion = serverUtils.Vulcan_G(array);
                    final ServerVersion serverVersion2 = ServerVersion.v_1_8;
                    final boolean b2 = serverVersion.Vulcan_S(serverVersion2);
                    if (b2) {
                        break Label_0051;
                    }
                    break Label_0075;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final PacketEvents packetEvents = PacketEvents.Vulcan_g();
                    final ServerUtils serverUtils = packetEvents.Vulcan_m();
                    final int n2 = 0;
                    final Object[] array = new Object[n2];
                    final ServerVersion serverVersion = serverUtils.Vulcan_G(array);
                    final ServerVersion serverVersion2 = ServerVersion.v_1_8;
                    final boolean b2 = serverVersion.Vulcan_S(serverVersion2);
                    if (!b2) {
                        break Label_0075;
                    }
                    this.immutableSetAbstract = new ImmutableSet_7(list);
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (b) {
                    this.immutableSetAbstract = new ImmutableSet_8(list);
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    @SafeVarargs
    public ImmutableSetCustom(final Object[] array) {
        final long n = ImmutableSetCustom.a ^ 0x29C4D3D2621EL;
        final boolean vulcan_u = Vulcan_u();
        final boolean b = vulcan_u;
        Label_0075: {
            Label_0051: {
                try {
                    if (!b) {
                        break Label_0075;
                    }
                    final PacketEvents packetEvents = PacketEvents.Vulcan_g();
                    final ServerUtils serverUtils = packetEvents.Vulcan_m();
                    final int n2 = 0;
                    final Object[] array2 = new Object[n2];
                    final ServerVersion serverVersion = serverUtils.Vulcan_G(array2);
                    final ServerVersion serverVersion2 = ServerVersion.v_1_8;
                    final boolean b2 = serverVersion.Vulcan_S(serverVersion2);
                    if (b2) {
                        break Label_0051;
                    }
                    break Label_0075;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final PacketEvents packetEvents = PacketEvents.Vulcan_g();
                    final ServerUtils serverUtils = packetEvents.Vulcan_m();
                    final int n2 = 0;
                    final Object[] array2 = new Object[n2];
                    final ServerVersion serverVersion = serverUtils.Vulcan_G(array2);
                    final ServerVersion serverVersion2 = ServerVersion.v_1_8;
                    final boolean b2 = serverVersion.Vulcan_S(serverVersion2);
                    if (!b2) {
                        break Label_0075;
                    }
                    this.immutableSetAbstract = new ImmutableSet_7(array);
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (!b) {
                    this.immutableSetAbstract = new ImmutableSet_8(array);
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public boolean Vulcan__(final Object[] array) {
        return this.immutableSetAbstract.Vulcan_Y(new Object[] { array[0] });
    }
    
    public void Vulcan_k(final Object[] array) {
        this.immutableSetAbstract.Vulcan_V(new Object[] { array[0] });
    }
    
    @SafeVarargs
    public final void Vulcan_e(final Object[] array) {
        this.immutableSetAbstract.Vulcan_H(new Object[] { array[0] });
    }
    
    public static void Vulcan_A(final boolean vulcan_D) {
        ImmutableSetCustom.Vulcan_D = vulcan_D;
    }
    
    public static boolean Vulcan_u() {
        return ImmutableSetCustom.Vulcan_D;
    }
    
    public static boolean Vulcan_A() {
        final boolean vulcan_u = Vulcan_u();
        try {
            if (!vulcan_u) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(539089022593707758L, 4072025465904878663L, MethodHandles.lookup().lookupClass()).a(49045639267866L);
        if (!Vulcan_u()) {
            Vulcan_A(true);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
