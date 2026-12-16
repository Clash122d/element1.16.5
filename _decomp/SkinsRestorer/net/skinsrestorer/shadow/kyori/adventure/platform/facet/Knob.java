// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.platform.facet;

import java.io.PrintStream;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.Set;

public final class Knob
{
    private static final String NAMESPACE;
    public static final boolean DEBUG;
    private static final Set<Object> UNSUPPORTED;
    public static volatile Consumer<String> OUT;
    public static volatile BiConsumer<String, Throwable> ERR;
    
    private Knob() {
    }
    
    public static boolean isEnabled(@NotNull final String key, final boolean defaultValue) {
        return System.getProperty(Knob.NAMESPACE + "." + key, Boolean.toString(defaultValue)).equalsIgnoreCase("true");
    }
    
    public static void logError(@Nullable final Throwable error, @NotNull final String format, @NotNull final Object... arguments) {
        if (Knob.DEBUG) {
            Knob.ERR.accept(String.format(format, arguments), error);
        }
    }
    
    public static void logMessage(@NotNull final String format, @NotNull final Object... arguments) {
        if (Knob.DEBUG) {
            Knob.OUT.accept(String.format(format, arguments));
        }
    }
    
    public static void logUnsupported(@NotNull final Object facet, @NotNull final Object value) {
        if (Knob.DEBUG && Knob.UNSUPPORTED.add(value)) {
            Knob.OUT.accept(String.format("Unsupported value '%s' for facet: %s", value, facet));
        }
    }
    
    static {
        NAMESPACE = "net.kyo".concat("ri.adventure");
        DEBUG = isEnabled("debug", false);
        UNSUPPORTED = new CopyOnWriteArraySet<Object>();
        final PrintStream out = System.out;
        Objects.requireNonNull(out);
        Knob.OUT = out::println;
        Knob.ERR = ((message, err) -> {
            System.err.println(message);
            if (err != null) {
                err.printStackTrace(System.err);
            }
        });
    }
}
