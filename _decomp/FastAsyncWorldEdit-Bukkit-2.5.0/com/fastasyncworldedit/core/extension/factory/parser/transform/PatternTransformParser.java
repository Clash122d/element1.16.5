// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.transform;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.extent.transform.PatternTransform;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class PatternTransformParser extends RichParser<ResettableExtent>
{
    public PatternTransformParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#pattern" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index == 0) {
            return this.worldEdit.getPatternFactory().getSuggestions(argumentInput).stream();
        }
        if (index == 1) {
            return this.worldEdit.getTransformFactory().getSuggestions(argumentInput).stream();
        }
        return Stream.empty();
    }
    
    @Override
    protected ResettableExtent parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length > 2) {
            return null;
        }
        final Pattern pattern = this.worldEdit.getPatternFactory().parseFromInput(arguments[0], context);
        final Extent extent = (arguments.length == 2) ? this.worldEdit.getTransformFactory().parseFromInput(arguments[1], context) : context.requireExtent();
        return new PatternTransform(extent, pattern);
    }
}
