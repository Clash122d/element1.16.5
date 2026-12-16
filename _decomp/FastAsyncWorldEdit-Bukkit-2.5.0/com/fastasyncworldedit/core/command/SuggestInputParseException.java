// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.lang.reflect.InvocationTargetException;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.function.Supplier;
import com.sk89q.worldedit.extension.input.InputParseException;

public class SuggestInputParseException extends InputParseException
{
    private final InputParseException cause;
    private final Supplier<List<String>> getSuggestions;
    private String prefix;
    
    public SuggestInputParseException(final String msg, final String prefix, final Supplier<List<String>> getSuggestions) {
        this(new InputParseException(msg), prefix, getSuggestions);
    }
    
    public static SuggestInputParseException of(final Throwable other, final String prefix, final Supplier<List<String>> getSuggestions) {
        if (other instanceof final InputParseException ex) {
            return of(ex, prefix, getSuggestions);
        }
        return of(new InputParseException(other.getMessage()), prefix, getSuggestions);
    }
    
    public static SuggestInputParseException of(final InputParseException other, final String prefix, final Supplier<List<String>> getSuggestions) {
        if (other instanceof final SuggestInputParseException ex) {
            return ex;
        }
        return new SuggestInputParseException(other, prefix, getSuggestions);
    }
    
    public SuggestInputParseException(final InputParseException other, final String prefix, final Supplier<List<String>> getSuggestions) {
        super(other.getMessage());
        Preconditions.checkNotNull((Object)getSuggestions);
        Preconditions.checkNotNull((Object)other);
        this.cause = other;
        this.getSuggestions = getSuggestions;
        this.prefix = prefix;
    }
    
    public static SuggestInputParseException get(final InvocationTargetException e) {
        Throwable t = e;
        while (t.getCause() != null) {
            t = t.getCause();
            if (t instanceof final SuggestInputParseException ex) {
                return ex;
            }
        }
        return null;
    }
    
    public static SuggestInputParseException of(final String input, final List<Object> values) {
        throw new SuggestInputParseException("No value: " + input, input, () -> values.stream().map(Object::toString).filter(v -> v.startsWith(input)).collect(Collectors.toList()));
    }
    
    @Override
    public synchronized Throwable getCause() {
        return this.cause.getCause();
    }
    
    @Override
    public String getMessage() {
        return this.cause.getMessage();
    }
    
    public List<String> getSuggestions() {
        return this.getSuggestions.get();
    }
    
    public SuggestInputParseException prepend(final String input) {
        this.prefix = input + this.prefix;
        return this;
    }
}
