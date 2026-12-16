// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import java.util.Deque;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.minimessage.transformation.Inserting;
import net.kyori.adventure.text.minimessage.transformation.OneTimeTransformation;

public final class KeybindTransformation extends OneTimeTransformation implements Inserting
{
    private String keybind;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("key");
    }
    
    private KeybindTransformation() {
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (Token.oneString(args)) {
            this.keybind = args.get(0).value();
            return;
        }
        throw new ParsingException("Doesn't know how to turn token with name '" + name + "' and arguments " + args + " into a keybind component", -1);
    }
    
    @Override
    public Component applyOneTime(final Component current, final TextComponent.Builder parent, final Deque<Transformation> transformations) {
        parent.append(this.merge(Component.keybind(this.keybind), current));
        return current;
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("keybind", this.keybind));
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final KeybindTransformation that = (KeybindTransformation)other;
        return Objects.equals(this.keybind, that.keybind);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.keybind);
    }
    
    public static class Parser implements TransformationParser<KeybindTransformation>
    {
        @Override
        public KeybindTransformation parse() {
            return new KeybindTransformation(null);
        }
    }
}
