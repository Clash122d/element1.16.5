// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.math.noise.NoiseGenerator;
import com.sk89q.worldedit.function.mask.NoiseFilter;
import com.sk89q.worldedit.math.noise.RandomNoise;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class NoiseMaskParser extends InputParser<Mask> implements AliasedParser
{
    private final List<String> aliases;
    
    public NoiseMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"%");
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of("%");
        }
        if (input.charAt(0) != '%') {
            return Stream.empty();
        }
        return Stream.of(new String[] { "%10", "%25", "%50", "%75" }).filter(s -> s.startsWith(input));
    }
    
    @Override
    public Mask parseFromInput(String input, final ParserContext context) {
        if (!input.startsWith("%")) {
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
        final int i = Integer.parseInt(input);
        return new NoiseFilter(new RandomNoise(), i / 100.0);
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
}
