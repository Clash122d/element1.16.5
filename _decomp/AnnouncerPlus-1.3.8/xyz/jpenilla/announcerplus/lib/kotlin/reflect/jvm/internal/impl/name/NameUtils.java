// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class NameUtils
{
    @NotNull
    public static final NameUtils INSTANCE;
    @NotNull
    private static final Regex SANITIZE_AS_JAVA_INVALID_CHARACTERS;
    @NotNull
    private static final String CONTEXT_RECEIVER_PREFIX;
    
    private NameUtils() {
    }
    
    @JvmStatic
    @NotNull
    public static final String sanitizeAsJavaIdentifier(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return NameUtils.SANITIZE_AS_JAVA_INVALID_CHARACTERS.replace(name, "_");
    }
    
    @JvmStatic
    @NotNull
    public static final Name contextReceiverName(final int index) {
        final StringBuilder sb = new StringBuilder();
        final NameUtils instance = NameUtils.INSTANCE;
        final Name identifier = Name.identifier(sb.append(NameUtils.CONTEXT_RECEIVER_PREFIX).append('_').append(index).toString());
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return identifier;
    }
    
    static {
        INSTANCE = new NameUtils();
        SANITIZE_AS_JAVA_INVALID_CHARACTERS = new Regex("[^\\p{L}\\p{Digit}]");
        CONTEXT_RECEIVER_PREFIX = "$context_receiver";
    }
}
