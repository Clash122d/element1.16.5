// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.chat;

import lonelibs.net.kyori.adventure.text.serializer.ComponentSerializer;
import lonelibs.net.kyori.adventure.text.serializer.json.JSONOptions;
import lonelibs.net.kyori.option.OptionState;
import lonelibs.net.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializer;
import lonelibs.dev.lone.fastnbt.nms.Version;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import lonelibs.net.kyori.adventure.text.minimessage.ParsingException;
import lonelibs.net.kyori.adventure.text.TranslatableComponent;
import lonelibs.net.kyori.adventure.text.TextComponent;
import lonelibs.net.kyori.adventure.text.format.TextDecoration;
import lonelibs.net.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import lonelibs.net.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import net.md_5.bungee.api.chat.BaseComponent;
import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.net.kyori.adventure.platform.bukkit.MinecraftComponentSerializer;
import com.google.gson.JsonElement;
import lonelibs.net.kyori.adventure.text.Component;
import com.google.gson.JsonSyntaxException;
import lonelibs.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import lonelibs.org.jetbrains.annotations.NotNull;
import java.text.DecimalFormat;
import lonelibs.net.kyori.adventure.text.format.Style;
import lonelibs.net.kyori.adventure.text.format.TextColor;
import lonelibs.net.kyori.adventure.text.minimessage.MiniMessage;
import lonelibs.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class Comp
{
    public static GsonComponentSerializer GSON_SERIALIZER;
    public static final MiniMessage MINIMESSAGE;
    public static TextColor WHITE;
    private static final Style ITALIC_STYLE_FALSE;
    public static Style WHITE_NORMAL_TEXT_STYLE;
    public static final String EMPTY_JSON_COMPONENT = "{\"text\":\"\"}";
    public static final DecimalFormat DECIMAL_FORMAT_MINIMAL;
    public static final DecimalFormat DECIMAL_FORMAT_ENDING_ZEROES;
    
    public static String legacyToJson(@NotNull final String legacy) {
        return ((ComponentSerializer<Component, O, String>)Comp.GSON_SERIALIZER).serialize(text(legacy));
    }
    
    public static String jsonToLegacy(final String json) throws JsonSyntaxException {
        return LegacyComponentSerializer.legacy('§').serialize(jsonToComponent(json));
    }
    
    public static String componentToJson(@NotNull final Component component) {
        return ((ComponentSerializer<Component, O, String>)Comp.GSON_SERIALIZER).serialize(component);
    }
    
    @NotNull
    public static JsonElement componentToJsonTree(@NotNull final Component component) {
        return Comp.GSON_SERIALIZER.serializeToTree(component);
    }
    
    @NotNull
    public static Component jsonToComponent(final String json) throws JsonSyntaxException {
        if (!json.startsWith("{")) {
            return Component.text(json).style(Comp.WHITE_NORMAL_TEXT_STYLE);
        }
        return ((ComponentSerializer<I, Component, String>)Comp.GSON_SERIALIZER).deserialize(json);
    }
    
    public static Object componentToNms(final Component component) {
        return MinecraftComponentSerializer.get().serialize(component);
    }
    
    @Nullable
    public static Component nmsToComponent(final Object nms) {
        if (nms == null) {
            return null;
        }
        return MinecraftComponentSerializer.get().deserialize(nms);
    }
    
    public static BaseComponent[] componentToBukkit(final Component component) {
        return BungeeComponentSerializer.legacy().serialize(component);
    }
    
    public static Component text(final String text) {
        final TextComponent component = BukkitComponentSerializer.legacy().deserialize(text);
        return component.decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }
    
    public static Component text(final String text, final boolean noItalic) {
        if (!noItalic) {
            return BukkitComponentSerializer.legacy().deserialize(text);
        }
        return BukkitComponentSerializer.legacy().deserialize(text).style(Comp.ITALIC_STYLE_FALSE);
    }
    
    public static boolean mightBeJson(final String str) {
        return str.trim().startsWith("{");
    }
    
    public static String convertColor(final String message) {
        return message.replace("&", "§");
    }
    
    public static TranslatableComponent translatable(final String key) {
        final TranslatableComponent component = Component.translatable(key);
        return (TranslatableComponent)component.decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }
    
    public static Style.Builder removePropertyIfDefault(final Style style, final Style.Builder builder, final TextDecoration textDecoration, final TextDecoration.State def) {
        if (style.decoration(textDecoration) == def) {
            return builder.decoration(textDecoration, TextDecoration.State.NOT_SET);
        }
        return builder.decoration(textDecoration, style.decoration(textDecoration));
    }
    
    public static Component optimize(Component component) {
        component = component.compact();
        final Style style = component.style();
        Style.Builder builder = style.toBuilder();
        builder = removePropertyIfDefault(style, builder, TextDecoration.BOLD, TextDecoration.State.FALSE);
        builder = removePropertyIfDefault(style, builder, TextDecoration.UNDERLINED, TextDecoration.State.FALSE);
        builder = removePropertyIfDefault(style, builder, TextDecoration.STRIKETHROUGH, TextDecoration.State.FALSE);
        builder = removePropertyIfDefault(style, builder, TextDecoration.OBFUSCATED, TextDecoration.State.FALSE);
        return component.style(builder);
    }
    
    public static String legacy(final Component component) {
        return LegacyComponentSerializer.legacy('§').serialize(component);
    }
    
    public static boolean isColored(final Component component) {
        return component.color() != null;
    }
    
    public static String mergeLegacyToJson(final String... strs) {
        Component comp = Component.text("");
        for (final String str : strs) {
            comp = comp.append(Component.text(str));
        }
        return componentToJson(comp);
    }
    
    public static Component minimessage(String str) {
        if (str.contains("&#") || str.contains("§#")) {
            str = convertColor(str);
        }
        Component text;
        try {
            str = convertColor(str);
            text = ((ComponentSerializer<I, Component, String>)Comp.MINIMESSAGE).deserialize(str);
        }
        catch (final ParsingException ignored) {
            text = text(str);
        }
        return text.colorIfAbsent(Comp.WHITE).decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE);
    }
    
    public static String round(final double value, final boolean trailingZeros) {
        if (trailingZeros) {
            return Comp.DECIMAL_FORMAT_ENDING_ZEROES.format(value);
        }
        return Comp.DECIMAL_FORMAT_MINIMAL.format(value);
    }
    
    static {
        MINIMESSAGE = MiniMessage.miniMessage();
        Comp.WHITE = TextColor.color(255, 255, 255);
        ITALIC_STYLE_FALSE = Style.style(builder -> builder.decoration(TextDecoration.ITALIC, false));
        Comp.WHITE_NORMAL_TEXT_STYLE = Style.style(builder -> {
            builder.color(Comp.WHITE);
            builder.decoration(TextDecoration.ITALIC, false);
            return;
        });
        (DECIMAL_FORMAT_MINIMAL = new DecimalFormat("#.##")).setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT));
        (DECIMAL_FORMAT_ENDING_ZEROES = new DecimalFormat("0.0#")).setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT));
        if (Version.isAtLeast(Version.v1_20_R3)) {
            Comp.GSON_SERIALIZER = GsonComponentSerializer.builder().legacyHoverEventSerializer(NBTLegacyHoverEventSerializer.get()).options(OptionState.optionState().value(JSONOptions.EMIT_RGB, Boolean.TRUE).value(JSONOptions.EMIT_HOVER_EVENT_TYPE, JSONOptions.HoverEventValueMode.MODERN_ONLY).value(JSONOptions.EMIT_COMPACT_TEXT_COMPONENT, Boolean.TRUE).value(JSONOptions.EMIT_HOVER_SHOW_ENTITY_ID_AS_INT_ARRAY, Boolean.TRUE).value(JSONOptions.VALIDATE_STRICT_EVENTS, Boolean.TRUE).build()).build();
        }
        else if (Version.isAtLeast(Version.v1_16_R3)) {
            Comp.GSON_SERIALIZER = GsonComponentSerializer.builder().legacyHoverEventSerializer(NBTLegacyHoverEventSerializer.get()).options(OptionState.optionState().value(JSONOptions.EMIT_RGB, Boolean.TRUE).value(JSONOptions.EMIT_HOVER_EVENT_TYPE, JSONOptions.HoverEventValueMode.BOTH).value(JSONOptions.EMIT_COMPACT_TEXT_COMPONENT, Boolean.FALSE).value(JSONOptions.EMIT_HOVER_SHOW_ENTITY_ID_AS_INT_ARRAY, Boolean.FALSE).value(JSONOptions.VALIDATE_STRICT_EVENTS, Boolean.FALSE).build()).build();
        }
        else {
            Comp.GSON_SERIALIZER = GsonComponentSerializer.builder().legacyHoverEventSerializer(NBTLegacyHoverEventSerializer.get()).downsampleColors().emitLegacyHoverEvent().options(OptionState.optionState().value(JSONOptions.EMIT_RGB, Boolean.FALSE).value(JSONOptions.EMIT_HOVER_EVENT_TYPE, JSONOptions.HoverEventValueMode.LEGACY_ONLY).value(JSONOptions.EMIT_COMPACT_TEXT_COMPONENT, Boolean.FALSE).value(JSONOptions.EMIT_HOVER_SHOW_ENTITY_ID_AS_INT_ARRAY, Boolean.FALSE).value(JSONOptions.VALIDATE_STRICT_EVENTS, Boolean.FALSE).build()).build();
        }
    }
}
