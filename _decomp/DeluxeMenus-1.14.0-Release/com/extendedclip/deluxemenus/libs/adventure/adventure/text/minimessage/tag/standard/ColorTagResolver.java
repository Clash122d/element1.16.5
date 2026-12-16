// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.standard;

import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.Style;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.TokenEmitter;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.Nullable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.ParsingException;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.StyleBuilderApplicable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Tag;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.Context;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.jetbrains.annotations.NotNull;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.TextColor;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.StyleClaim;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.SerializableResolver;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.TagResolver;

final class ColorTagResolver implements TagResolver, SerializableResolver.Single
{
    private static final String COLOR_3 = "c";
    private static final String COLOR_2 = "colour";
    private static final String COLOR = "color";
    static final TagResolver INSTANCE;
    private static final StyleClaim<TextColor> STYLE;
    private static final Map<String, TextColor> COLOR_ALIASES;
    
    private static boolean isColorOrAbbreviation(final String name) {
        return name.equals("color") || name.equals("colour") || name.equals("c");
    }
    
    @Nullable
    @Override
    public Tag resolve(@NotNull final String name, @NotNull final ArgumentQueue args, @NotNull final Context ctx) throws ParsingException {
        if (!this.has(name)) {
            return null;
        }
        String colorName;
        if (isColorOrAbbreviation(name)) {
            colorName = args.popOr("Expected to find a color parameter: <name>|#RRGGBB").lowerValue();
        }
        else {
            colorName = name;
        }
        final TextColor color = resolveColor(colorName, ctx);
        return Tag.styling(color);
    }
    
    @NotNull
    static TextColor resolveColor(@NotNull final String colorName, @NotNull final Context ctx) throws ParsingException {
        TextColor color;
        if (ColorTagResolver.COLOR_ALIASES.containsKey(colorName)) {
            color = ColorTagResolver.COLOR_ALIASES.get(colorName);
        }
        else if (colorName.charAt(0) == '#') {
            color = TextColor.fromHexString(colorName);
        }
        else {
            color = NamedTextColor.NAMES.value(colorName);
        }
        if (color == null) {
            throw ctx.newException(String.format("Unable to parse a color from '%s'. Please use named colours or hex (#RRGGBB) colors.", colorName));
        }
        return color;
    }
    
    @Override
    public boolean has(@NotNull final String name) {
        return isColorOrAbbreviation(name) || TextColor.fromHexString(name) != null || NamedTextColor.NAMES.value(name) != null || ColorTagResolver.COLOR_ALIASES.containsKey(name);
    }
    
    @Nullable
    @Override
    public StyleClaim<?> claimStyle() {
        return ColorTagResolver.STYLE;
    }
    
    static {
        INSTANCE = new ColorTagResolver();
        STYLE = StyleClaim.claim("color", Style::color, (color, emitter) -> {
            if (color instanceof NamedTextColor) {
                emitter.tag(NamedTextColor.NAMES.key((NamedTextColor)color));
            }
            else {
                emitter.tag(color.asHexString());
            }
            return;
        });
        (COLOR_ALIASES = new HashMap<String, TextColor>()).put("dark_grey", NamedTextColor.DARK_GRAY);
        ColorTagResolver.COLOR_ALIASES.put("grey", NamedTextColor.GRAY);
    }
}
