// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.fastasyncworldedit.core.util.TextureHolder;
import com.fastasyncworldedit.core.function.pattern.AngleColorPattern;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class AngleColorPatternParser extends RichParser<Pattern>
{
    public AngleColorPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#anglecolor", "#anglecolour" });
    }
    
    public Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index != 0) {
            return Stream.empty();
        }
        return SuggestionHelper.suggestPositiveIntegers(argumentInput);
    }
    
    public Pattern parseFromInput(@Nonnull final String[] input, final ParserContext context) throws InputParseException {
        if (input.length != 1) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[distance] (e.g. " + this.getPrefix() + "[10])")));
        }
        final int distance = Integer.parseInt(input[0]);
        return new AngleColorPattern(context.requireExtent(), context.requireSession(), distance);
    }
}
