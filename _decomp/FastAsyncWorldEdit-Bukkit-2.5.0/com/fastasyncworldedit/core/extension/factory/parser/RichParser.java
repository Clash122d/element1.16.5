// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.factory.parser;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.ArrayList;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.extension.input.ParserContext;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import java.util.function.Function;
import javax.annotation.Nonnull;
import java.util.function.Predicate;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.internal.registry.InputParser;

public abstract class RichParser<E> extends InputParser<E> implements AliasedParser
{
    private final String[] prefixes;
    
    protected RichParser(final WorldEdit worldEdit, final String... aliases) {
        super(worldEdit);
        Preconditions.checkArgument(aliases.length >= 1, (Object)"Aliases may not be empty");
        this.prefixes = aliases;
    }
    
    @Nonnull
    private static Predicate<String> validPrefix(final String other) {
        return prefix -> {
            if (prefix.length() > other.length()) {
                return prefix.startsWith(other);
            }
            else {
                final int i = other.indexOf(91);
                if (i == -1) {
                    return other.equals(prefix);
                }
                else {
                    return other.substring(0, i).equals(prefix);
                }
            }
        };
    }
    
    @Nonnull
    private Function<String, Stream<? extends String>> extractArguments(final String input) {
        return (Function<String, Stream<? extends String>>)(prefix -> {
            if (input.length() > prefix.length() && input.startsWith(prefix)) {
                final String[] strings = this.extractArguments(input.substring(prefix.length()), false);
                final StringBuilder builder = new StringBuilder();
                for (int i = 0; i < strings.length - 1; ++i) {
                    builder.append('[').append(strings[i]).append(']');
                }
                final String previous = prefix + builder;
                return this.getSuggestions(strings[strings.length - 1], strings.length - 1).map(suggestion -> previous + "[" + suggestion);
            }
            else {
                return (Stream<Object>)Stream.of(prefix);
            }
        });
    }
    
    public String getPrefix() {
        return this.prefixes[0];
    }
    
    @Override
    public List<String> getMatchedAliases() {
        return Arrays.asList(this.prefixes);
    }
    
    @Override
    public Stream<String> getSuggestions(final String input) {
        return Arrays.stream(this.prefixes).filter(validPrefix(input)).flatMap((Function<? super String, ? extends Stream<? extends String>>)this.extractArguments(input));
    }
    
    @Override
    public E parseFromInput(final String input, final ParserContext context) throws InputParseException {
        final int i = input.indexOf(91);
        if (i == -1) {
            return null;
        }
        final String inputPrefix = input.substring(0, i);
        for (final String prefix : this.prefixes) {
            if (inputPrefix.equals(prefix)) {
                final String[] arguments = this.extractArguments(input.substring(prefix.length()), true);
                return this.parseFromInput(arguments, context);
            }
        }
        return null;
    }
    
    protected abstract Stream<String> getSuggestions(final String argumentInput, final int index);
    
    protected abstract E parseFromInput(@Nonnull final String[] arguments, final ParserContext context) throws InputParseException;
    
    protected String[] extractArguments(final String input, final boolean requireClosing) throws InputParseException {
        int open = 0;
        int openIndex = 0;
        int i = 0;
        final List<String> arguments = new ArrayList<String>();
        while (i < input.length()) {
            if (input.charAt(i) == '[' && open++ == 0) {
                openIndex = i;
            }
            if (input.charAt(i) == ']' && --open == 0) {
                arguments.add(input.substring(openIndex + 1, i));
            }
            ++i;
        }
        if (!requireClosing) {
            if (open > 0) {
                arguments.add(input.substring(openIndex + 1));
            }
            else {
                final int last = input.lastIndexOf(93);
                if (last != -1) {
                    arguments.add(input.substring(last));
                }
            }
        }
        if (requireClosing && open != 0) {
            throw new InputParseException(Caption.of("fawe.error.invalid-bracketing", TextComponent.of("'[' or ']'?")));
        }
        return arguments.toArray(new String[0]);
    }
}
