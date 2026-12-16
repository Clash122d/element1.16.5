// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.function.mask.RegionMask;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class RegionMaskParser extends SimpleInputParser<Mask>
{
    private final List<String> aliases;
    
    public RegionMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"#region", (Object)"#selection", (Object)"#sel");
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
    
    @Override
    public Mask parseFromSimpleInput(final String input, final ParserContext context) throws InputParseException {
        try {
            return new RegionMask(context.requireSession().getSelection(context.requireWorld()).clone());
        }
        catch (final IncompleteRegionException e) {
            throw new InputParseException(Caption.of("worldedit.error.incomplete-region", new Object[0]));
        }
    }
}
