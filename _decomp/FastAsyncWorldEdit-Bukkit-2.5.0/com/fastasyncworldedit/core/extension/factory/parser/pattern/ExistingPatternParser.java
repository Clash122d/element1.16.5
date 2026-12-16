// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.function.pattern.ExistingPattern;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.Collections;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class ExistingPatternParser extends SimpleInputParser<Pattern>
{
    private final List<String> aliases;
    
    public ExistingPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = Collections.singletonList("#existing");
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
    
    @Override
    public Pattern parseFromSimpleInput(final String input, final ParserContext context) throws InputParseException {
        return new ExistingPattern(context.requireExtent());
    }
}
