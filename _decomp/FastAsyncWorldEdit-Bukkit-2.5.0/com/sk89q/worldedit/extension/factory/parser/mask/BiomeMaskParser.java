// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.BiomeMask;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.google.common.base.Splitter;
import java.util.HashSet;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Set;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class BiomeMaskParser extends InputParser<Mask> implements AliasedParser
{
    private final List<String> aliases;
    
    public BiomeMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"$");
    }
    
    @Override
    public Stream<String> getSuggestions(String input) {
        if (input.isEmpty()) {
            return Stream.of("$");
        }
        if (input.charAt(0) != '$') {
            return Stream.empty();
        }
        input = input.substring(1);
        final int lastTermIdx = input.lastIndexOf(44);
        if (lastTermIdx <= 0) {
            return SuggestionHelper.getNamespacedRegistrySuggestions(BiomeType.REGISTRY, input).map(s -> "$" + s);
        }
        final String prev = input.substring(0, lastTermIdx);
        final Set<String> prevBiomes = Arrays.stream(prev.split(",", 0)).collect((Collector<? super String, ?, Set<String>>)Collectors.toSet());
        final String search = input.substring(lastTermIdx + 1);
        return SuggestionHelper.getNamespacedRegistrySuggestions(BiomeType.REGISTRY, search).filter(s -> !prevBiomes.contains(s)).map(s -> "$" + prev + s);
    }
    
    @Override
    public Mask parseFromInput(String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("$")) {
            return null;
        }
        if (input.charAt(1) == '[') {
            final int end = input.lastIndexOf(93);
            if (end == -1) {
                return null;
            }
            input = input.substring(2, end);
        }
        else {
            input = input.substring(1);
        }
        final Set<BiomeType> biomes = new HashSet<BiomeType>();
        for (final String biomeName : Splitter.on(",").split((CharSequence)input)) {
            final BiomeType biome = BiomeType.REGISTRY.get(biomeName);
            if (biome == null) {
                throw new NoMatchException(Caption.of("worldedit.error.unknown-biome", TextComponent.of(biomeName)));
            }
            biomes.add(biome);
        }
        return new BiomeMask(context.requireExtent(), biomes);
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
}
