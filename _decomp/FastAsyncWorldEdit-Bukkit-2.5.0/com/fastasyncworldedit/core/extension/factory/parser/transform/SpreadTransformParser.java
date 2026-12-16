// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.transform;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.transform.RandomOffsetTransform;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class SpreadTransformParser extends RichParser<ResettableExtent>
{
    public SpreadTransformParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#spread", "#randomoffset" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index < 3) {
            return SuggestionHelper.suggestPositiveIntegers(argumentInput);
        }
        if (index == 3) {
            return this.worldEdit.getTransformFactory().getSuggestions(argumentInput).stream();
        }
        return Stream.empty();
    }
    
    @Override
    protected ResettableExtent parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length != 3 && arguments.length != 4) {
            return null;
        }
        final int xOffset = Integer.parseInt(arguments[0]);
        final int yOffset = Integer.parseInt(arguments[1]);
        final int zOffset = Integer.parseInt(arguments[2]);
        final Extent extent = (arguments.length == 4) ? this.worldEdit.getTransformFactory().parseFromInput(arguments[3], context) : context.requireExtent();
        return new RandomOffsetTransform(extent, xOffset, yOffset, zOffset);
    }
}
