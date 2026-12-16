// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.format.TextColor;
import java.util.PrimitiveIterator;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import java.util.Deque;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.minimessage.transformation.Inserting;
import net.kyori.adventure.text.minimessage.transformation.OneTimeTransformation;

public final class RainbowTransformation extends OneTimeTransformation implements Inserting
{
    private int colorIndex;
    private float center;
    private float width;
    private double frequency;
    private int phase;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("rainbow");
    }
    
    private RainbowTransformation() {
        this.colorIndex = 0;
        this.center = 128.0f;
        this.width = 127.0f;
        this.frequency = 1.0;
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (Token.oneString(args)) {
            try {
                this.phase = Integer.parseInt(args.get(0).value());
            }
            catch (final NumberFormatException ex) {
                throw new ParsingException("Expected phase, got " + args.get(0).value(), -1);
            }
        }
    }
    
    @Override
    public Component applyOneTime(final Component current, final TextComponent.Builder parent, final Deque<Transformation> transformations) {
        if (current instanceof TextComponent) {
            final TextComponent textComponent = (TextComponent)current;
            final String content = textComponent.content();
            this.center = 128.0f;
            this.width = 127.0f;
            this.frequency = 6.283185307179586 / content.length();
            final char[] holder = new char[2];
            final PrimitiveIterator.OfInt it = content.codePoints().iterator();
            while (it.hasNext()) {
                final int charSize = Character.toChars(it.nextInt(), holder, 0);
                Component comp = Component.text(new String(holder, 0, charSize));
                comp = this.merge(comp, current);
                comp = comp.color(this.color((float)this.phase));
                parent.append(comp);
            }
            return null;
        }
        throw new ParsingException("Expected Text Comp", -1);
    }
    
    private TextColor color(final float phase) {
        final int index = this.colorIndex++;
        final int red = (int)(Math.sin(this.frequency * index + 2.0 + phase) * this.width + this.center);
        final int green = (int)(Math.sin(this.frequency * index + 0.0 + phase) * this.width + this.center);
        final int blue = (int)(Math.sin(this.frequency * index + 4.0 + phase) * this.width + this.center);
        return TextColor.color(red, green, blue);
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("phase", this.phase));
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final RainbowTransformation that = (RainbowTransformation)other;
        return this.colorIndex == that.colorIndex && Float.compare(that.center, this.center) == 0 && Float.compare(that.width, this.width) == 0 && Double.compare(that.frequency, this.frequency) == 0 && this.phase == that.phase;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.colorIndex, this.center, this.width, this.frequency, this.phase);
    }
    
    public static class Parser implements TransformationParser<RainbowTransformation>
    {
        @Override
        public RainbowTransformation parse() {
            return new RainbowTransformation(null);
        }
    }
}
