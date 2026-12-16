// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.server;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public enum SystemOS
{
    public static final SystemOS WINDOWS;
    public static final SystemOS MACOS;
    public static final SystemOS LINUX;
    public static final SystemOS OTHER;
    private static final SystemOS[] VALUES;
    private static SystemOS value;
    private static final long a;
    
    private SystemOS(final String name, final int ordinal) {
    }
    
    public static SystemOS Vulcan_B() {
        final long n = SystemOS.a ^ 0x3E77D18F4E33L;
        final AbstractCheck[] vulcan_p = ServerVersion.Vulcan_p();
        final String lowerCase = System.getProperty("os.name").toLowerCase();
        final AbstractCheck[] array = vulcan_p;
        final SystemOS[] values = SystemOS.VALUES;
        final int length = values.length;
        int i = 0;
        while (true) {
            while (i < length) {
                final SystemOS systemOS = values[i];
                if (array == null) {
                    try {
                        if (AbstractCheck.Vulcan_U() == 0) {
                            ServerVersion.Vulcan_B(new AbstractCheck[1]);
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    return systemOS;
                }
                final SystemOS systemOS2 = systemOS;
                Label_0088: {
                    Label_0085: {
                        try {
                            if (array == null) {
                                break Label_0088;
                            }
                            final String s = lowerCase;
                            final SystemOS systemOS3 = systemOS2;
                            final String s2 = systemOS3.name();
                            final String s3 = s2.toLowerCase();
                            final boolean b = s.contains(s3);
                            if (b) {
                                return systemOS2;
                            }
                            break Label_0085;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                        try {
                            final String s = lowerCase;
                            final SystemOS systemOS3 = systemOS2;
                            final String s2 = systemOS3.name();
                            final String s3 = s2.toLowerCase();
                            final boolean b = s.contains(s3);
                            if (b) {
                                return systemOS2;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    ++i;
                }
                if (array == null) {
                    break;
                }
            }
            final SystemOS other = SystemOS.OTHER;
            continue;
        }
    }
    
    public static SystemOS Vulcan_K() {
        final long n = SystemOS.a ^ 0x6BD0D8F2A8AFL;
        final AbstractCheck[] vulcan_p = ServerVersion.Vulcan_p();
        Label_0029: {
            SystemOS systemOS;
            try {
                final SystemOS systemOS2;
                systemOS = (systemOS2 = SystemOS.value);
                if (vulcan_p == null) {
                    return systemOS2;
                }
                if (systemOS == null) {
                    break Label_0029;
                }
                return SystemOS.value;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (systemOS == null) {
                    SystemOS.value = Vulcan_B();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return SystemOS.value;
    }
    
    @Deprecated
    public static SystemOS Vulcan_O() {
        return Vulcan_K();
    }
    
    static {
        a = Vulcan_a.a(-171113214301543684L, -4111800938367108589L, MethodHandles.lookup().lookupClass()).a(69820665576704L);
        WINDOWS = new SystemOS("WINDOWS", 0);
        MACOS = new SystemOS("MACOS", 1);
        LINUX = new SystemOS("LINUX", 2);
        OTHER = new SystemOS("OTHER", 3);
        VALUES = values();
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
