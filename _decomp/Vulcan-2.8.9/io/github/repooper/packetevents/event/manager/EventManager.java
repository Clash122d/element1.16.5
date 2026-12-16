// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.manager;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.PacketListenerAbstract;
import io.github.repooper.packetevents.event.PacketListener;

public interface EventManager
{
    public static final long b = Vulcan_a.a(7514676371927181818L, 4035262389500285585L, MethodHandles.lookup().lookupClass()).a(104964130923878L);
    
    default EventManager Vulcan_e(final Object[] array) {
        PEEventManager.EVENT_MANAGER_MODERN.Vulcan_q(new Object[] { array[1], EventManager.b ^ (long)array[0] ^ 0x101AF1D35906L });
        return this;
    }
    
    @Deprecated
    default EventManager Vulcan__(final Object[] array) {
        final PacketListener packetListener = (PacketListener)array[0];
        final long l = EventManager.b ^ (long)array[1] ^ 0x41B83B7160BDL;
        try {
            if (packetListener != null) {
                PEEventManager.EVENT_MANAGER_LEGACY.Vulcan_y(new Object[] { l, packetListener });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this;
    }
    
    @Deprecated
    default EventManager Vulcan_s(final Object[] array) {
        PEEventManager.EVENT_MANAGER_LEGACY.Vulcan_J(new Object[] { array[1], EventManager.b ^ (long)array[0] ^ 0x2EBFCF2A6845L });
        return this;
    }
    
    @Deprecated
    default EventManager Vulcan_h(final Object[] array) {
        PEEventManager.EVENT_MANAGER_LEGACY.Vulcan__(new Object[] { array[0] });
        return this;
    }
    
    @Deprecated
    default EventManager Vulcan_X(final Object[] array) {
        PEEventManager.EVENT_MANAGER_LEGACY.Vulcan_f(new Object[] { EventManager.b ^ (long)array[1] ^ 0x10A8A5F1B991L, array[0] });
        return this;
    }
    
    @Deprecated
    default EventManager Vulcan_C(final Object[] array) {
        PEEventManager.EVENT_MANAGER_MODERN.Vulcan_n(new Object[] { EventManager.b ^ (long)array[1] ^ 0x19FEFDD251B1L, array[0] });
        return this;
    }
    
    @Deprecated
    default EventManager Vulcan_A(final Object[] array) {
        PEEventManager.EVENT_MANAGER_MODERN.Vulcan_P(new Object[] { EventManager.b ^ (long)array[0] ^ 0x6122F4950620L, array[1] });
        return this;
    }
    
    default EventManager Vulcan_M(final Object[] array) {
        final long longValue = (long)array[0];
        final PacketListenerAbstract packetListenerAbstract = (PacketListenerAbstract)array[1];
        final long l = EventManager.b ^ longValue ^ 0x2F2658D23A00L;
        try {
            if (packetListenerAbstract != null) {
                PEEventManager.EVENT_MANAGER_MODERN.Vulcan_n(new Object[] { l, packetListenerAbstract });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this;
    }
    
    default EventManager Vulcan_G(final Object[] array) {
        PEEventManager.EVENT_MANAGER_MODERN.Vulcan_P(new Object[] { EventManager.b ^ (long)array[1] ^ 0x3029507A3649L, array[0] });
        return this;
    }
    
    default EventManager Vulcan_F(final Object[] array) {
        final PacketListenerAbstract packetListenerAbstract = (PacketListenerAbstract)array[0];
        final long l = EventManager.b ^ (long)array[1] ^ 0x705F34FDA89FL;
        try {
            if (packetListenerAbstract != null) {
                PEEventManager.EVENT_MANAGER_MODERN.Vulcan_j(new Object[] { packetListenerAbstract, l });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this;
    }
    
    default EventManager Vulcan_z(final Object[] array) {
        PEEventManager.EVENT_MANAGER_MODERN.Vulcan_c(new Object[] { EventManager.b ^ (long)array[0] ^ 0x3FE20DD529BL, array[1] });
        return this;
    }
    
    default EventManager Vulcan_O(final Object[] array) {
        PEEventManager.EVENT_MANAGER_MODERN.Vulcan_m(new Object[0]);
        PEEventManager.EVENT_MANAGER_LEGACY.Vulcan_x(new Object[0]);
        return this;
    }
    
    default RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
