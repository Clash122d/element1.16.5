// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.fastasyncworldedit.core.math.random.SimpleRandom;
import com.fastasyncworldedit.core.math.random.NoiseRandom;
import com.sk89q.worldedit.function.pattern.RandomPattern;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.math.noise.NoiseGenerator;
import java.util.function.Supplier;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public abstract class NoisePatternParser extends RichParser<Pattern>
{
    private final String name;
    private final Supplier<NoiseGenerator> generatorSupplier;
    
    protected NoisePatternParser(final WorldEdit worldEdit, final String name, final Supplier<NoiseGenerator> generatorSupplier) {
        super(worldEdit, new String[] { "#" + name });
        this.name = name;
        this.generatorSupplier = generatorSupplier;
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index == 0) {
            return SuggestionHelper.suggestPositiveDoubles(argumentInput);
        }
        if (index == 1) {
            return this.worldEdit.getPatternFactory().getSuggestions(argumentInput).stream();
        }
        return Stream.empty();
    }
    
    @Override
    protected Pattern parseFromInput(@Nonnull final String[] arguments, final ParserContext context) {
        if (arguments.length != 2) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[scale][pattern] (e.g. " + this.getPrefix() + "[5][dirt,stone])")));
        }
        final double scale = this.parseScale(arguments[0]);
        final Pattern inner = this.worldEdit.getPatternFactory().parseFromInput(arguments[1], context);
        if (inner instanceof final RandomPattern randomPattern) {
            return new RandomPattern(new NoiseRandom(this.generatorSupplier.get(), scale), randomPattern);
        }
        if (inner instanceof BlockStateHolder) {
            return inner;
        }
        throw new InputParseException(TextComponent.of("Pattern " + inner.getClass().getSimpleName() + " cannot be used with #" + this.name));
    }
    
    protected double parseScale(final String argument) {
        final double scale = Double.parseDouble(argument);
        return 1.0 / Math.max(1.0, scale);
    }
}
