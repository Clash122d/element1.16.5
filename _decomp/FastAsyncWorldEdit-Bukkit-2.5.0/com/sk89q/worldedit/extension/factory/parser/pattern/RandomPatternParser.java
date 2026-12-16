// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.pattern;

import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.function.pattern.RandomPattern;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.List;
import com.sk89q.util.StringUtil;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.InputParser;

public class RandomPatternParser extends InputParser<Pattern>
{
    private static final java.util.regex.Pattern regex;
    
    public RandomPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        final List<String> patterns = StringUtil.split(input, ',', '[', ']');
        if (patterns.isEmpty()) {
            return Stream.empty();
        }
        String percent = null;
        String token = patterns.get(patterns.size() - 1);
        if (RandomPatternParser.regex.matcher(token).matches()) {
            final String[] p = token.split("%", 2);
            percent = p[0];
            token = p[1];
        }
        else if (patterns.size() == 1) {
            return Stream.empty();
        }
        final String previous = (patterns.size() == 1) ? "" : String.join(",", patterns.subList(0, patterns.size() - 1));
        final String prefix = previous + ((percent == null) ? "" : percent);
        final List<String> innerSuggestions = this.worldEdit.getPatternFactory().getSuggestions(token);
        return innerSuggestions.stream().map(s -> prefix + s);
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        final RandomPattern randomPattern = new RandomPattern();
        final List<String> patterns = StringUtil.split(input, ',', '[', ']');
        if (patterns.size() == 1) {
            return null;
        }
        for (final String token : patterns) {
            double chance;
            Pattern innerPattern;
            if (token.matches("[0-9]+(\\.[0-9]*)?%.*")) {
                final String[] p = token.split("%", 2);
                if (p.length < 2) {
                    throw new InputParseException(Caption.of("worldedit.error.parser.missing-random-type", TextComponent.of(input)));
                }
                chance = Double.parseDouble(p[0]);
                innerPattern = this.worldEdit.getPatternFactory().parseFromInput(p[1], context);
            }
            else {
                chance = 1.0;
                innerPattern = this.worldEdit.getPatternFactory().parseFromInput(token, context);
            }
            randomPattern.add(innerPattern, chance);
        }
        return randomPattern;
    }
    
    static {
        regex = java.util.regex.Pattern.compile("[0-9]+(\\.[0-9]*)?%.*");
    }
}
