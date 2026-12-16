// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.transform;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.extent.transform.LinearTransform;
import com.fastasyncworldedit.core.extent.transform.RandomTransform;
import com.sk89q.worldedit.extension.input.ParserContext;
import javax.annotation.Nonnull;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.extension.factory.parser.RichParser;

public class LinearTransformParser extends RichParser<ResettableExtent>
{
    public LinearTransformParser(final WorldEdit worldEdit) {
        super(worldEdit, new String[] { "#linear", "#l" });
    }
    
    @Override
    protected Stream<String> getSuggestions(final String argumentInput, final int index) {
        if (index == 0) {
            return this.worldEdit.getTransformFactory().getSuggestions(argumentInput).stream();
        }
        return Stream.empty();
    }
    
    @Override
    protected ResettableExtent parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException {
        if (arguments.length != 1) {
            return null;
        }
        final ResettableExtent inner = this.worldEdit.getTransformFactory().parseFromInput(arguments[0], context);
        if (inner instanceof final RandomTransform randomTransform) {
            return new LinearTransform(randomTransform.getExtents().toArray(new ResettableExtent[0]));
        }
        return inner;
    }
}
