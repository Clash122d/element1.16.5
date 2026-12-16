// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.ansi;

import org.by1337.blib.minimessage.libs.org.fusesource.jansi.AnsiColors;
import org.by1337.blib.minimessage.libs.org.fusesource.jansi.AnsiConsole;

final class JAnsiColorLevel
{
    private static final Throwable UNAVAILABILITY_CAUSE;
    
    private JAnsiColorLevel() {
    }
    
    static boolean isAvailable() {
        return JAnsiColorLevel.UNAVAILABILITY_CAUSE == null;
    }
    
    static ColorLevel computeFromJAnsi() {
        final AnsiColors colors = AnsiConsole.out().getColors();
        if (colors == null) {
            return ColorLevel.NONE;
        }
        switch (colors) {
            case Colors16: {
                return ColorLevel.INDEXED_16;
            }
            case Colors256: {
                return ColorLevel.INDEXED_256;
            }
            case TrueColor: {
                return ColorLevel.TRUE_COLOR;
            }
            default: {
                return ColorLevel.NONE;
            }
        }
    }
    
    static {
        Throwable cause = null;
        try {
            Class.forName("org.by1337.blib.minimessage.libs.org.fusesource.jansi.AnsiConsole");
        }
        catch (final ClassNotFoundException classNotFoundException) {
            cause = classNotFoundException;
        }
        UNAVAILABILITY_CAUSE = cause;
    }
}
