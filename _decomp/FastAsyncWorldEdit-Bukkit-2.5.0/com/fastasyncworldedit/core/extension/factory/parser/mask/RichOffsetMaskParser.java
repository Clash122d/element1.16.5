// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.function.mask.OffsetMask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class RichOffsetMaskParser extends RichParser<Mask>
{
    public RichOffsetMaskParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#offset" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index < 3) {
            return SuggestionHelper.suggestPositiveIntegers(argumentInput);
        }
        if (index == 3) {
            return this.worldEdit.getMaskFactory().getSuggestions(argumentInput).stream();
        }
        return Stream.empty();
    }
    
    @Override
    protected Mask parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length != 4) {
            return null;
        }
        final int x = Integer.parseInt(arguments[0]);
        final int y = Integer.parseInt(arguments[1]);
        final int z = Integer.parseInt(arguments[2]);
        final Mask submask = this.worldEdit.getMaskFactory().parseFromInput(arguments[3], context);
        return new OffsetMask(submask, BlockVector3.at(x, y, z), context.getMinY(), context.getMaxY());
    }
}
