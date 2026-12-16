// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class FalseMaskParser extends SimpleInputParser<Mask>
{
    private final List<String> aliases;
    
    public FalseMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"#false");
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
    
    @Override
    public Mask parseFromSimpleInput(final String input, final ParserContext context) {
        return Masks.alwaysFalse();
    }
}
