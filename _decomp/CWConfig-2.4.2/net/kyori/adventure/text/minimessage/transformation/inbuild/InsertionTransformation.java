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
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.minimessage.transformation.Transformation;

public final class InsertionTransformation extends Transformation
{
    private String insertion;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("insert");
    }
    
    private InsertionTransformation() {
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (Token.oneString(args)) {
            this.insertion = args.get(0).value();
            return;
        }
        throw new ParsingException("Doesn't know how to turn token with name '" + name + "' and arguments " + args + " into a insertion component", -1);
    }
    
    @Override
    public Component apply(final Component component, final TextComponent.Builder parent) {
        return component.insertion(this.insertion);
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("insertion", this.insertion));
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final InsertionTransformation that = (InsertionTransformation)other;
        return Objects.equals(this.insertion, that.insertion);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.insertion);
    }
    
    public static class Parser implements TransformationParser<InsertionTransformation>
    {
        @Override
        public InsertionTransformation parse() {
            return new InsertionTransformation(null);
        }
    }
}
