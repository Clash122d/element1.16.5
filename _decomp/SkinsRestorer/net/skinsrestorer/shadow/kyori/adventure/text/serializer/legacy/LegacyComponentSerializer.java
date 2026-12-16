// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.serializer.legacy;

import java.util.function.Consumer;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.kyori.adventure.util.PlatformAPI;
import java.util.List;
import net.skinsrestorer.shadow.kyori.adventure.text.flattener.ComponentFlattener;
import net.skinsrestorer.shadow.kyori.adventure.text.format.Style;
import java.util.regex.Pattern;
import net.skinsrestorer.shadow.kyori.adventure.builder.AbstractBuilder;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.util.Buildable;
import net.skinsrestorer.shadow.kyori.adventure.text.TextComponent;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.ComponentSerializer;

public interface LegacyComponentSerializer extends ComponentSerializer<Component, TextComponent, String>, Buildable<LegacyComponentSerializer, Builder>
{
    public static final char SECTION_CHAR = '§';
    public static final char AMPERSAND_CHAR = '&';
    public static final char HEX_CHAR = '#';
    
    @NotNull
    default LegacyComponentSerializer legacySection() {
        return LegacyComponentSerializerImpl.Instances.SECTION;
    }
    
    @NotNull
    default LegacyComponentSerializer legacyAmpersand() {
        return LegacyComponentSerializerImpl.Instances.AMPERSAND;
    }
    
    @NotNull
    default LegacyComponentSerializer legacy(final char legacyCharacter) {
        if (legacyCharacter == '§') {
            return legacySection();
        }
        if (legacyCharacter == '&') {
            return legacyAmpersand();
        }
        return builder().character(legacyCharacter).build();
    }
    
    @Nullable
    default LegacyFormat parseChar(final char character) {
        return LegacyComponentSerializerImpl.legacyFormat(character);
    }
    
    @NotNull
    default Builder builder() {
        return new LegacyComponentSerializerImpl.BuilderImpl();
    }
    
    @NotNull
    TextComponent deserialize(@NotNull final String input);
    
    @NotNull
    String serialize(@NotNull final Component component);
    
    public interface Builder extends AbstractBuilder<LegacyComponentSerializer>, Buildable.Builder<LegacyComponentSerializer>
    {
        @NotNull
        Builder character(final char legacyCharacter);
        
        @NotNull
        Builder hexCharacter(final char legacyHexCharacter);
        
        @NotNull
        Builder extractUrls();
        
        @NotNull
        Builder extractUrls(@NotNull final Pattern pattern);
        
        @NotNull
        Builder extractUrls(@Nullable final Style style);
        
        @NotNull
        Builder extractUrls(@NotNull final Pattern pattern, @Nullable final Style style);
        
        @NotNull
        Builder hexColors();
        
        @NotNull
        Builder useUnusualXRepeatedCharacterHexFormat();
        
        @NotNull
        Builder flattener(@NotNull final ComponentFlattener flattener);
        
        @NotNull
        Builder formats(@NotNull final List<CharacterAndFormat> formats);
        
        @NotNull
        LegacyComponentSerializer build();
    }
    
    @PlatformAPI
    @ApiStatus.Internal
    public interface Provider
    {
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        LegacyComponentSerializer legacyAmpersand();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        LegacyComponentSerializer legacySection();
        
        @PlatformAPI
        @ApiStatus.Internal
        @NotNull
        Consumer<Builder> legacy();
    }
}
