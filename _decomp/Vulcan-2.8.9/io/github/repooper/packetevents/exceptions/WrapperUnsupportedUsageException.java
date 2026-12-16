// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.exceptions;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.ClassUtil;

public class WrapperUnsupportedUsageException extends RuntimeException
{
    private static boolean Vulcan_O;
    private static final long a;
    
    public WrapperUnsupportedUsageException(final String message) {
        super(message);
    }
    
    public WrapperUnsupportedUsageException(final Class clazz) {
        final long n = WrapperUnsupportedUsageException.a ^ 0x51007B6742A3L;
        final boolean vulcan_Z = Vulcan_Z();
        this("You are using a packet wrapper which happens to be unsupported on the local server version. Packet wrapper you attempted to use: " + ClassUtil.Vulcan_W(new Object[] { clazz }));
        final boolean b = vulcan_Z;
        boolean b3 = false;
        Label_0075: {
            Label_0066: {
                try {
                    if (AbstractCheck.Vulcan_U() != 0) {
                        return;
                    }
                    final boolean b2 = b;
                    if (b2) {
                        break Label_0066;
                    }
                    break Label_0066;
                }
                catch (final WrapperUnsupportedUsageException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b2 = b;
                    if (b2) {
                        b3 = false;
                        break Label_0075;
                    }
                }
                catch (final WrapperUnsupportedUsageException ex2) {
                    throw a(ex2);
                }
            }
            b3 = true;
        }
        Vulcan_p(b3);
    }
    
    public static void Vulcan_p(final boolean vulcan_O) {
        WrapperUnsupportedUsageException.Vulcan_O = vulcan_O;
    }
    
    public static boolean Vulcan_M() {
        return WrapperUnsupportedUsageException.Vulcan_O;
    }
    
    public static boolean Vulcan_Z() {
        final boolean vulcan_M = Vulcan_M();
        try {
            if (!vulcan_M) {
                return true;
            }
        }
        catch (final WrapperUnsupportedUsageException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(6971850017027059626L, 2292898025266266870L, MethodHandles.lookup().lookupClass()).a(178530161560845L);
        if (!Vulcan_M()) {
            Vulcan_p(true);
        }
    }
    
    private static WrapperUnsupportedUsageException a(final WrapperUnsupportedUsageException ex) {
        return ex;
    }
}
