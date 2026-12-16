// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import net.ess3.provider.AbstractChatEvent;
import com.earth2me.essentials.libs.kyori.adventure.text.flattener.ComponentFlattener;
import com.earth2me.essentials.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import com.earth2me.essentials.libs.kyori.adventure.text.minimessage.tag.Tag;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.libs.kyori.adventure.text.format.NamedTextColor;
import com.earth2me.essentials.libs.kyori.adventure.text.minimessage.MiniMessage;
import com.earth2me.essentials.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public final class AdventureUtil
{
    private static final LegacyComponentSerializer LEGACY_SERIALIZER;
    private static final MiniMessage MINI_MESSAGE_NO_TAGS;
    private static final String LOOKUP = "0123456789abcdefklmnor";
    private static final NamedTextColor[] COLORS;
    private static IEssentials ess;
    private static MiniMessage miniMessageInstance;
    
    private AdventureUtil() {
    }
    
    public static void setEss(final IEssentials ess) {
        AdventureUtil.ess = ess;
        AdventureUtil.miniMessageInstance = createMiniMessageInstance();
    }
    
    private static MiniMessage createMiniMessageInstance() {
        return MiniMessage.builder().tags(TagResolver.builder().resolvers(TagResolver.standard()).resolver(TagResolver.resolver("primary", supplyTag(true))).resolver(TagResolver.resolver("secondary", supplyTag(false))).build()).build();
    }
    
    public static MiniMessage miniMessage() {
        return AdventureUtil.miniMessageInstance;
    }
    
    public static Component legacyToAdventure(final String text) {
        return AdventureUtil.LEGACY_SERIALIZER.deserialize(text);
    }
    
    public static String adventureToLegacy(final Component component) {
        return AdventureUtil.LEGACY_SERIALIZER.serialize(component);
    }
    
    public static String miniToLegacy(final String format) {
        return adventureToLegacy(((ComponentSerializer<I, Component, String>)miniMessage()).deserialize(format));
    }
    
    public static String legacyToMini(final String text) {
        return legacyToMini(text, false);
    }
    
    public static String legacyToMini(final String text, final boolean useCustomTags) {
        final Component deserializedText = AdventureUtil.LEGACY_SERIALIZER.deserialize(text);
        if (useCustomTags) {
            return ((ComponentSerializer<Component, O, String>)AdventureUtil.miniMessageInstance).serialize(deserializedText);
        }
        return ((ComponentSerializer<Component, O, String>)AdventureUtil.MINI_MESSAGE_NO_TAGS).serialize(deserializedText);
    }
    
    public static NamedTextColor fromChar(final char c) {
        final int index = "0123456789abcdefklmnor".indexOf(c);
        if (index == -1 || index > 15) {
            return null;
        }
        return AdventureUtil.COLORS[index];
    }
    
    public static String escapeTags(final String input) {
        return miniMessage().escapeTags(input);
    }
    
    public static ParsedPlaceholder parsed(final String literal) {
        return new ParsedPlaceholder(literal);
    }
    
    private static Tag supplyTag(final boolean primary) {
        if (primary) {
            return (AdventureUtil.ess != null) ? AdventureUtil.ess.getSettings().getPrimaryColor() : Tag.styling(NamedTextColor.GOLD);
        }
        return (AdventureUtil.ess != null) ? AdventureUtil.ess.getSettings().getSecondaryColor() : Tag.styling(NamedTextColor.RED);
    }
    
    static {
        COLORS = new NamedTextColor[] { NamedTextColor.BLACK, NamedTextColor.DARK_BLUE, NamedTextColor.DARK_GREEN, NamedTextColor.DARK_AQUA, NamedTextColor.DARK_RED, NamedTextColor.DARK_PURPLE, NamedTextColor.GOLD, NamedTextColor.GRAY, NamedTextColor.DARK_GRAY, NamedTextColor.BLUE, NamedTextColor.GREEN, NamedTextColor.AQUA, NamedTextColor.RED, NamedTextColor.LIGHT_PURPLE, NamedTextColor.YELLOW, NamedTextColor.WHITE };
        final LegacyComponentSerializer.Builder builder = LegacyComponentSerializer.builder().flattener(ComponentFlattener.basic()).extractUrls(AbstractChatEvent.URL_PATTERN).useUnusualXRepeatedCharacterHexFormat();
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_16_1_R01)) {
            builder.hexColors();
        }
        LEGACY_SERIALIZER = builder.build();
        MINI_MESSAGE_NO_TAGS = MiniMessage.builder().strict(true).build();
        AdventureUtil.miniMessageInstance = createMiniMessageInstance();
    }
    
    public static class ParsedPlaceholder
    {
        private final String value;
        
        protected ParsedPlaceholder(final String value) {
            this.value = value;
        }
        
        @Override
        public String toString() {
            return this.value;
        }
    }
}
