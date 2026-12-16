// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.fastasyncworldedit.core.function.pattern.SolidRandomOffsetPattern;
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

public class SolidRandomOffsetPatternParser extends RichParser<Pattern>
{
    public SolidRandomOffsetPatternParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#solidspread" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        return switch (index) {
            case 0 -> this.worldEdit.getPatternFactory().getSuggestions(argumentInput).stream();
            case 1,  2,  3 -> SuggestionHelper.suggestPositiveIntegers(argumentInput);
            default -> Stream.empty();
        };
    }
    
    @Override
    protected Pattern parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length != 2 && arguments.length != 4) {
            throw new InputParseException(Caption.of("fawe.error.command.syntax", TextComponent.of(this.getPrefix() + "[pattern] (e.g. " + this.getPrefix() + "[stone][2][0][4])")));
        }
        final Pattern inner = this.worldEdit.getPatternFactory().parseFromInput(arguments[0], context);
        int x;
        int y;
        int z;
        if (arguments.length == 4) {
            x = Integer.parseInt(arguments[1]);
            y = Integer.parseInt(arguments[2]);
            z = Integer.parseInt(arguments[3]);
        }
        else {
            y = (x = (z = Integer.parseInt(arguments[1])));
        }
        return new SolidRandomOffsetPattern(inner, x, y, z, context.getMinY(), context.getMaxY());
    }
}
