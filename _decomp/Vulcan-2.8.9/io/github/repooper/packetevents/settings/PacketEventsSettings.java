// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.settings;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;

public class PacketEventsSettings
{
    private boolean locked;
    private ServerVersion fallbackServerVersion;
    private boolean checkForUpdates;
    private boolean compatInjector;
    private boolean bStatsEnabled;
    private static int[] Vulcan_T;
    private static final long a;
    
    public PacketEventsSettings() {
        final long n = PacketEventsSettings.a ^ 0x7F1880ACCC75L;
        final int[] vulcan_R = Vulcan_R();
        this.fallbackServerVersion = ServerVersion.v_1_7_10;
        this.checkForUpdates = true;
        final int[] array = vulcan_R;
        this.compatInjector = false;
        this.bStatsEnabled = true;
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public PacketEventsSettings Vulcan_z(final Object[] array) {
        this.locked = true;
        return this;
    }
    
    @Deprecated
    public PacketEventsSettings Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final ServerVersion fallbackServerVersion = (ServerVersion)array[1];
        final long n = PacketEventsSettings.a ^ longValue;
        final int[] vulcan_R = Vulcan_R();
        Label_0049: {
            try {
                final PacketEventsSettings packetEventsSettings = this;
                if (vulcan_R != null) {
                    return packetEventsSettings;
                }
                final boolean b = this.locked;
                if (!b) {
                    break Label_0049;
                }
                return this;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.locked;
                if (!b) {
                    this.fallbackServerVersion = fallbackServerVersion;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this;
    }
    
    public PacketEventsSettings Vulcan_U(final Object[] array) {
        final ServerVersion fallbackServerVersion = (ServerVersion)array[0];
        final long n = PacketEventsSettings.a ^ (long)array[1];
        final int[] vulcan_R = Vulcan_R();
        Label_0050: {
            try {
                final PacketEventsSettings packetEventsSettings = this;
                if (vulcan_R != null) {
                    return packetEventsSettings;
                }
                final boolean b = this.locked;
                if (!b) {
                    break Label_0050;
                }
                return this;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.locked;
                if (!b) {
                    this.fallbackServerVersion = fallbackServerVersion;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this;
    }
    
    public PacketEventsSettings Vulcan_J(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = PacketEventsSettings.a ^ (long)array[1];
        final int[] vulcan_R = Vulcan_R();
        Label_0053: {
            try {
                final PacketEventsSettings packetEventsSettings = this;
                if (vulcan_R != null) {
                    return packetEventsSettings;
                }
                final boolean b = this.locked;
                if (!b) {
                    break Label_0053;
                }
                return this;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.locked;
                if (!b) {
                    this.checkForUpdates = booleanValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this;
    }
    
    public PacketEventsSettings Vulcan_h(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = PacketEventsSettings.a ^ (long)array[1];
        final int[] vulcan_R = Vulcan_R();
        Label_0053: {
            try {
                final PacketEventsSettings packetEventsSettings = this;
                if (vulcan_R != null) {
                    return packetEventsSettings;
                }
                final boolean b = this.locked;
                if (!b) {
                    break Label_0053;
                }
                return this;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.locked;
                if (!b) {
                    this.bStatsEnabled = booleanValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this;
    }
    
    @Deprecated
    public PacketEventsSettings Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = PacketEventsSettings.a ^ longValue;
        final int[] vulcan_R = Vulcan_R();
        Label_0053: {
            try {
                final PacketEventsSettings packetEventsSettings = this;
                if (vulcan_R != null) {
                    return packetEventsSettings;
                }
                final boolean b = this.locked;
                if (!b) {
                    break Label_0053;
                }
                return this;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = this.locked;
                if (!b) {
                    this.compatInjector = booleanValue;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this;
    }
    
    public boolean Vulcan_P(final Object[] array) {
        return this.locked;
    }
    
    @Deprecated
    public ServerVersion Vulcan_p(final Object[] array) {
        return this.fallbackServerVersion;
    }
    
    public ServerVersion Vulcan_i(final Object[] array) {
        return this.fallbackServerVersion;
    }
    
    public boolean Vulcan_w(final Object[] array) {
        return this.checkForUpdates;
    }
    
    @Deprecated
    public boolean Vulcan_V(final Object[] array) {
        return this.compatInjector;
    }
    
    public boolean Vulcan_F(final Object[] array) {
        return this.bStatsEnabled;
    }
    
    public static void Vulcan_h(final int[] vulcan_T) {
        PacketEventsSettings.Vulcan_T = vulcan_T;
    }
    
    public static int[] Vulcan_R() {
        return PacketEventsSettings.Vulcan_T;
    }
    
    static {
        a = Vulcan_a.a(-8329891617319173315L, -6383108286534976554L, MethodHandles.lookup().lookupClass()).a(177208063924284L);
        if (Vulcan_R() != null) {
            Vulcan_h(new int[4]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
