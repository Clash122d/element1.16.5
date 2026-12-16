// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.commands;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.List;
import org.bukkit.command.CommandSender;

public interface CommandOptionTabCompleter extends CommandOption
{
    List<String> onTabComplete(final CommandSender p0, final String[] p1);
    
    default List<String> filterTabCompletionResults(final Collection<String> collection, final String startsWith) {
        return collection.stream().filter(s -> s.toLowerCase().startsWith(startsWith.toLowerCase())).sorted().collect((Collector<? super String, ?, List<String>>)Collectors.toList());
    }
}
