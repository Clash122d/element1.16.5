// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation.inbuild;

import net.kyori.adventure.text.minimessage.transformation.TransformationParser;
import java.util.Objects;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.PrimitiveIterator;
import net.kyori.adventure.text.minimessage.transformation.Transformation;
import java.util.Deque;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import java.util.Collections;
import java.util.Arrays;
import java.util.Locale;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.parser.ParsingException;
import net.kyori.adventure.text.minimessage.parser.TokenType;
import java.util.ArrayList;
import net.kyori.adventure.text.minimessage.parser.Token;
import java.util.List;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.minimessage.transformation.Inserting;
import net.kyori.adventure.text.minimessage.transformation.OneTimeTransformation;

public final class GradientTransformation extends OneTimeTransformation implements Inserting
{
    private int index;
    private int colorIndex;
    private float factorStep;
    private TextColor[] colors;
    private float phase;
    private boolean negativePhase;
    
    public static boolean canParse(final String name) {
        return name.equalsIgnoreCase("gradient");
    }
    
    private GradientTransformation() {
        this.index = 0;
        this.colorIndex = 0;
        this.factorStep = 0.0f;
        this.phase = 0.0f;
        this.negativePhase = false;
    }
    
    @Override
    public void load(final String name, final List<Token> args) {
        super.load(name, args);
        if (!args.isEmpty()) {
            final List<TextColor> textColors = new ArrayList<TextColor>();
            for (int i = 0; i < args.size(); ++i) {
                final Token arg = args.get(i);
                if (arg.type() == TokenType.STRING) {
                    if (i == args.size() - 1) {
                        try {
                            this.phase = Float.parseFloat(arg.value());
                            if (this.phase < -1.0f || this.phase > 1.0f) {
                                throw new ParsingException(String.format("Gradient phase is out of range (%s). Must be in the range [-1.0f, 1.0f] (inclusive).", this.phase), -1);
                            }
                            if (this.phase < 0.0f) {
                                this.negativePhase = true;
                                ++this.phase;
                            }
                            break;
                        }
                        catch (final NumberFormatException ex) {}
                    }
                    TextColor parsedColor;
                    if (arg.value().charAt(0) == '#') {
                        parsedColor = TextColor.fromHexString(arg.value());
                    }
                    else {
                        parsedColor = NamedTextColor.NAMES.value(arg.value().toLowerCase(Locale.ROOT));
                    }
                    if (parsedColor == null) {
                        throw new ParsingException(String.format("Unable to parse a color from '%s'. Please use NamedTextColors or Hex colors.", arg.value()), -1);
                    }
                    textColors.add(parsedColor);
                }
            }
            if (textColors.size() < 2) {
                throw new ParsingException("Invalid gradient, not enough colors. Gradients must have at least two colors.", -1);
            }
            this.colors = textColors.toArray(new TextColor[0]);
            if (this.negativePhase) {
                Collections.reverse(Arrays.asList(this.colors));
            }
        }
        else {
            this.colors = new TextColor[] { TextColor.fromHexString("#ffffff"), TextColor.fromHexString("#000000") };
        }
    }
    
    @Override
    public Component applyOneTime(final Component current, final TextComponent.Builder parent, final Deque<Transformation> transformations) {
        if (current instanceof TextComponent) {
            final TextComponent textComponent = (TextComponent)current;
            final String content = textComponent.content();
            final int size = content.length();
            final int sectorLength = size / (this.colors.length - 1);
            this.factorStep = 1.0f / (sectorLength + this.index);
            this.phase *= sectorLength;
            this.index = 0;
            final char[] holder = new char[2];
            final PrimitiveIterator.OfInt it = content.codePoints().iterator();
            while (it.hasNext()) {
                final int charSize = Character.toChars(it.nextInt(), holder, 0);
                Component comp = Component.text(new String(holder, 0, charSize));
                comp = this.merge(comp, current);
                comp = comp.color(this.color());
                parent.append(comp);
            }
            return null;
        }
        throw new ParsingException("Expected TextComponent, got: " + current.getClass().toString(), -1);
    }
    
    private TextColor color() {
        if (this.factorStep * this.index > 1.0f) {
            ++this.colorIndex;
            this.index = 0;
        }
        float factor = this.factorStep * (this.index++ + this.phase);
        if (factor > 1.0f) {
            factor = 1.0f - (factor - 1.0f);
        }
        if (this.negativePhase && this.colors.length % 2 != 0) {
            return this.interpolate(this.colors[this.colorIndex + 1], this.colors[this.colorIndex], factor);
        }
        return this.interpolate(this.colors[this.colorIndex], this.colors[this.colorIndex + 1], factor);
    }
    
    private TextColor interpolate(final TextColor color1, final TextColor color2, final float factor) {
        return TextColor.color(Math.round(color1.red() + factor * (color2.red() - color1.red())), Math.round(color1.green() + factor * (color2.green() - color1.green())), Math.round(color1.blue() + factor * (color2.blue() - color1.blue())));
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("phase", this.phase), ExaminableProperty.of("colors", this.colors) });
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final GradientTransformation that = (GradientTransformation)other;
        return this.index == that.index && this.colorIndex == that.colorIndex && Float.compare(that.factorStep, this.factorStep) == 0 && this.phase == that.phase && Arrays.equals(this.colors, that.colors);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.index, this.colorIndex, this.factorStep, this.phase);
        result = 31 * result + Arrays.hashCode(this.colors);
        return result;
    }
    
    public static class Parser implements TransformationParser<GradientTransformation>
    {
        @Override
        public GradientTransformation parse() {
            return new GradientTransformation(null);
        }
    }
}
