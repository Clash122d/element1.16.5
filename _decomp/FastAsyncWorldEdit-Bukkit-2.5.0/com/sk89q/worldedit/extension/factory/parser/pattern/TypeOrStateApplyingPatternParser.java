// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.pattern;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.ExtentBufferedCompositePattern;
import com.sk89q.worldedit.extent.buffer.ExtentBuffer;
import com.sk89q.worldedit.function.pattern.StateApplyingPattern;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.HashMap;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.function.pattern.TypeApplyingPattern;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.stream.Stream;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.registry.InputParser;

public class TypeOrStateApplyingPatternParser extends InputParser<Pattern> implements AliasedParser
{
    public TypeOrStateApplyingPatternParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public Stream<String> getSuggestions(String input) {
        if (input.isEmpty()) {
            return Stream.of("^");
        }
        if (!input.startsWith("^")) {
            return Stream.empty();
        }
        input = input.substring(1);
        final String[] parts = input.split("\\[", 2);
        final String type = parts[0];
        if (parts.length == 1) {
            return this.worldEdit.getBlockFactory().getSuggestions(input).stream().map(s -> "^" + s);
        }
        if (type.isEmpty()) {
            return Stream.empty();
        }
        return SuggestionHelper.getBlockPropertySuggestions(type, parts[1]).map(s -> "^" + s);
    }
    
    @Override
    public Pattern parseFromInput(String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("^")) {
            return null;
        }
        final Extent extent = context.requireExtent();
        input = input.substring(1);
        final String[] parts = input.split("\\[", 2);
        final String type = parts[0];
        if (parts.length == 1) {
            return new TypeApplyingPattern(extent, this.worldEdit.getBlockFactory().parseFromInput(type, context).getBlockType().getDefaultState());
        }
        if (!parts[1].endsWith("]")) {
            throw new InputParseException(Caption.of("worldedit.error.parser.missing-rbracket", new Object[0]));
        }
        final String[] states = parts[1].substring(0, parts[1].length() - 1).split(",");
        final Map<String, String> statesToSet = new HashMap<String, String>();
        for (final String state : states) {
            if (state.isEmpty()) {
                throw new InputParseException(Caption.of("worldedit.error.parser.empty-state", new Object[0]));
            }
            final String[] propVal = state.split("=", 2);
            if (propVal.length != 2) {
                throw new InputParseException(Caption.of("worldedit.error.parser.missing-equals-separator", new Object[0]));
            }
            final String prop = propVal[0];
            if (prop.isEmpty()) {
                throw new InputParseException(Caption.of("worldedit.error.parser.empty-property", new Object[0]));
            }
            final String value = propVal[1];
            if (value.isEmpty()) {
                throw new InputParseException(Caption.of("worldedit.error.parser.empty-value", new Object[0]));
            }
            if (statesToSet.put(prop, value) != null) {
                throw new InputParseException(Caption.of("worldedit.error.parser.duplicate-property", TextComponent.of(prop)));
            }
        }
        if (type.isEmpty()) {
            return new StateApplyingPattern(extent, statesToSet);
        }
        final Extent buffer = new ExtentBuffer(extent);
        final Pattern typeApplier = new TypeApplyingPattern(buffer, this.worldEdit.getBlockFactory().parseFromInput(type, context).getBlockType().getDefaultState());
        final Pattern stateApplier = new StateApplyingPattern(buffer, statesToSet);
        return new ExtentBufferedCompositePattern(buffer, new Pattern[] { typeApplier, stateApplier });
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return Collections.singletonList("^");
    }
}
