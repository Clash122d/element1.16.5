// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.function;

import java.io.IOException;
import java.io.UncheckedIOException;

@FunctionalInterface
public interface IORunnable
{
    default Runnable unchecked(final IORunnable runnable) {
        return () -> {
            try {
                runnable.run();
            }
            catch (final IOException e) {
                throw new UncheckedIOException(e);
            }
        };
    }
    
    void run() throws IOException;
}
