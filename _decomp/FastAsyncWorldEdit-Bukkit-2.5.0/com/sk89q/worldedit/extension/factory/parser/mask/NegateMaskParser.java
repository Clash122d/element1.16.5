// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.factory.parser.mask;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.WorldEdit;
import java.util.List;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.registry.InputParser;

public class NegateMaskParser extends InputParser<Mask> implements AliasedParser
{
    private final List<String> aliases;
    
    public NegateMaskParser(final WorldEdit worldEdit) {
        super(worldEdit);
        this.aliases = (List<String>)ImmutableList.of((Object)"!");
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of("!");
        }
        if (input.charAt(0) != '!') {
            return Stream.empty();
        }
        return this.worldEdit.getMaskFactory().getSuggestions(input.substring(1)).stream().map(s -> "!" + s);
    }
    
    @Override
    public Mask parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (!input.startsWith("!")) {
            return null;
        }
        if (input.length() > 1) {
            return Masks.negate(this.worldEdit.getMaskFactory().parseFromInput(input.substring(1), context));
        }
        throw new InputParseException(Caption.of("worldedit.error.parser.negate-nothing", new Object[0]));
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return this.aliases;
    }
}
