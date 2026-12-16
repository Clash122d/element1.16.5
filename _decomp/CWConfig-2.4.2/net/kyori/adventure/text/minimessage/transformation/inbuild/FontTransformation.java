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
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.TokenType;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.minimessage.transformation.Transformation;

public final class FontTransformation extends Transformation
{
    private Key font;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("font");
    }
    
    private FontTransformation() {
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (Token.oneString(args)) {
            this.font = Key.key(args.get(0).value());
        }
        if (args.size() != 3 || args.get(0).type() != TokenType.STRING || args.get(2).type() != TokenType.STRING) {
            throw new ParsingException("Doesn't know how to turn " + args + " into a click event", -1);
        }
        this.font = Key.key(args.get(0).value(), args.get(2).value());
    }
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return component.style(component.style().font(this.font));
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("font", this.font));
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final FontTransformation that = (FontTransformation)other;
        return Objects.equals(this.font, that.font);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.font);
    }
    
    public static class Parser implements TransformationParser<FontTransformation>
    {
        @Override
        public FontTransformation parse() {
            return new FontTransformation(null);
        }
    }
}
