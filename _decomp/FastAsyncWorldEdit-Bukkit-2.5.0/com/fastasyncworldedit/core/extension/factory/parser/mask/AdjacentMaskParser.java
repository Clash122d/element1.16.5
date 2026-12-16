// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.function.mask.AdjacentMask;
import com.fastasyncworldedit.core.function.mask.AdjacentAnyMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class AdjacentMaskParser extends RichParser<Mask>
{
    public AdjacentMaskParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "~" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index == 0) {
            return this.worldEdit.getMaskFactory().getSuggestions(argumentInput).stream();
        }
        if (index == 1 || index == 2) {
            return SuggestionHelper.suggestPositiveDoubles(argumentInput);
        }
        return Stream.empty();
    }
    
    @Override
    protected Mask parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length == 0) {
            return null;
        }
        final Mask subMask = this.worldEdit.getMaskFactory().parseFromInput(arguments[0], context);
        int min = (arguments.length > 1) ? Integer.parseInt(arguments[1]) : -1;
        int max = (arguments.length > 2) ? Integer.parseInt(arguments[2]) : -1;
        if (min == -1 && max == -1) {
            min = 1;
            max = 8;
        }
        else if (max == -1) {
            max = min;
        }
        if (max >= 8 && min == 1) {
            return new AdjacentAnyMask(subMask, context.getMinY(), context.getMaxY());
        }
        return new AdjacentMask(subMask, min, max);
    }
}
