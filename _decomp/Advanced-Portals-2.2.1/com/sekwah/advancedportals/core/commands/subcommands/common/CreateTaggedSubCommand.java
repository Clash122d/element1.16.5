// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.commands.subcommands.common;

import java.util.Iterator;
import java.util.Collection;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Set;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.util.TagReader;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;
import com.sekwah.advancedportals.core.warphandler.Tag;
import java.util.List;
import com.sekwah.advancedportals.core.commands.SubCommand;

public abstract class CreateTaggedSubCommand implements SubCommand
{
    protected abstract List<Tag> getRelatedTags();
    
    @Override
    public List<String> onTabComplete(final CommandSenderContainer sender, final String[] args) {
        if (TagReader.isClosedString(args)) {
            return List.of();
        }
        final List<Tag> allTags = this.getRelatedTags();
        final List<String> suggestions = new ArrayList<String>();
        Tag tag = null;
        if (args.length > 0) {
            final String lastArg = args[args.length - 1];
            final String[] split = lastArg.split(":");
            if (split.length == 2 || (split.length == 1 && lastArg.endsWith(":"))) {
                final Iterator<Tag> iterator = allTags.iterator();
                while (iterator.hasNext()) {
                    tag = iterator.next();
                    boolean startsWith = false;
                    if (lastArg.startsWith(tag.getName())) {
                        startsWith = true;
                    }
                    else {
                        final String[] aliases = tag.getAliases();
                        if (aliases != null) {
                            for (final String alias : aliases) {
                                if (lastArg.startsWith(alias)) {
                                    startsWith = true;
                                    break;
                                }
                            }
                        }
                    }
                    final Tag tag2 = tag;
                    if (tag2 instanceof final Tag.AutoComplete autoComplete) {
                        if (!startsWith) {
                            continue;
                        }
                        final String argData = (split.length == 2) ? split[1] : "";
                        List<String> tagSuggestions = autoComplete.autoComplete(argData);
                        if (tagSuggestions == null) {
                            continue;
                        }
                        final Tag tag3 = tag;
                        if (tag3 instanceof final Tag.Split splitTag) {
                            final String multiTagSplit = splitTag.splitString();
                            final boolean endsWithSplit = argData.endsWith(multiTagSplit);
                            final String[] items = argData.split(multiTagSplit);
                            final Set<String> existingItems = Arrays.stream(items, 0, endsWithSplit ? items.length : (items.length - 1)).map((Function<? super String, ?>)String::trim).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
                            final String partialInput = endsWithSplit ? "" : items[items.length - 1].trim();
                            final String baseString = endsWithSplit ? argData : argData.substring(0, argData.lastIndexOf(multiTagSplit) + 1);
                            tagSuggestions = tagSuggestions.stream().filter(s -> !existingItems.contains(s)).filter(s -> s.startsWith(partialInput)).map(s -> baseString + s).toList();
                        }
                        for (String tagSuggestion : tagSuggestions) {
                            suggestions.add(split[0] + ":" + tagSuggestion);
                        }
                    }
                }
                return suggestions;
            }
        }
        final ArrayList<DataTag> tagsFromArgs = TagReader.getTagsFromArgs(args);
        allTags.stream().filter(tag -> {
            tagsFromArgs.iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final DataTag argTag = iterator3.next();
                if (argTag.NAME.equals(tag.getName())) {
                    return false;
                }
                else {
                    final String[] aliases2 = tag.getAliases();
                    if (aliases2 != null) {
                        final String[] array2;
                        final int length2 = array2.length;
                        int k = 0;
                        while (k < length2) {
                            final String alias2 = array2[k];
                            if (argTag.NAME.equals(alias2)) {
                                return false;
                            }
                            else {
                                ++k;
                            }
                        }
                    }
                    else {
                        continue;
                    }
                }
            }
            return true;
        }).forEach(tag -> {
            suggestions.add(tag.getName());
            final String[] aliases3 = tag.getAliases();
            if (aliases3 != null) {
                suggestions.addAll(Arrays.stream(aliases3).toList());
            }
            return;
        });
        for (int i = 0; i < suggestions.size(); ++i) {
            suggestions.set(i, (String)suggestions.get(i));
        }
        return suggestions;
    }
    
    protected void filterAndProcessTags(final List<DataTag> dataTags) {
        final List<Tag> relatedTags = this.getRelatedTags();
        final List<DataTag> processedTags = new ArrayList<DataTag>();
        for (DataTag dataTag : dataTags) {
            for (final Tag tag2 : relatedTags) {
                final Tag tag = tag2;
                if (tag2 instanceof final Tag.Split splitTag) {
                    final String splitString = splitTag.splitString();
                    if (splitString != null) {
                        final List<String> newValues = new ArrayList<String>();
                        for (final String split : dataTag.VALUES) {
                            newValues.addAll((Collection<? extends String>)Arrays.stream(split.split(splitString)).map((Function<? super String, ?>)String::trim).toList());
                        }
                        dataTag = new DataTag(dataTag.NAME, (String[])newValues.toArray(new String[0]));
                    }
                }
                if (dataTag.NAME.equals(tag.getName())) {
                    processedTags.add(dataTag);
                    break;
                }
                if (tag.getAliases() != null && Arrays.asList(tag.getAliases()).contains(dataTag.NAME)) {
                    processedTags.add(new DataTag(tag.getName(), dataTag.VALUES));
                    break;
                }
            }
        }
        dataTags.clear();
        dataTags.addAll(processedTags);
        dataTags.sort((o1, o2) -> {
            if (o1.NAME.equals("name")) {
                return -1;
            }
            else if (o2.NAME.equals("name")) {
                return 1;
            }
            else {
                return o1.NAME.compareTo(o2.NAME);
            }
        });
    }
}
