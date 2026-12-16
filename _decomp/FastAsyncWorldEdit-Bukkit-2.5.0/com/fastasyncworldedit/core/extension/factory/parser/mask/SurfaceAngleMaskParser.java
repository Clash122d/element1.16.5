// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.function.mask.SurfaceAngleMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class SurfaceAngleMaskParser extends RichParser<Mask>
{
    public SurfaceAngleMaskParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#surfaceangle" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index <= 2) {
            return SuggestionHelper.suggestPositiveDoubles(argumentInput);
        }
        return Stream.empty();
    }
    
    public Mask parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length > 3) {
            return null;
        }
        final double min = Double.parseDouble(arguments[0]);
        final double max = Double.parseDouble(arguments[1]);
        final int size = (arguments.length > 2) ? Integer.parseInt(arguments[2]) : 1;
        return new SurfaceAngleMask(context.getExtent(), min, max, size);
    }
}
