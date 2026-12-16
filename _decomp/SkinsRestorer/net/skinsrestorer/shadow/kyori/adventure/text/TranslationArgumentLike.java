// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text;

import net.skinsrestorer.shadow.jbannotations.NotNull;

@FunctionalInterface
public interface TranslationArgumentLike extends ComponentLike
{
    @NotNull
    TranslationArgument asTranslationArgument();
    
    @NotNull
    default Component asComponent() {
        return this.asTranslationArgument().asComponent();
    }
}
