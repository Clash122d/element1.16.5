// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.DefaultValue;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\"@\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\"@\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0000\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\"L\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\"@\u0010\u0015\u001a\u00020\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0015\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e\"\\\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0019\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\"X\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u001f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$" }, d2 = { "description", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/description/Description;", "C", "T", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/CommandComponent$Builder;", "getDescription", "(Lorg/incendo/cloud/component/CommandComponent$Builder;)Lorg/incendo/cloud/description/Description;", "setDescription", "(Lorg/incendo/cloud/component/CommandComponent$Builder;Lorg/incendo/cloud/description/Description;)V", "", "textDescription", "getTextDescription", "(Lorg/incendo/cloud/component/CommandComponent$Builder;)Ljava/lang/String;", "setTextDescription", "(Lorg/incendo/cloud/component/CommandComponent$Builder;Ljava/lang/String;)V", "suggestionProvider", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/suggestion/SuggestionProvider;", "getSuggestionProvider", "(Lorg/incendo/cloud/component/CommandComponent$Builder;)Lorg/incendo/cloud/suggestion/SuggestionProvider;", "setSuggestionProvider", "(Lorg/incendo/cloud/component/CommandComponent$Builder;Lorg/incendo/cloud/suggestion/SuggestionProvider;)V", "name", "getName", "setName", "defaultValue", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/DefaultValue;", "getDefaultValue", "(Lorg/incendo/cloud/component/CommandComponent$Builder;)Lorg/incendo/cloud/component/DefaultValue;", "setDefaultValue", "(Lorg/incendo/cloud/component/CommandComponent$Builder;Lorg/incendo/cloud/component/DefaultValue;)V", "parser", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ParserDescriptor;", "getParser", "(Lorg/incendo/cloud/component/CommandComponent$Builder;)Lorg/incendo/cloud/parser/ParserDescriptor;", "setParser", "(Lorg/incendo/cloud/component/CommandComponent$Builder;Lorg/incendo/cloud/parser/ParserDescriptor;)V", "cloud-kotlin-extensions" })
public final class CommandComponentBuildingExtensionsKt
{
    @NotNull
    public static final <C, T> Description getDescription(@NotNull final CommandComponent.Builder<C, T> $this$description) {
        Intrinsics.checkNotNullParameter($this$description, "<this>");
        final Description description = $this$description.description();
        Intrinsics.checkNotNullExpressionValue(description, "description(...)");
        return description;
    }
    
    public static final <C, T> void setDescription(@NotNull final CommandComponent.Builder<C, T> $this$description, @NotNull final Description description) {
        Intrinsics.checkNotNullParameter($this$description, "<this>");
        Intrinsics.checkNotNullParameter(description, "description");
        $this$description.description(description);
    }
    
    @NotNull
    public static final <C, T> String getTextDescription(@NotNull final CommandComponent.Builder<C, T> $this$textDescription) {
        Intrinsics.checkNotNullParameter($this$textDescription, "<this>");
        final String textDescription = $this$textDescription.description().textDescription();
        Intrinsics.checkNotNullExpressionValue(textDescription, "textDescription(...)");
        return textDescription;
    }
    
    public static final <C, T> void setTextDescription(@NotNull final CommandComponent.Builder<C, T> $this$textDescription, @NotNull final String description) {
        Intrinsics.checkNotNullParameter($this$textDescription, "<this>");
        Intrinsics.checkNotNullParameter(description, "description");
        $this$textDescription.description(Description.of(description));
    }
    
    @NotNull
    public static final <C, T> SuggestionProvider<C> getSuggestionProvider(@NotNull final CommandComponent.Builder<C, T> $this$suggestionProvider) {
        Intrinsics.checkNotNullParameter($this$suggestionProvider, "<this>");
        final SuggestionProvider<C> suggestionProvider = $this$suggestionProvider.suggestionProvider();
        Intrinsics.checkNotNullExpressionValue(suggestionProvider, "suggestionProvider(...)");
        return suggestionProvider;
    }
    
    public static final <C, T> void setSuggestionProvider(@NotNull final CommandComponent.Builder<C, T> $this$suggestionProvider, @NotNull final SuggestionProvider<C> suggestionProvider) {
        Intrinsics.checkNotNullParameter($this$suggestionProvider, "<this>");
        Intrinsics.checkNotNullParameter(suggestionProvider, "suggestionProvider");
        $this$suggestionProvider.suggestionProvider(suggestionProvider);
    }
    
    @NotNull
    public static final <C, T> String getName(@NotNull final CommandComponent.Builder<C, T> $this$name) {
        Intrinsics.checkNotNullParameter($this$name, "<this>");
        final String name = $this$name.name();
        Intrinsics.checkNotNullExpressionValue(name, "name(...)");
        return name;
    }
    
    public static final <C, T> void setName(@NotNull final CommandComponent.Builder<C, T> $this$name, @NotNull final String name) {
        Intrinsics.checkNotNullParameter($this$name, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        $this$name.name(name);
    }
    
    @Nullable
    public static final <C, T> DefaultValue<C, T> getDefaultValue(@NotNull final CommandComponent.Builder<C, T> $this$defaultValue) {
        Intrinsics.checkNotNullParameter($this$defaultValue, "<this>");
        return $this$defaultValue.defaultValue();
    }
    
    public static final <C, T> void setDefaultValue(@NotNull final CommandComponent.Builder<C, T> $this$defaultValue, @Nullable final DefaultValue<C, T> defaultValue) {
        Intrinsics.checkNotNullParameter($this$defaultValue, "<this>");
        $this$defaultValue.defaultValue(defaultValue);
    }
    
    @NotNull
    public static final <C, T> ParserDescriptor<C, T> getParser(@NotNull final CommandComponent.Builder<C, T> $this$parser) {
        Intrinsics.checkNotNullParameter($this$parser, "<this>");
        final ParserDescriptor<C, T> parser = $this$parser.parser();
        Intrinsics.checkNotNullExpressionValue(parser, "parser(...)");
        return parser;
    }
    
    public static final <C, T> void setParser(@NotNull final CommandComponent.Builder<C, T> $this$parser, @NotNull final ParserDescriptor<C, T> parser) {
        Intrinsics.checkNotNullParameter($this$parser, "<this>");
        Intrinsics.checkNotNullParameter(parser, "parser");
        $this$parser.parser(parser);
    }
}
