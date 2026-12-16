// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.placeholder;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Arrays;
import org.bukkit.entity.Player;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;
import java.util.Map;

@Deprecated(forRemoval = true, since = "1.0.7.1-beta")
public class Placeholder
{
    private final String name;
    private final Map<String, Placeholder> subPlaceholders;
    @Nullable
    private PlaceholderExecutor executor;
    
    public Placeholder(final String name) {
        this.subPlaceholders = new HashMap<String, Placeholder>();
        this.name = name;
    }
    
    public Placeholder addSubPlaceholder(final Placeholder subPlaceholder) {
        this.subPlaceholders.put(subPlaceholder.name, subPlaceholder);
        return this;
    }
    
    public Placeholder executor(final PlaceholderExecutor executor) {
        this.executor = executor;
        return this;
    }
    
    @Nullable
    public String process(final Player player, final String[] args) {
        if (args.length >= 1) {
            final String subcommandName = args[0];
            if (this.subPlaceholders.containsKey(subcommandName)) {
                final String[] subArgs = Arrays.copyOfRange(args, 1, args.length);
                Placeholder subcommand = this.subPlaceholders.getOrDefault(subcommandName, null);
                if (subcommand == null) {
                    for (final Placeholder cmd : this.subPlaceholders.values()) {
                        if (cmd.name.equals(subcommandName)) {
                            subcommand = cmd;
                            break;
                        }
                    }
                }
                if (subcommand != null) {
                    return subcommand.process(player, subArgs);
                }
            }
        }
        if (this.executor == null) {
            return null;
        }
        return this.executor.run(player);
    }
    
    public List<String> getAllPlaceHolders() {
        final List<String> list = new ArrayList<String>();
        if (this.executor != null && this.name != null) {
            list.add(this.name);
        }
        for (Placeholder placeholder : this.subPlaceholders.values()) {
            for (String s : placeholder.getAllPlaceHolders()) {
                if (this.name != null) {
                    list.add(this.name + "_" + s);
                }
                else {
                    list.add(s);
                }
            }
        }
        return list;
    }
}
