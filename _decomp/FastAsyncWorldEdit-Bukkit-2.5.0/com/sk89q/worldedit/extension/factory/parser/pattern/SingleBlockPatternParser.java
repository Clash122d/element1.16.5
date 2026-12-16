// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.pattern;

import com.sk89q.worldedit.internal.registry.AbstractFactory;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.InputParser;

public class SingleBlockPatternParser extends InputParser<Pattern>
{
    public SingleBlockPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        return this.worldEdit.getBlockFactory().getSuggestions(input).stream();
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        return ((AbstractFactory<Pattern>)this.worldEdit.getBlockFactory()).parseFromInput(input, context);
    }
}
