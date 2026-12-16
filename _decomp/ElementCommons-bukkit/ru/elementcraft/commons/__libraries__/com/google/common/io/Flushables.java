// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.io;

import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;
import java.io.IOException;
import java.util.logging.Level;
import java.io.Flushable;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class Flushables
{
    private static final Logger logger;
    
    private Flushables() {
    }
    
    public static void flush(final Flushable flushable, final boolean swallowIOException) throws IOException {
        try {
            flushable.flush();
        }
        catch (final IOException e) {
            if (!swallowIOException) {
                throw e;
            }
            Flushables.logger.log(Level.WARNING, "IOException thrown while flushing Flushable.", e);
        }
    }
    
    @Beta
    public static void flushQuietly(final Flushable flushable) {
        try {
            flush(flushable, true);
        }
        catch (final IOException e) {
            Flushables.logger.log(Level.SEVERE, "IOException should not have been thrown.", e);
        }
    }
    
    static {
        logger = Logger.getLogger(Flushables.class.getName());
    }
}
