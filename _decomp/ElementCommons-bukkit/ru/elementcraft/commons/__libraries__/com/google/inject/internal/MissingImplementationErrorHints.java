// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.primitives.Primitives;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.UntargettedBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingSourceRestriction;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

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
        final ImmutableList<Binding<T>> sameTypes = injector.findBindingsByType(type).stream().filter(b -> !(b instanceof UntargettedBinding)).collect((Collector<? super Object, ?, ImmutableList<Binding<T>>>)ImmutableList.toImmutableList());
        if (!sameTypes.isEmpty()) {
            suggestions.add("\nDid you mean?");
            for (int howMany = Math.min(sameTypes.size(), 3), i = 0; i < howMany; ++i) {
                final Key<?> bindingKey = sameTypes.get(i).getKey();
                suggestions.add(Messages.format("\n    * %s", formatSuggestion(bindingKey, injector.getExistingBinding(bindingKey))));
            }
            final int remaining = sameTypes.size() - 3;
            if (remaining > 0) {
                final String plural = (remaining == 1) ? "" : "s";
                suggestions.add(Messages.format("\n    * %d more binding%s with other annotations.", remaining, plural));
            }
        }
        else {
            final String want = type.toString();
            final Map<Key<?>, Binding<?>> bindingMap = injector.getAllBindings();
            for (final Key<?> bindingKey2 : bindingMap.keySet()) {
                final Binding<?> binding = bindingMap.get(bindingKey2);
                if (binding instanceof UntargettedBinding) {
                    continue;
                }
                final String have = bindingKey2.getTypeLiteral().toString();
                if (!have.contains(want) && !want.contains(have)) {
                    continue;
                }
                possibleMatches.add(formatSuggestion(bindingKey2, bindingMap.get(bindingKey2)));
                if (possibleMatches.size() > 3) {
                    break;
                }
            }
            if (!possibleMatches.isEmpty() && possibleMatches.size() <= 3) {
                suggestions.add("\nDid you mean?");
                for (final String possibleMatch : possibleMatches) {
                    suggestions.add(Messages.format("\n    * %s", possibleMatch));
                }
            }
        }
        if (sameTypes.isEmpty() && possibleMatches.isEmpty() && key.getAnnotationType() == null && MissingImplementationErrorHints.COMMON_AMBIGUOUS_TYPES.contains(key.getTypeLiteral().getRawType())) {
            suggestions.add("\nThe key seems very generic, did you forget an annotation?");
        }
        return suggestions.build();
    }
    
    private static String formatSuggestion(final Key<?> key, final Binding<?> binding) {
        final Formatter fmt = new Formatter();
        fmt.format("%s bound ", Messages.convert(key));
        new SourceFormatter(binding.getSource(), fmt, false).format();
        return fmt.toString();
    }
    
    static {
        COMMON_AMBIGUOUS_TYPES = ImmutableSet.builder().add(Object.class).add((Class<Object>)String.class).addAll((Iterable<? extends Class<Object>>)Primitives.allWrapperTypes()).build();
    }
}
