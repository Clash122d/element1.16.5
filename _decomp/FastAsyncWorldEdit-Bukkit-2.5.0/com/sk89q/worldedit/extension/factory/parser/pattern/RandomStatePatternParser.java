// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.pattern;

import java.util.Collections;
import java.util.List;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.function.pattern.RandomStatePattern;
import com.sk89q.worldedit.world.block.FuzzyBlockState;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.InputParser;

public class RandomStatePatternParser extends InputParser<Pattern> implements AliasedParser
{
    public RandomStatePatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of("*");
        }
        if (!input.startsWith("*")) {
            return Stream.empty();
        }
        return this.worldEdit.getBlockFactory().getSuggestions(input.substring(1)).stream().map(s -> "*" + s);
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("*")) {
            return null;
        }
        final boolean wasFuzzy = context.isPreferringWildcard();
        context.setPreferringWildcard(true);
        final BaseBlock block = this.worldEdit.getBlockFactory().parseFromInput(input.substring(1), context);
        context.setPreferringWildcard(wasFuzzy);
        if (block.getStates().size() == block.getBlockType().getPropertyMap().size()) {
            return block;
        }
        if (block.toImmutableState() instanceof final FuzzyBlockState fuzzyBlockState) {
            return new RandomStatePattern(fuzzyBlockState);
        }
        return null;
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return Collections.singletonList("*");
    }
}
