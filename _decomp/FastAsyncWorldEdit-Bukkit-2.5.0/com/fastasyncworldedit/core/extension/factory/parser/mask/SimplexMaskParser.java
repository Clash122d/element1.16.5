// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.function.mask.SimplexMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class SimplexMaskParser extends RichParser<Mask>
{
    private static final String SIMPLEX_PREFIX = "#simplex";
    
    public SimplexMaskParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#simplex" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index < 3) {
            return SuggestionHelper.suggestPositiveDoubles(argumentInput);
        }
        return Stream.empty();
    }
    
    @Override
    protected Mask parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length != 3) {
            return null;
        }
        double scale = Double.parseDouble(arguments[0]);
        double min = Double.parseDouble(arguments[1]);
        double max = Double.parseDouble(arguments[2]);
        scale = 1.0 / Math.max(1.0, scale);
        min = (min - 50.0) / 50.0;
        max = (max - 50.0) / 50.0;
        return new SimplexMask(scale, min, max);
    }
}
