// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.registry;

import java.util.Iterator;
import java.util.Locale;
import java.util.stream.Stream;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;

public abstract class SimpleInputParser<E> extends InputParser<E> implements AliasedParser
{
    protected SimpleInputParser(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Override
    public E parseFromInput(final String input, final ParserContext context) throws InputParseException {
        if (!this.getMatchedAliases().contains(input)) {
            return null;
        }
        return this.parseFromSimpleInput(input, context);
    }
    
    public abstract E parseFromSimpleInput(final String input, final ParserContext context) throws InputParseException;
    
    public String getPrimaryMatcher() {
        return this.getMatchedAliases().get(0);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        if (input.isEmpty()) {
            return Stream.of(this.getPrimaryMatcher());
        }
        final String prefix = input.toLowerCase(Locale.ROOT);
        for (final String alias : this.getMatchedAliases()) {
            if (alias.startsWith(prefix)) {
                return Stream.of(alias);
            }
        }
        return Stream.empty();
    }
}
