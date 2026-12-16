// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import java.util.regex.MatchResult;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.Objects;
import net.kyori.adventure.util.IntFunction2;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.Contract;
import java.util.regex.Pattern;
import net.kyori.examination.Examinable;
import net.kyori.adventure.util.Buildable;

public interface TextReplacementConfig extends Buildable<TextReplacementConfig, Builder>, Examinable
{
    default Builder builder() {
        return new TextReplacementConfigImpl.Builder();
    }
    
    Pattern matchPattern();
    
    public interface Builder extends Buildable.Builder<TextReplacementConfig>
    {
        @Contract("_ -> this")
        default Builder matchLiteral(final String literal) {
            return this.match(Pattern.compile(literal, 16));
        }
        
        @Contract("_ -> this")
        default Builder match(@RegExp final String pattern) {
            return this.match(Pattern.compile(pattern));
        }
        
        @Contract("_ -> this")
        Builder match(final Pattern pattern);
        
        @Contract("-> this")
        default Builder once() {
            return this.times(1);
        }
        
        @Contract("_ -> this")
        default Builder times(final int times) {
            return this.condition((index, replaced) -> (replaced < times) ? PatternReplacementResult.REPLACE : PatternReplacementResult.STOP);
        }
        
        @Contract("_ -> this")
        Builder condition(final IntFunction2<PatternReplacementResult> condition);
        
        @Contract("_ -> this")
        default Builder replacement(final String replacement) {
            Objects.requireNonNull(replacement, "replacement");
            return this.replacement(builder -> builder.content(replacement));
        }
        
        @Contract("_ -> this")
        default Builder replacement(final ComponentLike replacement) {
            final Component baked = (replacement == null) ? null : replacement.asComponent();
            return this.replacement((result, input) -> baked);
        }
        
        @Contract("_ -> this")
        default Builder replacement(final Function<TextComponent.Builder, ComponentLike> replacement) {
            Objects.requireNonNull(replacement, "replacement");
            return this.replacement((result, input) -> replacement.apply(input));
        }
        
        @Contract("_ -> this")
        Builder replacement(final BiFunction<MatchResult, TextComponent.Builder, ComponentLike> replacement);
    }
}
