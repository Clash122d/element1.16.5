// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.registry;

import java.util.stream.Stream;
import com.fastasyncworldedit.core.extension.factory.parser.AliasedParser;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.extension.input.InputParseException;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.NoMatchException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.Collections;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldedit.WorldEdit;

public abstract class AbstractFactory<E>
{
    protected final WorldEdit worldEdit;
    private final List<InputParser<E>> parsers;
    
    protected AbstractFactory(final WorldEdit worldEdit, final InputParser<E> defaultParser) {
        this.parsers = new ArrayList<InputParser<E>>();
        Preconditions.checkNotNull((Object)worldEdit);
        Preconditions.checkNotNull((Object)defaultParser);
        this.worldEdit = worldEdit;
        this.parsers.add(defaultParser);
    }
    
    public List<InputParser<E>> getParsers() {
        return Collections.unmodifiableList((List<? extends InputParser<E>>)this.parsers);
    }
    
    public E parseFromInput(final String input, final ParserContext context) throws InputParseException {
        for (final InputParser<E> parser : this.parsers) {
            final E match = parser.parseFromInput(input, context);
            if (match != null) {
                return match;
            }
        }
        throw new NoMatchException(Caption.of("worldedit.error.no-match", TextComponent.of(input)));
    }
    
    public List<String> getSuggestions(final String input) {
        return this.parsers.stream().flatMap(p -> p.getSuggestions(input)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public void register(final InputParser<E> inputParser) {
        Preconditions.checkNotNull((Object)inputParser);
        this.parsers.add(this.parsers.size() - 1, inputParser);
    }
    
    public boolean containsAlias(final String alias) {
        return this.parsers.stream().anyMatch(p -> p instanceof AliasedParser && ((AliasedParser)p).getMatchedAliases().contains(alias));
    }
}
