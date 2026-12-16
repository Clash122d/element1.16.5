// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.function.mask.BlockCategoryMask;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Locale;
import com.sk89q.worldedit.world.block.BlockCategory;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class BlockCategoryMaskParser extends InputParser<Mask>
{
    public BlockCategoryMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        return SuggestionHelper.getBlockCategorySuggestions(input, false);
    }
    
    @Override
    public Mask parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("##")) {
            return null;
        }
        final BlockCategory category = BlockCategory.REGISTRY.get(input.substring(2).toLowerCase(Locale.ROOT));
        if (category == null) {
            throw new InputParseException(Caption.of("fawe.error.unrecognised-tag", TextComponent.of(input.substring(2)), TextComponent.of("\\")));
        }
        return new BlockCategoryMask(context.requireExtent(), category);
    }
}
