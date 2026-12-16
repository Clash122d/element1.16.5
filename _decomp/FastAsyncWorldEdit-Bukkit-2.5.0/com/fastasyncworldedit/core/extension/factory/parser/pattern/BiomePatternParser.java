// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import javax.annotation.Nonnull;
import java.util.stream.Stream;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.function.pattern.BiomeApplyingPattern;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class BiomePatternParser extends RichParser<Pattern>
{
    private static final String BIOME_PREFIX = "$";
    
    public BiomePatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#biome", "$" });
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("$")) {
            return super.parseFromInput(input, context);
        }
        final String biomeId = input.substring(1);
        final BiomeType biomeType = BiomeTypes.get(biomeId);
        if (biomeType == null) {
            throw new NoMatchException(Caption.of("worldedit.error.unknown-biome", TextComponent.of(biomeId)));
        }
        return new BiomeApplyingPattern(context.requireExtent(), biomeType);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.startsWith("$")) {
            return BiomeType.REGISTRY.getSuggestions(input.substring(1)).map(biome -> "$" + biome);
        }
        return super.getSuggestions(input);
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index == 0) {
            return BiomeType.REGISTRY.getSuggestions(argumentInput);
        }
        return Stream.empty();
    }
    
    @Override
    protected Pattern parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length != 1) {
            throw new InputParseException(Caption.of("fawe.error.invalid-arguments", TextComponent.of("#biome[<biome>]")));
        }
        final BiomeType biomeType = BiomeTypes.get(arguments[0]);
        if (biomeType == null) {
            throw new NoMatchException(Caption.of("worldedit.error.unknown-biome", TextComponent.of(arguments[0])));
        }
        return new BiomeApplyingPattern(context.requireExtent(), biomeType);
    }
}
