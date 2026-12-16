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
import java.util.Locale;
import net.kyori.adventure.text.minimessage.parser.TokenType;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.minimessage.transformation.Transformation;

public final class ClickTransformation extends Transformation
{
    private ClickEvent.Action action;
    private String value;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("click");
    }
    
    private ClickTransformation() {
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (args.size() >= 3 && args.get(0).type() == TokenType.STRING && args.get(2).type() == TokenType.STRING) {
            this.action = ClickEvent.Action.NAMES.value(args.get(0).value().toLowerCase(Locale.ROOT));
            this.value = Token.asValueString(args.subList(2, args.size()));
        }
        else {
            if (args.size() < 5 || args.get(0).type() != TokenType.STRING || !startsAndEndsWithQuotes(args.subList(2, args.size()))) {
                throw new ParsingException("Don't know how to turn " + args + " into a click event", -1);
            }
            this.action = ClickEvent.Action.NAMES.value(args.get(0).value().toLowerCase(Locale.ROOT));
            this.value = Token.asValueString(args.subList(3, args.size() - 1));
        }
    }
    
    static boolean startsAndEndsWithQuotes(final List<Token> args) {
        final TokenType startType = args.get(0).type();
        final TokenType endType = args.get(args.size() - 1).type();
        return (startType == TokenType.SINGLE_QUOTE_START && endType == TokenType.SINGLE_QUOTE_END) || (startType == TokenType.DOUBLE_QUOTE_START && endType == TokenType.DOUBLE_QUOTE_END);
    }
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return component.clickEvent(ClickEvent.clickEvent(this.action, this.value));
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("action", this.action), ExaminableProperty.of("value", this.value) });
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final ClickTransformation that = (ClickTransformation)other;
        return this.action == that.action && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.action, this.value);
    }
    
    public static class Parser implements TransformationParser<ClickTransformation>
    {
        @Override
        public ClickTransformation parse() {
            return new ClickTransformation(null);
        }
    }
}
