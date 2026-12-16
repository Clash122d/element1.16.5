// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory;

import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.Iterator;
import com.sk89q.util.StringUtil;
import java.util.HashSet;
import java.util.Set;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.internal.registry.InputParser;
import com.sk89q.worldedit.extension.factory.parser.DefaultBlockParser;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.internal.registry.AbstractFactory;

public class BlockFactory extends AbstractFactory<BaseBlock>
{
    public BlockFactory(final WorldEdit worldEdit) {
        super(worldEdit, new DefaultBlockParser(worldEdit));
    }
    
    public Set<BaseBlock> parseFromListInput(final String input, final ParserContext context) throws InputParseException {
        final Set<BaseBlock> blocks = new HashSet<BaseBlock>();
        for (final String token : StringUtil.split(input, ',', '[', ']')) {
            blocks.add(this.parseFromInput(token, context));
        }
        return blocks;
    }
}
