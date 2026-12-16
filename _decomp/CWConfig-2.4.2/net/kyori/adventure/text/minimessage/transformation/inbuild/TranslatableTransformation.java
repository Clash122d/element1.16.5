// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import java.util.Deque;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.TokenType;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.ArrayList;
import net.kyori.adventure.text.Component;
import java.util.List;
import java.util.regex.Pattern;
import net.kyori.adventure.text.minimessage.transformation.Inserting;
import net.kyori.adventure.text.minimessage.transformation.OneTimeTransformation;

public class TranslatableTransformation extends OneTimeTransformation implements Inserting
{
    private static final Pattern DUM_SPLIT_PATTERN;
    private String key;
    private final List<Component> inners;
    
    public TranslatableTransformation() {
        this.inners = new ArrayList<Component>();
    }
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("lang") || name.equalsIgnoreCase("translate") || name.equalsIgnoreCase("tr");
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (args.isEmpty() || args.get(0).type() != TokenType.STRING) {
            throw new ParsingException("Doesn't know how to turn " + args + " into a translatable component", -1);
        }
        this.key = args.get(0).value();
        if (args.size() > 1) {
            String string = Token.asValueString(args.subList(2, args.size()));
            if (string.startsWith("'") || string.startsWith("\"")) {
                string = string.substring(1).substring(0, string.length() - 2);
            }
            for (final String in : TranslatableTransformation.DUM_SPLIT_PATTERN.split(string)) {
                this.inners.add(MiniMessage.get().parse(in));
            }
        }
    }
    
    @Override
    public Component applyOneTime(final Component current, final TextComponent.Builder parent, final Deque<Transformation> transformations) {
        if (!this.inners.isEmpty()) {
            parent.append(this.merge(Component.translatable(this.key, this.inners), current));
        }
        else {
            parent.append(this.merge(Component.translatable(this.key), current));
        }
        return current;
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("key", this.key), ExaminableProperty.of("inners", this.inners) });
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final TranslatableTransformation that = (TranslatableTransformation)other;
        return Objects.equals(this.key, that.key) && Objects.equals(this.inners, that.inners);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.key, this.inners);
    }
    
    static {
        DUM_SPLIT_PATTERN = Pattern.compile("['\"]:['\"]");
    }
    
    public static class Parser implements TransformationParser<TranslatableTransformation>
    {
        @Override
        public TranslatableTransformation parse() {
            return new TranslatableTransformation();
        }
    }
}
