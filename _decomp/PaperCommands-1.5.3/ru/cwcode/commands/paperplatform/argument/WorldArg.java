// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.Collection;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.Iterator;
import org.bukkit.World;
import java.util.ArrayList;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import org.bukkit.Bukkit;
import ru.cwcode.commands.Argument;

public class WorldArg extends Argument
{
    @Override
    public boolean valid(final String raw) {
        return Bukkit.getWorld(raw) != null;
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        final List<String> list = new ArrayList<String>();
        for (final World world : Bukkit.getWorlds()) {
            list.add(world.getName());
        }
        return list;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.world.name", new Object[0]);
    }
    
    @Override
    public Object map() {
        return Bukkit.getWorld(this.raw);
    }
}
