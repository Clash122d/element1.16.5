// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.Objects;
import net.kyori.adventure.util.Buildable;
import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.util.IntFunction2;
import java.util.regex.MatchResult;
import java.util.function.BiFunction;
import java.util.regex.Pattern;

final class TextReplacementConfigImpl implements TextReplacementConfig
{
    private final Pattern matchPattern;
    private final BiFunction<MatchResult, TextComponent.Builder, ComponentLike> replacement;
    private final IntFunction2<PatternReplacementResult> continuer;
    
    TextReplacementConfigImpl(final Builder builder) {
        this.matchPattern = builder.matchPattern;
        this.replacement = builder.replacement;
        this.continuer = builder.continuer;
    }
    
    @Override
    public Pattern matchPattern() {
        return this.matchPattern;
    }
    
    TextReplacementRenderer.State createState() {
        return new TextReplacementRenderer.State(this.matchPattern, this.replacement, this.continuer);
    }
    
    @Override
    public TextReplacementConfig.Builder toBuilder() {
        return new Builder(this);
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("matchPattern", this.matchPattern), ExaminableProperty.of("replacement", this.replacement), ExaminableProperty.of("continuer", this.continuer) });
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
    
    static final class Builder implements TextReplacementConfig.Builder
    {
        Pattern matchPattern;
        BiFunction<MatchResult, TextComponent.Builder, ComponentLike> replacement;
        IntFunction2<PatternReplacementResult> continuer;
        
        Builder() {
            this.continuer = ((index, replacement) -> PatternReplacementResult.REPLACE);
        }
        
        Builder(final TextReplacementConfigImpl instance) {
            this.continuer = ((index, replacement) -> PatternReplacementResult.REPLACE);
            this.matchPattern = instance.matchPattern;
            this.replacement = instance.replacement;
            this.continuer = instance.continuer;
        }
        
        @Override
        public Builder match(final Pattern pattern) {
            this.matchPattern = Objects.requireNonNull(pattern, "pattern");
            return this;
        }
        
        @Override
        public Builder condition(final IntFunction2<PatternReplacementResult> condition) {
            this.continuer = Objects.requireNonNull(condition, "continuation");
            return this;
        }
        
        @Override
        public Builder replacement(final BiFunction<MatchResult, TextComponent.Builder, ComponentLike> replacement) {
            this.replacement = Objects.requireNonNull(replacement, "replacement");
            return this;
        }
        
        @Override
        public TextReplacementConfig build() {
            if (this.matchPattern == null) {
                throw new IllegalStateException("A pattern must be provided to match against");
            }
            if (this.replacement == null) {
                throw new IllegalStateException("A replacement action must be provided");
            }
            return new TextReplacementConfigImpl(this);
        }
    }
}
