// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver;

import net.skinsrestorer.shadow.kyori.adventure.text.format.StyleBuilderApplicable;
import net.skinsrestorer.shadow.kyori.adventure.text.ComponentLike;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import java.util.Objects;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.Tag;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.TagPattern;

public final class Placeholder
{
    private Placeholder() {
    }
    
    public static TagResolver.Single parsed(@TagPattern @NotNull final String key, @NotNull final String value) {
        return TagResolver.resolver(key, Tag.preProcessParsed(value));
    }
    
    public static TagResolver.Single unparsed(@TagPattern @NotNull final String key, @NotNull final String value) {
        Objects.requireNonNull(value, "value");
        return component(key, Component.text(value));
    }
    
    public static TagResolver.Single component(@TagPattern @NotNull final String key, @NotNull final ComponentLike value) {
        return TagResolver.resolver(key, Tag.selfClosingInserting(value));
    }
    
    public static TagResolver.Single styling(@TagPattern @NotNull final String key, @NotNull final StyleBuilderApplicable... style) {
        return TagResolver.resolver(key, Tag.styling(style));
    }
}
