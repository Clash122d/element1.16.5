// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.StyleBuilderApplicable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.ComponentLike;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.TagPattern;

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
