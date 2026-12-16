// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.World;
import org.bukkit.Bukkit;
import java.util.List;

public class ArgumentWorld<T> extends ArgumentSetList<T>
{
    public ArgumentWorld(final String name) {
        super(name, (List)Bukkit.getWorlds().stream().map(World::getName).collect(Collectors.toList()));
    }
    
    public ArgumentWorld(final String name, final List<String> exx) {
        super(name, exx, (List)Bukkit.getWorlds().stream().map(World::getName).collect(Collectors.toList()));
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (str.isEmpty()) {
            return null;
        }
        return Bukkit.getWorld(str);
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
