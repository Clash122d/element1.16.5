// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser.mask;

import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.fastasyncworldedit.core.function.mask.WallMask;
import com.sk89q.worldedit.function.mask.BlockMask;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class WallMaskParser extends SimpleInputParser<Mask>
{
    private static final List<String> aliases;
    
    public WallMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return WallMaskParser.aliases;
    }
    
    @Override
    public Mask parseFromSimpleInput(final String input, final ParserContext context) throws InputParseException {
        return new MaskIntersection(new Mask[] { new ExistingBlockMask(context.getExtent()), new WallMask(new BlockMask(context.getExtent(), new BaseBlock[] { BlockTypes.AIR.getDefaultState().toBaseBlock() }), 1, 8) });
    }
    
    static {
        aliases = (List)ImmutableList.of((Object)"#wall");
    }
}
