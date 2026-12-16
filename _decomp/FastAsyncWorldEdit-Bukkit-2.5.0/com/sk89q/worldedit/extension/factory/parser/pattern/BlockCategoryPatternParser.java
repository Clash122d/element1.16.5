// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.pattern;

import com.sk89q.worldedit.world.block.BlockState;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.function.pattern.RandomPattern;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.block.BlockCategory;
import java.util.Locale;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.InputParser;

public class BlockCategoryPatternParser extends InputParser<Pattern> implements AliasedParser
{
    public BlockCategoryPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        return SuggestionHelper.getBlockCategorySuggestions(input, true);
    }
    
    @Override
    public Pattern parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("##")) {
            return null;
        }
        String tag = input.substring(2).toLowerCase(Locale.ROOT);
        boolean anyState = false;
        if (tag.startsWith("*")) {
            tag = tag.substring(1);
            anyState = true;
        }
        final BlockCategory category = BlockCategory.REGISTRY.get(tag);
        if (category == null) {
            throw new InputParseException(Caption.of("worldedit.error.unknown-tag", TextComponent.of(tag)));
        }
        final RandomPattern randomPattern = new RandomPattern();
        final Set<BlockType> blocks = category.getAll();
        if (blocks.isEmpty()) {
            throw new InputParseException(Caption.of("worldedit.error.empty-tag", TextComponent.of(category.getId())));
        }
        if (anyState) {
            final BlockType blockType;
            blocks.stream().flatMap(blockType -> blockType.getAllStates().stream()).forEach(state -> randomPattern.add(state, 1.0));
        }
        else {
            for (final BlockType blockType : blocks) {
                randomPattern.add(blockType.getDefaultState(), 1.0);
            }
        }
        return randomPattern;
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return Collections.singletonList("##");
    }
}
