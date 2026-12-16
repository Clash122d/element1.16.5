// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.function.pattern.MaskedPattern;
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

public class MaskedPatternParser extends RichParser<Pattern>
{
    public MaskedPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#mask" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        return switch (index) {
            case 0 -> this.worldEdit.getMaskFactory().getSuggestions(argumentInput).stream();
            case 1,  2 -> this.worldEdit.getPatternFactory().getSuggestions(argumentInput).stream();
            default -> Stream.empty();
        };
    }
    
    @Override
    protected Pattern parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length != 3) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[mask][pattern][pattern] (e.g. " + this.getPrefix() + "[oak_planks][dirt][stone])")));
        }
        final Mask mask = this.worldEdit.getMaskFactory().parseFromInput(arguments[0], context);
        final Pattern inner1 = this.worldEdit.getPatternFactory().parseFromInput(arguments[1], context);
        final Pattern inner2 = this.worldEdit.getPatternFactory().parseFromInput(arguments[2], context);
        return new MaskedPattern(mask, inner1, inner2);
    }
}
