// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.mask.RegionMask;
import com.sk89q.worldedit.session.request.RequestSelection;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.SimpleInputParser;

public class LazyRegionMaskParser extends SimpleInputParser<Mask>
{
    private final List<String> aliases;
    
    public LazyRegionMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"#dregion", (Object)"#dselection", (Object)"#dsel");
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
    
    @Override
    public Mask parseFromSimpleInput(final String input, final ParserContext context) {
        return new RegionMask(new RequestSelection());
    }
}
