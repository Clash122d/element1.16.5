// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.function.mask.OffsetMask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class OffsetMaskParser extends InputParser<Mask> implements AliasedParser
{
    private final List<String> aliases;
    
    public OffsetMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)">", (Object)"<");
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of(new String[] { ">", "<" });
        }
        final char firstChar = input.charAt(0);
        if (firstChar != '>' && firstChar != '<') {
            return Stream.empty();
        }
        return this.worldEdit.getMaskFactory().getSuggestions(input.substring(1)).stream().map(s -> firstChar + s);
    }
    
    @Override
    public Mask parseFromInput(final String input, final ParserContext context) throws InputParseException {
        final char firstChar = input.charAt(0);
        if (firstChar != '>' && firstChar != '<') {
            return null;
        }
        Mask submask;
        if (input.length() > 1) {
            submask = this.worldEdit.getMaskFactory().parseFromInput(input.substring(1), context);
        }
        else {
            submask = new ExistingBlockMask(context.requireExtent());
        }
        return new OffsetMask(submask, BlockVector3.at(0, (firstChar == '>') ? -1 : 1, 0), context.getMinY(), context.getMaxY());
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
}
