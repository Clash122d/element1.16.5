// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus;
import org.by1337.blib.minimessage.libs.net.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface TranslationArgument extends TranslationArgumentLike, Examinable
{
    @NotNull
    default TranslationArgument bool(final boolean value) {
        return new TranslationArgumentImpl(value);
    }
    
    @NotNull
    default TranslationArgument numeric(@NotNull final Number value) {
        return new TranslationArgumentImpl(Objects.requireNonNull(value, "value"));
    }
    
    @NotNull
    default TranslationArgument component(@NotNull final ComponentLike value) {
        if (value instanceof TranslationArgumentLike) {
            return ((TranslationArgumentLike)value).asTranslationArgument();
        }
        return new TranslationArgumentImpl(Objects.requireNonNull(Objects.requireNonNull(value, "value").asComponent(), "value.asComponent()"));
    }
    
    @NotNull
    Object value();
    
    @NotNull
    default TranslationArgument asTranslationArgument() {
        return this;
    }
}
