// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.placeholder;

import java.util.Set;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import org.by1337.blib.chat.placeholder.auto.PlaceholderFinder;
import java.util.HashMap;
import java.util.function.Supplier;
import java.util.Map;
import org.by1337.blib.chat.Placeholderable;

public class Placeholder implements Placeholderable
{
    public static final Placeholder EMPTY;
    protected final Map<String, Supplier<Object>> placeholders;
    
    public Placeholder() {
        this.placeholders = new HashMap<String, Supplier<Object>>();
        this.registerPlaceholders(PlaceholderFinder.findPlaceholders(this, this.getClass()).entrySet());
    }
    
    public void registerPlaceholder(@NotNull final String placeholder, final Supplier<Object> supplier) {
        this.placeholders.put(placeholder, supplier);
    }
    
    public void registerPlaceholders(final Placeholder placeholder) {
        this.registerPlaceholders(placeholder.placeholders.entrySet());
    }
    
    public void registerPlaceholders(final Collection<Map.Entry<String, Supplier<Object>>> list) {
        for (final Map.Entry<String, Supplier<Object>> entry : list) {
            this.registerPlaceholder(entry.getKey(), entry.getValue());
        }
    }
    
    public static Placeholder empty() {
        return Placeholder.EMPTY;
    }
    
    @Override
    public String replace(final String string) {
        final StringBuilder sb = new StringBuilder(string);
        for (final Map.Entry<String, Supplier<Object>> entry : this.placeholders.entrySet()) {
            final String placeholder = entry.getKey();
            final int len = placeholder.length();
            String replaceTo;
            for (int pos = sb.indexOf(placeholder); pos != -1; pos = sb.indexOf(placeholder, pos + replaceTo.length())) {
                replaceTo = String.valueOf(entry.getValue().get());
                sb.replace(pos, pos + len, replaceTo);
            }
        }
        return sb.toString();
    }
    
    public Set<Map.Entry<String, Supplier<Object>>> entrySet() {
        return this.placeholders.entrySet();
    }
    
    static {
        EMPTY = new Placeholder();
    }
}
