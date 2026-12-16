// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.Objects;
import java.util.Arrays;
import us.ajg0702.leaderboards.libs.kyori.adventure.util.ShadyPines;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import us.ajg0702.leaderboards.libs.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import us.ajg0702.leaderboards.libs.kyori.adventure.util.RGBLike;
import java.util.OptionalDouble;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.Tag;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.Context;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.format.TextColor;
import us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class GradientTag extends AbstractColorChangingTag
{
    private static final String GRADIENT = "gradient";
    static final TagResolver RESOLVER;
    private int index;
    private int colorIndex;
    private float factorStep;
    private final TextColor[] colors;
    private float phase;
    private final boolean negativePhase;
    
    static Tag create(final ArgumentQueue args, final Context ctx) {
        float phase = 0.0f;
        List<TextColor> textColors;
        if (args.hasNext()) {
            textColors = new ArrayList<TextColor>();
            while (args.hasNext()) {
                final Tag.Argument arg = args.pop();
                if (!args.hasNext()) {
                    final OptionalDouble possiblePhase = arg.asDouble();
                    if (possiblePhase.isPresent()) {
                        phase = (float)possiblePhase.getAsDouble();
                        if (phase < -1.0f || phase > 1.0f) {
                            throw ctx.newException(String.format("Gradient phase is out of range (%s). Must be in the range [-1.0f, 1.0f] (inclusive).", phase), args);
                        }
                        break;
                    }
                }
                final TextColor parsedColor = ColorTagResolver.resolveColor(arg.value(), ctx);
                textColors.add(parsedColor);
            }
            if (textColors.size() < 2) {
                throw ctx.newException("Invalid gradient, not enough colors. Gradients must have at least two colors.", args);
            }
        }
        else {
            textColors = Collections.emptyList();
        }
        return new GradientTag(phase, textColors);
    }
    
    private GradientTag(final float phase, final List<TextColor> colors) {
        this.index = 0;
        this.colorIndex = 0;
        this.factorStep = 0.0f;
        if (phase < 0.0f) {
            this.negativePhase = true;
            this.phase = 1.0f + phase;
            Collections.reverse(colors);
        }
        else {
            this.negativePhase = false;
            this.phase = phase;
        }
        if (colors.isEmpty()) {
            this.colors = new TextColor[] { TextColor.color(16777215), TextColor.color(0) };
        }
        else {
            this.colors = colors.toArray(new TextColor[0]);
        }
    }
    
    @Override
    protected void init() {
        int sectorLength = this.size() / (this.colors.length - 1);
        if (sectorLength < 1) {
            sectorLength = 1;
        }
        this.factorStep = 1.0f / (sectorLength + this.index);
        this.phase *= sectorLength;
        this.index = 0;
    }
    
    @Override
    protected void advanceColor() {
        ++this.index;
        if (this.factorStep * this.index > 1.0f) {
            ++this.colorIndex;
            this.index = 0;
        }
    }
    
    @Override
    protected TextColor color() {
        float factor = this.factorStep * (this.index + this.phase);
        if (factor > 1.0f) {
            factor = 1.0f - (factor - 1.0f);
        }
        if (this.negativePhase && this.colors.length % 2 != 0) {
            return TextColor.lerp(factor, this.colors[this.colorIndex + 1], this.colors[this.colorIndex]);
        }
        return TextColor.lerp(factor, this.colors[this.colorIndex], this.colors[this.colorIndex + 1]);
    }
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("phase", this.phase), ExaminableProperty.of("colors", this.colors) });
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final GradientTag that = (GradientTag)other;
        return this.index == that.index && this.colorIndex == that.colorIndex && ShadyPines.equals(that.factorStep, this.factorStep) && this.phase == that.phase && Arrays.equals(this.colors, that.colors);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.index, this.colorIndex, this.factorStep, this.phase);
        result = 31 * result + Arrays.hashCode(this.colors);
        return result;
    }
    
    static {
        RESOLVER = TagResolver.resolver("gradient", GradientTag::create);
    }
}
