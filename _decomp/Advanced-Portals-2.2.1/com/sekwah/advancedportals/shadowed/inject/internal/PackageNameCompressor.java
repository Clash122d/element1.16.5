// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.collect.Iterables;
import java.util.TreeMap;
import java.util.ArrayList;
import com.sekwah.advancedportals.shadowed.guava.collect.HashMultimap;
import com.sekwah.advancedportals.shadowed.guava.base.Strings;
import java.util.function.Function;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import com.sekwah.advancedportals.shadowed.guava.collect.Ordering;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import com.sekwah.advancedportals.shadowed.guava.base.Predicate;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import java.util.Objects;
import java.util.Collection;
import java.util.HashSet;
import java.util.regex.Pattern;
import com.sekwah.advancedportals.shadowed.guava.base.Joiner;
import com.sekwah.advancedportals.shadowed.guava.base.Splitter;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;

final class PackageNameCompressor
{
    static final String LEGEND_HEADER = "\n\n======================\nFull classname legend:\n======================\n";
    static final String LEGEND_FOOTER = "========================\nEnd of classname legend:\n========================\n";
    private static final ImmutableSet<String> PACKAGES_SKIPPED_IN_LEGEND;
    private static final Splitter PACKAGE_SPLITTER;
    private static final Joiner PACKAGE_JOINER;
    private static final Pattern CLASSNAME_PATTERN;
    private static final Pattern QUOTED_PATTERN;
    
    static String compressPackagesInMessage(final String input) {
        final Matcher matcher = PackageNameCompressor.CLASSNAME_PATTERN.matcher(input);
        final Set<String> names = new HashSet<String>();
        while (matcher.find()) {
            final String name = matcher.group(1);
            names.add(name);
        }
        final Map<String, String> replacementMap = shortenNames(names);
        if (replacementMap.isEmpty()) {
            return input;
        }
        final StringBuilder output = new StringBuilder();
        final Set<String> replacedShortNames = replaceFullNames(input, replacementMap, output);
        if (replacedShortNames.isEmpty()) {
            return input;
        }
        final Map<String, String> unfiltered = replacementMap;
        final Set<String> obj = replacedShortNames;
        Objects.requireNonNull(obj);
        final String classNameLegend = buildClassNameLegend(Maps.filterKeys(unfiltered, obj::contains));
        return output.append(classNameLegend).toString();
    }
    
    private static ImmutableSet<String> replaceFullNames(final String input, final Map<String, String> replacementMap, final StringBuilder output) {
        final ImmutableSet.Builder<String> replacedShortNames = ImmutableSet.builder();
        final List<String> shortNames = replacementMap.keySet().stream().sorted(Ordering.natural().reverse()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        final Matcher matcher = PackageNameCompressor.QUOTED_PATTERN.matcher(input);
        while (matcher.find()) {
            String replaced = matcher.group(1);
            for (final String shortName : shortNames) {
                final String fullName = replacementMap.get(shortName);
                final int beforeLen = replaced.length();
                replaced = replaced.replace(fullName, shortName);
                if (replaced.length() < beforeLen) {
                    replacedShortNames.add(shortName);
                }
            }
            output.append(replaced);
            final String quoted = matcher.group(2);
            if (quoted != null) {
                output.append(quoted);
            }
        }
        return replacedShortNames.build();
    }
    
    private static String buildClassNameLegend(final Map<String, String> replacementMap) {
        final StringBuilder legendBuilder = new StringBuilder();
        final int longestKey = replacementMap.keySet().stream().max(Comparator.comparing((Function<? super String, ? extends Comparable>)String::length)).get().length();
        for (final Map.Entry<String, String> entry : replacementMap.entrySet()) {
            final String shortName = entry.getKey();
            final String fullName = entry.getValue();
            final String prefix = fullName.substring(0, fullName.length() - shortName.length());
            if (PackageNameCompressor.PACKAGES_SKIPPED_IN_LEGEND.contains(prefix) && !shortName.contains(".")) {
                continue;
            }
            legendBuilder.append(shortName).append(": ").append(Strings.repeat(" ", longestKey - shortName.length())).append('\"').append(fullName).append('\"').append("\n");
        }
        String string;
        if (legendBuilder.length() == 0) {
            string = "";
        }
        else {
            final String bold = Messages.bold("\n\n======================\nFull classname legend:\n======================\n");
            final String faint = Messages.faint(legendBuilder.toString());
            final String bold2 = Messages.bold("========================\nEnd of classname legend:\n========================\n");
            string = new StringBuilder(String.valueOf(bold).length() + String.valueOf(faint).length() + String.valueOf(bold2).length()).append(bold).append(faint).append(bold2).toString();
        }
        return string;
    }
    
    private static Map<String, String> shortenNames(final Collection<String> names) {
        final HashMultimap<String, List<String>> shortNameToPartsMap = HashMultimap.create();
        for (final String name : names) {
            final List<String> parts = new ArrayList<String>(PackageNameCompressor.PACKAGE_SPLITTER.splitToList(name));
            final String className = parts.remove(parts.size() - 1);
            shortNameToPartsMap.put();
        }
        while (true) {
            final List<String> conflictingShortNames = new ArrayList<String>();
            for (final Map.Entry<String, Collection<List<String>>> entry : shortNameToPartsMap.asMap().entrySet()) {
                if (entry.getValue().size() > 1) {
                    conflictingShortNames.add(entry.getKey());
                }
            }
            if (conflictingShortNames.isEmpty()) {
                break;
            }
            for (final String conflictingShortName : conflictingShortNames) {
                final Set<List<String>> partsCollection = shortNameToPartsMap.removeAll();
                for (final List<String> parts2 : partsCollection) {
                    final String s = parts2.remove(parts2.size() - 1);
                    final String newShortName = new StringBuilder(1 + String.valueOf(s).length() + String.valueOf(conflictingShortName).length()).append(s).append(".").append(conflictingShortName).toString();
                    if (!parts2.isEmpty()) {
                        shortNameToPartsMap.put();
                    }
                }
            }
        }
        final Map<String, String> replacementMap = new TreeMap<String, String>();
        for (final Map.Entry<String, Collection<List<String>>> entry : shortNameToPartsMap.asMap().entrySet()) {
            final Map<String, String> map = replacementMap;
            final String s2 = entry.getKey();
            final String join = PackageNameCompressor.PACKAGE_JOINER.join(Iterables.getOnlyElement((Iterable<Iterable<?>>)entry.getValue()));
            final String s3 = entry.getKey();
            map.put(s2, new StringBuilder(1 + String.valueOf(join).length() + String.valueOf(s3).length()).append(join).append(".").append(s3).toString());
        }
        return replacementMap;
    }
    
    private PackageNameCompressor() {
    }
    
    static {
        PACKAGES_SKIPPED_IN_LEGEND = ImmutableSet.of("java.lang.", "java.util.");
        PACKAGE_SPLITTER = Splitter.on('.');
        PACKAGE_JOINER = Joiner.on('.');
        CLASSNAME_PATTERN = Pattern.compile("[\\W](([a-z_0-9]++[.]){2,}+[A-Z][\\w$]*)");
        QUOTED_PATTERN = Pattern.compile("([^\\\"]+)((\\\")?[^\\\"\\r\\n]*\\\")?");
    }
}
