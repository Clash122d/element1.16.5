// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.datetime;

import java.util.Collection;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import ru.cwcode.commands.api.Sender;
import java.util.AbstractMap;
import java.util.List;
import ru.cwcode.commands.Argument;

public class TimeArg extends Argument
{
    static List<AbstractMap.SimpleEntry<String, List<String>>> completions;
    
    @Override
    public boolean valid(final String raw) {
        return raw.matches("^(([0,1][0-9])|(2[0-3])):[0-5][0-9]$");
    }
    
    @Override
    public List<String> completions(final Sender sender, final List<String> written) {
        final String last = written.get(written.size() - 1);
        if (last.length() >= 5 || !last.matches((String)TimeArg.completions.get(last.length()).getKey())) {
            return Collections.EMPTY_LIST;
        }
        return (List)((List)TimeArg.completions.get(last.length()).getValue()).stream().map(x -> last + x).collect(Collectors.toList());
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return null;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.time.name", new Object[0]);
    }
    
    public String hint() {
        return CommandsAPI.l10n.get("argument.time.hint", new Object[0]);
    }
    
    static {
        TimeArg.completions = List.of(new AbstractMap.SimpleEntry<String, List<String>>("", List.of("0", "1", "2")), new AbstractMap.SimpleEntry<String, List<String>>("^[0-2:]", List.of("0", "1", "2", "3", "4", "5", "6", "7", "8", "9")), new AbstractMap.SimpleEntry<String, List<String>>("^(([0,1][0-9])|(2[0-3]))", List.of(":")), new AbstractMap.SimpleEntry<String, List<String>>("^(([0,1][0-9])|(2[0-3])):", List.of("0", "1", "2", "3", "4", "5")), new AbstractMap.SimpleEntry<String, List<String>>("^(([0,1][0-9])|(2[0-3])):[0-5]", List.of("0", "1", "2", "3", "4", "5", "6", "7", "8", "9")));
    }
}
