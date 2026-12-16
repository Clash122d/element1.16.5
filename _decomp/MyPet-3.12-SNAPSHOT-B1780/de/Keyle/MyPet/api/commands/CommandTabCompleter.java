// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.commands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Collection;
import org.bukkit.command.TabCompleter;

public interface CommandTabCompleter extends Command, TabCompleter
{
    default List<String> filterTabCompletionResults(final Collection<String> collection, final String startsWith) {
        return collection.stream().filter(s -> s.toLowerCase().startsWith(startsWith.toLowerCase())).sorted().collect((Collector<? super String, ?, List<String>>)Collectors.toList());
    }
}
