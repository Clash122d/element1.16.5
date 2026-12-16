// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.fastasyncworldedit.core.function.pattern.RelativePattern;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class RelativePatternParser extends RichParser<Pattern>
{
    public RelativePatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#relative", "#~", "#r", "#rel" });
    }
    
    public Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index == 0) {
            return this.worldEdit.getPatternFactory().getSuggestions(argumentInput).stream();
        }
        return Stream.empty();
    }
    
    public Pattern parseFromInput(@Nonnull final String[] input, final ParserContext context) throws InputParseException {
        if (input.length != 1) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[pattern] (e.g. " + this.getPrefix() + "[stone,dirt])")));
        }
        final Pattern inner = this.worldEdit.getPatternFactory().parseFromInput(input[0], context);
        return new RelativePattern(inner, context.getMinY(), context.getMaxY());
    }
}
