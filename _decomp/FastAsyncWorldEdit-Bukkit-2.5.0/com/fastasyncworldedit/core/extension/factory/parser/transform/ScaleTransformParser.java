// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.transform;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.transform.ScaleTransform;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class ScaleTransformParser extends RichParser<ResettableExtent>
{
    public ScaleTransformParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#scale" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index < 3) {
            return SuggestionHelper.suggestPositiveDoubles(argumentInput);
        }
        if (index == 3) {
            return this.worldEdit.getTransformFactory().getSuggestions(argumentInput).stream();
        }
        return Stream.empty();
    }
    
    @Override
    protected ResettableExtent parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        double zScale;
        double xScale;
        double yScale;
        Extent extent;
        if (arguments.length == 1) {
            yScale = (xScale = (zScale = Double.parseDouble(arguments[0])));
            extent = context.requireExtent();
        }
        else {
            if (arguments.length != 3 && arguments.length != 4) {
                return null;
            }
            xScale = Double.parseDouble(arguments[0]);
            yScale = Double.parseDouble(arguments[1]);
            zScale = Double.parseDouble(arguments[2]);
            extent = ((arguments.length == 4) ? this.worldEdit.getTransformFactory().parseFromInput(arguments[3], context) : context.requireExtent());
        }
        return new ScaleTransform(extent, xScale, yScale, zScale);
    }
}
