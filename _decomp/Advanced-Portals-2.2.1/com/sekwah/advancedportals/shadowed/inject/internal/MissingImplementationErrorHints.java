// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.primitives.Primitives;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import java.util.Optional;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import java.util.Formatter;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.Objects;
import com.sekwah.advancedportals.shadowed.inject.spi.BindingSourceRestriction;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;

final class MissingImplementationErrorHints
{
    private static final int MAX_MATCHING_TYPES_REPORTED = 3;
    private static final int MAX_RELATED_TYPES_REPORTED = 3;
    private static final ImmutableSet<Class<?>> COMMON_AMBIGUOUS_TYPES;
    
    private MissingImplementationErrorHints() {
    }
    
    static <T> ImmutableList<String> getSuggestions(final Key<T> key, final Injector injector) {
        final ImmutableList.Builder<String> suggestions = ImmutableList.builder();
        final TypeLiteral<T> type = key.getTypeLiteral();
        final Optional<String> missingImplementationSuggestion = BindingSourceRestriction.getMissingImplementationSuggestion(GuiceInternal.GUICE_INTERNAL, key);
        final ImmutableList.Builder<String> obj = suggestions;
        Objects.requireNonNull(obj);
        missingImplementationSuggestion.ifPresent(obj::add);
        final List<String> possibleMatches = new ArrayList<String>();
        final List<Binding<T>> sameTypes = injector.findBindingsByType(type);
        if (!sameTypes.isEmpty()) {
            suggestions.add("%nDid you mean?");
            for (int howMany = Math.min(sameTypes.size(), 3), i = 0; i < howMany; ++i) {
                suggestions.add(Messages.format("%n    * %s", sameTypes.get(i).getKey()));
            }
            final int remaining = sameTypes.size() - 3;
            if (remaining > 0) {
                final String plural = (remaining == 1) ? "" : "s";
                suggestions.add(Messages.format("%n    %d more binding%s with other annotations.", remaining, plural));
            }
            suggestions.add("%n");
        }
        else {
            final String want = type.toString();
            final Map<Key<?>, Binding<?>> bindingMap = injector.getAllBindings();
            for (final Key<?> bindingKey : bindingMap.keySet()) {
                final String have = bindingKey.getTypeLiteral().toString();
                if (have.contains(want) || want.contains(have)) {
                    final Formatter fmt = new Formatter();
                    fmt.format("%s bound ", Messages.convert(bindingKey));
                    new SourceFormatter(bindingMap.get(bindingKey).getSource(), fmt, false).format();
                    possibleMatches.add(fmt.toString());
                    if (possibleMatches.size() > 3) {
                        break;
                    }
                    continue;
                }
            }
            if (!possibleMatches.isEmpty() && possibleMatches.size() <= 3) {
                suggestions.add("%nDid you mean?");
                for (final String possibleMatch : possibleMatches) {
                    suggestions.add(Messages.format("%n    %s", possibleMatch));
                }
            }
        }
        if (sameTypes.isEmpty() && possibleMatches.isEmpty() && key.getAnnotationType() == null && MissingImplementationErrorHints.COMMON_AMBIGUOUS_TYPES.contains(key.getTypeLiteral().getRawType())) {
            suggestions.add("%nThe key seems very generic, did you forget an annotation?");
        }
        return suggestions.build();
    }
    
    static {
        COMMON_AMBIGUOUS_TYPES = ImmutableSet.builder().add(Object.class).add((Class<Object>)String.class).addAll((Iterable<? extends Class<Object>>)Primitives.allWrapperTypes()).build();
    }
}
