// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.Collection;
import net.kyori.adventure.text.Component;
import ru.cwcode.commands.Command;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import org.bukkit.Bukkit;
import ru.cwcode.commands.Argument;

public class OnlinePlayers extends Argument
{
    @Override
    public boolean valid(final String raw) {
        return Bukkit.getPlayer(raw) != null;
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        final List<String> list = new ArrayList<String>();
        for (final Player player : Bukkit.getOnlinePlayers()) {
            list.add(player.getName());
        }
        return list;
    }
    
    @Override
    public String argumentName() {
        return CommandsAPI.l10n.get("argument.onlinePlayer.name", new Object[0]);
    }
    
    @Override
    public Component invalidMessage(final Command command, final Sender sender, final String written) {
        return Component.text(CommandsAPI.l10n.get("argument.onlinePlayer.invalid", written), command.getColorScheme().main());
    }
    
    @Override
    public Object map() {
        return Bukkit.getPlayer(this.raw);
    }
}
