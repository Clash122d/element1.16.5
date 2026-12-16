// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Map;
import com.sk89q.worldedit.function.mask.BlockStateMask;
import com.google.common.base.Splitter;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class BlockStateMaskParser extends InputParser<Mask> implements AliasedParser
{
    private final List<String> aliases;
    
    public BlockStateMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"^", (Object)"^=");
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of(new String[] { "^[", "^=[" });
        }
        return Stream.of(new String[] { "^[", "^=[" }).filter(s -> s.startsWith(input));
    }
    
    @Override
    public Mask parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if ((!input.startsWith("^[") && !input.startsWith("^=[")) || !input.endsWith("]")) {
            return null;
        }
        final boolean strict = input.charAt(1) == '=';
        final String states = input.substring(2 + (strict ? 1 : 0), input.length() - 1);
        try {
            return new BlockStateMask(context.requireExtent(), Splitter.on(',').omitEmptyStrings().trimResults().withKeyValueSeparator('=').split((CharSequence)states), strict);
        }
        catch (final Exception e) {
            throw new InputParseException(Caption.of("worldedit.error.parser.bad-state-format", TextComponent.of(String.valueOf(e))));
        }
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
}
