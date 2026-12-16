// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.lang;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.translation.Translation;
import java.util.function.Function;

public class Lang
{
    private static Function<String, String> provider;
    
    public static void loadTranslations(final Translation translation) {
        Lang.provider = (Function<String, String>)(s -> getOrDefault(translation.translate(s), s));
    }
    
    public static String getMessage(final String key) {
        return Lang.provider.apply(key);
    }
    
    @NotNull
    private static <T> T getOrDefault(@Nullable final T value, @NotNull final T def) {
        if (value == null) {
            return def;
        }
        return value;
    }
    
    static {
        Lang.provider = (Function<String, String>)(s -> s);
    }
}
