// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import java.util.UUID;
import net.kyori.adventure.key.InvalidKeyException;
import net.kyori.adventure.nbt.api.BinaryTagHolder;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.TokenType;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.event.HoverEvent;
import java.util.regex.Pattern;
import net.kyori.adventure.text.minimessage.transformation.Transformation;

public final class HoverTransformation extends Transformation
{
    private static final Pattern REALLY_DUM_SPLIT_PATTERN;
    private HoverEvent.Action<Object> action;
    private Object value;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("hover");
    }
    
    private HoverTransformation() {
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (args.size() < 3 || args.get(0).type() != TokenType.STRING) {
            throw new ParsingException("Doesn't know how to turn " + args + " into a hover event", -1);
        }
        final String string = Token.asValueString(args.subList(2, args.size()));
        this.action = HoverEvent.Action.NAMES.value(args.get(0).value());
        if (this.action == HoverEvent.Action.SHOW_TEXT) {
            this.value = this.context.parse(stripOuterQuotes(string));
        }
        else if (this.action == HoverEvent.Action.SHOW_ITEM) {
            this.value = this.parseShowItem(string);
        }
        else {
            if (this.action != HoverEvent.Action.SHOW_ENTITY) {
                throw new ParsingException("Don't know how to turn '" + args + "' into a hover event", -1);
            }
            this.value = this.parseShowEntity(string);
        }
    }
    
    private static String stripOuterQuotes(final String string) {
        if (string.length() != 1 && startsAndEndsWithQuotes(string)) {
            return string.substring(1).substring(0, string.length() - 2);
        }
        return string;
    }
    
    private static boolean startsAndEndsWithQuotes(final String string) {
        return (string.startsWith("'") && string.endsWith("'")) || (string.startsWith("\"") && string.endsWith("\""));
    }
    
    private HoverEvent.ShowItem parseShowItem(final String value) {
        try {
            final String[] args = HoverTransformation.REALLY_DUM_SPLIT_PATTERN.split(value);
            if (args.length == 0) {
                throw new RuntimeException("Show item hover needs at least item id!");
            }
            final Key key = Key.key(stripOuterQuotes(args[0]));
            int count;
            if (args.length >= 2) {
                count = Integer.parseInt(stripOuterQuotes(args[1]));
            }
            else {
                count = 1;
            }
            if (args.length == 3) {
                return HoverEvent.ShowItem.of(key, count, BinaryTagHolder.of(stripOuterQuotes(args[2])));
            }
            return HoverEvent.ShowItem.of(key, count);
        }
        catch (final InvalidKeyException | NumberFormatException ex) {
            throw new RuntimeException(String.format("Exception parsing show_item hover '%s'.", value), ex);
        }
    }
    
    private HoverEvent.ShowEntity parseShowEntity(final String value) {
        try {
            final String[] args = HoverTransformation.REALLY_DUM_SPLIT_PATTERN.split(value);
            if (args.length <= 1) {
                throw new RuntimeException("Show entity hover needs at least type and uuid!");
            }
            final Key key = Key.key(stripOuterQuotes(args[0]));
            final UUID id = UUID.fromString(stripOuterQuotes(args[1]));
            if (args.length == 3) {
                final Component name = this.context.parse(stripOuterQuotes(args[2]));
                return HoverEvent.ShowEntity.of(key, id, name);
            }
            return HoverEvent.ShowEntity.of(key, id);
        }
        catch (final IllegalArgumentException | InvalidKeyException ex) {
            throw new RuntimeException(String.format("Exception parsing show_entity hover '%s'.", value), ex);
        }
    }
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return component.hoverEvent(HoverEvent.hoverEvent(this.action, this.value));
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
        final HoverTransformation that = (HoverTransformation)other;
        return Objects.equals(this.action, that.action) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.action, this.value);
    }
    
    static {
        REALLY_DUM_SPLIT_PATTERN = Pattern.compile("(?s):(?=(?:((?<!\\\\)[\"'])(?:(?!(?<!\\\\)\\1).)*(?<!\\\\)\\1|\\\\.|[^\"'])*$)");
    }
    
    public static class Parser implements TransformationParser<HoverTransformation>
    {
        @Override
        public HoverTransformation parse() {
            return new HoverTransformation(null);
        }
    }
}
