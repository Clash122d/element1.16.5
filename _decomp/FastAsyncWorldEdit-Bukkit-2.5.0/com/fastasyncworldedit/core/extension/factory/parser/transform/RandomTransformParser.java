// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.transform;

import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.Iterator;
import com.fastasyncworldedit.core.extent.transform.RandomTransform;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.List;
import com.sk89q.util.StringUtil;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.sk89q.worldedit.internal.registry.InputParser;

public class RandomTransformParser extends InputParser<ResettableExtent>
{
    public RandomTransformParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.empty();
        }
        final List<String> split = StringUtil.split(input, ',', '[', ']');
        if (split.size() == 1) {
            return Stream.empty();
        }
        final StringBuilder builder = new StringBuilder();
        for (int i = 0; i < split.size() - 1; ++i) {
            builder.append(split.get(i)).append(',');
        }
        final String previous = builder.toString();
        return this.worldEdit.getTransformFactory().getSuggestions(split.get(split.size() - 1)).stream().map(s -> previous + s);
    }
    
    @Override
    public ResettableExtent parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (input.isEmpty()) {
            return null;
        }
        final List<String> split = StringUtil.split(input, ',', '[', ']');
        if (split.size() == 1) {
            return null;
        }
        final RandomTransform randomTransform = new RandomTransform();
        for (final String s : split) {
            final ResettableExtent transform = this.worldEdit.getTransformFactory().parseFromInput(s, context);
            randomTransform.add(transform, 1.0);
        }
        return randomTransform;
    }
}
