// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.exceptions;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.ClassUtil;

public class WrapperFieldNotFoundException extends RuntimeException
{
    private static final long a;
    
    public WrapperFieldNotFoundException(final String message) {
        super(message);
    }
    
    public WrapperFieldNotFoundException(final Class clazz, final Class clazz2, final int i) {
        final long n = WrapperFieldNotFoundException.a ^ 0xACEEFE1D720L;
        final boolean vulcan_M = WrapperUnsupportedUsageException.Vulcan_M();
        this("PacketEvents failed to find a " + ClassUtil.Vulcan_W(new Object[] { clazz2 }) + " indexed " + i + " by its type in the " + clazz.getName() + " class!");
        if (!vulcan_M) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    static {
        a = Vulcan_a.a(5552610184603918549L, 6129708886344939097L, MethodHandles.lookup().lookupClass()).a(154785845173422L);
    }
}
