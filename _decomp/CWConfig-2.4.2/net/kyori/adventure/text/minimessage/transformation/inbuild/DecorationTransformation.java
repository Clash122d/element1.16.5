// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import java.util.Locale;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.transformation.Transformation;

public final class DecorationTransformation extends Transformation
{
    private TextDecoration decoration;
    
    public static boolean canParse(final String name) {
        return parseDecoration(name) != null;
    }
    
    private DecorationTransformation() {
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        this.decoration = parseDecoration(name);
        if (this.decoration == null) {
            throw new ParsingException("Don't know how to turn '" + name + "' into a decoration", -1);
        }
    }
    
    private static TextDecoration parseDecoration(String name) {
        final String lowerCase;
        name = (lowerCase = name.toLowerCase(Locale.ROOT));
        switch (lowerCase) {
            case "b": {
                name = "bold";
                break;
            }
            case "em":
            case "i": {
                name = "italic";
                break;
            }
            case "u": {
                name = "underlined";
                break;
            }
            case "st": {
                name = "strikethrough";
                break;
            }
            case "obf": {
                name = "obfuscated";
                break;
            }
        }
        return TextDecoration.NAMES.value(name);
    }
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return component.decorate(this.decoration);
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("decoration", this.decoration));
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final DecorationTransformation that = (DecorationTransformation)other;
        return this.decoration == that.decoration;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.decoration);
    }
    
    public static class Parser implements TransformationParser<DecorationTransformation>
    {
        @Override
        public DecorationTransformation parse() {
            return new DecorationTransformation(null);
        }
    }
}
