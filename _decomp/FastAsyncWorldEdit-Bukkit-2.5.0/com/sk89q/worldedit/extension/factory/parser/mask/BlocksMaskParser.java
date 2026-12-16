// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import java.util.Set;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.BlockMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class BlocksMaskParser extends InputParser<Mask>
{
    public BlocksMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        return this.worldEdit.getBlockFactory().getSuggestions(input).stream();
    }
    
    @Override
    public Mask parseFromInput(final String component, final ParserContext context) throws InputParseException {
        final ParserContext tempContext = new ParserContext(context);
        tempContext.setRestricted(false);
        tempContext.setPreferringWildcard(true);
        try {
            final Set<BaseBlock> holders = this.worldEdit.getBlockFactory().parseFromListInput(component, tempContext);
            if (holders.isEmpty()) {
                return null;
            }
            return new BlockMask(context.requireExtent(), holders);
        }
        catch (final InputParseException e) {
            return null;
        }
    }
}
