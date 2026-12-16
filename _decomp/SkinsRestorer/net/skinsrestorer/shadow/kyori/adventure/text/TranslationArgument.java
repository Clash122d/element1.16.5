// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text;

import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.kyori.examination.Examinable;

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
