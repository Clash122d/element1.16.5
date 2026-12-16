// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.function.mask.SolidBlockMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class SolidMaskParser extends SimpleInputParser<Mask>
{
    private final List<String> aliases;
    
    public SolidMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"#solid");
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
    
    @Override
    public Mask parseFromSimpleInput(final String input, final ParserContext context) throws InputParseException {
        return new SolidBlockMask(context.requireExtent());
    }
}
