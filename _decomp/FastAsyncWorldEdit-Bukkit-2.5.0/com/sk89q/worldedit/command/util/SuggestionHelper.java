// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import com.fastasyncworldedit.core.util.MathMan;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.function.Predicate;
import com.sk89q.worldedit.registry.NamespacedRegistry;
import com.sk89q.worldedit.registry.Keyed;
import com.sk89q.worldedit.registry.Registry;
import java.util.Set;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.function.Function;
import java.util.Map;
import com.sk89q.worldedit.registry.state.Property;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.HashSet;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.util.Locale;
import com.sk89q.worldedit.world.block.BlockCategory;
import java.util.stream.Stream;

public final class SuggestionHelper
{
    private SuggestionHelper() {
    }
    
    public static Stream<String> getBlockCategorySuggestions(final String tag, final boolean allowRandom) {
        if (tag.isEmpty() || tag.equals("#")) {
            return allowRandom ? Stream.of(new String[] { "##", "##*" }) : Stream.of("##");
        }
        if (!tag.startsWith("##")) {
            return Stream.empty();
        }
        if (tag.equals("##")) {
            return Stream.concat((Stream<? extends String>)(allowRandom ? Stream.of("##*") : Stream.empty()), getNamespacedRegistrySuggestions(BlockCategory.REGISTRY, tag.substring(2)).map(s -> "##" + s));
        }
        if (tag.equals("##*") && allowRandom) {
            return getNamespacedRegistrySuggestions(BlockCategory.REGISTRY, tag.substring(3)).map(s -> "##*" + s);
        }
        final boolean wild = tag.startsWith("##*") && allowRandom;
        return getNamespacedRegistrySuggestions(BlockCategory.REGISTRY, tag.substring(wild ? 3 : 2)).map(s -> (wild ? "##*" : "##") + s);
    }
    
    public static Stream<String> getBlockPropertySuggestions(final String blockType, final String props) {
        final BlockType type = BlockTypes.get(blockType.toLowerCase(Locale.ROOT));
        if (type == null) {
            return Stream.empty();
        }
        if (!props.toLowerCase(Locale.ROOT).equals(props)) {
            return Stream.empty();
        }
        final Map<String, ? extends Property<?>> propertyMap = type.getPropertyMap();
        final Set<String> matchedProperties = new HashSet<String>();
        final String[] propParts = props.split(",", -1);
        int i = 0;
        while (i < propParts.length) {
            final String[] propVal = propParts[i].split("=");
            final String matchProp = propVal[0].toLowerCase(Locale.ROOT);
            if (i == propParts.length - 1) {
                final String previous = (String)Arrays.stream(propParts, 0, propParts.length - 1).collect(Collectors.joining(",")) + ((propParts.length == 1) ? "" : ",");
                final String lastValidInput = (blockType + "[" + previous).toLowerCase(Locale.ROOT);
                if (propVal.length == 1) {
                    final List<? extends Property<?>> matchingProps = propertyMap.entrySet().stream().filter(p -> !matchedProperties.contains(p.getKey()) && p.getKey().startsWith(matchProp)).map((Function<? super Object, ?>)Map.Entry::getValue).collect((Collector<? super Object, ?, List<? extends Property<?>>>)Collectors.toList());
                    switch (matchingProps.size()) {
                        case 0: {
                            final Property<?> prop;
                            return propertyMap.keySet().stream().filter(p -> !matchedProperties.contains(p)).map(prop -> lastValidInput + prop);
                        }
                        case 1: {
                            return ((Property)matchingProps.get(0)).getValues().stream().map(val -> lastValidInput + matchingProps.get(0).getName() + "=" + val.toString().toLowerCase(Locale.ROOT));
                        }
                        default: {
                            return matchingProps.stream().map(p -> lastValidInput + p.getName());
                        }
                    }
                }
                else {
                    final Property<?> prop = (Property<?>)propertyMap.get(matchProp);
                    if (prop == null) {
                        return propertyMap.keySet().stream().map(p -> lastValidInput + p);
                    }
                    final List<String> values = prop.getValues().stream().map(v -> v.toString().toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                    final String matchVal = propVal[1].toLowerCase(Locale.ROOT);
                    final List<String> matchingVals = values.stream().filter(val -> val.startsWith(matchVal)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                    if (matchingVals.isEmpty()) {
                        return values.stream().map(val -> lastValidInput + prop.getName() + "=" + val);
                    }
                    if (matchingVals.size() != 1 || !matchingVals.get(0).equals(matchVal)) {
                        return matchingVals.stream().map(val -> lastValidInput + prop.getName() + "=" + val);
                    }
                    final String currProp = lastValidInput + prop.getName() + "=" + matchVal;
                    if (matchingVals.size() < values.size()) {
                        return Stream.of(new String[] { currProp + "] ", currProp });
                    }
                    return Stream.of(currProp + "] ");
                }
            }
            else {
                if (propVal.length != 2) {
                    return Stream.empty();
                }
                final Property<?> prop2 = (Property<?>)propertyMap.get(matchProp);
                if (prop2 == null) {
                    return Stream.empty();
                }
                try {
                    prop2.getValueFor(propVal[1]);
                    matchedProperties.add(prop2.getName());
                }
                catch (final IllegalArgumentException ignored) {
                    return Stream.empty();
                }
                ++i;
            }
        }
        return Stream.empty();
    }
    
    public static <V extends Keyed> Stream<String> getRegistrySuggestions(final Registry<V> registry, final String input) {
        if (registry instanceof final NamespacedRegistry namespacedRegistry) {
            return getNamespacedRegistrySuggestions((NamespacedRegistry<Keyed>)namespacedRegistry, input);
        }
        return org.enginehub.piston.converter.SuggestionHelper.limitByPrefix(registry.keySet().stream(), input).stream();
    }
    
    public static <V extends Keyed> Stream<String> getNamespacedRegistrySuggestions(final NamespacedRegistry<V> registry, final String input) {
        if (input.isEmpty() || input.equals(":")) {
            final Set<String> namespaces = registry.getKnownNamespaces();
            if (namespaces.size() == 1) {
                final int def = namespaces.iterator().next().length() + 1;
                return registry.keySet().stream().map(s -> s.substring(def));
            }
            return namespaces.stream().map(s -> s);
        }
        else {
            if (input.startsWith(":")) {
                final String term = input.substring(1).toLowerCase(Locale.ROOT);
                final Predicate<String> search = org.enginehub.piston.converter.SuggestionHelper.byPrefix(term);
                return registry.keySet().stream().filter(s -> search.test(s.substring(s.indexOf(58) + 1)));
            }
            if (input.indexOf(58) < 0) {
                final String lowerSearch = input.toLowerCase(Locale.ROOT);
                final String defKey = registry.getDefaultNamespace() + ":" + lowerSearch;
                final int defLength = registry.getDefaultNamespace().length() + 1;
                return Stream.concat(registry.keySet().stream().filter(s -> s.startsWith(defKey)).map(s -> s.substring(defLength)), registry.getKnownNamespaces().stream().filter(n -> n.startsWith(lowerSearch)).map(n -> n));
            }
            final Predicate<String> search2 = org.enginehub.piston.converter.SuggestionHelper.byPrefix(input.toLowerCase(Locale.ROOT));
            return registry.keySet().stream().filter(search2);
        }
    }
    
    public static Stream<String> suggestPositiveDoubles(final String argumentInput) {
        if (argumentInput.isEmpty()) {
            return Stream.of(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9" });
        }
        if (isDouble(argumentInput)) {
            Stream<String> numbers = Stream.of(new String[] { "", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" });
            if (argumentInput.indexOf(46) == -1) {
                numbers = Stream.concat((Stream<? extends String>)numbers, (Stream<? extends String>)Stream.of("."));
            }
            return numbers.map(s -> argumentInput + s);
        }
        return Stream.empty();
    }
    
    public static Stream<String> suggestPositiveIntegers(final String argumentInput) {
        if (argumentInput.isEmpty()) {
            return IntStream.rangeClosed(1, 9).mapToObj((IntFunction<? extends String>)Integer::toString);
        }
        if (MathMan.isInteger(argumentInput)) {
            return IntStream.rangeClosed(0, 9).mapToObj((IntFunction<?>)Integer::toString).map(s -> argumentInput + s);
        }
        return Stream.empty();
    }
    
    public static Stream<String> suggestBoolean(final String argumentInput) {
        if (argumentInput.isEmpty()) {
            return Stream.of(new String[] { "true", "false" });
        }
        if ("true".startsWith(argumentInput)) {
            return Stream.of("true");
        }
        if ("false".startsWith(argumentInput)) {
            return Stream.of("false");
        }
        return Stream.empty();
    }
    
    private static boolean isDouble(final String input) {
        boolean point = false;
        for (final char c : input.toCharArray()) {
            if (!Character.isDigit(c)) {
                if (c != '.' || point) {
                    return false;
                }
                point = true;
            }
        }
        return true;
    }
}
