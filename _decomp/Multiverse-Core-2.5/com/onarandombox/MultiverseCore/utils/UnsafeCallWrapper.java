// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import com.dumptruckman.minecraft.util.Logging;
import java.util.concurrent.Callable;
import com.onarandombox.MultiverseCore.api.Core;

public class UnsafeCallWrapper
{
    private final Core core;
    
    public UnsafeCallWrapper(final Core core) {
        this.core = core;
    }
    
    public <T> T wrap(final Callable<T> callable, final String plugin, final String action, final Object... formatArgs) {
        try {
            return callable.call();
        }
        catch (final Throwable t) {
            final Object[] actualFormatArgs = new Object[formatArgs.length + 1];
            System.arraycopy(formatArgs, 0, actualFormatArgs, 0, formatArgs.length);
            actualFormatArgs[formatArgs.length] = t;
            Logging.warning(action, actualFormatArgs);
            Logging.warning("This is a bug in %s, NOT a bug in Multiverse!", plugin);
            if (this.core.getMVConfig().getGlobalDebug() >= 1) {
                t.printStackTrace();
            }
            return null;
        }
    }
}
