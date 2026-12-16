// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import java.util.HashMap;
import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import java.util.Locale;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import java.util.Map;
import net.kyori.adventure.text.minimessage.transformation.Transformation;

public final class ColorTransformation extends Transformation
{
    private static Map<String, String> colorAliases;
    private TextColor color;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("color") || name.equalsIgnoreCase("colour") || name.equalsIgnoreCase("c") || TextColor.fromHexString(name) != null || NamedTextColor.NAMES.value(name.toLowerCase(Locale.ROOT)) != null || ColorTransformation.colorAliases.containsKey(name);
    }
    
    private ColorTransformation() {
    }
    
    @Override
    public void load(String name, final List<Token> args) {
        super.load(name, args);
        if (name.equalsIgnoreCase("color")) {
            if (!Token.oneString(args)) {
                throw new ParsingException("Expected to find a color parameter, but found " + args, -1);
            }
            name = args.get(0).value();
        }
        if (ColorTransformation.colorAliases.containsKey(name)) {
            name = ColorTransformation.colorAliases.get(name);
        }
        if (name.charAt(0) == '#') {
            this.color = TextColor.fromHexString(name);
        }
        else {
            this.color = NamedTextColor.NAMES.value(name.toLowerCase(Locale.ROOT));
        }
        if (this.color == null) {
            throw new ParsingException("Don't know how to turn '" + name + "' into a color", -1);
        }
    }
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return component.color(this.color);
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("color", this.color));
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final ColorTransformation that = (ColorTransformation)other;
        return Objects.equals(this.color, that.color);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.color);
    }
    
    static {
        (ColorTransformation.colorAliases = new HashMap<String, String>()).put("dark_grey", "dark_gray");
        ColorTransformation.colorAliases.put("grey", "gray");
    }
    
    public static class Parser implements TransformationParser<ColorTransformation>
    {
        @Override
        public ColorTransformation parse() {
            return new ColorTransformation(null);
        }
    }
}
