// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.pattern;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.util.TextureHolder;
import com.fastasyncworldedit.core.function.pattern.ShadePattern;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.Collections;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class LightenPatternParser extends SimpleInputParser<Pattern>
{
    private final List<String> aliases;
    
    public LightenPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = Collections.singletonList("#lighten");
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
    
    @Override
    public Pattern parseFromSimpleInput(final String input, final ParserContext context) throws InputParseException {
        return new ShadePattern(context.requireExtent(), context.requireSession(), false);
    }
}
